package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {
    JTable table;

    Room(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,890,540);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/room.jpg"));
        Image image=imageIcon.getImage().getScaledInstance(400,300,Image.SCALE_DEFAULT);
        ImageIcon i1=new ImageIcon(image);
        JLabel label=new JLabel(imageIcon);
        label.setBounds(480,100,400,300);
        panel.add(label);


table=new JTable();
table.setBounds(10,40,500,400);
table.setBackground(new Color(90,156,163));
table.setForeground(new Color(0,0,40));
panel.add(table);

try {

    conn c=new conn();
    String q="select * from Room";
    ResultSet resultSet=c.statement.executeQuery(q);
    table.setModel(DbUtils.resultSetToTableModel(resultSet));

}catch (Exception e){
    e.printStackTrace();
}

JLabel l1=new JLabel("Room No");
l1.setBounds(12,15,80,25);
l1.setFont(new Font("Tahoma",Font.BOLD,14));
l1.setForeground(new Color(0,0,40));
panel.add(l1);

        JLabel l2=new JLabel("Availability");
        l2.setBounds(125,15,80,25);
        l2.setFont(new Font("Tahoma",Font.BOLD,14));
        l2.setForeground(new Color(0,0,40));
        panel.add(l2);

        JLabel l3=new JLabel("Price");
        l3.setBounds(260,15,80,25);
        l3.setFont(new Font("Tahoma",Font.BOLD,14));
        l3.setForeground(new Color(0,0,40));
        panel.add(l3);

        JLabel l4=new JLabel("Bed Type");
        l4.setBounds(390,15,80,25);
        l4.setFont(new Font("Tahoma",Font.BOLD,14));
        l4.setForeground(new Color(0,0,40));
        panel.add(l4);

        JButton b1=new JButton("BACK");
        b1.setBounds(200,500,120,30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        panel.add(b1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });






        setUndecorated(true);
        setSize(900,550);
        setLayout(null);
        setLocation(300,230);
        setVisible(true);

    }

    public static void main(String[] args){
        new Room();
    }
}
