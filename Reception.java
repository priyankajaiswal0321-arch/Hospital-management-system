package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {
    Reception(){

/// big panel
        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBounds(2,160,1525,670);
        panel.setBackground(new Color(109,164,170));
        add(panel);


        /// small panel
        JPanel panel1=new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(2,5,1525,150);
        panel1.setBackground(new Color(109,164,170));
        add(panel1);


        ///  image for big panel
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/dr img2.jpg"));
        Image image=i1.getImage().getScaledInstance(1525,670,Image.SCALE_DEFAULT);
        ImageIcon i2=new ImageIcon(image);
        JLabel label=new JLabel(i2);
        label.setBounds(0,0,1525,670);
        panel.add(label);


        ///  BUTTONS creat krenge
        JButton button1=new JButton("Add New Patient");
        button1.setBounds(30,15,200,30);
        button1.setBackground(new Color(255,179,0));
        button1.setForeground(new Color(0, 0, 40));
        panel1.add(button1);
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
new newpatient();
            }
        });

        JButton button2=new JButton("Rooms");
        button2.setBounds(30,58,200,30);
        button2.setBackground(new Color(255,179,0));
        button2.setForeground(new Color(0, 0, 40));
        panel1.add(button2);
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
new Room();
            }
        });


        JButton button3=new JButton("Department");
        button3.setBounds(30,100,200,30);
        button3.setBackground(new Color(255,179,0));
        button3.setForeground(new Color(0, 0, 40));
        panel1.add(button3);
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
new Department();
            }
        });


        JButton button4=new JButton("All Employees Info");
        button4.setBounds(270,15,200,30);
        button4.setBackground(new Color(255,179,0));
        button4.setForeground(new Color(0, 0, 40));
        panel1.add(button4);
        button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
new Employee_info();
            }
        });


        JButton button5=new JButton("Patients Info");
        button5.setBounds(270,58,200,30);
        button5.setBackground(new Color(255,179,0));
        button5.setForeground(new Color(0, 0, 40));
        panel1.add(button5);
        button5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
new patient_info();
            }
        });

        JButton button6=new JButton("Patient Discharge");
        button6.setBounds(270,100,200,30);
        button6.setBackground(new Color(255,179,0));
        button6.setForeground(new Color(0, 0, 40));
        panel1.add(button6);
        button6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new patient_discharge();

            }
        });

        JButton button7=new JButton("Update Patient Details");
        button7.setBounds(510,15,200,30);
        button7.setBackground(new Color(255,179,0));
        button7.setForeground(new Color(0, 0, 40));
        panel1.add(button7);
        button7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
new update_patient_details();
            }
        });


        JButton button8=new JButton("Hospital Ambulane");
        button8.setBounds(510,58,200,30);
        button8.setBackground(new Color(255,179,0));
        button8.setForeground(new Color(0, 0, 40));
        panel1.add(button8);
        button8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Ambulance();
            }
        });

        JButton button9=new JButton("Search Room");
        button9.setBounds(510,100,200,30);
        button9.setBackground(new Color(255,179,0));
        button9.setForeground(new Color(0, 0, 40));
        panel1.add(button9);
        button9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
new searchRoom();
            }
        });


        JButton button10=new JButton("Logout");
        button10.setBounds(750,15,200,30);
        button10.setBackground(new Color(255,179,0));
        button10.setForeground(new Color(0, 0, 40));
        button10.setFont(new Font("serif",Font.BOLD,16));
        panel1.add(button10);
        button10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
setVisible(false);
new login();
            }
        });








        /// ye total panel ko show krne k liye
        setSize(1950,1090);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setVisible(true);
    }
    public static void main(String[] args){
        new Reception();
    }
}
