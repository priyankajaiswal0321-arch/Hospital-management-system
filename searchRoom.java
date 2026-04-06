package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class searchRoom extends JFrame {


     searchRoom(){

         JPanel panel=new JPanel();
         panel.setLayout(null);
         panel.setBounds(5,5,690,490);
         panel.setBackground(new Color(90,156,163));
         add(panel);

         JLabel searchForRoom=new JLabel("Search For Room");
         searchForRoom.setBounds(250,11,186,31);
      searchForRoom.setForeground(new Color(0,0,40));
        searchForRoom.setFont(new Font("Tahoma",Font.BOLD,20));
         panel.add(searchForRoom);


         JLabel status=new JLabel("Status");
         status.setBounds(50,73,120,20);
         status.setForeground(new Color(0,0,40));
         status.setFont(new Font("Tahoma",Font.BOLD,16));
         panel.add(status);

         Choice choice=new Choice();
         choice.setBounds(170,70,120,20);
         choice.add("Available");
         choice.add("Occupied");
         panel.add(choice);

         JTable table=new JTable();
         table.setBounds(0,187,700,210);
         table.setBackground(new Color(90,156,163));
         table.setForeground(new Color(0,0,40));
         panel.add(table);

         try{
             conn c=new conn();
             String q="select * from room ";
             ResultSet resultSet=c.statement.executeQuery(q);
             table.setModel(DbUtils.resultSetToTableModel(resultSet));


         }catch (Exception e){
             e.printStackTrace();
         }


         JLabel RNO=new JLabel("Room Number");
         RNO.setBounds(5,162,150,20);
         RNO.setForeground(new Color(0,0,40));
         RNO.setFont(new Font("Tahoma",Font.BOLD,14));
         panel.add(RNO);


         JLabel available=new JLabel("Availability");
        available.setBounds(175,162,120,20);
         available.setForeground(new Color(0,0,40));
       available.setFont(new Font("Tahoma",Font.BOLD,14));
         panel.add(available);


         JLabel price=new JLabel("Price");
         price.setBounds(350,162,120,20);
         price.setForeground(new Color(0,0,40));
        price.setFont(new Font("Tahoma",Font.BOLD,14));
         panel.add(price);

         JLabel bedType=new JLabel("Bed Type");
         bedType.setBounds(525,162,120,20);
         bedType.setForeground(new Color(0,0,40));
         bedType.setFont(new Font("Tahoma",Font.BOLD,14));
         panel.add(bedType);


         JButton search=new JButton("Search");
         search.setBounds(200,420,120,25);
         search.setBackground(Color.BLACK);
         search.setForeground(Color.WHITE);
         panel.add(search);
         search.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 String q="select * from room where Availability='"+choice.getSelectedItem()+"'";
                 try{
                     conn c=new conn();
                     ResultSet resultSet=c.statement.executeQuery(q);
                     table.setModel(DbUtils.resultSetToTableModel(resultSet));

                 }catch (Exception E){
                     E.printStackTrace();
                 }
             }
         });



         JButton back=new JButton("Back");
         back.setBounds(380,420,120,25);
         back.setBackground(Color.BLACK);
         back.setForeground(Color.WHITE);
         panel.add(back);
         back.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 setVisible(false);
             }
         });











setUndecorated(true);
         setSize(700,500);
        setLayout(null);
        setLocation(450,250);
        setVisible(true);


    }



    public static  void main(String[] args){
        new searchRoom();

    }

}
