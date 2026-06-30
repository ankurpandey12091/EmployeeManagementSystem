package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ViewEmployee extends JFrame implements ActionListener {

    JTable table;
    JButton search, print, update, back;
    JTextField tfSearch;

    ViewEmployee() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel lblSearch = new JLabel("Employee ID");
        lblSearch.setBounds(20, 20, 100, 25);
        add(lblSearch);

        tfSearch = new JTextField();
        tfSearch.setBounds(120, 20, 150, 25);
        add(tfSearch);

        search = new JButton("Search");
        search.setBounds(290, 20, 100, 30);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(410, 20, 100, 30);
        print.addActionListener(this);
        add(print);

        update = new JButton("Update");
        update.setBounds(530, 20, 100, 30);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(650, 20, 100, 30);
        back.addActionListener(this);
        add(back);

        table = new JTable();

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM employee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 80, 900, 600);
        add(jsp);

        setSize(900, 700);
        setLocation(300, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == search) {

            try {
                Conn c = new Conn();

                String query;

                if (tfSearch.getText().equals("")) {
                    query = "SELECT * FROM employee";
                } else {
                    query = "SELECT * FROM employee WHERE empid='" + tfSearch.getText() + "'";
                }

                ResultSet rs = c.s.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == print) {

            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == update) {
            setVisible(false);
            new UpdateEmployee(tfSearch.getText());
            

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(null, "Please select an employee.");
            } else {

                String empId = table.getValueAt(row, 0).toString();

                setVisible(false);
                new UpdateEmployee(empId);
            }

        } else if (ae.getSource() == back) {

            setVisible(false);
            new Home();

        }
    }

    public static void main(String[] args) {
        new ViewEmployee();
    }
}
    