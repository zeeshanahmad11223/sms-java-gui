import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class SMS extends JFrame implements ActionListener {

    JLabel lblId, lblName, lblCourse, lblMarks;
    JTextField txtId, txtName, txtCourse, txtMarks;
    JButton btnAdd, btnClear;

    JTable table;
    DefaultTableModel model;

    public SMS() {

        setTitle("Student Management System");
        setSize(700, 450);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblId = new JLabel("Student ID");
        lblName = new JLabel("Student Name");
        lblCourse = new JLabel("Course");
        lblMarks = new JLabel("Marks");

        txtId = new JTextField();
        txtName = new JTextField();
        txtCourse = new JTextField();
        txtMarks = new JTextField();

        btnAdd = new JButton("Add Student");
        btnClear = new JButton("Clear");

        lblId.setBounds(30, 30, 100, 25);
        txtId.setBounds(150, 30, 180, 25);

        lblName.setBounds(30, 70, 100, 25);
        txtName.setBounds(150, 70, 180, 25);

        lblCourse.setBounds(30, 110, 100, 25);
        txtCourse.setBounds(150, 110, 180, 25);

        lblMarks.setBounds(30, 150, 100, 25);
        txtMarks.setBounds(150, 150, 180, 25);

        btnAdd.setBounds(40, 210, 130, 35);
        btnClear.setBounds(190, 210, 130, 35);

        add(lblId);
        add(txtId);
        add(lblName);
        add(txtName);
        add(lblCourse);
        add(txtCourse);
        add(lblMarks);
        add(txtMarks);
        add(btnAdd);
        add(btnClear);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Course");
        model.addColumn("Marks");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(360, 30, 300, 300);

        add(scrollPane);

        btnAdd.addActionListener(this);
        btnClear.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnAdd) {

            String id = txtId.getText();
            String name = txtName.getText();
            String course = txtCourse.getText();
            String marks = txtMarks.getText();

            if (id.isEmpty() || name.isEmpty() || course.isEmpty() || marks.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            model.addRow(new Object[]{id, name, course, marks});

            txtId.setText("");
            txtName.setText("");
            txtCourse.setText("");
            txtMarks.setText("");

            JOptionPane.showMessageDialog(this, "Student Added Successfully!");
        }

        if (e.getSource() == btnClear) {
            txtId.setText("");
            txtName.setText("");
            txtCourse.setText("");
            txtMarks.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SMS());
    }
}