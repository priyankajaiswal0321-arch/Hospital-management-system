package hospital.management.system;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import static java.awt.SystemColor.info;

public class conn {

    Connection connection;
    Statement statement;




    public conn(){
        try {
            connection= (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/HMS","root","Mysqlworkbench@123");
            statement=  connection.createStatement();



        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
