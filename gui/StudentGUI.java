package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import dao.StudentDAO;
import model.Student;
import java.util.List;

public class StudentGUI extends JFrame {
    private JTextField nameField, emailField, courseField, idField;
    private JTextArea outputArea;
    private StudentDAO dao = new StudentDAO();

    public StudentGUI() {
        setTitle("Student Management System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        inputPanel.add(new JLabel("ID (for update/delete):"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        inputPanel.add(emailField);

        inputPanel.add(new JLabel("Course:"));
        courseField = new JTextField();
        inputPanel.add(courseField);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 5, 5));
        JButton addBtn = new JButton("Add");
        JButton viewBtn = new JButton("View All");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        buttonPanel.add(addBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);

        inputPanel.add(buttonPanel);

        add(inputPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addStudent());
        viewBtn.addActionListener(e -> viewStudents());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
    }

    private void addStudent() {
        String name = nameField.getText();
        String email = emailField.getText();
        String course = courseField.getText();
        dao.addStudent(new Student(name, email, course));
        outputArea.setText("✅ Student added successfully!");
        clearFields();
    }

    private void viewStudents() {
        List<Student> students = dao.getAllStudents();
        outputArea.setText("");
        for (Student s : students) {
            outputArea.append(s + "\n");
        }
    }

    private void updateStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            dao.updateStudent(id, nameField.getText(), emailField.getText(), courseField.getText());
            outputArea.setText("✅ Student updated successfully!");
            clearFields();
        } catch (NumberFormatException e) {
            outputArea.setText("❌ Please enter a valid ID!");
        }
    }

    private void deleteStudent() {
        try {
            int id = Integer.parseInt(idField.getText());
            dao.deleteStudent(id);
            outputArea.setText("🗑️ Student deleted successfully!");
            clearFields();
        } catch (NumberFormatException e) {
            outputArea.setText("❌ Please enter a valid ID!");
        }
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        courseField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGUI().setVisible(true));
    }
}
