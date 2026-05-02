import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

/**
 * Admin Dashboard for the Library System
 * Features: Manage System Overview, Access Reports, Monitor Transactions,
 *           Library Management, Books Management
 */
public class AdminDashboard extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
        java.util.logging.Logger.getLogger(AdminDashboard.class.getName());

    //  Color Palette 
    private static final Color SIDEBAR_BG   = new Color(30, 42, 62);
    private static final Color SIDEBAR_HOVER= new Color(50, 65, 90);
    private static final Color ACCENT       = new Color(66, 135, 245);
    private static final Color CONTENT_BG   = new Color(245, 247, 250);
    private static final Color CARD_BG      = Color.WHITE;
    private static final Color TEXT_DARK    = new Color(30, 42, 62);
    private static final Color TEXT_MUTED   = new Color(120, 130, 150);
    private static final Color SUCCESS      = new Color(39, 174, 96);
    private static final Color WARNING      = new Color(230, 126, 34);
    private static final Color DANGER       = new Color(192, 57, 43);

    //  State 
    private JPanel contentArea;
    private JLabel pageTitleLabel;
    private String currentPage = "overview";
    private Map<String, JButton> navButtons = new LinkedHashMap<>();

    public AdminDashboard() {
        initComponents();
        setLocationRelativeTo(null);
    }

    //  Build UI 
    @SuppressWarnings("unchecked")
    private void initComponents() {
        setTitle("Library System  Admin Dashboard");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1100, 680));
        setPreferredSize(new Dimension(1200, 720));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(CONTENT_BG);

        root.add(buildSidebar(), BorderLayout.WEST);
        root.add(buildMainArea(), BorderLayout.CENTER);

        setContentPane(root);
        pack();

        // Show overview by default
        showPage("overview");
    }

    //  Sidebar 
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        // Logo / title area
        JPanel logoPanel = new JPanel(new BorderLayout());
        logoPanel.setBackground(new Color(20, 30, 50));
        logoPanel.setMaximumSize(new Dimension(220, 70));
        logoPanel.setPreferredSize(new Dimension(220, 70));
        JLabel logoLabel = new JLabel("LibraryAdmin");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setBorder(new EmptyBorder(20, 20, 20, 10));
        logoPanel.add(logoLabel, BorderLayout.CENTER);
        sidebar.add(logoPanel);

        sidebar.add(Box.createVerticalStrut(10));
        addSectionLabel(sidebar, "MAIN MENU");

        addNavButton(sidebar, "overview",        "System Overview");
        addNavButton(sidebar, "users",           "Manage Users");
        addNavButton(sidebar, "library",         "Library Management");
        addNavButton(sidebar, "books",           "Books Management");

        sidebar.add(Box.createVerticalStrut(10));
        addSectionLabel(sidebar, "ANALYTICS");

        addNavButton(sidebar, "reports",         "Access Reports");
        addNavButton(sidebar, "transactions",    "Monitor Transactions");

        sidebar.add(Box.createVerticalGlue());

        // Logout button
        JButton logoutBtn = makeSidebarButton("Log Out");
        logoutBtn.setForeground(new Color(230, 100, 100));
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to log out?", "Log Out",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new LogIn().setVisible(true);
                this.dispose();
            }
        });
        sidebar.add(logoutBtn);
        sidebar.add(Box.createVerticalStrut(10));

        return sidebar;
    }

    private void addSectionLabel(JPanel sidebar, String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lbl.setForeground(new Color(100, 120, 150));
        lbl.setBorder(new EmptyBorder(6, 18, 4, 0));
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setMaximumSize(new Dimension(220, 28));
        sidebar.add(lbl);
    }

    private void addNavButton(JPanel sidebar, String key, String label) {
        JButton btn = makeSidebarButton(label);
        btn.addActionListener(e -> showPage(key));
        navButtons.put(key, btn);
        sidebar.add(btn);
    }

    private JButton makeSidebarButton(String label) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setForeground(new Color(200, 210, 225));
        btn.setBackground(SIDEBAR_BG);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new EmptyBorder(10, 20, 10, 10));
        btn.setMaximumSize(new Dimension(220, 44));
        btn.setPreferredSize(new Dimension(220, 44));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(SIDEBAR_HOVER); }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(btn.getClientProperty("active") == Boolean.TRUE
                    ? ACCENT : SIDEBAR_BG);
            }
        });
        return btn;
    }

    //  Main Area 
    private JPanel buildMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(CONTENT_BG);

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setPreferredSize(new Dimension(0, 60));
        topBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 225, 235)));

        pageTitleLabel = new JLabel("System Overview");
        pageTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        pageTitleLabel.setForeground(TEXT_DARK);
        pageTitleLabel.setBorder(new EmptyBorder(0, 24, 0, 0));
        topBar.add(pageTitleLabel, BorderLayout.WEST);

        JLabel adminInfo = new JLabel("Admin");
        adminInfo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        adminInfo.setForeground(TEXT_MUTED);
        topBar.add(adminInfo, BorderLayout.EAST);

        main.add(topBar, BorderLayout.NORTH);

        contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(CONTENT_BG);
        JScrollPane scrollPane = new JScrollPane(contentArea);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        main.add(scrollPane, BorderLayout.CENTER);

        return main;
    }

    //  Page Router 
    private void showPage(String page) {
        currentPage = page;

        // Update nav highlight
        navButtons.forEach((key, btn) -> {
            boolean active = key.equals(page);
            btn.putClientProperty("active", active);
            btn.setBackground(active ? ACCENT : SIDEBAR_BG);
            btn.setForeground(active ? Color.WHITE : new Color(200, 210, 225));
        });

        contentArea.removeAll();

        switch (page) {
            case "overview":
                pageTitleLabel.setText("System Overview");
                contentArea.add(buildOverviewPage(), BorderLayout.CENTER);
                break;
            case "users":
                pageTitleLabel.setText("Manage Users");
                contentArea.add(buildUsersPage(), BorderLayout.CENTER);
                break;
            case "library":
                pageTitleLabel.setText("Library Management");
                contentArea.add(buildLibraryPage(), BorderLayout.CENTER);
                break;
            case "books":
                pageTitleLabel.setText("Books Management");
                contentArea.add(buildBooksPage(), BorderLayout.CENTER);
                break;
            case "reports":
                pageTitleLabel.setText("Access Reports");
                contentArea.add(buildReportsPage(), BorderLayout.CENTER);
                break;
            case "transactions":
                pageTitleLabel.setText("Monitor Transactions");
                contentArea.add(buildTransactionsPage(), BorderLayout.CENTER);
                break;
        }

        contentArea.revalidate();
        contentArea.repaint();
    }

    // 
    // PAGE: SYSTEM OVERVIEW
    // 
    private JPanel buildOverviewPage() {
        JPanel page = new JPanel();
        page.setBackground(CONTENT_BG);
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));
        page.setBorder(new EmptyBorder(24, 24, 24, 24));

        //  Stat cards row 
        JPanel statsRow = new JPanel(new GridLayout(1, 4, 16, 0));
        statsRow.setBackground(CONTENT_BG);
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        int totalBooks   = BookManager.bookList.size();
        long borrowed    = BookManager.bookList.stream()
                            .filter(b -> b.getStatus().equalsIgnoreCase("Borrowed")).count();
        int totalMembers = UserStored.users.size();
        long activeUsers = UserStored.users.stream()
                            .filter(User::isActive).count();

        statsRow.add(statCard("Total Books",    String.valueOf(totalBooks),   ACCENT));
        statsRow.add(statCard("Currently Out",  String.valueOf(borrowed),     WARNING));
        statsRow.add(statCard("Registered Members", String.valueOf(totalMembers), SUCCESS));
        statsRow.add(statCard("Active Users",   String.valueOf(activeUsers),  new Color(142, 68, 173)));

        page.add(statsRow);
        page.add(Box.createVerticalStrut(24));

        //  Quick actions 
        JLabel qaLabel = sectionHeader("Quick Actions");
        page.add(qaLabel);
        page.add(Box.createVerticalStrut(12));

        JPanel qaRow = new JPanel(new GridLayout(1, 4, 16, 0));
        qaRow.setBackground(CONTENT_BG);
        qaRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));

        qaRow.add(quickActionBtn("Add Book",        () -> showPage("books")));
        qaRow.add(quickActionBtn("Add User",        () -> showPage("users")));
        qaRow.add(quickActionBtn("View Reports",   () -> showPage("reports")));
        qaRow.add(quickActionBtn("Transactions",   () -> showPage("transactions")));

        page.add(qaRow);
        page.add(Box.createVerticalStrut(24));

        //  Recent books table 
        page.add(sectionHeader("Book Inventory Snapshot"));
        page.add(Box.createVerticalStrut(12));

        String[] cols = {"ISBN", "Title", "Author", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Books b : BookManager.bookList) {
            model.addRow(new Object[]{b.getIsbn(), b.getTitle(), b.getAuthor(), b.getStatus()});
        }
        if (model.getRowCount() == 0) {
            model.addRow(new Object[]{"001","Java Basics","John Doe","Available"});
            model.addRow(new Object[]{"002","OOP Guide","Jane Smith","Borrowed"});
            model.addRow(new Object[]{"003","Database Systems","Mark Lee","Available"});
        }

        page.add(styledTablePanel(model));
        page.add(Box.createVerticalGlue());

        return page;
    }

    // 
    // PAGE: MANAGE USERS
    // 
    private JPanel buildUsersPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(CONTENT_BG);
        page.setBorder(new EmptyBorder(24, 24, 24, 24));

        // Table
        String[] cols = {"Full Name", "Username", "Email", "Role", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (User u : UserStored.users) {
            model.addRow(new Object[]{u.getFullName(), u.getUsername(),
                u.getEmail(), u.getRole(), u.getStatus()});
        }
        if (model.getRowCount() == 0) {
            model.addRow(new Object[]{"Alice Reyes","alice","alice@lib.com","User","Active"});
            model.addRow(new Object[]{"Bob Cruz","bob","bob@lib.com","User","Active"});
            model.addRow(new Object[]{"Admin User","admin","admin@lib.com","Admin","Active"});
        }

        JTable table = buildStyledTable(model);

        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        toolbar.setBackground(CONTENT_BG);
        toolbar.setBorder(new EmptyBorder(0, 0, 12, 0));

        JButton addBtn = actionButton("Add User", ACCENT);
        addBtn.addActionListener(e -> showAddUserDialog(model));

        JButton deactivateBtn = actionButton("Deactivate", DANGER);
        deactivateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Select a user first."); return; }
            model.setValueAt("Inactive", row, 4);
            JOptionPane.showMessageDialog(this, "User deactivated.");
        });

        JButton activateBtn = actionButton("Activate", SUCCESS);
        activateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Select a user first."); return; }
            model.setValueAt("Active", row, 4);
            JOptionPane.showMessageDialog(this, "User activated.");
        });

        toolbar.add(addBtn);
        toolbar.add(deactivateBtn);
        toolbar.add(activateBtn);

        page.add(toolbar, BorderLayout.NORTH);
        page.add(new JScrollPane(table), BorderLayout.CENTER);

        return page;
    }

    private void showAddUserDialog(DefaultTableModel model) {
        JDialog dialog = new JDialog(this, "Add New User", true);
        dialog.setSize(380, 320);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        dialog.getContentPane().setBackground(Color.WHITE);

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 12, 6, 12);
        gc.fill = GridBagConstraints.HORIZONTAL;

        JTextField fName = new JTextField(); JTextField fUser = new JTextField();
        JTextField fEmail = new JTextField(); JPasswordField fPass = new JPasswordField();
        JComboBox<String> fRole = new JComboBox<>(new String[]{"User","Admin"});

        String[][] fields = {{"Full Name",""},{"Username",""},{"Email",""},{"Password",""},{"Role",""}};
        JComponent[] inputs = {fName, fUser, fEmail, fPass, fRole};

        for (int i = 0; i < fields.length; i++) {
            gc.gridx = 0; gc.gridy = i; gc.weightx = 0;
            dialog.add(new JLabel(fields[i][0] + ":"), gc);
            gc.gridx = 1; gc.weightx = 1;
            dialog.add(inputs[i], gc);
        }

        JButton save = actionButton("Save", ACCENT);
        save.addActionListener(e -> {
            if (fName.getText().isBlank() || fUser.getText().isBlank()) {
                JOptionPane.showMessageDialog(dialog, "Full name and username are required.");
                return;
            }
            model.addRow(new Object[]{fName.getText(), fUser.getText(),
                fEmail.getText(), fRole.getSelectedItem(), "Active"});
            User newUser = new User(fName.getText(), fUser.getText(), fEmail.getText(),
                new String(fPass.getPassword()), fRole.getSelectedItem().toString());
            UserStored.addUser(newUser);
            dialog.dispose();
        });

        gc.gridx = 1; gc.gridy = 5;
        dialog.add(save, gc);
        dialog.setVisible(true);
    }

    // 
    // PAGE: LIBRARY MANAGEMENT
    // 
    private JPanel buildLibraryPage() {
        JPanel page = new JPanel();
        page.setBackground(CONTENT_BG);
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));
        page.setBorder(new EmptyBorder(24, 24, 24, 24));

        page.add(sectionHeader("Library Management Features"));
        page.add(Box.createVerticalStrut(16));

        String[][] features = {
            {"[B]", "Book Acquisition",    "Acquire new books and add them to the library inventory."},
            {"[C]", "Cataloging",          "Organize and categorize books by genre, author, and subject."},
            {"[M]", "Member Management",   "Register new members and manage membership details."},
            {"[R]", "Book Issue & Return", "Process book borrowing, renewals, and returns."},
            {"[F]", "Fine Management",     "Track overdue books and calculate/collect fines."},
            {"[I]", "Inventory Management","Audit library stock and update availability records."}
        };

        JPanel grid = new JPanel(new GridLayout(0, 2, 16, 16));
        grid.setBackground(CONTENT_BG);
        grid.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        for (String[] f : features) {
            grid.add(featureCard(f[0], f[1], f[2]));
        }

        page.add(grid);
        page.add(Box.createVerticalGlue());

        return page;
    }

    // 
    // PAGE: BOOKS MANAGEMENT
    // 
    private JPanel buildBooksPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(CONTENT_BG);
        page.setBorder(new EmptyBorder(24, 24, 24, 24));

        String[] cols = {"ISBN", "Title", "Author", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        // Load from BookManager (seed if empty)
        if (BookManager.bookList.isEmpty()) {
            BookManager.bookList.add(new Books("001","Java Basics","John Doe","Available"));
            BookManager.bookList.add(new Books("002","OOP Guide","Jane Smith","Available"));
            BookManager.bookList.add(new Books("003","Database Systems","Mark Lee","Available"));
        }
        for (Books b : BookManager.bookList)
            model.addRow(new Object[]{b.getIsbn(), b.getTitle(), b.getAuthor(), b.getStatus()});

        JTable table = buildStyledTable(model);

        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        toolbar.setBackground(CONTENT_BG);
        toolbar.setBorder(new EmptyBorder(0, 0, 12, 0));

        JButton addBtn = actionButton("Add Book", ACCENT);
        addBtn.addActionListener(e -> showAddBookDialog(model));

        JButton removeBtn = actionButton("Remove Book", DANGER);
        removeBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this, "Select a book first."); return; }
            int confirm = JOptionPane.showConfirmDialog(this,
                "Remove \"" + model.getValueAt(row, 1) + "\"?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                BookManager.bookList.remove(row);
                model.removeRow(row);
            }
        });

        JButton stockBtn = actionButton("Stock Update", new Color(100, 80, 200));
        stockBtn.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Total Books: " + BookManager.bookList.size() +
                "\nAvailable: " + BookManager.bookList.stream()
                    .filter(b -> b.getStatus().equalsIgnoreCase("Available")).count() +
                "\nBorrowed: " + BookManager.bookList.stream()
                    .filter(b -> b.getStatus().equalsIgnoreCase("Borrowed")).count(),
                "Stock Summary", JOptionPane.INFORMATION_MESSAGE));

        toolbar.add(addBtn); toolbar.add(removeBtn); toolbar.add(stockBtn);

        page.add(toolbar, BorderLayout.NORTH);
        page.add(new JScrollPane(table), BorderLayout.CENTER);

        return page;
    }

    private void showAddBookDialog(DefaultTableModel model) {
        JDialog dialog = new JDialog(this, "Add New Book", true);
        dialog.setSize(360, 240);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new GridBagLayout());
        dialog.getContentPane().setBackground(Color.WHITE);

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 12, 6, 12);
        gc.fill = GridBagConstraints.HORIZONTAL;

        JTextField fIsbn = new JTextField(); JTextField fTitle = new JTextField();
        JTextField fAuthor = new JTextField();
        JComboBox<String> fStatus = new JComboBox<>(new String[]{"Available","Borrowed","Reserved"});

        String[] labels = {"ISBN:","Title:","Author:","Status:"};
        JComponent[] inputs = {fIsbn, fTitle, fAuthor, fStatus};

        for (int i = 0; i < labels.length; i++) {
            gc.gridx = 0; gc.gridy = i; gc.weightx = 0;
            dialog.add(new JLabel(labels[i]), gc);
            gc.gridx = 1; gc.weightx = 1;
            dialog.add(inputs[i], gc);
        }

        JButton save = actionButton("Save", ACCENT);
        save.addActionListener(e -> {
            if (fIsbn.getText().isBlank() || fTitle.getText().isBlank()) {
                JOptionPane.showMessageDialog(dialog, "ISBN and Title are required.");
                return;
            }
            String status = fStatus.getSelectedItem().toString();
            Books newBook = new Books(fIsbn.getText(), fTitle.getText(), fAuthor.getText(), status);
            BookManager.bookList.add(newBook);
            model.addRow(new Object[]{newBook.getIsbn(), newBook.getTitle(),
                newBook.getAuthor(), newBook.getStatus()});
            dialog.dispose();
        });

        gc.gridx = 1; gc.gridy = 4;
        dialog.add(save, gc);
        dialog.setVisible(true);
    }

    // 
    // PAGE: ACCESS REPORTS
    // 
    private JPanel buildReportsPage() {
        JPanel page = new JPanel();
        page.setBackground(CONTENT_BG);
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));
        page.setBorder(new EmptyBorder(24, 24, 24, 24));

        page.add(sectionHeader("System Reports"));
        page.add(Box.createVerticalStrut(16));

        // Summary cards
        JPanel summaryRow = new JPanel(new GridLayout(1, 3, 16, 0));
        summaryRow.setBackground(CONTENT_BG);
        summaryRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        long borrowed = BookManager.bookList.stream()
            .filter(b -> b.getStatus().equalsIgnoreCase("Borrowed")).count();
        long available = BookManager.bookList.stream()
            .filter(b -> b.getStatus().equalsIgnoreCase("Available")).count();

        summaryRow.add(statCard("Books Borrowed",  String.valueOf(borrowed),  WARNING));
        summaryRow.add(statCard("Books Available", String.valueOf(available), SUCCESS));
        summaryRow.add(statCard("Total Members",   String.valueOf(UserStored.users.size()), ACCENT));

        page.add(summaryRow);
        page.add(Box.createVerticalStrut(24));

        // Reports table
        page.add(sectionHeader("Borrow Report"));
        page.add(Box.createVerticalStrut(12));

        String[] cols = {"ISBN", "Title", "Author", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Books b : BookManager.bookList) {
            if (b.getStatus().equalsIgnoreCase("Borrowed"))
                model.addRow(new Object[]{b.getIsbn(), b.getTitle(), b.getAuthor(), b.getStatus()});
        }
        if (model.getRowCount() == 0)
            model.addRow(new Object[]{"", "No borrowed books at the moment", "", ""});

        page.add(styledTablePanel(model));
        page.add(Box.createVerticalGlue());

        return page;
    }

    // 
    // PAGE: MONITOR TRANSACTIONS
    // 
    private JPanel buildTransactionsPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(CONTENT_BG);
        page.setBorder(new EmptyBorder(24, 24, 24, 24));

        String[] cols = {"#", "Member", "Book Title", "ISBN", "Action", "Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        // Populate from BookManager (simulate transactions from status)
        int txn = 1;
        for (Books b : BookManager.bookList) {
            String action = b.getStatus().equalsIgnoreCase("Borrowed") ? "Borrowed" : "Returned";
            model.addRow(new Object[]{txn++, "Member", b.getTitle(), b.getIsbn(),
                action, new java.util.Date().toString().substring(0, 10)});
        }
        if (model.getRowCount() == 0) {
            model.addRow(new Object[]{"1","alice","Java Basics","001","Borrowed","2025-01-10"});
            model.addRow(new Object[]{"2","bob","OOP Guide","002","Returned","2025-01-11"});
            model.addRow(new Object[]{"3","alice","Database Systems","003","Borrowed","2025-01-12"});
        }

        JTable table = buildStyledTable(model);

        // Color-code rows based on action
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                if (!sel) {
                    String action = (String) model.getValueAt(row, 4);
                    if ("Borrowed".equals(action)) c.setBackground(new Color(255, 243, 224));
                    else c.setBackground(new Color(232, 245, 233));
                }
                return c;
            }
        });

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        toolbar.setBackground(CONTENT_BG);
        toolbar.setBorder(new EmptyBorder(0, 0, 12, 0));
        JButton refreshBtn = actionButton("Refresh", ACCENT);
        refreshBtn.addActionListener(e -> showPage("transactions"));
        toolbar.add(refreshBtn);

        JLabel legend = new JLabel("  Borrowed = Yellow   Returned = Green");
        legend.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        legend.setForeground(TEXT_MUTED);
        toolbar.add(legend);

        page.add(toolbar, BorderLayout.NORTH);
        page.add(new JScrollPane(table), BorderLayout.CENTER);

        return page;
    }

    // 
    // HELPERS: UI component builders
    // 
    private JPanel statCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(230, 235, 245), 1, true),
            new EmptyBorder(18, 20, 18, 20)));

        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 34));
        val.setForeground(color);

        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(TEXT_MUTED);

        JPanel left = new JPanel(new BorderLayout(0, 4));
        left.setBackground(CARD_BG);
        left.add(val, BorderLayout.CENTER);
        left.add(lbl, BorderLayout.SOUTH);

        // Color strip on left
        JPanel strip = new JPanel();
        strip.setBackground(color);
        strip.setPreferredSize(new Dimension(5, 0));
        strip.setBorder(new EmptyBorder(0, 0, 0, 12));

        card.add(strip, BorderLayout.WEST);
        card.add(left, BorderLayout.CENTER);
        return card;
    }

    private JButton quickActionBtn(String label, Runnable action) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(TEXT_DARK);
        btn.setBackground(CARD_BG);
        btn.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 225, 240), 1, true),
            new EmptyBorder(12, 12, 12, 12)));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> action.run());
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(235, 240, 255)); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(CARD_BG); }
        });
        return btn;
    }

    private JPanel featureCard(String icon, String title, String desc) {
        JPanel card = new JPanel(new BorderLayout(12, 0));
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(230, 235, 245), 1, true),
            new EmptyBorder(18, 20, 18, 20)));

        JLabel iconLbl = new JLabel(icon);
        iconLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        iconLbl.setVerticalAlignment(SwingConstants.TOP);
        iconLbl.setPreferredSize(new Dimension(44, 44));

        JPanel textPanel = new JPanel(new BorderLayout(0, 4));
        textPanel.setBackground(CARD_BG);

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLbl.setForeground(TEXT_DARK);

        JLabel descLbl = new JLabel("<html><body>" + desc + "</body></html>");
        descLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLbl.setForeground(TEXT_MUTED);

        textPanel.add(titleLbl, BorderLayout.NORTH);
        textPanel.add(descLbl, BorderLayout.CENTER);

        card.add(iconLbl, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);
        return card;
    }

    private JLabel sectionHeader(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(TEXT_DARK);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    private JTable buildStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(34);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(235, 240, 248));
        table.setSelectionBackground(new Color(210, 225, 255));
        table.setSelectionForeground(TEXT_DARK);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(245, 247, 252));
        table.getTableHeader().setForeground(TEXT_MUTED);
        table.getTableHeader().setBorder(new MatteBorder(0, 0, 1, 0, new Color(220, 225, 235)));
        return table;
    }

    private JScrollPane styledTablePanel(DefaultTableModel model) {
        JTable table = buildStyledTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(new LineBorder(new Color(220, 225, 235), 1, true));
        sp.setAlignmentX(Component.LEFT_ALIGNMENT);
        sp.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));
        return sp;
    }

    private JButton actionButton(String label, Color color) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    //  Entry point 
    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new AdminDashboard().setVisible(true));
    }
}