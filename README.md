# CampusConnect – College Event Management System

CampusConnect is a Java Swing desktop mini-project for browsing five college events,
registering students, and cancelling registrations during a session.

## Problem statement

Students need one place to find an event's date and venue, register, and check their
entry. The application also needs to catch accidental duplicate registrations.

## Objectives

- Build a resizable desktop interface from standard Swing components.
- Represent events and registrations with Java classes.
- Practise input validation, button handling, and updating multiple views of a list.

## Files and technologies

| File | Responsibility |
| --- | --- |
| Main.java | Builds the Swing interface, handles actions, and manages two ArrayLists. |
| Event.java | Stores one event's name, date, and venue. |
| Student.java | Stores one student's details and chosen event. |

The project uses Core Java, Java Swing, AWT layout managers, and java.time.
The JDK supplies all required libraries.

## Compile and run

Install a JDK such as JDK 21. In VS Code, use **File → Open Folder** to open
CampusConnect, then choose **Terminal → New Terminal**. In a standalone terminal,
change into the folder containing Main.java. Run these two commands in order.

```sh
javac -encoding UTF-8 Main.java Event.java Student.java
java Main
```

The first command compiles all three files. The second opens the dashboard.

## Features and workflow

1. The dashboard displays five upcoming events and the current registration count.
2. Open **Upcoming events** to see the dates and venues for Hackathon, Coding
   Competition, Technical Workshop, Cultural Fest, and Sports Competition.
3. Click an event's **Register** button to preselect it on the form.
4. Enter a name and USN, choose a branch and semester, and click **Submit**.
   **Clear** resets all five fields.
5. The form checks for missing values and duplicate ID/event pairs. A successful
   submission shows a confirmation dialog and then opens the registration table.
6. Select a row and click **Cancel registration**. Choosing **Yes** removes that
   row and updates the dashboard. Choosing **No** preserves it.

## Swing concepts

| Concept | Implementation in Main.java |
| --- | --- |
| JFrame | frame holds the main desktop window. |
| JPanel | page() groups a section's heading and content. |
| JLabel | label() creates headings, field captions, and count labels. |
| JButton | button() creates navigation and action controls. |
| JTextField | nameField and idField accept student details. |
| JComboBox | branchBox, semesterBox, and eventBox provide selections. |
| JTable | registrationList() displays the registration records. |
| JScrollPane | eventList() and registrationList() support scrolling. |
| JOptionPane | submit(), warn(), and cancel() display dialogs. |
| ActionListener | button() attaches the action supplied by each caller. |
| CardLayout | navigate() switches the section shown inside pages. |
| GridLayout | registrationForm() arranges five label/input pairs. |
| BorderLayout | open() positions the sidebar and main content. |
| FlowLayout | actions() arranges buttons in a row. |

## Demonstration

Register Mira with ID CC101 for Hackathon. Check that the dashboard total is 1.
Try cc101 for Hackathon to see the duplicate warning. Change the event to Cultural
Fest and submit again. The total becomes 2. Cancel the Hackathon entry and check
that the Cultural Fest entry remains.

## Limitations

Registrations are temporary and disappear when the window closes. Each running
instance has its own data. Anyone using that instance can view and cancel entries.
The five venues and event names are predefined. Dates are calculated at launch,
from 7 to 28 days ahead, so the events remain upcoming for a future demonstration.

## 15 viva questions and answers

1. **What is Swing?** Java's toolkit for building desktop graphical interfaces.
2. **What is a JFrame?** A top-level window that contains the interface.
3. **Why use JPanel?** It groups related controls and can have its own layout.
4. **Why use CardLayout?** It displays one section at a time in the same window.
5. **Where is GridLayout used?** It aligns the registration form's labels and inputs.
6. **How does BorderLayout help?** The sidebar stays to the west while the center expands.
7. **Why use FlowLayout?** It places action buttons side by side at their preferred sizes.
8. **What does an ActionListener do?** It runs the assigned handler when a button is activated.
9. **Why use JComboBox for the event?** It limits the choice to an existing Event object.
10. **What is encapsulation here?** Event and Student keep data private and expose getters.
11. **Why use ArrayList?** It grows and shrinks as entries are added and removed.
12. **How are duplicates found?** The app compares the trimmed ID, ignoring case, and the chosen event.
13. **How does JTable receive its rows?** refreshRegistrations() copies the list entries into a DefaultTableModel.
14. **How is the dashboard count updated?** After a change, the count label receives the current list size.
15. **Why use SwingUtilities.invokeLater()?** It schedules interface creation on Swing's event dispatch thread.