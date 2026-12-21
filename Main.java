
package main;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Main extends JFrame {

    JTextField id, name, age, phone, disease;
    JTable table;
    DefaultTableModel model;

    public Main() {
        setTitle("Hospital Management System");
        setSize(900, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel(
            "HOSPITAL MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        id = new JTextField();
        name = new JTextField();
        age = new JTextField();
        phone = new JTextField();
        disease = new JTextField();

        form.add(new JLabel("Patient ID:"));
        form.add(id);
        form.add(new JLabel("Patient Name:"));
        form.add(name);
        form.add(new JLabel("Age:"));
        form.add(age);
        form.add(new JLabel("Phone:"));
        form.add(phone);
        form.add(new JLabel("Disease:"));
        form.add(disease);

        String[] columns = {"ID", "Name", "Age", "Phone", "Disease"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JPanel center = new JPanel(new GridLayout(1, 2));
        center.add(form);
        center.add(new JScrollPane(table));
        add(center, BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        JButton addBtn = new JButton("Add");
        JButton deleteBtn = new JButton("Delete");
        JButton clearBtn = new JButton("Clear");

        buttons.add(addBtn);
        buttons.add(deleteBtn);
        buttons.add(clearBtn);

        add(buttons, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            if (id.getText().isEmpty() || name.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter ID and Name!");
                return;
            }

            model.addRow(new Object[]{
                id.getText(), name.getText(), age.getText(),
                phone.getText(), disease.getText()
            });
            clearFields();
        });

        deleteBtn.addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) model.removeRow(r);
        });

        clearBtn.addActionListener(e -> clearFields());

        setVisible(true);
    }

    void clearFields() {
        id.setText("");
        name.setText("");
        age.setText("");
        phone.setText("");
        disease.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
