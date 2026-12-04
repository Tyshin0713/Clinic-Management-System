package nurse;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.Scanner;

public class RecordVitalsGUI extends JFrame {
    private JTextField patientIDField = new JTextField(20);
    private JTextField temperatureField = new JTextField(20);
    private JTextField bloodPressureField = new JTextField(20);
    private JTextField heartRateField = new JTextField(20);
    private Nurse nurse;
    private DefaultTableModel tableModel = new DefaultTableModel(
        new String[]{"Patient ID", "Temperature", "Blood Pressure", "Heart Rate"}, 0
    );

    public RecordVitalsGUI(Nurse nurse) {
        this.nurse = nurse;
        setTitle("Record Patient Vitals");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Back button top right
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> dispose());
        topPanel.add(backBtn);
        add(topPanel, BorderLayout.NORTH);

        // Left side - form
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Patient ID"));
        formPanel.add(patientIDField);

        formPanel.add(new JLabel("Temperature"));
        formPanel.add(temperatureField);

        formPanel.add(new JLabel("Blood Pressure"));
        formPanel.add(bloodPressureField);

        formPanel.add(new JLabel("Heart Rate"));
        formPanel.add(heartRateField);

        JButton recordBtn = new JButton("Record Vitals");
        JButton clearBtn = new JButton("Clear");
        recordBtn.addActionListener(e -> recordVitals());
        clearBtn.addActionListener(e -> clearFields());
        formPanel.add(recordBtn);
        formPanel.add(clearBtn);

        // Right side - table
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Split left and right
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, formPanel, scrollPane);
        splitPane.setDividerLocation(300);
        add(splitPane, BorderLayout.CENTER);

        loadVitals();
        setVisible(true);
    }

    private void recordVitals() {
        String patientID = patientIDField.getText().trim();
        String temperature = temperatureField.getText().trim();
        String bloodPressure = bloodPressureField.getText().trim();
        String heartRate = heartRateField.getText().trim();

        if (patientID.isEmpty() || temperature.isEmpty() || bloodPressure.isEmpty() || heartRate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        nurse.recordVitalsGUI(patientID, temperature, bloodPressure, heartRate);
        JOptionPane.showMessageDialog(this, "Vitals recorded successfully!");
        clearFields();
        loadVitals(); // refresh table
    }

    private void clearFields() {
        patientIDField.setText("");
        temperatureField.setText("");
        bloodPressureField.setText("");
        heartRateField.setText("");
    }

    private void loadVitals() {
        tableModel.setRowCount(0);
        try {
            File file = new File("Vitals.txt");
            if (!file.exists()) return;
            Scanner sc = new Scanner(file);
            String pID = "", temp = "", bp = "", hr = "";
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.startsWith("Patient ID:")) {
                    pID = line.replace("Patient ID:", "").trim();
                } else if (line.startsWith("Temperature:")) {
                    temp = line.replace("Temperature:", "").trim();
                } else if (line.startsWith("Blood Pressure:")) {
                    bp = line.replace("Blood Pressure:", "").trim();
                } else if (line.startsWith("Heart Rate:")) {
                    hr = line.replace("Heart Rate:", "").trim();
                } else if (line.startsWith("---")) {
                    tableModel.addRow(new Object[]{pID, temp, bp, hr});
                    pID = ""; temp = ""; bp = ""; hr = "";
                }
            }
            sc.close();
        } catch (IOException e) {
            System.out.println("Error loading vitals: " + e.getMessage());
        }
    }
}