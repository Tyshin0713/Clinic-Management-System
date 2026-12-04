package nurse;
import Login.Login;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class NurseMenuGUI extends JFrame {
    private Nurse nurse;

    public NurseMenuGUI(User user) {
        nurse = new Nurse(user.userID, user.name, user.password);

        setTitle("Nurse Menu - Welcome " + user.name);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(5, 1, 10, 10));

        JButton rosterBtn = new JButton("View Roster");
        JButton appointmentsBtn = new JButton("View Assigned Appointments");
        JButton vitalsBtn = new JButton("Record Vitals");
        add(vitalsBtn);
        vitalsBtn.addActionListener(e -> showRecordVitals());
        JButton statusBtn = new JButton("Update Appointment Status");
        JButton logoutBtn = new JButton("Logout");
        

        add(rosterBtn);
        add(appointmentsBtn);
        add(vitalsBtn);
        add(statusBtn);
        add(logoutBtn);

        rosterBtn.addActionListener(e -> showRoster());
        appointmentsBtn.addActionListener(e -> showAppointments());
        statusBtn.addActionListener(e -> showUpdateStatus());
        logoutBtn.addActionListener(e -> {
        Login login = new Login();
        login.setVisible(true);
        dispose();
        });

        setVisible(true);
    }

    private void showRoster() {
        JTextArea textArea = new JTextArea(10, 30);
        textArea.setText(nurse.viewRoster());
        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Your Roster", JOptionPane.PLAIN_MESSAGE);
    }

    private void showAppointments() {
        JTextArea textArea = new JTextArea(10, 30);
        textArea.setText(nurse.getAppointmentsText());
        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Your Appointments", JOptionPane.PLAIN_MESSAGE);
    }
    
    private void showRecordVitals() {
        String patientID = JOptionPane.showInputDialog("Enter Patient ID:");
        if (patientID == null) return;

        String temperature = JOptionPane.showInputDialog("Enter patient temperature:");
        if (temperature == null) return;

        String bloodPressure = JOptionPane.showInputDialog("Enter patient blood pressure:");
        if (bloodPressure == null) return;

        String heartRate = JOptionPane.showInputDialog("Enter patient heart rate:");
        if (heartRate == null) return;

        nurse.recordVitalsGUI(patientID, temperature, bloodPressure, heartRate);
        JOptionPane.showMessageDialog(this, "Vitals recorded successfully!");
    }

    private void showUpdateStatus() {
        String appointmentID = JOptionPane.showInputDialog("Enter Appointment ID:");
        String[] options = {"ongoing", "completed"};
        String newStatus = (String) JOptionPane.showInputDialog(this, "Select new status:",
                "Update Status", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        if (appointmentID != null && newStatus != null) {
            nurse.updateAppointmentStatus(appointmentID, newStatus);
            JOptionPane.showMessageDialog(this, "Status updated successfully!");
        }
    }
}