
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MedicineReminder extends JFrame {

    JTextField nameField, dosageField, timeField;
    JTable table;
    DefaultTableModel model;
    JLabel clock;

    ArrayList<String> reminded = new ArrayList<>();

    Color blue = new Color(45, 105, 180);
    Color lightBlue = new Color(235, 244, 255);
    Color dark = new Color(40, 55, 75);

    MedicineReminder() {

        setTitle("Medicine Reminder");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(blue);
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("MEDICINE REMINDER");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Your daily health companion");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel heading = new JPanel(new GridLayout(2, 1));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        clock = new JLabel();
        clock.setForeground(Color.WHITE);
        clock.setFont(new Font("Arial", Font.BOLD, 16));

        header.add(heading, BorderLayout.WEST);
        header.add(clock, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // Main panel
        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(Color.WHITE);
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Input panel
        JPanel form = new JPanel(new GridLayout(2, 3, 15, 10));
        form.setBackground(lightBlue);
        form.setBorder(BorderFactory.createTitledBorder("Add New Medicine"));

        nameField = new JTextField();
        dosageField = new JTextField();
        timeField = new JTextField();

        form.add(new JLabel("Medicine Name"));
        form.add(new JLabel("Dosage"));
        form.add(new JLabel("Time (HH:mm)"));

        form.add(nameField);
        form.add(dosageField);
        form.add(timeField);

        // Buttons
        JButton addButton = new JButton("Add Medicine");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear Fields");

        addButton.setBackground(blue);
        addButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(220, 75, 75));
        deleteButton.setForeground(Color.WHITE);

        clearButton.setBackground(new Color(220, 230, 240));
        clearButton.setForeground(dark);

        JButton[] buttons = {addButton, deleteButton, clearButton};

        for (JButton b : buttons) {
            b.setFocusPainted(false);
            b.setFont(new Font("Arial", Font.BOLD, 13));
            b.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setBackground(Color.WHITE);
        top.add(form, BorderLayout.CENTER);
        top.add(buttonPanel, BorderLayout.SOUTH);

        main.add(top, BorderLayout.NORTH);

        // Medicine table
        String[] columns = {"No.", "Medicine Name", "Dosage", "Time"};

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(lightBlue);
        table.setSelectionForeground(dark);
        table.getTableHeader().setBackground(blue);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));

        JScrollPane scroll = new JScrollPane(table);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 10));
        tablePanel.setBackground(Color.WHITE);

        JLabel tableTitle = new JLabel("MY MEDICINE SCHEDULE");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 17));
        tableTitle.setForeground(dark);

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scroll, BorderLayout.CENTER);

        main.add(tablePanel, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);

        // Sample medicines for demonstration
        addMedicine("Paracetamol", "500 mg", "08:00");
        addMedicine("Vitamin C", "500 mg", "09:00");
        addMedicine("Calcium", "500 mg", "10:00");
        addMedicine("Iron Tablet", "100 mg", "11:00");
        addMedicine("Vitamin D", "1000 IU", "12:00");
        addMedicine("Antacid", "1 tablet", "13:00");
        addMedicine("Multivitamin", "1 tablet", "14:00");
        addMedicine("ORS", "1 sachet", "15:00");
        addMedicine("Zinc", "20 mg", "18:00");
        addMedicine("Vitamin B12", "500 mcg", "20:00");

        // Add button
        addButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String dose = dosageField.getText().trim();
            String time = timeField.getText().trim();

            if (name.isEmpty() || dose.isEmpty() || time.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please fill all the fields!");
                return;
            }

            try {
                LocalTime.parse(time,
                    DateTimeFormatter.ofPattern("HH:mm"));

                addMedicine(name, dose, time);

                JOptionPane.showMessageDialog(this,
                    "Medicine added successfully!");

                nameField.setText("");
                dosageField.setText("");
                timeField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                    "Please enter time in HH:mm format!");
            }
        });

        // Delete button
        deleteButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {
                model.removeRow(row);
                updateNumbers();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Please select a medicine!");
            }
        });

        // Clear button
        clearButton.addActionListener(e -> {
            nameField.setText("");
            dosageField.setText("");
            timeField.setText("");
        });

        // Live clock
        Timer clockTimer = new Timer(1000, e -> {
            clock.setText(LocalTime.now().format(
                DateTimeFormatter.ofPattern("hh:mm:ss a")));
        });

        clockTimer.start();

        // Reminder checker
        Timer reminderTimer = new Timer(1000, e -> checkReminder());
        reminderTimer.start();

        setVisible(true);
    }

    void addMedicine(String name, String dose, String time) {

        model.addRow(new Object[]{
            model.getRowCount() + 1,
            name,
            dose,
            time
        });
    }

    void updateNumbers() {
        for (int i = 0; i < model.getRowCount(); i++) {
            model.setValueAt(i + 1, i, 0);
        }
    }

    void checkReminder() {

        String currentTime = LocalTime.now().format(
            DateTimeFormatter.ofPattern("HH:mm"));

        for (int i = 0; i < model.getRowCount(); i++) {

            String name = model.getValueAt(i, 1).toString();
            String dose = model.getValueAt(i, 2).toString();
            String time = model.getValueAt(i, 3).toString();

            String key = name + time + LocalDate.now();

            if (time.equals(currentTime) && !reminded.contains(key)) {

                JOptionPane.showMessageDialog(this,
                    "Time for your medicine!\n\n" +
                    "Medicine: " + name +
                    "\nDosage: " + dose,
                    "Medicine Reminder",
                    JOptionPane.INFORMATION_MESSAGE);

                reminded.add(key);
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new MedicineReminder();
        });
    }
}
