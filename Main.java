import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Main {
    private static final Color NAVY = new Color(24, 44, 74);
    private static final Color BLUE = new Color(47, 81, 130);
    private static final Color PAPER = new Color(243, 246, 249);
    private static final Color MUTED = new Color(79, 97, 118);
    private static final Color WHITE = Color.WHITE;
    private static final DateTimeFormatter DATE =
            DateTimeFormatter.ofPattern("EEE, d MMM yyyy", Locale.ENGLISH);
    private static final String[] SECTIONS = {
        "Dashboard", "Upcoming events", "Event registration", "View registrations"
    };

    private final ArrayList<Event> events = new ArrayList<>();
    private final ArrayList<Student> registrations = new ArrayList<>();

    // JFrame is the desktop window. CardLayout switches the visible JPanel.
    private final JFrame frame =
            new JFrame("CampusConnect – College Event Management System");
    private final CardLayout cards = new CardLayout();
    private final JPanel pages = new JPanel(cards);
    private final JButton[] navigation = new JButton[SECTIONS.length];
    private final JLabel registrationCount = label("0", 36, true, NAVY);

    // JTextField accepts text. JComboBox provides a fixed set of choices.
    private final JTextField nameField = new JTextField();
    private final JTextField idField = new JTextField();
    private final JComboBox<String> branchBox = new JComboBox<>(new String[]{
        "Select branch", "CSE", "ISE", "ECE", "EEE", "Mechanical", "Civil", "Other"
    });
    private final JComboBox<String> semesterBox = new JComboBox<>(new String[]{
        "Select semester", "1", "2", "3", "4", "5", "6", "7", "8"
    });
    private final JComboBox<Event> eventBox = new JComboBox<>();

    private final String[] columns = {
        "Student name", "USN / Student ID", "Branch", "Semester", "Event name"
    };
    private final DefaultTableModel rows = new DefaultTableModel(columns, 0) {
        @Override
        public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(rows);

    public static void main(String[] args) {
        // Construct Swing components on the event dispatch thread.
        SwingUtilities.invokeLater(() -> new Main().open());
    }

    private void open() {
        LocalDate today = LocalDate.now();
        events.add(new Event("Hackathon", today.plusDays(7), "Innovation Lab"));
        events.add(new Event("Coding Competition", today.plusDays(10), "Computer Centre"));
        events.add(new Event("Technical Workshop", today.plusDays(14), "Seminar Hall"));
        events.add(new Event("Cultural Fest", today.plusDays(21), "Open-air Theatre"));
        events.add(new Event("Sports Competition", today.plusDays(28), "Sports Complex"));

        for (Event event : events) {
            eventBox.addItem(event);
        }
        clearForm();

        // BorderLayout keeps the sidebar on the left as the window resizes.
        frame.setLayout(new BorderLayout());
        frame.add(sidebar(), BorderLayout.WEST);

        JPanel header = surface(WHITE, 16);
        header.add(label("CampusConnect  /  College Event Management System", 15, true, NAVY));
        JPanel mainArea = new JPanel(new BorderLayout());
        mainArea.add(header, BorderLayout.NORTH);
        mainArea.add(pages, BorderLayout.CENTER);
        frame.add(mainArea, BorderLayout.CENTER);

        pages.add(dashboard(), SECTIONS[0]);
        pages.add(eventList(), SECTIONS[1]);
        pages.add(registrationForm(), SECTIONS[2]);
        pages.add(registrationList(), SECTIONS[3]);
        navigate(0);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(880, 560));
        frame.setSize(1080, 740);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel sidebar() {
        JPanel side = surface(NAVY, 16);
        JPanel menu = new JPanel(new GridLayout(0, 1, 0, 8));
        menu.setOpaque(false);
        menu.add(label("CampusConnect", 21, true, WHITE));

        for (int i = 0; i < SECTIONS.length; i++) {
            final int section = i;
            navigation[i] = button(SECTIONS[i], e -> navigate(section));
            navigation[i].setHorizontalAlignment(SwingConstants.LEFT);
            menu.add(navigation[i]);
        }
        side.add(menu, BorderLayout.NORTH);
        return side;
    }

    private void navigate(int section) {
        cards.show(pages, SECTIONS[section]);
        for (int i = 0; i < navigation.length; i++) {
            navigation[i].setBackground(i == section ? BLUE : NAVY);
        }
    }

    // A JPanel groups the heading and content of each section.
    private JPanel page(String title, String subtitle) {
        JPanel panel = surface(PAPER, 24);
        JPanel heading = new JPanel(new GridLayout(2, 1));
        heading.setOpaque(false);
        heading.add(label(title, 30, true, NAVY));
        heading.add(label(subtitle, 15, false, MUTED));
        panel.add(heading, BorderLayout.NORTH);
        return panel;
    }

    private JPanel dashboard() {
        JPanel panel = page("Welcome to CampusConnect",
                "Explore upcoming events and manage your registrations.");

        JPanel summary = new JPanel(new GridLayout(1, 2, 16, 0));
        summary.setOpaque(false);
        summary.add(stat("Upcoming events",
                label(String.valueOf(events.size()), 36, true, NAVY),
                button("Browse events", e -> navigate(1))));
        summary.add(stat("Total registrations", registrationCount,
                button("View registrations", e -> navigate(3))));

        JPanel next = surface(WHITE, 20);
        next.add(label("Next on campus", 18, true, NAVY), BorderLayout.NORTH);
        next.add(eventRow(events.get(0)), BorderLayout.CENTER);

        JPanel content = surface(PAPER, 0);
        content.add(summary, BorderLayout.NORTH);
        content.add(next, BorderLayout.CENTER);
        JPanel top = surface(PAPER, 0);
        top.add(content, BorderLayout.NORTH);
        panel.add(top, BorderLayout.CENTER);
        return panel;
    }

    private JPanel stat(String title, JLabel count, JButton action) {
        JPanel card = surface(WHITE, 20);
        card.add(label(title, 16, true, MUTED), BorderLayout.NORTH);
        card.add(count, BorderLayout.CENTER);
        card.add(actions(action), BorderLayout.SOUTH);
        return card;
    }

    private JPanel eventList() {
        JPanel panel = page("Upcoming events", "Choose an event to start your registration.");
        JPanel list = new JPanel(new GridLayout(0, 1, 0, 10));
        list.setBackground(PAPER);

        for (Event event : events) {
            JPanel card = surface(WHITE, 16);
            card.add(eventRow(event));
            list.add(card);
        }
        JPanel top = surface(PAPER, 0);
        top.add(list, BorderLayout.NORTH);

        // JScrollPane keeps all five events reachable in shorter windows.
        JScrollPane scroll = new JScrollPane(top);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scroll);
        return panel;
    }

    private JPanel eventRow(Event event) {
        JPanel row = surface(WHITE, 0);
        JPanel details = new JPanel(new GridLayout(2, 1, 0, 5));
        details.setOpaque(false);
        details.add(label(event.getName(), 20, true, NAVY));
        details.add(label(event.getDate().format(DATE) + "   |   " + event.getVenue(),
                14, false, MUTED));
        row.add(details, BorderLayout.CENTER);

        row.add(actions(button("Register", e -> {
            eventBox.setSelectedItem(event);
            navigate(2);
            nameField.requestFocusInWindow();
        })), BorderLayout.EAST);
        return row;
    }

    private JPanel registrationForm() {
        JPanel panel = page("Event registration",
                "Enter your student details and choose an event. All fields are required.");

        // GridLayout aligns the five labels and inputs into two columns.
        JPanel fields = new JPanel(new GridLayout(5, 2, 16, 12));
        fields.setOpaque(false);
        addField(fields, "Student name", nameField);
        addField(fields, "USN / Student ID", idField);
        addField(fields, "Branch", branchBox);
        addField(fields, "Semester", semesterBox);
        addField(fields, "Event selection", eventBox);

        JPanel form = surface(WHITE, 22);
        form.add(fields);
        form.add(actions(button("Submit", e -> submit()),
                button("Clear", e -> clearForm())), BorderLayout.SOUTH);

        JPanel top = surface(PAPER, 0);
        top.add(form, BorderLayout.NORTH);
        panel.add(top);
        return panel;
    }

    private void addField(JPanel fields, String title, JComponent input) {
        JLabel caption = label(title, 15, true, NAVY);
        caption.setLabelFor(input);
        input.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        input.setPreferredSize(new Dimension(160, 34));
        fields.add(caption);
        fields.add(input);
    }

    private void clearForm() {
        nameField.setText("");
        idField.setText("");
        branchBox.setSelectedIndex(0);
        semesterBox.setSelectedIndex(0);
        eventBox.setSelectedIndex(-1);
    }

    private void submit() {
        String name = nameField.getText().trim();
        String id = idField.getText().trim();
        Event event = (Event) eventBox.getSelectedItem();

        if (name.isEmpty() || id.isEmpty() || branchBox.getSelectedIndex() == 0
                || semesterBox.getSelectedIndex() == 0 || event == null) {
            warn("Enter your name and student ID, then select a branch, semester and event.");
            return;
        }

        for (Student student : registrations) {
            if (student.getStudentId().equalsIgnoreCase(id)
                    && student.getEvent().equals(event)) {
                warn("This student ID is already registered for " + event.getName() + ".");
                return;
            }
        }

        registrations.add(new Student(name, id, (String) branchBox.getSelectedItem(),
                (String) semesterBox.getSelectedItem(), event));
        refreshRegistrations();

        // JOptionPane displays confirmation and waits for the user to dismiss it.
        JOptionPane.showMessageDialog(frame, "Registration confirmed for " + event.getName() + ".",
                "Registration complete", JOptionPane.INFORMATION_MESSAGE);
        clearForm();
        navigate(3);
    }

    private JPanel registrationList() {
        JPanel panel = page("View registrations",
                "Select a student's row to cancel their registration.");

        // JTable displays the read-only model inside a scrollable viewport.
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(32);
        table.setFillsViewportHeight(true);
        table.setBackground(WHITE);
        table.setShowVerticalLines(false);
        table.setGridColor(PAPER);
        table.getTableHeader().setReorderingAllowed(false);
        table.getColumnModel().getColumn(4).setPreferredWidth(170);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(actions(button("Cancel registration", e -> cancel())), BorderLayout.SOUTH);
        return panel;
    }

    private void cancel() {
        int row = table.getSelectedRow();
        if (row < 0) {
            warn("Select a registration in the table first.");
            return;
        }

        Student student = registrations.get(row);
        int answer = JOptionPane.showConfirmDialog(frame,
                "Cancel the registration for " + student.getName() + " (" + student.getStudentId()
                        + ") in " + student.getEvent().getName() + "?",
                "Cancel registration", JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {
            registrations.remove(row);
            refreshRegistrations();
        }
    }

    // Read the same ArrayList to update both the table and the dashboard.
    private void refreshRegistrations() {
        rows.setRowCount(0);
        for (Student student : registrations) {
            rows.addRow(new Object[]{
                student.getName(), student.getStudentId(), student.getBranch(),
                student.getSemester(), student.getEvent().getName()
            });
        }
        registrationCount.setText(String.valueOf(registrations.size()));
    }

    private void warn(String message) {
        JOptionPane.showMessageDialog(frame, message, "Check registration",
                JOptionPane.WARNING_MESSAGE);
    }

    private static JPanel surface(Color color, int padding) {
        JPanel panel = new JPanel(new BorderLayout(12, 14));
        panel.setBackground(color);
        panel.setBorder(BorderFactory.createEmptyBorder(padding, padding, padding, padding));
        return panel;
    }

    // JLabel displays headings, captions and dashboard numbers.
    private static JLabel label(String text, int size, boolean bold, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, bold ? Font.BOLD : Font.PLAIN, size));
        label.setForeground(color);
        return label;
    }

    // Each JButton receives an ActionListener describing what a click should do.
    private static JButton button(String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.setBackground(BLUE);
        button.setForeground(WHITE);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(listener);
        return button;
    }

    // FlowLayout arranges action buttons side by side at their preferred sizes.
    private static JPanel actions(JButton... buttons) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        row.setOpaque(false);
        for (JButton button : buttons) {
            row.add(button);
        }
        return row;
    }
}