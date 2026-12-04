package nurse;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UpdateAppointmentStatusGUI extends JFrame {
    private JTextField searchField = new JTextField(20);
    private Nurse nurse;
    private List<Object[]> allData = new ArrayList<>();
    private DefaultTableModel tableModel = new DefaultTableModel(
        new String[]{"Appointment ID", "Patient ID", "Date", "Time", "Status"}, 0
    );
    private JTable table;

    public UpdateAppointmentStatusGUI(Nurse nurse) {
        this.nurse = nurse;
        setTitle("Update Appointment Status");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel - search and back button
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Appointment ID"));
        topPanel.add(searchField);

        JButton searchBtn = new JButton("search");
        searchBtn.addActionListener(e -> search());
        topPanel.add(searchBtn);

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> dispose());
        topPanel.add(backBtn);

        add(topPanel, BorderLayout.NORTH);

        // Table
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom panel - status buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton ongoingBtn = new JButton("Set Ongoing");
        JButton completedBtn = new JButton("Set Completed");

        ongoingBtn.addActionListener(e -> updateStatus("Ongoing"));
        completedBtn.addActionListener(e -> updateStatus("Completed"));

        bottomPanel.add(ongoingBtn);
        bottomPanel.add(completedBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        loadAppointments();
        setVisible(true);
    }

    private void loadAppointments() {
        tableModel.setRowCount(0);
        allData.clear();
        try {
            File file = new File("Appointment.txt");
            if (!file.exists()) return;
            Scanner sc = new Scanner(file);
            String apptID = "", patientID = "", nurseID = "", date = "", time = "", status = "";
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.startsWith("Appointment ID:")) {
                    apptID = line.replace("Appointment ID:", "").trim();
                } else if (line.startsWith("Patient ID:")) {
                    patientID = line.replace("Patient ID:", "").trim();
                } else if (line.startsWith("Nurse ID:")) {
                    nurseID = line.replace("Nurse ID:", "").trim();
                } else if (line.startsWith("Date:")) {
                    date = line.replace("Date:", "").trim();
                } else if (line.startsWith("Time:")) {
                    time = line.replace("Time:", "").trim();
                } else if (line.startsWith("Status:")) {
                    status = line.replace("Status:", "").trim();
                } else if (line.startsWith("---")) {
                    if (nurseID.equals(nurse.userID)) {
                        Object[] row = {apptID, patientID, date, time, status};
                        allData.add(row);
                        tableModel.addRow(row);
                    }
                    apptID = ""; patientID = ""; nurseID = "";
                    date = ""; time = ""; status = "";
                }
            }
            sc.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void search() {
        String query = searchField.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        for (Object[] row : allData) {
            if (query.isEmpty() || row[0].toString().toLowerCase().contains(query)) {
                tableModel.addRow(row);
            }
        }
    }

    private void updateStatus(String newStatus) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select an appointment first.");
            return;
        }

        String appointmentID = tableModel.getValueAt(selectedRow, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Set appointment " + appointmentID + " to " + newStatus + "?",
                "Confirm", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            nurse.updateAppointmentStatus(appointmentID, newStatus);
            JOptionPane.showMessageDialog(this, "Status updated successfully!");
            loadAppointments(); // refresh table
        }
    }
}