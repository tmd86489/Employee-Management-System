package GUI;

import Entity.Employee;
import File.FileManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class EmployeeFrame extends JFrame implements ActionListener {

    private JTextField idField, nameField, salaryField;
    private JTextArea outputArea;

    private JButton addBtn, updateBtn, deleteBtn, loadBtn, saveBtn, clearBtn;

    private JRadioButton hrBtn, itBtn, marketingBtn, productionBtn, ptBtn, ftBtn;
    private ButtonGroup deptGroup, typeGroup;

    private Employee[] employees = new Employee[100];
    private int employeeCount = 0;

    public EmployeeFrame() {

        setTitle("PRAN-RFL Group | Employee Management System");
        setSize(720, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JPanel panel = new JPanel(null);
        panel.setBounds(0, 0, 720, 600);
        panel.setBackground(new Color(173,216,230));
        add(panel);

        JLabel title = new JLabel("PRAN-RFL Group – Employee Management System");
        title.setBounds(120, 10, 500, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title);

        JLabel subtitle = new JLabel("Internal HR & Payroll Records");
        subtitle.setBounds(250, 40, 300, 20);
        panel.add(subtitle);

        panel.add(label("Employee ID", 20, 80));
        idField = field(150, 80); panel.add(idField);

        panel.add(label("Employee Name", 20, 120));
        nameField = field(150, 120); panel.add(nameField);


        panel.add(label("Department", 20, 160));

        hrBtn = radio("HR", 150, 160, 50, 25);
        itBtn = radio("IT", 200, 160, 50, 25);
        marketingBtn = radio("Marketing", 250, 160, 90, 25);
        productionBtn = radio("Production", 340, 160, 90, 25);

        deptGroup = new ButtonGroup();
        deptGroup.add(hrBtn);
        deptGroup.add(itBtn);
        deptGroup.add(marketingBtn);
        deptGroup.add(productionBtn);

        panel.add(hrBtn);
        panel.add(itBtn);
        panel.add(marketingBtn);
        panel.add(productionBtn);

        panel.add(label("Employee Type", 20, 200));

        ptBtn = radio("Part Time", 150, 200, 100, 25);
        ftBtn = radio("Full Time", 250, 200, 100, 25);

        typeGroup = new ButtonGroup();
        typeGroup.add(ptBtn);
        typeGroup.add(ftBtn);

        panel.add(ptBtn);
        panel.add(ftBtn);


        panel.add(label("Monthly Salary (BDT)", 20, 240));
        salaryField = field(150, 240); panel.add(salaryField);


        addBtn    = button("Add Employee", 20, 300);
        updateBtn = button("Update Record", 170, 300);
        deleteBtn = button("Remove Employee", 330, 300);

        loadBtn  = button("Load Records", 20, 350);
        saveBtn  = button("Save Records", 170, 350);
        clearBtn = button("Reset Fields", 330, 350);

        panel.add(addBtn);
        panel.add(updateBtn);
        panel.add(deleteBtn);
        panel.add(loadBtn);
        panel.add(saveBtn);
        panel.add(clearBtn);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setBounds(20, 400, 660, 150);
        panel.add(scroll);

        setVisible(true);
    }

    private JLabel label(String t, int x, int y) {
        JLabel l = new JLabel(t);
        l.setBounds(x, y, 150, 25);
        return l;
    }

    private JTextField field(int x, int y) {
        JTextField f = new JTextField();
        f.setBounds(x, y, 200, 25);
        return f;
    }

    private JRadioButton radio(String t, int x, int y, int w, int h) {
        JRadioButton r = new JRadioButton(t);
        r.setBounds(x, y, w, h);
        r.setBackground(new Color(173,216,230));
        return r;
    }

    private JButton button(String t, int x, int y) {
        JButton b = new JButton(t);
        b.setBounds(x, y, 140, 35);
        b.setBackground(Color.WHITE);
        b.setForeground(Color.black);
        b.setFocusPainted(false);
        b.addActionListener(this);
        return b;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addBtn) {
            String id = idField.getText();
            String name = nameField.getText();
            String salary = salaryField.getText();
            String dept =
                    hrBtn.isSelected() ? "HR" :
                    itBtn.isSelected() ? "IT" :
                    marketingBtn.isSelected() ? "Marketing" :
                    productionBtn.isSelected() ? "Production" : "N/A";

            String type =
                    ptBtn.isSelected() ? "Part Time" :
                    ftBtn.isSelected() ? "Full Time" : "N/A";

            if(id.isEmpty() || name.isEmpty() || salary.isEmpty() || dept.equals("N/A") || type.equals("N/A")) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(FileManager.search(employees, employeeCount, id)) {
                JOptionPane.showMessageDialog(this, "Employee ID already exists.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                double sal = Double.parseDouble(salary);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for salary.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (employeeCount >= 100) {
                JOptionPane.showMessageDialog(this, "Maximum employee capacity reached. Cannot add more employees.", "Capacity Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            employees[employeeCount] = readEmployee();
            employeeCount++;
        }
        else if (e.getSource() == updateBtn) {
            String idToUpdate = idField.getText();
            if (idToUpdate.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an Employee ID to update.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int foundIndex = -1;
            for (int i = 0; i < employeeCount; i++) {
                if (employees[i].getId().equals(idToUpdate)) {
                    foundIndex = i;
                    break;
                }
            }

            if (foundIndex != -1) {
                String name = nameField.getText();
                String salary = salaryField.getText();
                String dept =
                        hrBtn.isSelected() ? "HR" :
                        itBtn.isSelected() ? "IT" :
                        marketingBtn.isSelected() ? "Marketing" :
                        productionBtn.isSelected() ? "Production" : "N/A";
                String type =
                        ptBtn.isSelected() ? "Part Time" :
                        ftBtn.isSelected() ? "Full Time" : "N/A";

                if(name.isEmpty() || salary.isEmpty() || dept.equals("N/A") || type.equals("N/A")) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields for update.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    double sal = Double.parseDouble(salary);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid number for salary.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                employees[foundIndex] = readEmployee();
                JOptionPane.showMessageDialog(this, "Employee record updated successfully.", "Update Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Employee with ID " + idToUpdate + " not found.", "Update Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if (e.getSource() == deleteBtn) {
            String idToDelete = idField.getText();
            if (idToDelete.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an Employee ID to delete.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int foundIndex = -1;
            for (int i = 0; i < employeeCount; i++) {
                if (employees[i] != null && employees[i].getId().equals(idToDelete)) {
                    foundIndex = i;
                    break;
                }
            }

            if (foundIndex != -1) {
                for (int i = foundIndex; i < employeeCount - 1; i++) {
                    employees[i] = employees[i + 1];
                }
                employees[employeeCount - 1] = null;
                employeeCount--;

                FileManager.delete(idToDelete);
                JOptionPane.showMessageDialog(this, "Employee with ID " + idToDelete + " deleted successfully.", "Delete Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Employee with ID " + idToDelete + " not found.", "Delete Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if (e.getSource() == saveBtn) {
            FileManager.save(employees, employeeCount);
            JOptionPane.showMessageDialog(this, "Employee records saved successfully.", "Save Success", JOptionPane.INFORMATION_MESSAGE);
        }
        else if (e.getSource() == loadBtn) {
            int[] tempCountHolder = new int[1];
            employees = FileManager.load(new Employee[100], tempCountHolder);
            employeeCount = tempCountHolder[0];
            JOptionPane.showMessageDialog(this, employeeCount + " employee records loaded successfully.", "Load Success", JOptionPane.INFORMATION_MESSAGE);
        }
        else if (e.getSource() == clearBtn) {
            clearFields();
        }

        updateOutput();
    }

    private Employee readEmployee() {
        String dept =
                hrBtn.isSelected() ? "HR" :
                itBtn.isSelected() ? "IT" :
                marketingBtn.isSelected() ? "Marketing" :
                productionBtn.isSelected() ? "Production" : "N/A";

        String type =
                ptBtn.isSelected() ? "Part Time" :
                ftBtn.isSelected() ? "Full Time" : "N/A";

        double salary = Double.parseDouble(salaryField.getText());

        if (type.equals("Part Time")) {
            return new Entity.PartTimeEmployee(
                    idField.getText(),
                    nameField.getText(),
                    dept,
                    salary,
                    type
            );
        } else {
            return new Entity.FullTimeEmployee(
                    idField.getText(),
                    nameField.getText(),
                    dept,
                    salary,
                    type
            );
        }
    }

    private void updateOutput() {
        StringBuilder sb = new StringBuilder();
        sb.append("PRAN-RFL Group | Employee Records\n");
        sb.append("-----------------------------------------\n");
        for (int i = 0; i < employeeCount; i++) {
            if (employees[i] != null) {
                sb.append(employees[i]).append("\n");
            }
        }
        outputArea.setText(sb.toString());
    }

    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        salaryField.setText("");
        deptGroup.clearSelection();
        typeGroup.clearSelection();
    }
}
