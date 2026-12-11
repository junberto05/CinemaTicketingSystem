import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class Main extends JFrame {

    Color navy = new Color(20, 35, 65);
    Color blue = new Color(35, 105, 190);
    Color background = new Color(240, 244, 250);
    Color white = Color.WHITE;

    ArrayList<String[]> bookings = new ArrayList<>();
    ArrayList<String[]> customers = new ArrayList<>();

    String[] movies = {
        "Moana (2016)",
        "Moana 2 (2024)",
        "Sonic the Hedgehog",
        "The Super Mario Bros. Movie"
    };

    double[] prices = {250, 280, 230, 250};

    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);

    JLabel movieCount;
    JLabel ticketCount;
    JLabel customerCount;
    JLabel revenueCount;

    DefaultTableModel bookingModel;
    DefaultTableModel customerModel;

    int totalTickets = 0;
    double totalRevenue = 0;

    public Main() {

        setTitle("CINESTAR - Cinema Ticketing System");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        mainPanel.add(loginPanel(), "LOGIN");
        mainPanel.add(dashboardPanel(), "DASHBOARD");
        mainPanel.add(moviePanel(), "MOVIES");
        mainPanel.add(ticketPanel(), "TICKETS");
        mainPanel.add(customerPanel(), "CUSTOMERS");
        mainPanel.add(bookingPanel(), "BOOKINGS");
        mainPanel.add(reportPanel(), "REPORTS");

        add(mainPanel);
        cardLayout.show(mainPanel, "LOGIN");
    }


    JPanel loginPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(navy);

        JPanel box = new JPanel(null);
        box.setPreferredSize(new Dimension(430, 370));
        box.setBackground(white);
        box.setBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 225))
        );

        JLabel title = new JLabel("CINESTAR");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(navy);
        title.setBounds(110, 30, 250, 45);
        box.add(title);

        JLabel subtitle = new JLabel("CINEMA MANAGEMENT SYSTEM");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(105, 75, 250, 25);
        box.add(subtitle);

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(45, 125, 150, 25);
        box.add(userLabel);

        JTextField username = new JTextField();
        username.setBounds(45, 150, 335, 35);
        box.add(username);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(45, 200, 150, 25);
        box.add(passLabel);

        JPasswordField password = new JPasswordField();
        password.setBounds(45, 225, 335, 35);
        box.add(password);

        JButton login = new JButton("LOGIN");
        login.setBounds(45, 285, 335, 40);
        login.setBackground(blue);
        login.setForeground(white);
        login.setFocusPainted(false);
        box.add(login);

        login.addActionListener(e -> {

            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {

                JOptionPane.showMessageDialog(
                    this, "Welcome Administrator!"
                );

                cardLayout.show(mainPanel, "DASHBOARD");
                updateDashboard();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        password.addActionListener(e -> login.doClick());

        panel.add(box);
        return panel;
    }


    JPanel dashboardPanel() {

        JPanel panel = new JPanel(null);
        panel.setBackground(background);

        JPanel header = new JPanel(null);
        header.setBounds(0, 0, 1000, 90);
        header.setBackground(navy);
        panel.add(header);

        JLabel title = new JLabel("CINESTAR DASHBOARD");
        title.setForeground(white);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setBounds(30, 20, 400, 40);
        header.add(title);

        JButton logout = new JButton("LOGOUT");
        logout.setBounds(850, 25, 110, 35);
        header.add(logout);

        logout.addActionListener(e -> {
            cardLayout.show(mainPanel, "LOGIN");
        });


        movieCount = new JLabel("4");
        ticketCount = new JLabel("0");
        customerCount = new JLabel("0");
        revenueCount = new JLabel("PHP 0.00");

        addStat(panel, "ACTIVE MOVIES", movieCount, 30, blue);
        addStat(panel, "TICKETS SOLD", ticketCount, 265,
                new Color(25, 145, 95));
        addStat(panel, "CUSTOMERS", customerCount, 500,
                new Color(130, 80, 190));
        addStat(panel, "TOTAL REVENUE", revenueCount, 735,
                new Color(220, 125, 35));

        JLabel menuTitle = new JLabel("MANAGEMENT MENU");
        menuTitle.setFont(new Font("Arial", Font.BOLD, 20));
        menuTitle.setBounds(40, 330, 300, 35);
        panel.add(menuTitle);

        addMenuButton(panel, "MOVIE MANAGEMENT",
                40, 385, "MOVIES");

        addMenuButton(panel, "TICKET BOOKING",
                275, 385, "TICKETS");

        addMenuButton(panel, "CUSTOMERS",
                510, 385, "CUSTOMERS");

        addMenuButton(panel, "BOOKINGS",
                745, 385, "BOOKINGS");

        addMenuButton(panel, "TICKET TYPES",
                510, 470, "REPORTS");

        JLabel footer = new JLabel(
            "CINESTAR CINEMA MANAGEMENT SYSTEM"
        );
        footer.setForeground(Color.GRAY);
        footer.setBounds(350, 570, 400, 25);
        panel.add(footer);

        return panel;
    }

    void addStat(JPanel panel, String label,
                 JLabel value, int x, Color color) {

        JPanel card = new JPanel(null);
        card.setBounds(x, 125, 210, 150);
        card.setBackground(white);
        card.setBorder(
            BorderFactory.createLineBorder(new Color(210, 215, 225))
        );

        JLabel heading = new JLabel(label);
        heading.setFont(new Font("Arial", Font.BOLD, 13));
        heading.setForeground(Color.DARK_GRAY);
        heading.setBounds(15, 20, 190, 25);
        card.add(heading);

        value.setFont(new Font("Arial", Font.BOLD, 27));
        value.setForeground(color);
        value.setBounds(15, 65, 190, 45);
        card.add(value);

        panel.add(card);
    }

    void addMenuButton(JPanel panel, String name,
                       int x, int y, String destination) {

        JButton button = new JButton(name);
        button.setBounds(x, y, 210, 55);
        button.setBackground(white);
        button.setForeground(navy);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);

        button.addActionListener(e -> {
            refreshTables();
            cardLayout.show(mainPanel, destination);
        });

        panel.add(button);
    }

    void updateDashboard() {

        movieCount.setText("4");
        ticketCount.setText("" + totalTickets);
        customerCount.setText("" + customers.size());

        revenueCount.setText(
            String.format("PHP %.2f", totalRevenue)
        );
    }

    JPanel createPage(String title) {

        JPanel panel = new JPanel(null);
        panel.setBackground(background);

        JPanel header = new JPanel(null);
        header.setBackground(navy);
        header.setBounds(0, 0, 1000, 80);
        panel.add(header);

        JLabel heading = new JLabel(title);
        heading.setForeground(white);
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setBounds(30, 20, 600, 40);
        header.add(heading);

        JButton back = new JButton("DASHBOARD");
        back.setBounds(825, 22, 140, 35);
        header.add(back);

        back.addActionListener(e -> {
            updateDashboard();
            cardLayout.show(mainPanel, "DASHBOARD");
        });

        return panel;
    }


    JPanel moviePanel() {

        JPanel panel = createPage("MOVIE MANAGEMENT");

        JLabel info = new JLabel("AVAILABLE MOVIES");
        info.setFont(new Font("Arial", Font.BOLD, 19));
        info.setBounds(40, 115, 300, 35);
        panel.add(info);

        String[] columns = {
            "Movie ID", "Movie Title", "Ticket Price"
        };

        DefaultTableModel model =
            new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        table.setRowHeight(35);

        for (int i = 0; i < movies.length; i++) {
            model.addRow(new Object[]{
                "MOV-00" + (i + 1),
                movies[i],
                String.format("PHP %.2f", prices[i])
            });
        }

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(40, 165, 900, 250);
        panel.add(scroll);

        JLabel note = new JLabel(
            "Four movies are currently available for ticket booking."
        );
        note.setBounds(40, 440, 600, 30);
        panel.add(note);

        return panel;
    }


    JPanel ticketPanel() {

        JPanel panel = createPage("BOOK A CINEMA TICKET");

        JLabel customerLabel = new JLabel("Customer Name:");
        customerLabel.setBounds(60, 125, 150, 30);
        panel.add(customerLabel);

        JTextField customerField = new JTextField();
        customerField.setBounds(220, 125, 350, 35);
        panel.add(customerField);

        JLabel movieLabel = new JLabel("Select Movie:");
        movieLabel.setBounds(60, 185, 150, 30);
        panel.add(movieLabel);

        JComboBox<String> movieBox =
            new JComboBox<>(movies);

        movieBox.setBounds(220, 185, 350, 35);
        panel.add(movieBox);

        JLabel priceLabel = new JLabel("Ticket Price: PHP 250.00");
        priceLabel.setBounds(220, 225, 350, 25);
        priceLabel.setForeground(blue);
        panel.add(priceLabel);

        movieBox.addActionListener(e -> {
            int index = movieBox.getSelectedIndex();

            priceLabel.setText(
                String.format("Ticket Price: PHP %.2f",
                prices[index])
            );
        });

        JLabel scheduleLabel = new JLabel("Movie Schedule:");
        scheduleLabel.setBounds(60, 275, 150, 30);
        panel.add(scheduleLabel);

        String[] schedules = {
            "10:00 AM",
            "1:00 PM",
            "4:00 PM",
            "7:00 PM"
        };

        JComboBox<String> scheduleBox =
            new JComboBox<>(schedules);

        scheduleBox.setBounds(220, 275, 350, 35);
        panel.add(scheduleBox);

        JLabel quantityLabel = new JLabel("Number of Tickets:");
        quantityLabel.setBounds(60, 335, 150, 30);
        panel.add(quantityLabel);

        JTextField quantityField = new JTextField();
        quantityField.setBounds(220, 335, 350, 35);
        panel.add(quantityField);

        JLabel totalLabel = new JLabel("TOTAL: PHP 0.00");
        totalLabel.setBounds(220, 390, 350, 35);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        totalLabel.setForeground(new Color(25, 145, 95));
        panel.add(totalLabel);

        JButton calculate = new JButton("CALCULATE");
        calculate.setBounds(220, 450, 160, 40);
        panel.add(calculate);

        JButton book = new JButton("CONFIRM BOOKING");
        book.setBounds(400, 450, 180, 40);
        book.setBackground(blue);
        book.setForeground(white);
        panel.add(book);

        calculate.addActionListener(e -> {

            try {
                int quantity = Integer.parseInt(
                    quantityField.getText()
                );

                if (quantity <= 0) {
                    throw new NumberFormatException();
                }

                double total =
                    prices[movieBox.getSelectedIndex()] * quantity;

                totalLabel.setText(
                    String.format("TOTAL: PHP %.2f", total)
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid ticket quantity!"
                );
            }
        });

        book.addActionListener(e -> {

            String name = customerField.getText().trim();

            try {
                int quantity = Integer.parseInt(
                    quantityField.getText()
                );

                if (name.isEmpty() || quantity <= 0) {
                    JOptionPane.showMessageDialog(
                        this, "Complete all fields correctly!"
                    );
                    return;
                }

                int index = movieBox.getSelectedIndex();

                double total = prices[index] * quantity;

                String movie = movies[index];
                String schedule =
                    scheduleBox.getSelectedItem().toString();

                boolean exists = false;

                for (String[] c : customers) {
                    if (c[0].equalsIgnoreCase(name)) {
                        exists = true;
                        break;
                    }
                }

                if (!exists) {
                    customers.add(new String[]{name});
                }

                bookings.add(new String[]{
                    "BK-" + (bookings.size() + 1),
                    name,
                    movie,
                    schedule,
                    "" + quantity,
                    String.format("PHP %.2f", total)
                });

                totalTickets += quantity;
                totalRevenue += total;

                refreshTables();
                updateDashboard();

                JOptionPane.showMessageDialog(
                    this,
                    "BOOKING SUCCESSFUL!\n\n" +
                    "Customer: " + name +
                    "\nMovie: " + movie +
                    "\nSchedule: " + schedule +
                    "\nTickets: " + quantity +
                    "\nTotal: PHP " +
                    String.format("%.2f", total)
                );

                customerField.setText("");
                quantityField.setText("");
                movieBox.setSelectedIndex(0);
                scheduleBox.setSelectedIndex(0);
                totalLabel.setText("TOTAL: PHP 0.00");
                priceLabel.setText("Ticket Price: PHP 250.00");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid number of tickets!"
                );
            }
        });

        return panel;
    }


    JPanel customerPanel() {

        JPanel panel = createPage("CUSTOMER MANAGEMENT");

        JLabel title = new JLabel("REGISTERED CUSTOMERS");
        title.setFont(new Font("Arial", Font.BOLD, 19));
        title.setBounds(40, 115, 350, 35);
        panel.add(title);

        String[] columns = {
            "Customer ID", "Customer Name"
        };

        customerModel = new DefaultTableModel(columns, 0);

        JTable table = new JTable(customerModel);
        table.setRowHeight(35);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(40, 165, 900, 350);
        panel.add(scroll);

        JButton refresh = new JButton("REFRESH");
        refresh.setBounds(40, 535, 130, 35);
        panel.add(refresh);

        refresh.addActionListener(e -> refreshTables());

        return panel;
    }

    JPanel bookingPanel() {

        JPanel panel = createPage("BOOKING MANAGEMENT");

        JLabel title = new JLabel("ALL CINEMA BOOKINGS");
        title.setFont(new Font("Arial", Font.BOLD, 19));
        title.setBounds(40, 115, 350, 35);
        panel.add(title);

        String[] columns = {
            "Booking ID",
            "Customer",
            "Movie",
            "Schedule",
            "Tickets",
            "Total Payment"
        };

        bookingModel = new DefaultTableModel(columns, 0);

        JTable table = new JTable(bookingModel);
        table.setRowHeight(35);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(30, 165, 930, 350);
        panel.add(scroll);

        JButton refresh = new JButton("REFRESH");
        refresh.setBounds(40, 535, 130, 35);
        panel.add(refresh);

        refresh.addActionListener(e -> refreshTables());

        return panel;
    }

    JPanel reportPanel() {

        JPanel panel = createPage("CINEMA SALES REPORT");

        JLabel heading = new JLabel("SALES SUMMARY");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setBounds(50, 120, 400, 40);
        panel.add(heading);

        JLabel tickets = new JLabel();
        tickets.setBounds(70, 200, 400, 40);
        tickets.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(tickets);

        JLabel customersLabel = new JLabel();
        customersLabel.setBounds(70, 260, 400, 40);
        customersLabel.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(customersLabel);

        JLabel revenue = new JLabel();
        revenue.setBounds(70, 320, 500, 40);
        revenue.setFont(new Font("Arial", Font.BOLD, 22));
        revenue.setForeground(new Color(25, 145, 95));
        panel.add(revenue);

        JButton refresh = new JButton("GENERATE REPORT");
        refresh.setBounds(70, 400, 200, 45);
        panel.add(refresh);

        refresh.addActionListener(e -> {

            tickets.setText("Total Tickets Sold: " + totalTickets);

            customersLabel.setText(
                "Total Customers: " + customers.size()
            );

            revenue.setText(
                String.format("Total Revenue: PHP %.2f",
                totalRevenue)
            );

        });

        return panel;
    }


    void refreshTables() {

        if (customerModel != null) {
            Object[][] rows = new Object[customers.size()][2];

            for (int i = 0; i < customers.size(); i++) {
                rows[i][0] = "CUS-00" + (i + 1);
                rows[i][1] = customers.get(i)[0];
            }

            customerModel.setDataVector(
                rows,
                new Object[]{"Customer ID", "Customer Name"}
            );
        }

        if (bookingModel != null) {
            Object[][] rows = new Object[bookings.size()][6];

            for (int i = 0; i < bookings.size(); i++) {
                rows[i] = bookings.get(i);
            }

            bookingModel.setDataVector(
                rows,
                new Object[]{
                    "Booking ID", "Customer", "Movie", "Schedule",
                    "Tickets", "Total Payment"
                }
            );
        }
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                e.printStackTrace();
            }

            new Main().setVisible(true);

        });
    }
}
