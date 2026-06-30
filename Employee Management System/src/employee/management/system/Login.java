package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JTextField tfusername;
    JPasswordField tfpassword;
    JButton login;

    Login() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        // Username Label
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(50, 50, 100, 30);
        add(lblUsername);

        // Username TextField
        tfusername = new JTextField();
        tfusername.setBounds(150, 50, 150, 30);
        add(tfusername);

        // Password Label
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(50, 100, 100, 30);
        add(lblPassword);

        // Password Field
        tfpassword = new JPasswordField();
        tfpassword.setBounds(150, 100, 150, 30);
        add(tfpassword);

        // Login Button
        login = new JButton("Login");
        login.setBounds(150, 160, 100, 30);
        login.setBackground(Color.WHITE);
        login.setForeground(Color.RED);
        login.addActionListener(this);
        add(login);

        // Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/second.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 20, 200, 200);
        add(image);

        // Frame Settings
        setTitle("Employee Management System");
        setSize(600, 300);
        setLocation(450, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        try {

            String username = tfusername.getText();
            String password = String.valueOf(tfpassword.getPassword());

            Conn c = new Conn();

            String query = "SELECT * FROM login WHERE username='" + username +
                           "' AND password='" + password + "'";

            ResultSet rs = c.s.executeQuery(query);

            if (rs.next()) {

                JOptionPane.showMessageDialog(this, "Login Successful");
                setVisible(false);

                // Open Home Page
                // new Home();
                new Home();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Login();
    }
}