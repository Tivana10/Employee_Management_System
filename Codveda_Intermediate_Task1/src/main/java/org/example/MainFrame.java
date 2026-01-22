package org.example;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JTextField txtId, txtName, txtSalary, txtDepartment;
    private JTextArea displayArea;

    private EmployeeManager manager = new EmployeeManager();

    public MainFrame() {

        setTitle("Employee Management System");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 🔹 Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));

        inputPanel.add(new JLabel("Employee ID:"));
        txtId = new JTextField();
        inputPanel.add(txtId);

        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Salary:"));
        txtSalary = new JTextField();
        inputPanel.add(txtSalary);

        inputPanel.add(new JLabel("Department:"));
        txtDepartment = new JTextField();
        inputPanel.add(txtDepartment);

        // 🔹 Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 5, 5));

        JButton btnAdd = new JButton("Add");
        JButton btnView = new JButton("View");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);

        // 🔹 Display Area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // 🔹 Button Actions
        btnAdd.addActionListener(e -> addEmployee());
        btnView.addActionListener(e -> viewEmployees());
        btnUpdate.addActionListener(e -> updateEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());

        setVisible(true);
    }

    private void addEmployee() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            double salary = Double.parseDouble(txtSalary.getText());
            String dept = txtDepartment.getText();

            manager.addEmployee(new Employee(id, name, salary, dept));
            JOptionPane.showMessageDialog(this, "Employee added successfully!");
            clearFields();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid data.");
        }
    }

    private void viewEmployees() {
        displayArea.setText("");
        if (manager.getEmployees().isEmpty()) {
            displayArea.setText("No employees found.");
            return;
        }

        for (Employee e : manager.getEmployees()) {
            displayArea.append(e + "\n");
        }
    }

    private void updateEmployee() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Employee e = manager.findEmployee(id);

            if (e != null) {
                e.setName(txtName.getText());
                e.setSalary(Double.parseDouble(txtSalary.getText()));
                e.setDepartment(txtDepartment.getText());
                JOptionPane.showMessageDialog(this, "Employee updated successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Employee not found.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input.");
        }
    }

    private void deleteEmployee() {
        try {
            int id = Integer.parseInt(txtId.getText());
            if (manager.deleteEmployee(id)) {
                JOptionPane.showMessageDialog(this, "Employee deleted successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Employee not found.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid ID.");
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtSalary.setText("");
        txtDepartment.setText("");
    }
}
