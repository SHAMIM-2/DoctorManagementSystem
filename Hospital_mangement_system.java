import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Hospital_mangement_system {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/hospital";
    private static final String username = "root";
    private static final String password = "@@SHAMIM##HACKER$$4466";

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        Scanner scanner = new Scanner(System.in);
        try{
            Connection connection = DriverManager.getConnection(url, username, password);
            Patient patient = new Patient(connection, null);
            Doctor doctor = new Doctor(connection);

            while(true){
                System.out.println("HOSPITAL MANAGEMENT SYSTEM ");
                System.out.println("1. Add Patient");
                System.out.println("2. Viwe Patient");
                System.out.println("3. Viwe doctor");
                System.out.println("4. Book Appinment");
                System.out.println("5. Exit");
                System.out.println();
                System.out.println("Enter you choice : ");
                int choice = scanner.nextInt();

                switch(choice){
                    case 1:
                        patient.addpaticat();
                        break;
                    case 2:
                        patient.viwepaticat();
                        break;
                    case 3:
                        doctor.viweDoctorsData();
                        break;
                    case 4:
                        Appinment(connection,scanner,patient,doctor);
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("invalid choice plz try agein");
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public static void Appinment(Connection connection, Scanner scanner,Patient patient, Doctor doctor){
        System.out.print("Enter patient id : ");
        int patient_id = scanner.nextInt();
        System.out.print("enter doctor id : ");
        int doctor_id = scanner.nextInt();  
        System.out.print("Enter Appinment data(yyyy-mm-dd");
        String date = scanner.next();

        if(patient.getpaticatID(patient_id) && doctor.getDoctorID(doctor_id)){
            if(chackDoctrAvilablity(doctor_id,date,connection)){
                String qeury = "INSERT INTO appointments(id,doctor_id,appointment_date) VALUES(?,?,?)";
                try{
                    PreparedStatement preparedStatement = connection.prepareStatement(qeury);
                    preparedStatement.setInt(1, patient_id);
                    preparedStatement.setInt(2, doctor_id);
                    preparedStatement.setString(3, date);

                    int ROWAFFACTED = preparedStatement.executeUpdate();
                    if(ROWAFFACTED > 0){
                        System.out.println("Appoinment Booked");
                    }else{
                        System.out.println("Fialed to book Appoiment");
                    }
                }catch(SQLException e){
                    e.printStackTrace();
                }
            }
        } 

    }

    public static boolean chackDoctrAvilablity(int id, String d, Connection connection){
        String qeury = "SELECT COUNT(*) FROM doctors WHERE doctor_id = ? AND appointment_date = ?";
        try{

            PreparedStatement preparedStatement = connection.prepareStatement(qeury);
            preparedStatement.setInt(1, id);
            preparedStatement.setString(2, d);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                int cout = resultSet.getInt(1);
                if(cout == 0){
                    return true;
                }else{
                    return false;
                }


            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
