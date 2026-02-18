import javax.swing.*;

import java.awt.Font;

public class Main{
    public static void main(String[]args){
     JFrame Mframe = new JFrame();   // main frame
     JPanel Mpanel = new JPanel(); // main panel
     JButton button1 = new JButton(); // be born button
     JLabel label1 = new JLabel(); // you are born
     JButton button2 = new JButton(); // clear button #1
     JLabel label2 = new JLabel(); // enter name
     JTextField textField1 = new JTextField(); // textfield for name
     JButton button3 = new JButton(); // confirm name
     JLabel label3 = new JLabel(); // welcome user
     JLabel label4 = new JLabel(); // select difficulty
     JButton button4 = new JButton(); // easy
     JButton button5 = new JButton(); // medium
     JButton button6 = new JButton(); // hard
     JLabel label5 = new JLabel(); // select realm
     JButton button7 = new JButton(); // mage (magical world)
     JButton button8 = new JButton(); // warrior (world of swords)
     JButton button9 = new JButton(); // rogue (world of shadows)
     JLabel label6 = new JLabel(); // welcome to [selected realm] + [name]
     JButton button10 = new JButton(); // clear button #2
     JLabel label7 = new JLabel(); // monologue #1 - open notepad 

     
     label7.setBounds(10, 10, 480, 50);

     button10.setText("clear");
     button10.addActionListener(e -> {
            button1.setVisible(false);
            label1.setVisible(false);
            button2.setVisible(false);
            label2.setVisible(false);
            textField1.setVisible(false);
            button3.setVisible(false);
            label3.setVisible(false);
            label4.setVisible(false);
            button4.setVisible(false);
            button5.setVisible(false);
            button6.setVisible(false);  
            label5.setVisible(false);
            button7.setVisible(false);
            button8.setVisible(false);
            button9.setVisible(false);
            label6.setVisible(false);
            button10.setVisible(false);
        });
        button10.setVisible(false);
     button10.setBounds(375,400,100,50);

     label6.setVisible(false);
     label6.setBounds(10, 300, 500, 50);
     label6.setFont(new Font("Arial", Font.BOLD, 24));

     label5.setText("select realm:");
     label5.setVisible(false);
     label5.setBounds(50, 150, 150, 50);
     
     button7.setText("astral");
     button7.setVisible(false);
     button7.setBounds(50, 200, 100, 50);
     button7.addActionListener(e -> {
            label6.setText("Welcome to the magical world "+ textField1.getText());
            label6.setVisible(true);
            button10.setVisible(true);
        });

     button8.setText("clash");
     button8.setVisible(false);
     button8.addActionListener(e -> {
            label6.setText("Welcome to the world of swords "+ textField1.getText());
            label6.setVisible(true);
            button10.setVisible(true);
        });
     button8.setBounds(200, 200, 100, 50);

     button9.setText("tenebrosity");
     button9.setVisible(false);
     button9.addActionListener(e -> {
            label6.setText("Welcome to the world of shadows "+ textField1.getText());
            label6.setVisible(true);
            button10.setVisible(true);
        });
     button9.setBounds(350, 200, 100, 50);
     
     label4.setText("select difficulty:");
     label4.setVisible(false);
     label4.setBounds(50, 10, 150, 50);
    
     button4.setText("easy");
     button4.setVisible(false);
     button4.setBounds(50, 60, 100, 50);
     button4.addActionListener(e -> {
            label5.setVisible(true);
            button7.setVisible(true);
            button8.setVisible(true);
            button9.setVisible(true);
        });


     button5.setText("medium");
     button5.setVisible(false);
     button5.setBounds(200, 60, 100, 50);
     button5.addActionListener(e -> {
            label5.setVisible(true);
            button7.setVisible(true);
            button8.setVisible(true);
            button9.setVisible(true);
        });

     button6.setText("hard");
     button6.setVisible(false);
     button6.setBounds(350, 60, 100, 50);
     button6.addActionListener(e -> {
            label5.setVisible(true);
            button7.setVisible(true);
            button8.setVisible(true);
            button9.setVisible(true);
        });


     label2.setText("what is your name?:");
     label2.setBounds(250, 100, 150, 50);
     label2.setVisible(false);   
    
     textField1.setText("");
     textField1.setBounds(250, 50, 150, 50);
     textField1.setVisible(false);
     

     label3.setBounds(50, 250, 500, 50);
     label3.setFont(new Font("Arial", Font.BOLD, 24));
     label3.setVisible(false);
     
     button3.setText("done");
     button3.setVisible(false);
     button3.setBounds(250,150,150,50);
     button3.addActionListener(e -> {
        label3.setText("Welcome to UnRealmed "+ textField1.getText());
           label3.setVisible(true);
           button2.setVisible(true);
        });

     button2.setText("clear");
     button2.setBounds(375,400,100,50);
     button2.setVisible(false);
     button2.addActionListener(e -> {
            button1.setVisible(false);
            label1.setVisible(false);
            button2.setVisible(false);
            label2.setVisible(false);
            textField1.setVisible(false);
            button3.setVisible(false);
            label3.setVisible(false);
            label4.setVisible(true);
            button4.setVisible(true);
            button5.setVisible(true);
            button6.setVisible(true);  
        });
    
     button1.setText("be born");
     button1.setBounds(50,50,100,50);
     button1.addActionListener(e -> {
           label1.setVisible(true);
           label2.setVisible(true);
           textField1.setVisible(true);
           button3.setVisible(true);
        });

     label1.setText("you are born");
     label1.setBounds(50,100,100,50);
     label1.setVisible(false);

     Mpanel.add(textField1);
     Mpanel.add(label2);
     Mpanel.add(button2);
     Mpanel.add(label3);
     Mpanel.add(button3);
     Mpanel.add(button1);
     Mpanel.add(label5);
     Mpanel.add(button7);
     Mpanel.add(label6);
     Mpanel.add(button8);
     Mpanel.add(button9);
     Mpanel.add(button10);
     Mpanel.add(label4);
     Mpanel.add(button4);
     Mpanel.add(button5);
     Mpanel.add(button6);

     Mpanel.add(label1);
     Mpanel.setLayout(null);
     Mpanel.setBounds(0,0,500,500);

     Mframe.add(Mpanel);
     Mframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     Mframe.setSize(500,500);
     Mframe.setVisible(true);
    }
}