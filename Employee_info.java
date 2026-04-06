package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {

    JButton b1;
    Employee_info(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,990,540);
        panel.setBackground(new Color(109,164,170));
        panel.setLayout(null);
        add(panel);

        JTable table=new JTable();
        table.setBounds(10,34,980,120);
        table.setBackground(new Color(109,164,170));
        table.setForeground(new Color(0,0,40));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        panel.add(table);

        try{
            conn c=new conn();
            String q="select * from employee_info";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel label=new JLabel("Name");
        label.setBounds(35,9,70,20);
        label.setForeground(new Color(0,0,40));
        label.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label);


        JLabel label1=new JLabel("Age");
        label1.setBounds(175,9,70,20);
        label1.setForeground(new Color(0,0,40));
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label1);

        JLabel label2=new JLabel("Phone_number");
        label2.setBounds(340,9,140,20);
        label2.setForeground(new Color(0,0,40));
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label2);

        JLabel label3=new JLabel("Salary");
        label3.setBounds(500,9,70,20);
        label3.setForeground(new Color(0,0,40));
        label3.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label3);

        JLabel label4=new JLabel("Gmail");
        label4.setBounds(680,9,70,20);
        label4.setForeground(new Color(0,0,40));
        label4.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label4);

        JLabel label5=new JLabel("Aadhar number");
        label5.setBounds(830,9,140,20);
        label5.setForeground(new Color(0,0,40));
        label5.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label5);

        b1=new JButton("BACK");
        b1.setBounds(350,500,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        panel.add(b1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });





        setUndecorated(true);
        setSize(1000,550);
        setLocation(350,230);
        setLayout(null);
        setVisible(true);
    }



    public static void main(String[] args){
        new Employee_info();

    }
}
