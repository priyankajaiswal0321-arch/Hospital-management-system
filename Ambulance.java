package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulance extends JFrame {


    Ambulance(){
        JPanel panel=new JPanel();
        panel.setBounds(5,5,890,540);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JTable table =new JTable();
        table.setBounds(10,40,900,450);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma",Font.BOLD,12));
        table.setForeground(new Color(0,0,40));
        panel.add(table);

        try{
            conn c=new conn();
            String q="select * from Ambulance";
            ResultSet resultSet=c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }


        JLabel label=new JLabel("Name");
        label.setBounds(15,11,100,14);
        label.setForeground(new Color(0,0,40));
        label.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label);

        JLabel label1=new JLabel("Gender");
        label1.setBounds(190,11,100,14);
        label1.setForeground(new Color(0,0,40));
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label1);

        JLabel label2=new JLabel("Car_Name");
        label2.setBounds(360,11,100,14);
        label2.setForeground(new Color(0,0,40));
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label2);

        JLabel label3=new JLabel("Available");
        label3.setBounds(550,11,100,14);
        label3.setForeground(new Color(0,0,40));
        label3.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label3);

        JLabel label4=new JLabel("Location");
        label4.setBounds(740,11,100,14);
        label4.setFont(new Font("Tahoma",Font.BOLD,16));
        label4.setForeground(new Color(0,0,40));
        panel.add(label4);



        JButton button=new JButton("BACK");
        button.setBounds(400,490,120,30);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.WHITE);
        panel.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        setUndecorated(true);
        setSize(900,550);
        setLayout(null);
        setLocation(300,260);
        setVisible(true);

    }
    public  static  void  main(String[] args){

      new Ambulance();
    }
}
