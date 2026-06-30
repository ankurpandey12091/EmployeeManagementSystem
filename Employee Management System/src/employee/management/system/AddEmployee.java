package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.sql.*;

public class AddEmployee extends JFrame implements ActionListener {

    Random ran = new Random();
    int number = ran.nextInt(99999);

    JTextField tfname, tffname, tfemail, tfphone, tfaadhar, tfsalary;
    JComboBox<String> cbeducation;
    JButton add, back;

    AddEmployee() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Add Employee Details");
        heading.setBounds(280, 20, 400, 40);
        heading.setFont(new Font("Serif", Font.BOLD, 30));
        add(heading);

        JLabel lblempId = new JLabel("Employee ID : " + number);
        lblempId.setBounds(650, 20, 200, 30);
        lblempId.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(lblempId);

        // Name
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50, 100, 150, 30);
        lblname.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(lblname);

        tfname = new JTextField();
        tfname.setBounds(200, 100, 200, 30);
        add(tfname);

        // Father's Name
        JLabel lblfname = new JLabel("Father's Name");
        lblfname.setBounds(450, 100, 150, 30);
        lblfname.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(lblfname);

        tffname = new JTextField();
        tffname.setBounds(600, 100, 200, 30);
        add(tffname);

        // Email
        JLabel lblemail = new JLabel("Email");
        lblemail.setBounds(50, 170, 150, 30);
        lblemail.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(lblemail);

        tfemail = new JTextField();
        tfemail.setBounds(200, 170, 200, 30);
        add(tfemail);

        // Phone
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(450, 170, 150, 30);
        lblphone.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(lblphone);

        tfphone = new JTextField();
        tfphone.setBounds(600, 170, 200, 30);
        add(tfphone);

        // Aadhaar
        JLabel lblaadhar = new JLabel("Aadhaar");
        lblaadhar.setBounds(50, 240, 150, 30);
        lblaadhar.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(lblaadhar);

        tfaadhar = new JTextField();
        tfaadhar.setBounds(200, 240, 200, 30);
        add(tfaadhar);

        // Salary
        JLabel lblsalary = new JLabel("Salary");
        lblsalary.setBounds(450, 240, 150, 30);
        lblsalary.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(lblsalary);

        tfsalary = new JTextField();
        tfsalary.setBounds(600, 240, 200, 30);
        add(tfsalary);

        // Education
        JLabel lbleducation = new JLabel("Education");
        lbleducation.setBounds(50, 310, 150, 30);
        lbleducation.setFont(new Font("SansSerif", Font.PLAIN, 18));
        add(lbleducation);

        String[] education = {
                "High School",
                "Intermediate",
                "Diploma",
                "Graduate",
                "Post Graduate"
        };

        cbeducation = new JComboBox<>(education);
        cbeducation.setBounds(200, 310, 200, 30);
        add(cbeducation);

        // Add Button
        add = new JButton("Add");
        add.setBounds(250, 420, 120, 35);
        add.addActionListener(this);
        add(add);

        // Back Button
        back = new JButton("Back");
        back.setBounds(450, 420, 120, 35);
        back.addActionListener(this);
        add(back);

        setTitle("Add Employee");
        setSize(900, 600);
        setLocation(300, 80);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == add) {

            String name = tfname.getText();
            String fname = tffname.getText();
            String email = tfemail.getText();
            String phone = tfphone.getText();
            String aadhar = tfaadhar.getText();
            String salary = tfsalary.getText();
            String education = (String) cbeducation.getSelectedItem();

            try {

                Conn conn = new Conn();

                String query = "INSERT INTO employee VALUES('" + number + "','" +
                        name + "','" + fname + "','" + email + "','" +
                        phone + "','" + aadhar + "','" + salary + "','" +
                        education + "')";

                conn.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null,
                        "Employee Added Successfully");

                setVisible(false);
                new Home();

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == back) {

            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}