import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// import java.util.Scanner;

public class Doctor {
    private Connection connection;
    // private Scanner scanner;

    // public Doctor(Connection connection, Scanner scanner){
    //     this.connection = connection;
    //     this.scanner = scanner;
    // }

    public Doctor(Connection connection){
        this.connection = connection;
        
    }

    // public void addDoctorData(){
    //     System.out.print("enter doctor name = ");
    //     String name = scanner.nextLine();
        
    //     System.out.println("enter doctor speialigate = ");
    //     String speialigate = scanner.nextLine();
        
    //     String qeury = "INSERT INFO doctors(name,speialigate) VALUES(?,?)";

    //     try{
    //         PreparedStatement preparedStatement = connection.prepareStatement(qeury);
    //         preparedStatement.setString(1, name);
    //         preparedStatement.setString(2, speialigate);
    //         int effacttedROW = preparedStatement.executeUpdate();
    //         if(effacttedROW > 0){
    //             System.out.println("doctors data added successfull");
    //         }else{
    //             System.out.println("doctor data added not successful");
    //         }
    //     }catch(SQLException e){
    //         e.printStackTrace();
    //     }
    // }

    public void viweDoctorsData(){
        String qeury = "SELECT * FROM doctors";

        try{
            PreparedStatement preparedStatement = connection.prepareStatement(qeury);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()){
                int doctor_id = resultSet.getInt("doctor_id");
                String name = resultSet.getString("name");
                String speialigate = resultSet.getString("speialigate");

                System.out.println("doctor id "+doctor_id+"doctor name : "+name+" doctord speialigate : "+speialigate);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }


    public boolean getDoctorID(int id){
        String qeury = "SELECT * FROM doctors WHERE doctor_id = ?";
        try{

            PreparedStatement preparedStatement = connection.prepareStatement(qeury);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
