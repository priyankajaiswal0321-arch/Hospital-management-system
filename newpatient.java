package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class newpatient extends JFrame implements ActionListener {

    JComboBox comboBox;
    JTextField textFieldNumber,textName,textFieldDisease,textFieldDeposite;
    JRadioButton r1,r2;
    Choice c1;
    JLabel date;
    JButton b1,b2;



    newpatient(){
/// panel show ho rha h jiski requerment h
JPanel panel=new JPanel();
panel.setBounds(5,5,840,540);
panel.setBackground(new Color(90,156,165));
panel.setLayout(null);
add(panel);


        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/new patint.jpg"));
        Image image=imageIcon.getImage().getScaledInstance(400,250,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1=new ImageIcon(image);
        JLabel label=new JLabel(imageIcon1);
        label.setBounds(500,150,400,250);
        panel.add(label);



/// ab kuch textField bnayege
        JLabel labelName=new JLabel("NEW PATIENT FORM");
        labelName.setBounds(118,11,260,55);
        labelName.setFont(new Font("Tahoma",Font.BOLD,20));
        labelName.setForeground(new Color(0,0,40));
        panel.add(labelName);


/// id label ready
///  drop down of id we can see
        JLabel labelID=new JLabel("ID");
        labelID.setBounds(35,76,200,14);
        labelID.setFont(new Font("Tahoma",Font.BOLD,14));
        labelID.setForeground(new Color(0,0,40));
        panel.add(labelID);

        comboBox=new JComboBox(new String[]{"Aadhar Card","Voter ID","driving license"});
        comboBox.setBounds(273,73,150,20);
        comboBox.setBackground(new Color(3,45,48));
        comboBox.setForeground(Color.WHITE);
        comboBox.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(comboBox);



/// number label
/// and number textfield
        JLabel labelNumber=new JLabel("Number");
        labelNumber.setBounds(35,111,200,14);
        labelNumber.setFont(new Font("Tahoma",Font.BOLD,14));
        labelNumber.setForeground(new Color(0,0,40));
        panel.add(labelNumber);

        textFieldNumber=new JTextField();
        textFieldNumber.setBounds(271,111,150,20);
        panel.add(textFieldNumber);


        /// name label where enter name
        JLabel labelName1=new JLabel("Name");
        labelName1.setBounds(35,151,200,14);
        labelName1.setFont(new Font("Tahoma",Font.BOLD,14));
        labelName1.setForeground(new Color(0,0,40));
        panel.add(labelName1);

        textName=new JTextField();
        textName.setBounds(271,151,150,20);
        panel.add(textName);


///  gender
///  and choose option with radiobutton
        JLabel labelGender=new JLabel("Gender");
        labelGender.setBounds(35,191,200,14);
        labelGender.setFont(new Font("Tahoma",Font.BOLD,14));
        labelGender.setForeground(new Color(0,0,40));
        panel.add(labelGender);

        r1 =new JRadioButton("Male");
        r1.setFont(new Font("Tahoma",Font.BOLD,14));
        r1.setForeground(new Color(0,0,40));
        r1.setBackground(new Color(109,164,170));
        r1.setBounds(271,191,80,15);
        panel.add(r1);

        r2 =new JRadioButton("Female");
        r2.setFont(new Font("Tahoma",Font.BOLD,14));
        r2.setForeground(new Color(0,0,40));
        r2.setBackground(new Color(109,164,170));
        r2.setBounds(350,191,80,15);
        panel.add(r2);


        JLabel labeldisease=new JLabel("Disease");
        labeldisease.setBounds(35,231,200,14);
        labeldisease.setFont(new Font("Tahoma",Font.BOLD,14));
        labeldisease.setForeground(new Color(0,0,40));
        panel.add(labeldisease);

        textFieldDisease=new JTextField();
        textFieldDisease.setBounds(271,231,150,20);
        panel.add(textFieldDisease);



        JLabel labelRoom=new JLabel("Room");
        labelRoom.setBounds(35,274,200,14);
        labelRoom.setFont(new Font("Tahoma",Font.BOLD,14));
        labelRoom.setForeground(new Color(0,0,40));
        panel.add(labelRoom);

      c1=new Choice();
      try{
          conn c=new conn();
          ResultSet resultSet=c.statement.executeQuery("select * from Room");
          while (resultSet.next()){
              c1.add(resultSet.getString("room_no"));
          }

      }catch (Exception e){
          e.printStackTrace();
      }

      c1.setBounds(271,274,150,20);
      c1.setFont(new Font("Tahoma",Font.BOLD,14));
      c1.setForeground(new Color(0,0,40));
      c1.setForeground(new Color(3,45,48));
      panel.add(c1);


        JLabel labelDate=new JLabel("Time");
        labelDate.setBounds(35,316,200,14);
        labelDate.setFont(new Font("Tahoma",Font.BOLD,14));
        labelDate.setForeground(new Color(0,0,40));
        panel.add(labelDate);

        Date date1=new Date();

        date=new JLabel(""+date1);
        date.setBounds(271,316,250,14);
        date.setForeground(new Color(0,0,40));
        date.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(date);

/// diposit
        JLabel labeldeposite=new JLabel("Deposite");
        labeldeposite.setBounds(35,359,200,20);
        labeldeposite.setFont(new Font("Tahoma",Font.BOLD,14));
        labeldeposite.setForeground(new Color(0,0,40));
        panel.add(labeldeposite);

        textFieldDeposite =new JTextField();
        textFieldDeposite.setBounds(271,359,150,20);
        panel.add(textFieldDeposite);

        b1=new JButton("ADD");
        b1.setBounds(100,430,120,30);
        b1.setForeground(Color.WHITE);
        b1.setBackground(Color.BLACK);
        b1.addActionListener(this);
        panel.add(b1);


        b2=new JButton("BACK");
        b2.setBounds(260,430,120,30);
        b2.setForeground(Color.WHITE);
        b2.setBackground(Color.BLACK);
        b2.addActionListener(this);
        panel.add(b2);







        setUndecorated(true);
        setSize(850,550);
        setLayout(null);
        setLocation(300,250);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
if (e.getSource()==b1){
    conn c=new conn();
    String radioBTN=null;
    if(r1.isSelected()){
        radioBTN="Male";
    }else if(r2.isSelected()){
        radioBTN="Female";
    }
    String s1=(String) comboBox.getSelectedItem();
    String s2=textFieldNumber.getText();
    String s3=textName.getText();
    String s4=radioBTN;
    String s5=textFieldDisease.getText();
    String s6=c1.getSelectedItem();
    String s7=date.getText();
    String s8=textFieldDeposite.getText();


    try{
        String q="insert into patient_info values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";
        String q1="update Room set Availability='Occupied' Where room_no="+s6;
c.statement.executeUpdate(q);
c.statement.executeUpdate(q1);
JOptionPane.showMessageDialog(null,"Added Successfully");
setVisible(false);


    }catch (Exception E){
        E.printStackTrace();
    }
}else {
    setVisible(false);
}

    }
    public static void main(String[] args){
        new newpatient();
    }


}
