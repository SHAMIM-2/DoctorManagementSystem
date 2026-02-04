import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {

    private Connection connection;
    private Scanner scanner;

    public Patient(Connection connection, Scanner scanner){
        this.connection = connection;
        this.scanner = scanner;
    }

    // addpaticat....

    public void addpaticat(){
        System.out.print("enter paticat name : ");
        String name = scanner.nextLine();
        System.out.print("enter paticat age : ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("enter paticat gender : ");
        String gender = scanner.nextLine();

        try{
            String query = "INSERT INTO paticat(name,age,gender) VALUES(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,name);
            preparedStatement.setInt(2, age);
            preparedStatement.setString(3, gender);

            int affactedRows = preparedStatement.executeUpdate();
            if(affactedRows > 0){
                System.out.println("added succecs full");
            }else{
                System.out.println("added not succecs");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }


    public void viwepaticat(){
        String qeury = "SELECT * FROM paticat";

        try{

            PreparedStatement preparedStatement = connection.prepareStatement(qeury);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getString("gender");

                System.out.println("paticatID = "+id+" name = "+name+" age = "+age+" gender  = "+gender);
                
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

    }

    public boolean getpaticatID(int id){
    String query = "SELECT * FROM paticat WHERE id = ?";
    try {
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, id);
        ResultSet resultSet = preparedStatement.executeQuery();

        if(resultSet.next()){
            return true;
        }else{
            return false;
        } // যদি row থাকে → true
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

}