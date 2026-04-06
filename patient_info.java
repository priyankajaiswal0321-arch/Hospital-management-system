package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class patient_info extends JFrame {

    patient_info(){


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
    String q="select * from patient_info";
    ResultSet resultSet=c.statement.executeQuery(q);
    table.setModel(DbUtils.resultSetToTableModel(resultSet));

}catch (Exception e){
    e.printStackTrace();
}


JLabel label=new JLabel("ID");
label.setBounds(31,11,100,14);
        label.setForeground(new Color(0,0,40));
label.setFont(new Font("Tahoma",Font.BOLD,16));
panel.add(label);

        JLabel label1=new JLabel("Number");
        label1.setBounds(140,11,100,14);
        label1.setForeground(new Color(0,0,40));
        label1.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label1);

        JLabel label2=new JLabel("Name");
        label2.setBounds(240,11,100,14);
        label2.setForeground(new Color(0,0,40));
        label2.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label2);

        JLabel label3=new JLabel("Gender");
        label3.setBounds(345,11,100,14);
        label3.setForeground(new Color(0,0,40));
        label3.setFont(new Font("Tahoma",Font.BOLD,16));
        panel.add(label3);

        JLabel label4=new JLabel("Disease");
        label4.setBounds(465,11,100,14);
        label4.setFont(new Font("Tahoma",Font.BOLD,16));
        label4.setForeground(new Color(0,0,40));
        panel.add(label4);

        JLabel label5=new JLabel("Room");
        label5.setBounds(570,11,100,14);
        label5.setFont(new Font("Tahoma",Font.BOLD,16));
        label5.setForeground(new Color(0,0,40));
        panel.add(label5);

        JLabel label6=new JLabel("Time");
        label6.setBounds(680,11,100,14);
        label6.setFont(new Font("Tahoma",Font.BOLD,16));
        label6.setForeground(new Color(0,0,40));
        panel.add(label6);

        JLabel label7=new JLabel("Deposit");
        label7.setBounds(800,11,100,14);
        label7.setFont(new Font("Tahoma",Font.BOLD,16));
        label7.setForeground(new Color(0,0,40));
        panel.add(label7);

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
    public static void main(String[] args){
        new patient_info();
    }
}
