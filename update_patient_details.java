package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class update_patient_details extends JFrame {


    update_patient_details(){

        JPanel panel=new JPanel();
        panel.setBounds(5,5,940,520);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        ImageIcon image=new ImageIcon(ClassLoader.getSystemResource("icon/update.jpg"));
        Image image1=image.getImage().getScaledInstance(500,300,Image.SCALE_DEFAULT);
        ImageIcon image2=new ImageIcon(image1);
        JLabel label=new JLabel(image2);
        label.setBounds(500,100,500,300);
        panel.add(label);


        JLabel label1=new JLabel("Update Patient Details");
        label1.setBounds(124,11,250,25);
        label1.setFont(new Font("Tahoma",Font.BOLD,20));
        label1.setForeground(new Color(0,0,40));
        panel.add(label1);

        JLabel label2=new JLabel("Name :");
        label2.setBounds(25,88,60,15);
        label2.setFont(new Font("Tahoma",Font.BOLD,14));
        label2.setForeground(new Color(0,0,40));
        panel.add(label2);

        Choice choice=new Choice();
        choice.setBounds(248,85,140,25);
        panel.add(choice);

        try{conn c=new conn();
            ResultSet resultSet=c.statement.executeQuery("select * from patient_info");
            while (resultSet.next()){
                choice.add(resultSet.getString("Name"));
            }

        }catch (Exception e) {
e.printStackTrace();
        }


        JLabel label3=new JLabel("Room Number :");
        label3.setBounds(25,129,200,15);
        label3.setFont(new Font("Tahoma",Font.BOLD,14));
        label3.setForeground(new Color(0,0,40));
        panel.add(label3);

        JTextField textField=new JTextField();
        textField.setBounds(248,129,140,20);
        panel.add(textField);

        JLabel label4=new JLabel("In_Time :");
        label4.setBounds(25,178,100,15);
        label4.setFont(new Font("Tahoma",Font.BOLD,14));
        label4.setForeground(new Color(0,0,40));
        panel.add(label4);

        JTextField jTextFieldInTime=new JTextField();
        jTextFieldInTime.setBounds(248,174,140,20);
        panel.add(jTextFieldInTime);


        JLabel label5=new JLabel("Amount paid (Rs) :");
        label5.setBounds(25,216,200,15);
        label5.setFont(new Font("Tahoma",Font.BOLD,14));
        label5.setForeground(new Color(0,0,40));
        panel.add(label5);

        JTextField jTextFieldAmount=new JTextField();
        jTextFieldAmount.setBounds(248,216,140,20);
        panel.add(jTextFieldAmount);


        JLabel label6=new JLabel("Pending Amount (Rs) :");
        label6.setBounds(25,261,200,15);
        label6.setFont(new Font("Tahoma",Font.BOLD,14));
        label6.setForeground(new Color(0,0,40));
        panel.add(label6);

        JTextField jTextFieldPending=new JTextField();
        jTextFieldPending.setBounds(248,261,140,20);
        panel.add(jTextFieldPending);


JButton check=new JButton("Check");
check.setBounds(281,378,89,23);
check.setForeground(Color.WHITE);
check.setBackground(Color.BLACK);
panel.add(check);
check.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        String id=choice.getSelectedItem();
        String q="select * from patient_info where Name='"+id+"'";

        try{
            conn c=new conn();
            ResultSet resultSet=c.statement.executeQuery(q);
            while(resultSet.next()){
                textField.setText(resultSet.getString("room_no"));
                jTextFieldInTime.setText(resultSet.getString("Time"));
                jTextFieldAmount.setText(resultSet.getString("Deposite"));
            }
            ResultSet resultSet1=c.statement.executeQuery("select * from room where room_no='"+textField.getText()+"'");
            while (resultSet1.next()){
                String price=resultSet1.getString("Price");
                int amountPaid=Integer.parseInt(price)-Integer.parseInt(jTextFieldAmount.getText());
                jTextFieldPending.setText(""+amountPaid);
            }

        }catch (Exception E){
            E.printStackTrace();
        }
    }
});

        JButton update=new JButton("Update");
        update.setBounds(56,378,89,23);
       update.setForeground(Color.WHITE);
        update.setBackground(Color.BLACK);
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    conn c=new conn();
                    String q=choice.getSelectedItem();
                    String room=textField.getText();
                    String time=jTextFieldInTime.getText();
                    String deposit=jTextFieldAmount.getText();
                    c.statement.executeUpdate("update patient_info set room_no='"+room+"',Time='"+time+"',deposite='"+deposit+"'");
                    JOptionPane.showMessageDialog(null,"Updated Successfully");
                    setVisible(false);



                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });


        JButton back=new JButton("Back");
        back.setBounds(168,378,89,23);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });




        setUndecorated(true);
        setSize(950,530);
        setLayout(null);
        setLocation(340,250);
        setVisible(true);

    }
    public static void main(String[] args){

       new  update_patient_details();
    }
}
