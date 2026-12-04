package patientcms2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class PatientCMS2 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DataStore.init();
            new LoginFrame().setVisible(true);
        });
    }
}

/* ================= MODELS ================= */

class Patient {
    String id, username, password, fullName;

    public Patient(String id, String username, String password, String fullName) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }
}

class Appointment {
    String id, patientId, date, time, reason, status;

    public Appointment(String id, String patientId, String date, String time, String reason, String status) {
        this.id = id;
        this.patientId = patientId;
        this.date = date;
        this.time = time;
        this.reason = reason;
        this.status = status;
    }

    public String toCsv() {
        return id + "," + patientId + "," + date + "," + time + "," + reason + "," + status;
    }

    public static Appointment fromCsv(String line) {
        String[] p = line.split(",", -1);
        return new Appointment(p[0], p[1], p[2], p[3], p[4], p[5]);
    }
}

/* ================= DATA ================= */

class DataStore {
    static String DATA = "data/";
    static String USERS = DATA + "users.csv";
    static String APPOINTMENTS = DATA + "appointments.csv";

    static void init() {
        try {
            Files.createDirectories(Paths.get(DATA));

            if (!Files.exists(Paths.get(USERS))) {
                List<String> seed = new ArrayList<>();
                seed.add("P001,pat1,pat123,William");
                Files.write(Paths.get(USERS), seed);
            }

            if (!Files.exists(Paths.get(APPOINTMENTS))) {
                Files.createFile(Paths.get(APPOINTMENTS));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static List<Patient> loadPatients() {
        List<Patient> list = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get(USERS))) {
                String[] p = line.split(",", -1);
                list.add(new Patient(p[0], p[1], p[2], p[3]));
            }
        } catch (Exception e) {}
        return list;
    }

    static List<Appointment> loadAppointments() {
        List<Appointment> list = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get(APPOINTMENTS))) {
                if (!line.isEmpty()) list.add(Appointment.fromCsv(line));
            }
        } catch (Exception e) {}
        return list;
    }

    static void saveAppointments(List<Appointment> apps) {
        List<String> out = new ArrayList<>();
        for (Appointment a : apps) out.add(a.toCsv());
        try {
            Files.write(Paths.get(APPOINTMENTS), out);
        } catch (Exception e) {}
    }
}

/* ================= LOGIN ================= */

class LoginFrame extends JFrame {
    JTextField user = new JTextField(12);
    JPasswordField pass = new JPasswordField(12);

    public LoginFrame() {
        setTitle("Login");
        setSize(300,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Username"));
        add(user);
        add(new JLabel("Password"));
        add(pass);

        JButton btn = new JButton("Login");
        add(btn);

        btn.addActionListener(e -> login());

        setLocationRelativeTo(null);
    }

    void login() {
        for (Patient p : DataStore.loadPatients()) {
            if (p.username.equals(user.getText())
                    && p.password.equals(new String(pass.getPassword()))) {
                new PatientFrame(p).setVisible(true);
                dispose();
                return;
            }
        }
        JOptionPane.showMessageDialog(this,"Wrong login");
    }
}

/* ================= PATIENT ================= */

class PatientFrame extends JFrame {

    Patient p;

    JTextField date = new JTextField(10);
    JTextField time = new JTextField(10);
    JTextField reason = new JTextField(10);

    DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID","Date","Time","Reason","Status"},0);

    JTable table = new JTable(model);

    // ✅ THIS IS THE FIXED CONSTRUCTOR
    public PatientFrame(Patient p){
        this.p = p;

        setTitle("Patient Dashboard");
        setSize(700,400);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Date"));
        top.add(date);
        top.add(new JLabel("Time"));
        top.add(time);
        top.add(new JLabel("Reason"));
        top.add(reason);

        JButton add = new JButton("Book");
        top.add(add);

        add(top,BorderLayout.NORTH);
        add(new JScrollPane(table),BorderLayout.CENTER);

        add.addActionListener(e -> book());

        refresh();

        setLocationRelativeTo(null);
    }

    void book(){
        try{
            LocalDate.parse(date.getText());
            LocalTime.parse(time.getText());

            List<Appointment> list = DataStore.loadAppointments();
            String id = "A" + (list.size()+1);

            list.add(new Appointment(id, p.id,
                    date.getText(),
                    time.getText(),
                    reason.getText(),
                    "BOOKED"));

            DataStore.saveAppointments(list);
            refresh();

        } catch(Exception e){
            JOptionPane.showMessageDialog(this,"Invalid input");
        }
    }

    void refresh(){
        model.setRowCount(0);

        for (Appointment a : DataStore.loadAppointments()) {
            if (a.patientId.equals(p.id)) {
                model.addRow(new Object[]{
                        a.id, a.date, a.time, a.reason, a.status
                });
            }
        }
    }
}
