package ui;

import database.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentsPanel extends JFrame {

    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    DefaultTableModel model;

    public StudentsPanel() {

        setTitle("Student Registration");
        setSize(800, 600);

        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new GridLayout(1, 2));

        JLabel welcomeLabel = new JLabel("Welcome, Abdallah");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 22));

        JLabel titleLabel = new JLabel("Student CRUD System", SwingConstants.RIGHT);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 22));

        topPanel.add(welcomeLabel);
        topPanel.add(titleLabel);

        String[] columnNames = {
                "ID", "Name", "Age", "Email", "Phone"
        };

        model = new DefaultTableModel(columnNames, 0);
        studentTable = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(studentTable);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 5, 5));

        addNewButton = new JButton("Add New");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        addNewButton.setBackground(new Color(31, 120, 130));
        editButton.setBackground(new Color(30, 100, 150));
        deleteButton.setBackground(new Color(220, 70, 70));

        addNewButton.setForeground(Color.WHITE);
        editButton.setForeground(Color.WHITE);
        deleteButton.setForeground(Color.WHITE);

        buttonPanel.add(addNewButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);

        loadStudents();

        addNewButton.addActionListener(e -> addStudent());
        editButton.addActionListener(e -> editStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadStudents() {

        model.setRowCount(0);

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("email"),
                        rs.getString("phone")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(mainPanel, e.getMessage());
        }
    }

    private void addStudent() {

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JTextField email = new JTextField();
        JTextField phone = new JTextField();

        Object[] message = {
                "Name:", name,
                "Age:", age,
                "Email:", email,
                "Phone:", phone
        };

        int option = JOptionPane.showConfirmDialog(
                mainPanel, message, "Add New Student",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (option == JOptionPane.OK_OPTION) {

            if (name.getText().trim().isEmpty()
                    || age.getText().trim().isEmpty()
                    || email.getText().trim().isEmpty()
                    || phone.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(mainPanel, "Please fill all fields");
                return;
            }

            try {
                int studentAge = Integer.parseInt(age.getText().trim());

                if (studentAge <= 0) {
                    JOptionPane.showMessageDialog(mainPanel, "Age must be positive");
                    return;
                }

                String query = "INSERT INTO students (name, age, email, phone) VALUES (?, ?, ?, ?)";

                try (Connection con = DBConnection.getConnection();
                     PreparedStatement pst = con.prepareStatement(query)) {

                    pst.setString(1, name.getText().trim());
                    pst.setInt(2, studentAge);
                    pst.setString(3, email.getText().trim());
                    pst.setString(4, phone.getText().trim());

                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(mainPanel, "Student Added Successfully");

                    loadStudents();
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(mainPanel, "Age must be a number");

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(mainPanel, e.getMessage());
            }
        }
    }

    private void editStudent() {

        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(mainPanel, "Please select a student first");
            return;
        }

        int row = studentTable.convertRowIndexToModel(selectedRow);
        int id = Integer.parseInt(model.getValueAt(row, 0).toString());

        JTextField name = new JTextField(model.getValueAt(row, 1).toString());
        JTextField age = new JTextField(model.getValueAt(row, 2).toString());
        JTextField email = new JTextField(model.getValueAt(row, 3).toString());
        JTextField phone = new JTextField(model.getValueAt(row, 4).toString());

        Object[] message = {
                "Name:", name,
                "Age:", age,
                "Email:", email,
                "Phone:", phone
        };

        int option = JOptionPane.showConfirmDialog(
                mainPanel, message, "Edit Student",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (option == JOptionPane.OK_OPTION) {

            if (name.getText().trim().isEmpty()
                    || age.getText().trim().isEmpty()
                    || email.getText().trim().isEmpty()
                    || phone.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(mainPanel, "Please fill all fields");
                return;
            }

            try {
                int studentAge = Integer.parseInt(age.getText().trim());

                if (studentAge <= 0) {
                    JOptionPane.showMessageDialog(mainPanel, "Age must be positive");
                    return;
                }

                String query = "UPDATE students SET name = ?, age = ?, email = ?, phone = ? WHERE id = ?";

                try (Connection con = DBConnection.getConnection();
                     PreparedStatement pst = con.prepareStatement(query)) {

                    pst.setString(1, name.getText().trim());
                    pst.setInt(2, studentAge);
                    pst.setString(3, email.getText().trim());
                    pst.setString(4, phone.getText().trim());
                    pst.setInt(5, id);

                    int rows = pst.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(mainPanel, "Student Updated Successfully");
                        loadStudents();
                    }
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(mainPanel, "Age must be a number");

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(mainPanel, e.getMessage());
            }
        }
    }

    private void deleteStudent() {

        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(mainPanel, "Please select a student first");
            return;
        }

        int row = studentTable.convertRowIndexToModel(selectedRow);
        int id = Integer.parseInt(model.getValueAt(row, 0).toString());

        int option = JOptionPane.showConfirmDialog(
                mainPanel,
                "Are you sure you want to delete this student?",
                "Delete Student",
                JOptionPane.YES_NO_OPTION
        );

        if (option == JOptionPane.YES_OPTION) {

            String query = "DELETE FROM students WHERE id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(query)) {

                pst.setInt(1, id);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(mainPanel, "Student Deleted Successfully");
                    loadStudents();
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(mainPanel, e.getMessage());
            }
        }
    }
}
