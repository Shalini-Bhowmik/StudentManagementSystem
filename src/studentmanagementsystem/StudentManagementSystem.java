package studentmanagementsystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class StudentManagementSystem extends JFrame {

    // Colors
    private final Color BACKGROUND = new Color(245, 247, 250);
    private final Color HEADER = new Color(30, 41, 59);
    private final Color PRIMARY = new Color(37, 99, 235);
    private final Color SUCCESS = new Color(22, 163, 74);
    private final Color DANGER = new Color(220, 38, 38);
    private final Color WARNING = new Color(234, 179, 8);

    // Input fields
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtAge;
    private JTextField txtDepartment;
    private JTextField txtSearch;
    // Buttons
    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;

    // Table
    private JTable studentTable;

    public StudentManagementSystem() {

    setTitle("Student Management System");
    setSize(1100, 700);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    createGUI();

    loadStudents();

    setVisible(true);
}

    private void createGUI() {

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        // ================= HEADER =================

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(HEADER);
        headerPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        JLabel subtitle = new JLabel("Manage student records efficiently");
        subtitle.setForeground(new Color(203, 213, 225));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // ================= CENTER =================

        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(BACKGROUND);
        centerPanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        // ================= FORM =================

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                new EmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel formTitle = new JLabel("Student Information");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        formPanel.add(formTitle, gbc);

        // Student ID
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;

        formPanel.add(createLabel("Student ID"), gbc);

        txtId = createTextField();

        gbc.gridx = 1;
        formPanel.add(txtId, gbc);

        // Name
        gbc.gridx = 0;
        gbc.gridy = 2;

        formPanel.add(createLabel("Name"), gbc);

        txtName = createTextField();

        gbc.gridx = 1;
        formPanel.add(txtName, gbc);

        // Age
        gbc.gridx = 0;
        gbc.gridy = 3;

        formPanel.add(createLabel("Age"), gbc);

        txtAge = createTextField();

        gbc.gridx = 1;
        formPanel.add(txtAge, gbc);

        // Department
        gbc.gridx = 0;
        gbc.gridy = 4;

        formPanel.add(createLabel("Department"), gbc);

        txtDepartment = createTextField();

        gbc.gridx = 1;
        formPanel.add(txtDepartment, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        buttonPanel.setOpaque(false);

        btnAdd = createButton("Add", SUCCESS);
        btnUpdate = createButton("Update", PRIMARY);
        btnDelete = createButton("Delete", DANGER);
        btnClear = createButton("Clear", WARNING);
      
        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clearFields());
        
        

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;

        formPanel.add(buttonPanel, gbc);

        centerPanel.add(formPanel, BorderLayout.WEST);

        // ================= TABLE =================

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(Color.WHITE);

        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel tableTitle = new JLabel("Student Records");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));

        tablePanel.add(tableTitle, BorderLayout.NORTH);

        String[] columns = {
                "ID",
                "Name",
                "Age",
                "Department"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);

        studentTable = new JTable(model);

        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        studentTable.setRowHeight(30);

        studentTable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );
            studentTable.getSelectionModel().addListSelectionListener(e -> {

    if (!e.getValueIsAdjusting()) {

        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow != -1) {

            txtId.setText(
                    studentTable.getValueAt(selectedRow, 0).toString()
            );

            txtName.setText(
                    studentTable.getValueAt(selectedRow, 1).toString()
            );

            txtAge.setText(
                    studentTable.getValueAt(selectedRow, 2).toString()
            );

            txtDepartment.setText(
                    studentTable.getValueAt(selectedRow, 3).toString()
            );
        }
    }
});

        JScrollPane scrollPane = new JScrollPane(studentTable);

        tablePanel.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // ================= SEARCH =================

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        searchPanel.setBackground(BACKGROUND);

        JLabel searchLabel = new JLabel("Search ID:");

        txtSearch = new JTextField(10);

        btnSearch = createButton("Search", PRIMARY);

        btnSearch.addActionListener(e -> searchStudent());

        searchPanel.add(searchLabel);
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);

        mainPanel.add(searchPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }
    

    // ================= HELPER METHODS =================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        return label;
    }

    private JTextField createTextField() {

        JTextField field = new JTextField(15);

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setPreferredSize(
                new Dimension(180, 32)
        );

        return field;
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        );

        return button;
    }
    private void addStudent() {

    // First check whether any field is empty
    String idText = txtId.getText().trim();
    String name = txtName.getText().trim();
    String ageText = txtAge.getText().trim();
    String department = txtDepartment.getText().trim();

    if (idText.isEmpty() || name.isEmpty()
            || ageText.isEmpty() || department.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please fill all fields."
        );

        return;
    }

    try {

        // Convert ID and Age only AFTER checking empty fields
        int id = Integer.parseInt(idText);
        int age = Integer.parseInt(ageText);

        // Check ID
        if (id <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student ID must be greater than 0."
            );

            return;
        }

        // Check name
        if (!name.matches("[a-zA-Z ]+")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Name should contain only letters."
            );

            return;
        }

        // Check age
        if (age <= 0 || age > 100) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid age."
            );

            return;
        }

        // Create Student object
        Student student = new Student(
                id,
                name,
                age,
                department
        );

            StudentDAO dao = new StudentDAO();

boolean success = dao.addStudent(student);

if (success) {

    JOptionPane.showMessageDialog(
            this,
            "Student added successfully!"
    );

    clearFields();

    loadStudents();

} else {

    JOptionPane.showMessageDialog(
            this,
            "Could not add student. Student ID may already exist."
    );
}

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "ID and Age must be numbers."
        );
    }
}

   
    
        private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtDepartment.setText("");
    }
        
        private void loadStudents() {

    DefaultTableModel model =
            (DefaultTableModel) studentTable.getModel();

    model.setRowCount(0);

    StudentDAO dao = new StudentDAO();

    List<Student> students = dao.getAllStudents();

    for (Student student : students) {

        model.addRow(new Object[]{
            student.getId(),
            student.getName(),
            student.getAge(),
            student.getDepartment()
        });
    }
}
        private void updateStudent() {

    try {

        int id = Integer.parseInt(txtId.getText().trim());
        String name = txtName.getText().trim();
        int age = Integer.parseInt(txtAge.getText().trim());
        String department = txtDepartment.getText().trim();

        if (name.isEmpty() || department.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields."
            );

            return;
        }

        Student student = new Student(
                id,
                name,
                age,
                department
        );

        StudentDAO dao = new StudentDAO();

        dao.updateStudent(student);

        JOptionPane.showMessageDialog(
                this,
                "Student updated successfully!"
        );

        clearFields();

        loadStudents();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "ID and Age must be numbers."
        );
    }
}
        private void deleteStudent() {

    try {

        int id = Integer.parseInt(txtId.getText().trim());

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete Student ID " + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        StudentDAO dao = new StudentDAO();

        dao.deleteStudent(id);

        JOptionPane.showMessageDialog(
                this,
                "Student deleted successfully!"
        );

        clearFields();

        loadStudents();

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid Student ID."
        );
    }
}           
        private void searchStudent() {

    try {

        int id = Integer.parseInt(txtSearch.getText().trim());

        StudentDAO dao = new StudentDAO();

        Student student = dao.searchStudent(id);

        if (student != null) {

            txtId.setText(String.valueOf(student.getId()));
            txtName.setText(student.getName());
            txtAge.setText(String.valueOf(student.getAge()));
            txtDepartment.setText(student.getDepartment());

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Student ID not found."
            );
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid Student ID."
        );
    }
}
        
    

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new StudentManagementSystem();

        });
    }
}