
package employee.management.system;
import javax.swing.*; 
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JLabel;
import java.awt.event.*;

public class Splash extends JFrame  implements ActionListener {
    Splash()
    {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
                
       setSize(1170,650); 
       setLocation(100,50);
       setVisible(true);
       JLabel heading = new JLabel("EMPOLYEE MANAGEMENT SYSTEM");
       add(heading);
       heading.setBounds(80,30,1200,60);
       heading.setFont(new Font("serit",Font.PLAIN ,60));
       heading.setForeground(Color.RED);
       ImageIcon i1;
        i1 = new ImageIcon(ClassLoader.getSystemResource("icon/front.jpg"));
       Image i2;
        i2 = i1.getImage().getScaledInstance(1100,700,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50,100,1050,500);
        add(image);
        JButton clickhere = new JButton("CLICK HERE TO CONTINUE");
        clickhere.setBounds(400,400,300,70);
        clickhere.addActionListener(this); 
        image.add(clickhere);
        while(true){
            heading.setVisible(false);
            try{
                Thread.sleep(500);
            }catch(Exception e){
        }
            heading.setVisible(true);
            try{
                Thread.sleep(500);
            }catch(Exception e){
                
                }}}
    
    public void actionPerformed(ActionEvent ae){
    setVisible(false);
    new Login();
    }
    public static void main(String args[]){
        new Splash();
                 
    }

    

    
    
}
