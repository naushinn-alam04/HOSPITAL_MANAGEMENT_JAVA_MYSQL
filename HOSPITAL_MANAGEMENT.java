/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hospital_management;

import java.sql.*;
import java.util.Scanner;
public class HOSPITAL_MANAGEMENT {

    // ================= DATABASE DETAILS =================

    static final String URL =
            "jdbc:mysql://localhost:3306/HOSPITAL_MANAGEMENT";

    static final String USER = "root";
    static final String PASSWORD = "";

    static Scanner sc = new Scanner(System.in);

    // ================= DATABASE CONNECTION =================

    public static Connection connect() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (Exception e) {

            System.out.println("Database Error: " + e.getMessage());
            return null;
        }
    }

    // ================= MAIN MENU =================

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing");
            System.out.println("5. Exit");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    patientMenu();
                    break;

                case 2:
                    doctorMenu();
                    break;

                case 3:
                    appointmentMenu();
                    break;

                case 4:
                    billingMenu();
                    break;

                case 5:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    // =========================================================
    //                      PATIENT MANAGEMENT
    // =========================================================

    static void patientMenu() {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("         PATIENT MANAGEMENT");
            System.out.println("======================================");
            System.out.println("1. Insert Patient");
            System.out.println("2. Update Patient");
            System.out.println("3. Delete Patient");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Patients");
            System.out.println("6. Back to Main Menu");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    insertPatient();
                    break;

                case 2:
                    updatePatient();
                    break;

                case 3:
                    deletePatient();
                    break;

                case 4:
                    searchPatient();
                    break;

                case 5:
                    displayPatient();
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ================= INSERT PATIENT =================

    static void insertPatient() {

        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Phone No.: ");
        String phone = sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        String sql =
                "INSERT INTO PATIENTS " +
                "(name, age, gender, phone, disease) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, gender);
            pst.setString(4, phone);
            pst.setString(5, disease);

            pst.executeUpdate();

            System.out.println("Patient inserted successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= UPDATE PATIENT =================

    static void updatePatient() {

        System.out.print("Enter Patient ID to update: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter new Name: ");
        String name = sc.nextLine();

        System.out.print("Enter new Age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter new Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter new Phone No.: ");
        String phone = sc.nextLine();

        System.out.print("Enter new Disease: ");
        String disease = sc.nextLine();

        String sql =
                "UPDATE PATIENTS SET " +
                "name=?, age=?, gender=?, phone=?, disease=? " +
                "WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setString(3, gender);
            pst.setString(4, phone);
            pst.setString(5, disease);
            pst.setInt(6, id);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Patient updated successfully!");
            } else {
                System.out.println("Patient ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DELETE PATIENT =================

    static void deletePatient() {

        System.out.print("Enter Patient ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM PATIENTS WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Patient deleted successfully!");
            } else {
                System.out.println("Patient ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= SEARCH PATIENT =================

    static void searchPatient() {

        System.out.print("Enter Patient ID to search: ");
        int id = sc.nextInt();

        String sql = "SELECT * FROM PATIENTS WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== PATIENT DETAILS ==========");
                System.out.println("ID       : " + rs.getInt("id"));
                System.out.println("Name     : " + rs.getString("name"));
                System.out.println("Age      : " + rs.getInt("age"));
                System.out.println("Gender   : " + rs.getString("gender"));
                System.out.println("Phone    : " + rs.getString("phone"));
                System.out.println("Disease  : " + rs.getString("disease"));

            } else {

                System.out.println("Patient not found!");
            }

            rs.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DISPLAY PATIENTS =================

    static void displayPatient() {

        String sql = "SELECT * FROM PATIENTS";

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n================ PATIENT LIST ================");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                        " | NAME: " + rs.getString("name") +
                        " | AGE: " + rs.getInt("age") +
                        " | GENDER: " + rs.getString("gender") +
                        " | PHONE: " + rs.getString("phone") +
                        " | DISEASE: " + rs.getString("disease")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // =========================================================
    //                      DOCTOR MANAGEMENT
    // =========================================================

    static void doctorMenu() {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("          DOCTOR MANAGEMENT");
            System.out.println("======================================");
            System.out.println("1. Insert Doctor");
            System.out.println("2. Update Doctor");
            System.out.println("3. Delete Doctor");
            System.out.println("4. Search Doctor");
            System.out.println("5. Display Doctors");
            System.out.println("6. Back to Main Menu");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    insertDoctor();
                    break;

                case 2:
                    updateDoctor();
                    break;

                case 3:
                    deleteDoctor();
                    break;

                case 4:
                    searchDoctor();
                    break;

                case 5:
                    displayDoctor();
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ================= INSERT DOCTOR =================

    static void insertDoctor() {

        sc.nextLine();

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter Phone No.: ");
        String phone = sc.nextLine();

        String sql =
                "INSERT INTO DOCTORS " +
                "(name, specialization, phone) " +
                "VALUES (?, ?, ?)";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, specialization);
            pst.setString(3, phone);

            pst.executeUpdate();

            System.out.println("Doctor inserted successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= UPDATE DOCTOR =================

    static void updateDoctor() {

        System.out.print("Enter Doctor ID to update: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter new Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter new Specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter new Phone No.: ");
        String phone = sc.nextLine();

        String sql =
                "UPDATE DOCTORS SET " +
                "name=?, specialization=?, phone=? " +
                "WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, specialization);
            pst.setString(3, phone);
            pst.setInt(4, id);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Doctor updated successfully!");
            } else {
                System.out.println("Doctor ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DELETE DOCTOR =================

    static void deleteDoctor() {

        System.out.print("Enter Doctor ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM DOCTORS WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Doctor deleted successfully!");
            } else {
                System.out.println("Doctor ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= SEARCH DOCTOR =================

    static void searchDoctor() {

        System.out.print("Enter Doctor ID to search: ");
        int id = sc.nextInt();

        String sql = "SELECT * FROM DOCTORS WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== DOCTOR DETAILS ==========");
                System.out.println("ID             : " + rs.getInt("id"));
                System.out.println("Name           : " + rs.getString("name"));
                System.out.println("Specialization : " +
                        rs.getString("specialization"));
                System.out.println("Phone          : " +
                        rs.getString("phone"));

            } else {

                System.out.println("Doctor not found!");
            }

            rs.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DISPLAY DOCTORS =================

    static void displayDoctor() {

        String sql = "SELECT * FROM DOCTORS";

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n================ DOCTOR LIST ================");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                        " | NAME: " + rs.getString("name") +
                        " | SPECIALIZATION: " +
                        rs.getString("specialization") +
                        " | PHONE: " + rs.getString("phone")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // =========================================================
    //                  APPOINTMENT MANAGEMENT
    // =========================================================

    static void appointmentMenu() {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       APPOINTMENT MANAGEMENT");
            System.out.println("======================================");
            System.out.println("1. Create Appointment");
            System.out.println("2. Update Appointment");
            System.out.println("3. Delete Appointment");
            System.out.println("4. Search Appointment");
            System.out.println("5. Display Appointments");
            System.out.println("6. Back to Main Menu");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createAppointment();
                    break;

                case 2:
                    updateAppointment();
                    break;

                case 3:
                    deleteAppointment();
                    break;

                case 4:
                    searchAppointment();
                    break;

                case 5:
                    displayAppointments();
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ================= CREATE APPOINTMENT =================

    static void createAppointment() {

        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter Doctor ID: ");
        int doctorId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Appointment Date (yyyy-mm-dd): ");
        String date = sc.nextLine();

        System.out.print("Enter Appointment Time (hh:mm:ss): ");
        String time = sc.nextLine();

        System.out.print("Enter Reason: ");
        String reason = sc.nextLine();

        String sql =
                "INSERT INTO APPOINTMENTS " +
                "(patient_id, doctor_id, appointment_date, appointment_time, reason) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, patientId);
            pst.setInt(2, doctorId);
            pst.setDate(3, Date.valueOf(date));
            pst.setTime(4, Time.valueOf(time));
            pst.setString(5, reason);

            pst.executeUpdate();

            System.out.println("Appointment created successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= UPDATE APPOINTMENT =================

    static void updateAppointment() {

        System.out.print("Enter Appointment ID to update: ");
        int id = sc.nextInt();

        System.out.print("Enter new Patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter new Doctor ID: ");
        int doctorId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter new Appointment Date (yyyy-mm-dd): ");
        String date = sc.nextLine();

        System.out.print("Enter new Appointment Time (hh:mm:ss): ");
        String time = sc.nextLine();

        System.out.print("Enter new Reason: ");
        String reason = sc.nextLine();

        String sql =
                "UPDATE APPOINTMENTS SET " +
                "patient_id=?, doctor_id=?, appointment_date=?, " +
                "appointment_time=?, reason=? " +
                "WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, patientId);
            pst.setInt(2, doctorId);
            pst.setDate(3, Date.valueOf(date));
            pst.setTime(4, Time.valueOf(time));
            pst.setString(5, reason);
            pst.setInt(6, id);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment updated successfully!");
            } else {
                System.out.println("Appointment ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DELETE APPOINTMENT =================

    static void deleteAppointment() {

        System.out.print("Enter Appointment ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM APPOINTMENTS WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment deleted successfully!");
            } else {
                System.out.println("Appointment ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= SEARCH APPOINTMENT =================

    static void searchAppointment() {

        System.out.print("Enter Appointment ID: ");
        int id = sc.nextInt();

        String sql =
                "SELECT a.id, " +
                "p.name AS patient_name, " +
                "d.name AS doctor_name, " +
                "a.appointment_date, " +
                "a.appointment_time, " +
                "a.reason " +
                "FROM APPOINTMENTS a " +
                "JOIN PATIENTS p ON a.patient_id = p.id " +
                "JOIN DOCTORS d ON a.doctor_id = d.id " +
                "WHERE a.id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== APPOINTMENT DETAILS ==========");
                System.out.println("Appointment ID : " + rs.getInt("id"));
                System.out.println("Patient Name   : " +
                        rs.getString("patient_name"));
                System.out.println("Doctor Name    : " +
                        rs.getString("doctor_name"));
                System.out.println("Date           : " +
                        rs.getDate("appointment_date"));
                System.out.println("Time           : " +
                        rs.getTime("appointment_time"));
                System.out.println("Reason         : " +
                        rs.getString("reason"));

            } else {

                System.out.println("Appointment not found!");
            }

            rs.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DISPLAY APPOINTMENTS =================

    static void displayAppointments() {

        String sql =
                "SELECT a.id, " +
                "p.name AS patient_name, " +
                "d.name AS doctor_name, " +
                "a.appointment_date, " +
                "a.appointment_time, " +
                "a.reason " +
                "FROM APPOINTMENTS a " +
                "JOIN PATIENTS p ON a.patient_id = p.id " +
                "JOIN DOCTORS d ON a.doctor_id = d.id";

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n================ APPOINTMENT LIST ================");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id") +
                        " | PATIENT: " + rs.getString("patient_name") +
                        " | DOCTOR: " + rs.getString("doctor_name") +
                        " | DATE: " + rs.getDate("appointment_date") +
                        " | TIME: " + rs.getTime("appointment_time") +
                        " | REASON: " + rs.getString("reason")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // =========================================================
    //                      BILLING MANAGEMENT
    // =========================================================

    static void billingMenu() {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("            BILLING MANAGEMENT");
            System.out.println("======================================");
            System.out.println("1. Create Bill");
            System.out.println("2. Update Bill");
            System.out.println("3. Delete Bill");
            System.out.println("4. Search Bill");
            System.out.println("5. Display Bills");
            System.out.println("6. Back to Main Menu");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createBill();
                    break;

                case 2:
                    updateBill();
                    break;

                case 3:
                    deleteBill();
                    break;

                case 4:
                    searchBill();
                    break;

                case 5:
                    displayBills();
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ================= CREATE BILL =================

    static void createBill() {

        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter Appointment ID: ");
        int appointmentId = sc.nextInt();

        System.out.print("Enter Consultation Fee: ");
        double consultationFee = sc.nextDouble();

        System.out.print("Enter Medicine Charge: ");
        double medicineCharge = sc.nextDouble();

        System.out.print("Enter Room Charge: ");
        double roomCharge = sc.nextDouble();

        double totalAmount =
                consultationFee + medicineCharge + roomCharge;

        String sql =
                "INSERT INTO BILLING " +
                "(patient_id, appointment_id, consultation_fee, " +
                "medicine_charge, room_charge, total_amount) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, patientId);
            pst.setInt(2, appointmentId);
            pst.setDouble(3, consultationFee);
            pst.setDouble(4, medicineCharge);
            pst.setDouble(5, roomCharge);
            pst.setDouble(6, totalAmount);

            pst.executeUpdate();

            System.out.println("\nBill created successfully!");
            System.out.println("Total Amount = " + totalAmount);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= UPDATE BILL =================

    static void updateBill() {

        System.out.print("Enter Bill ID to update: ");
        int id = sc.nextInt();

        System.out.print("Enter new Patient ID: ");
        int patientId = sc.nextInt();

        System.out.print("Enter new Appointment ID: ");
        int appointmentId = sc.nextInt();

        System.out.print("Enter new Consultation Fee: ");
        double consultationFee = sc.nextDouble();

        System.out.print("Enter new Medicine Charge: ");
        double medicineCharge = sc.nextDouble();

        System.out.print("Enter new Room Charge: ");
        double roomCharge = sc.nextDouble();

        double totalAmount =
                consultationFee + medicineCharge + roomCharge;

        String sql =
                "UPDATE BILLING SET " +
                "patient_id=?, appointment_id=?, " +
                "consultation_fee=?, medicine_charge=?, " +
                "room_charge=?, total_amount=? " +
                "WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, patientId);
            pst.setInt(2, appointmentId);
            pst.setDouble(3, consultationFee);
            pst.setDouble(4, medicineCharge);
            pst.setDouble(5, roomCharge);
            pst.setDouble(6, totalAmount);
            pst.setInt(7, id);

            int result = pst.executeUpdate();

            if (result > 0) {

                System.out.println("Bill updated successfully!");
                System.out.println("New Total Amount = " + totalAmount);

            } else {

                System.out.println("Bill ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DELETE BILL =================

    static void deleteBill() {

        System.out.print("Enter Bill ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM BILLING WHERE id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            int result = pst.executeUpdate();

            if (result > 0) {

                System.out.println("Bill deleted successfully!");

            } else {

                System.out.println("Bill ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= SEARCH BILL =================

    static void searchBill() {

        System.out.print("Enter Bill ID to search: ");
        int id = sc.nextInt();

        String sql =
                "SELECT b.id, " +
                "p.name AS patient_name, " +
                "b.appointment_id, " +
                "b.consultation_fee, " +
                "b.medicine_charge, " +
                "b.room_charge, " +
                "b.total_amount " +
                "FROM BILLING b " +
                "JOIN PATIENTS p ON b.patient_id = p.id " +
                "WHERE b.id=?";

        try (Connection con = connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== BILL DETAILS ==========");
                System.out.println("Bill ID           : " +
                        rs.getInt("id"));

                System.out.println("Patient Name      : " +
                        rs.getString("patient_name"));

                System.out.println("Appointment ID    : " +
                        rs.getInt("appointment_id"));

                System.out.println("Consultation Fee  : " +
                        rs.getDouble("consultation_fee"));

                System.out.println("Medicine Charge   : " +
                        rs.getDouble("medicine_charge"));

                System.out.println("Room Charge       : " +
                        rs.getDouble("room_charge"));

                System.out.println("Total Amount      : " +
                        rs.getDouble("total_amount"));

            } else {

                System.out.println("Bill not found!");
            }

            rs.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DISPLAY BILLS =================

    static void displayBills() {

        String sql =
                "SELECT b.id, " +
                "p.name AS patient_name, " +
                "b.appointment_id, " +
                "b.consultation_fee, " +
                "b.medicine_charge, " +
                "b.room_charge, " +
                "b.total_amount " +
                "FROM BILLING b " +
                "JOIN PATIENTS p ON b.patient_id = p.id";

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n================ BILL LIST ================");

            while (rs.next()) {

                System.out.println(
                        "BILL ID: " + rs.getInt("id") +
                        " | PATIENT: " +
                        rs.getString("patient_name") +
                        " | APPOINTMENT ID: " +
                        rs.getInt("appointment_id") +
                        " | CONSULTATION: " +
                        rs.getDouble("consultation_fee") +
                        " | MEDICINE: " +
                        rs.getDouble("medicine_charge") +
                        " | ROOM: " +
                        rs.getDouble("room_charge") +
                        " | TOTAL: " +
                        rs.getDouble("total_amount")
                         );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
