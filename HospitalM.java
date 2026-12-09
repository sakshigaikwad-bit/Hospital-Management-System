
package Practice;

import java.sql.*;
import java.util.Scanner;

public class HospitalM{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/HospitalDB";
        String username = "root";
        String password = "Sakshi@123";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            int choice;

            do {
                System.out.println("\n HOSPITAL MANAGEMENT SYSTEM ");
                System.out.println("1. Patient Registration");
                System.out.println("2. Doctor Registration");
                System.out.println("3. Book Appointment");
                System.out.println("4. View Patients");
                System.out.println("5. View Doctors");
                System.out.println("6. View Appointments");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Patient ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Patient Name: ");
                        String pname = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Gender: ");
                        String gender = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter Address: ");
                        String address = sc.nextLine();

                        String q1 = "INSERT INTO Patient VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 = con.prepareStatement(q1);

                        ps1.setInt(1, pid);
                        ps1.setString(2, pname);
                        ps1.setInt(3, age);
                        ps1.setString(4, gender);
                        ps1.setString(5, phone);
                        ps1.setString(6, address);

                        ps1.executeUpdate();

                        System.out.println("Patient Registered Successfully!");
                        ps1.close();
                        break;

                    case 2:
                        System.out.print("Enter Doctor ID: ");
                        int did = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String dname = sc.nextLine();

                        System.out.print("Enter Specialization: ");
                        String specialization = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String dphone = sc.nextLine();

                        String q2 = "INSERT INTO Doctor VALUES (?, ?, ?, ?)";

                        PreparedStatement ps2 = con.prepareStatement(q2);

                        ps2.setInt(1, did);
                        ps2.setString(2, dname);
                        ps2.setString(3, specialization);
                        ps2.setString(4, dphone);

                        ps2.executeUpdate();

                        System.out.println("Doctor Registered Successfully!");
                        ps2.close();
                        break;

                    case 3:
                        System.out.print("Enter Appointment ID: ");
                        int aid = sc.nextInt();

                        System.out.print("Enter Patient ID: ");
                        int patientId = sc.nextInt();

                        System.out.print("Enter Doctor ID: ");
                        int doctorId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
                        String date = sc.nextLine();

                        System.out.print("Enter Reason: ");
                        String reason = sc.nextLine();

                        String q3 = "INSERT INTO Appointment VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps3 = con.prepareStatement(q3);

                        ps3.setInt(1, aid);
                        ps3.setInt(2, patientId);
                        ps3.setInt(3, doctorId);
                        ps3.setDate(4, Date.valueOf(date));
                        ps3.setString(5, reason);

                        ps3.executeUpdate();

                        System.out.println("Appointment Booked Successfully!");
                        ps3.close();
                        break;

                    case 4:
                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(
                            "SELECT * FROM Patient"
                        );

                        System.out.println("\n PATIENT DETAILS");

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("patient_id") + " " +
                                rs1.getString("patient_name") + " " +
                                rs1.getInt("age") + " " +
                                rs1.getString("gender") + " " +
                                rs1.getString("phone") + " " +
                                rs1.getString("address")
                            );
                        }

                        rs1.close();
                        st1.close();
                        break;

                    case 5:
                        Statement st2 = con.createStatement();

                        ResultSet rs2 = st2.executeQuery(
                            "SELECT * FROM Doctor"
                        );

                        System.out.println("\n DOCTORS DETAILS ");

                        while (rs2.next()) {
                            System.out.println(
                                rs2.getInt("doctor_id") + " " +
                                rs2.getString("doctor_name") + " " +
                                rs2.getString("specialization") + " " +
                                rs2.getString("phone")
                            );
                        }

                        rs2.close();
                        st2.close();
                        break;

                    case 6:
                        Statement st3 = con.createStatement();

                        ResultSet rs3 = st3.executeQuery(
                            "SELECT * FROM Appointment"
                        );

                        System.out.println("\n APPOINTMENT DETAILS ");

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("appointment_id") + " " +
                                rs3.getInt("patient_id") + " " +
                                rs3.getInt("doctor_id") + " " +
                                rs3.getDate("appointment_date") + " " +
                                rs3.getString("reason")
                            );
                        }

                        rs3.close();
                        st3.close();
                        break;

                    case 7:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
