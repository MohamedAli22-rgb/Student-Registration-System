import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentsPanel extends JFrame {
    private JPanel mainPanel;
    private JTable studentTable;
    private JButton addNewButton;
    private JButton deleteButton;
    private JButton editButton;

    private DefaultTableModel model;
    private int nextStudentId = 1;

    public StudentsPanel() {
        setTitle("Student Registration");
        setSize(800, 600);
        setContentPane(mainPanel);

        String[] columnNames = {"ID", "Name", "Age", "Email", "Phone"};

        model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {

                return false;
            }
        };
        studentTable.setModel(model);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        addSampleStudent("Ali", "21", "ali@gmail.com", "01012345678");
        addSampleStudent("Mohamed", "21", "mohamed@gmail.com", "01112345678");
        addSampleStudent("Khaled", "22", "khaled@gmail.com", "01212345678");

        addNewButton.addActionListener(e -> addStudent());
        editButton.addActionListener(e -> editStudent());
        deleteButton.addActionListener(e -> deleteStudent());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addSampleStudent(String name, String age, String email, String phone) {
        model.addRow(new Object[]{nextStudentId++, name, age, email, phone});
    }

    private void addStudent() {
        Object[] studentData = showStudentDialog("Add New Student", null);

        if (studentData == null) {
            return;
        }

        Object[] rowData = new Object[]{
                nextStudentId++,
                studentData[0],
                studentData[1],
                studentData[2],
                studentData[3]
        };

        model.addRow(rowData);
        studentTable.setRowSelectionInterval(model.getRowCount() - 1, model.getRowCount() - 1);
    }

    private void editStudent() {
        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student to edit.",
                    "No Student Selected",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Object[] currentData = new Object[]{
                model.getValueAt(selectedRow, 1),
                model.getValueAt(selectedRow, 2),
                model.getValueAt(selectedRow, 3),
                model.getValueAt(selectedRow, 4)
        };

        Object[] updatedData = showStudentDialog("Edit Student", currentData);

        if (updatedData == null) {
            return;
        }

        for (int column = 0; column < updatedData.length; column++) {
            model.setValueAt(updatedData[column], selectedRow, column + 1);
        }
    }

    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student to delete.",
                    "No Student Selected",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String studentName = model.getValueAt(selectedRow, 1).toString();
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + studentName + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            model.removeRow(selectedRow);
        }
    }


    private Object[] showStudentDialog(String dialogTitle, Object[] initialData) {
        JTextField nameField = new JTextField(initialData == null ? "" : initialData[0].toString(), 18);
        JTextField ageField = new JTextField(initialData == null ? "" : initialData[1].toString(), 18);
        JTextField emailField = new JTextField(initialData == null ? "" : initialData[2].toString(), 18);
        JTextField phoneField = new JTextField(initialData == null ? "" : initialData[3].toString(), 18);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 8, 8));
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        int result = JOptionPane.showConfirmDialog(
                this,
                formPanel,
                dialogTitle,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return null;
        }

        return new Object[]{
                nameField.getText(),
                ageField.getText(),
                emailField.getText(),
                phoneField.getText()
        };
    }

}
