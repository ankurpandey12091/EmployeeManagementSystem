package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RemoveEmployee extends JFrame implements ActionListener {

    Choice cEmpId;
    JLabel lblName, lblPhone, lblEmail;
    JButton delete, back;

    RemoveEmployee() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Remove Employee");
        heading.setBounds(250, 30, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 28));
        add(heading);

        JLabel lblEmpId = new JLabel("Employee ID");
        lblEmpId.setBounds(50, 100, 120, 30);
        add(lblEmpId);

        cEmpId = new Choice();
        cEmpId.setBounds(200, 100, 150, 30);
        add(cEmpId);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM employee");

            while (rs.next()) {
                cEmpId.add(rs.getString("empid"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblNameTitle = new JLabel("Name");
        lblNameTitle.setBounds(50, 170, 100, 30);
        add(lblNameTitle);

        lblName = new JLabel();
        lblName.setBounds(200, 170, 200, 30);
        add(lblName);

        JLabel lblPhoneTitle = new JLabel("Phone");
        lblPhoneTitle.setBounds(50, 220, 100, 30);
        add(lblPhoneTitle);

        lblPhone = new JLabel();
        lblPhone.setBounds(200, 220, 200, 30);
        add(lblPhone);

        JLabel lblEmailTitle = new JLabel("Email");
        lblEmailTitle.setBounds(50, 270, 100, 30);
        add(lblEmailTitle);

        lblEmail = new JLabel();
        lblEmail.setBounds(200, 270, 250, 30);
        add(lblEmail);

        loadEmployee();

        cEmpId.addItemListener(e -> loadEmployee());

        delete = new JButton("Delete");
        delete.setBounds(120, 350, 120, 35);
        delete.addActionListener(this);
        add(delete);

        back = new JButton("Back");
        back.setBounds(300, 350, 120, 35);
        back.addActionListener(this);
        add(back);

        setSize(600, 500);
        setLocation(400, 150);
        setVisible(true);
    }

    public void loadEmployee() {

        try {

            Conn c = new Conn();

            ResultSet rs = c.s.executeQuery(
                    "SELECT * FROM employee WHERE empid='" + cEmpId.getSelectedItem() + "'");

            if (rs.next()) {
                lblName.setText(rs.getString("name"));
                lblPhone.setText(rs.getString("phone"));
                lblEmail.setText(rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == delete) {

            try {

                Conn c = new Conn();

                String query = "DELETE FROM employee WHERE empid='" +
                        cEmpId.getSelectedItem() + "'";

                int rows = c.s.executeUpdate(query);

                if (rows > 0) {
                    JOptionPane.showMessageDialog(null, "Employee Deleted Successfully");
                    setVisible(false);
                    new Home();
                } else {
                    JOptionPane.showMessageDialog(null, "Employee Not Found");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {

            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new RemoveEmployee();
    }
}
