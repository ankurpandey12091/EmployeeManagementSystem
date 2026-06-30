package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmployee extends JFrame implements ActionListener {

    JLabel lblName, lblEmpId, lblAadhar;
    JTextField tfFname, tfSalary, tfPhone, tfEmail, tfEducation;
    JButton update, back;

    String empId;

    UpdateEmployee(String empId) {

        this.empId = empId;

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Update Employee Detail");
        heading.setBounds(250, 20, 400, 40);
        heading.setFont(new Font("Tahoma", Font.BOLD, 30));
        add(heading);

        // Name
        JLabel l1 = new JLabel("Name");
        l1.setBounds(50, 100, 100, 30);
        add(l1);

        lblName = new JLabel();
        lblName.setBounds(180, 100, 200, 30);
        add(lblName);

        // Father's Name
        JLabel l2 = new JLabel("Father's Name");
        l2.setBounds(450, 100, 120, 30);
        add(l2);

        tfFname = new JTextField();
        tfFname.setBounds(600, 100, 180, 30);
        add(tfFname);

        // Employee ID
        JLabel l3 = new JLabel("Employee ID");
        l3.setBounds(50, 160, 100, 30);
        add(l3);

        lblEmpId = new JLabel();
        lblEmpId.setBounds(180, 160, 200, 30);
        add(lblEmpId);

        // Salary
        JLabel l4 = new JLabel("Salary");
        l4.setBounds(450, 160, 100, 30);
        add(l4);

        tfSalary = new JTextField();
        tfSalary.setBounds(600, 160, 180, 30);
        add(tfSalary);

        // Aadhaar
        JLabel l5 = new JLabel("Aadhaar");
        l5.setBounds(50, 220, 100, 30);
        add(l5);

        lblAadhar = new JLabel();
        lblAadhar.setBounds(180, 220, 200, 30);
        add(lblAadhar);

        // Phone
        JLabel l6 = new JLabel("Phone");
        l6.setBounds(450, 220, 100, 30);
        add(l6);

        tfPhone = new JTextField();
        tfPhone.setBounds(600, 220, 180, 30);
        add(tfPhone);

        // Email
        JLabel l7 = new JLabel("Email");
        l7.setBounds(50, 280, 100, 30);
        add(l7);

        tfEmail = new JTextField();
        tfEmail.setBounds(180, 280, 200, 30);
        add(tfEmail);

        // Education
        JLabel l8 = new JLabel("Education");
        l8.setBounds(450, 280, 100, 30);
        add(l8);

        tfEducation = new JTextField();
        tfEducation.setBounds(600, 280, 180, 30);
        add(tfEducation);

        // Fetch Data
        try {

            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                    "SELECT * FROM employee WHERE empid='" + empId + "'");

            if (rs.next()) {

                lblName.setText(rs.getString("name"));
                lblEmpId.setText(rs.getString("empid"));
                lblAadhar.setText(rs.getString("aadhar"));

                tfFname.setText(rs.getString("fname"));
                tfSalary.setText(rs.getString("salary"));
                tfPhone.setText(rs.getString("phone"));
                tfEmail.setText(rs.getString("email"));
                tfEducation.setText(rs.getString("education"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        update = new JButton("Update");
        update.setBounds(220, 380, 120, 35);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(420, 380, 120, 35);
        back.addActionListener(this);
        add(back);

        setSize(900, 550);
        setLocation(300, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == update) {

    String fname = tfFname.getText();
    String salary = tfSalary.getText();
    String phone = tfPhone.getText();
    String email = tfEmail.getText();
    String education = tfEducation.getText();

    try {

        Conn c = new Conn();

        String query = "UPDATE employee SET "
                + "fname='" + fname + "', "
                + "salary='" + salary + "', "
                + "phone='" + phone + "', "
                + "email='" + email + "', "
                + "education='" + education + "' "
                + "WHERE empid='" + empId + "'";

        System.out.println(query);   // Print query for debugging

        int rows = c.s.executeUpdate(query);

        if (rows > 0) {
            JOptionPane.showMessageDialog(null, "Employee Updated Successfully");
            setVisible(false);
            new ViewEmployee();
        } else {
            JOptionPane.showMessageDialog(null,
                    "Update failed. Employee ID not found.");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}else {

            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new UpdateEmployee("101");
    }
}