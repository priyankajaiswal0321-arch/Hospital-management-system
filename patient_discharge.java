package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class patient_discharge extends JFrame {

    patient_discharge(){



        JPanel panel=new JPanel();
        panel.setBounds(5,5,890,440);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        JLabel label=new JLabel("CHECK-OUT");
        label.setBounds(100,20,200,20);
        label.setFont(new Font("Tahoma",Font.BOLD,20));
        label.setForeground(new Color(0,0,40));
        panel.add(label);

        JLabel label1=new JLabel("Customer Id");
        label1.setBounds(30,80,150,20);
        label1.setFont(new Font("Tahoma",Font.BOLD,14));
        label1.setForeground(new Color(0,0,40));
        panel.add(label1);

        Choice choice=new Choice();
        choice.setBounds(200,80,150,25);
        panel.add(choice);

        try{
            conn c=new conn();
            ResultSet resultSet=c.statement.executeQuery("select * from patient_info");
            while(resultSet.next()){
                choice.add(resultSet.getString("Number"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }


        JLabel label2=new JLabel("Room Number");
        label2.setBounds(30,130,150,20);
        label2.setFont(new Font("Tahoma",Font.BOLD,14));
        label2.setForeground(new Color(0,0,40));
        panel.add(label2);

        JLabel  RNO=new JLabel();
        RNO.setBounds(200,130,150,20);
        RNO.setFont(new Font("Tahoma",Font.BOLD,14));
        RNO.setForeground(new Color(0,0,40));
        panel.add(RNO);

        JLabel label3=new JLabel("In-Time");
        label3.setBounds(30,180,150,20);
        label3.setFont(new Font("Tahoma",Font.BOLD,14));
        label3.setForeground(new Color(0,0,40));
        panel.add(label3);

        JLabel InTime=new JLabel();
        InTime.setBounds(200,180,250,20);
        InTime.setFont(new Font("Tahoma",Font.BOLD,14));
        InTime.setForeground(new Color(0,0,40));
        panel.add(InTime);


        JLabel label5=new JLabel("Out-Time");
        label5.setBounds(30,230,150,20);
        label5.setFont(new Font("Tahoma",Font.BOLD,14));
        label5.setForeground(new Color(0,0,40));
        panel.add(label5);

        Date date=new Date();

        JLabel OutTime=new JLabel(""+date);
        OutTime.setBounds(200,230,250,20);
        OutTime.setFont(new Font("Tahoma",Font.BOLD,14));
        OutTime.setForeground(new Color(0,0,40));
        panel.add(OutTime);

        JButton discharge=new JButton("Discharge");
        discharge.setBounds(30,350,120,30);
        discharge.setBackground(Color.black);
        discharge.setForeground(Color.WHITE);
        panel.add(discharge);
        discharge.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c = new conn();

                try{
                    c.statement.executeUpdate("delete from patient_info where Number='"+choice.getSelectedItem()+"'");
                    c.statement.executeUpdate("update room set Availability='Availabible' where room_no='"+RNO.getText()+"'");
                    JOptionPane.showMessageDialog(null,"Discharge Successful");
                    setVisible(true);

                }catch (Exception E){

                }



            }
        });

        JButton Check=new JButton("Check");
        Check.setBounds(170,350,120,30);
        Check.setBackground(Color.black);
        Check.setForeground(Color.WHITE);
        panel.add(Check);
        Check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c=new conn();

                try {
                    ResultSet resultSet=c.statement.executeQuery("select * from patient_info where Number='"+choice.getSelectedItem()+"'");
                    while (resultSet.next()){
                        RNO.setText(resultSet.getString("room_no"));
                        InTime.setText(resultSet.getString("Time"));
                    }


                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });


        JButton Back=new JButton("Back");
        Back.setBounds(300,350,120,30);
        Back.setBackground(Color.black);
        Back.setForeground(Color.WHITE);
        panel.add(Back);
        Back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });







        setUndecorated(true);
        setSize(900,450);
       setLocation(350,250);
        setLayout(null);
        setVisible(true);
    }

    public  static  void main(String []args){
       new patient_discharge();
    }
}
