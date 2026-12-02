package B8.swing;

import B8.dao.AccountDAO;
import B8.dao.AuthDAO;
import B8.entity.Account;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AdminFrame extends JFrame {

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtId;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JTextField txtFirstName;
    private JTextField txtLastName;

    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JButton btnClear;
    private JButton btnLogout;

    public AdminFrame() {
        setTitle("Admin Panel - Account Management");
        setSize(1050, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("ACCOUNT MANAGEMENT", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        btnAdd = createButton("Add");
        btnEdit = createButton("Edit");
        btnDelete = createButton("Delete");
        btnRefresh = createButton("Refresh");
        btnClear = createButton("Clear");
        btnLogout = createButton("Logout");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnLogout);

        add(buttonPanel, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Username", "First Name", "Last Name"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 10));
        add(scrollPane, BorderLayout.CENTER);

        add(createDetailPanel(), BorderLayout.EAST);

        table.getSelectionModel().addListSelectionListener(e ->{
            if (e.getValueIsAdjusting()) return;

            int row = table.getSelectedRow();
            System.out.println(row);
            if (row == -1) return;

            Object id = tableModel.getValueAt(row, 0);
            Object username = tableModel.getValueAt(row, 1);
            Object firstName = tableModel.getValueAt(row, 2);
            Object lastName = tableModel.getValueAt(row, 3);

            txtId.setText(String.valueOf(id));
            txtUsername.setText(username == null ? "" : username.toString());
            txtPassword.setText("");
            txtFirstName.setText(firstName == null ? "" : firstName.toString());
            txtLastName.setText(lastName == null ? "" : lastName.toString());
//            onRowSelected(e);
        });

        btnAdd.addActionListener(e -> handleAdd());
        btnEdit.addActionListener(e -> handleEdit());
        btnDelete.addActionListener(e -> handleDelete());
        btnRefresh.addActionListener(e -> {
            loadData();
            clearForm();
        });
        btnClear.addActionListener(e -> clearForm());
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        loadData();
    }

    private JPanel createDetailPanel() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setPreferredSize(new Dimension(340, 0));
        wrapper.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 20));

        JLabel lblDetail = new JLabel("ACCOUNT DETAIL", SwingConstants.CENTER);
        lblDetail.setFont(new Font("Arial", Font.BOLD, 20));
        lblDetail.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        wrapper.add(lblDetail, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 15));

        JLabel lblId = new JLabel("ID:");
        JLabel lblUsername = new JLabel("Username:");
        JLabel lblPassword = new JLabel("Password:");
        JLabel lblFirstName = new JLabel("First Name:");
        JLabel lblLastName = new JLabel("Last Name:");

        Font labelFont = new Font("Arial", Font.PLAIN, 16);
        lblId.setFont(labelFont);
        lblUsername.setFont(labelFont);
        lblPassword.setFont(labelFont);
        lblFirstName.setFont(labelFont);
        lblLastName.setFont(labelFont);

        txtId = new JTextField();
        txtId.setEditable(false);           // ID chỉ đọc
        txtId.setFont(new Font("Arial", Font.PLAIN, 16));

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 16));

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 16));

        txtFirstName = new JTextField();
        txtFirstName.setFont(new Font("Arial", Font.PLAIN, 16));

        txtLastName = new JTextField();
        txtLastName.setFont(new Font("Arial", Font.PLAIN, 16));

        form.add(lblId);
        form.add(txtId);
        form.add(lblUsername);
        form.add(txtUsername);
        form.add(lblPassword);
        form.add(txtPassword);
        form.add(lblFirstName);
        form.add(txtFirstName);
        form.add(lblLastName);
        form.add(txtLastName);

        wrapper.add(form, BorderLayout.CENTER);

        return wrapper;
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setPreferredSize(new Dimension(110, 40));
        return btn;
    }

    private void onRowSelected(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) return;

        int row = table.getSelectedRow();
        System.out.println(row);
        if (row == -1) return;

        Object id = tableModel.getValueAt(row, 0);
        Object username = tableModel.getValueAt(row, 1);
        Object firstName = tableModel.getValueAt(row, 2);
        Object lastName = tableModel.getValueAt(row, 3);

        txtId.setText(String.valueOf(id));
        txtUsername.setText(username == null ? "" : username.toString());
        txtPassword.setText("");
        txtFirstName.setText(firstName == null ? "" : firstName.toString());
        txtLastName.setText(lastName == null ? "" : lastName.toString());
    }

    private void clearForm() {
        txtId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        table.clearSelection();
    }

    private void loadData() {
        tableModel.setRowCount(0);
        ArrayList<Account> accounts = AccountDAO.getAllAccounts();
        for (Account acc : accounts) {
            tableModel.addRow(new Object[]{
                    acc.getAccountId(),
                    acc.getUsername(),
                    acc.getFirstName(),
                    acc.getLastName()
            });
        }
    }

    private void handleAdd() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();

        if (username.isEmpty() || password.isEmpty()
                || firstName.isEmpty() || lastName.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields!", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Account newAcc = new Account(0, username, password, firstName, lastName);
        boolean ok = AuthDAO.register(newAcc);

        if (ok) {
            JOptionPane.showMessageDialog(this,
                    "Account added successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            loadData();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Add failed! Username may already exist.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleEdit() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select an account from the table first!",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(txtId.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();

        if (username.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Username, First Name, Last Name cannot be empty!",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

//        if (password.isEmpty()) {
//            JOptionPane.showMessageDialog(this,
//                    "Please enter password (required by DAO)!", "Warning",
//                    JOptionPane.WARNING_MESSAGE);
//            return;
//        }

        Account updated = new Account(id, username, password, firstName, lastName);

        if (AccountDAO.updateAccount(updated)) {
            JOptionPane.showMessageDialog(this,
                    "Account updated successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            loadData();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Update failed!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleDelete() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select an account from the table first!",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(txtId.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid ID!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String username = txtUsername.getText();

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete account \"" + username + "\" (ID=" + id + ")?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        if (AccountDAO.deleteAccount(id)) {
            JOptionPane.showMessageDialog(this,
                    "Account deleted successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            loadData();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Delete failed!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}