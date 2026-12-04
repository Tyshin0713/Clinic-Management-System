package nurse;

import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.io.FileWriter;
public class Nurse extends User {
    public Nurse(String userID, String name, String password) {
        super(userID, name, password, "Nurse");
    }

    public String viewRoster() {
        StringBuilder sb = new StringBuilder();
            try {
                File file = new File("Staff_Schedule.txt");
                Scanner fileScanner = new Scanner(file);
                String currentDate = "", currentShift = "";
                boolean nurseFound = false;

                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine().trim();

                    if (line.startsWith("Date:")) {
                        currentDate = line.replace("Date:", "").trim();

                    } else if (line.startsWith("Nurse ID")) {
                        String value = line.substring(line.indexOf(":") + 1).trim();
                        for (String id : value.split(",")) {
                            if (id.trim().equals(this.userID)) {
                                nurseFound = true;
                            }
                        }

                    } else if (line.startsWith("Shift:")) {
                        currentShift = line.replace("Shift:", "").trim();

                    } else if (line.startsWith("---")) {
                        if (nurseFound) {
                            // only append date and shift, nothing else
                            sb.append("Date: ").append(currentDate)
                              .append(" | Shift: ").append(currentShift).append("\n");
                        }
                        currentDate = ""; currentShift = ""; nurseFound = false;
                    }
                }
                fileScanner.close();
                if (sb.length() == 0) return "No roster found for you.";
            } catch (IOException e) {
                return "Error reading roster: " + e.getMessage();
        }
        return sb.toString();
    }


    public String getAppointmentsText() {
        StringBuilder sb = new StringBuilder();
            try {
                File file = new File("Appointment.txt");
                Scanner fileScanner = new Scanner(file);
                String apptID = "", patientID = "", nurseID = "", date = "", time = "", status = "";

                while (fileScanner.hasNextLine()) {
                    String line = fileScanner.nextLine().trim();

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
                        // end of one block — check if this belongs to current nurse
                        if (nurseID.equals(this.userID)) {
                            sb.append("Appointment ID: ").append(apptID)
                              .append(" | Patient: ").append(patientID)
                              .append(" | Date: ").append(date)
                              .append(" | Time: ").append(time)
                              .append(" | Status: ").append(status).append("\n");
                        }
                        apptID = ""; patientID = ""; nurseID = ""; 
                        date = ""; time = ""; status = "";
                    }
                }
            fileScanner.close();
            if (sb.length() == 0) return "No appointments found for you.";
        } catch (IOException e) {
            return "Error reading appointments: " + e.getMessage();
        }
        return sb.toString();
    }

    public void recordVitals(String patientID) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter patient temperature: ");
        double temperature = sc.nextDouble();

        System.out.print("Enter patient blood pressure: ");
        double bloodPressure = sc.nextDouble();

        System.out.print("Enter patient heart rate: ");
        int heartRate = sc.nextInt();

        try {
            FileWriter fw = new FileWriter("Vitals.txt", true); 
            fw.write("Patient ID: " + patientID + "\n");
            fw.write("Temperature: " + temperature + "\n");
            fw.write("Blood Pressure: " + bloodPressure + "\n");
            fw.write("Heart Rate: " + heartRate + "\n");
            fw.write("------------------------\n");
            fw.close();
            System.out.println("Vitals recorded successfully.");
        } catch (IOException e) {
            System.out.println("Error saving vitals: " + e.getMessage());
        }
    }
    
    public void recordVitalsGUI(String patientID, String temperature, String bloodPressure, String heartRate) {
        try {
            FileWriter fw = new FileWriter("Vitals.txt", true);
            fw.write("Patient ID: " + patientID + "\n");
            fw.write("Temperature: " + temperature + "\n");
            fw.write("Blood Pressure: " + bloodPressure + "\n");
            fw.write("Heart Rate: " + heartRate + "\n");
            fw.write("------------------------\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving vitals: " + e.getMessage());
        }
    }
    
    public void updateAppointmentStatus(String appointmentID, String newStatus) {
        File file = new File("Appointment.txt");
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;

        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (found && line.trim().startsWith("Status:")) {
                    line = "Status: " + newStatus;
                    found = false;
                }
                if (line.trim().startsWith("Appointment ID:")) {
                    String id = line.replace("Appointment ID:", "").trim();
                    if (id.equals(appointmentID)) {
                        found = true;
                    }
                }
                updatedLines.add(line);
            }
            sc.close();

            FileWriter fw = new FileWriter(file);
            for (String l : updatedLines) {
                fw.write(l + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}