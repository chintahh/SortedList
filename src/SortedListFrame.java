import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Swing GUI for a SortedList: add Strings (they are inserted in sorted position), then search
 * for Strings. The text area logs every operation and shows the whole list after each change.
 */
public class SortedListFrame extends JFrame
{
    private final SortedList list = new SortedList();

    private final JTextField addField = new JTextField(16);
    private final JButton addButton = new JButton("Add");
    private final JTextField searchField = new JTextField(16);
    private final JButton searchButton = new JButton("Search");
    private final JTextArea logArea = new JTextArea(16, 72);

    public SortedListFrame()
    {
        super("Sorted List (Binary Search)");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosing(WindowEvent e)
            {
                confirmQuit();
            }
        });

        setLayout(new BorderLayout(8, 8));
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // add and search panels side by side
        JPanel inputs = new JPanel(new GridLayout(1, 2, 8, 0));

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add a String"));
        addPanel.add(addField);
        addPanel.add(addButton);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search for a String"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        inputs.add(addPanel);
        inputs.add(searchPanel);
        add(inputs, BorderLayout.NORTH);

        // log
        logArea.setEditable(false);
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);
        logArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JPanel logPanel = new JPanel(new BorderLayout());
        logPanel.setBorder(BorderFactory.createTitledBorder("Operations and Current List"));
        logPanel.add(new JScrollPane(logArea), BorderLayout.CENTER);
        add(logPanel, BorderLayout.CENTER);

        // buttons
        JButton clearButton = new JButton("Clear List");
        JButton quitButton = new JButton("Quit");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        buttons.add(clearButton);
        buttons.add(quitButton);
        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addItem());
        addField.addActionListener(e -> addItem());
        searchButton.addActionListener(e -> searchItem());
        searchField.addActionListener(e -> searchItem());
        clearButton.addActionListener(e ->
        {
            list.clear();
            log("Cleared the list.");
            logList();
        });
        quitButton.addActionListener(e -> confirmQuit());

        log("Empty sorted list. Add some Strings, in any order.");
        pack();
        setLocationRelativeTo(null);
    }

    /** Adds the text in the add field at its sorted position. */
    private void addItem()
    {
        String text = addField.getText().trim();
        if (text.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Please type a String to add.",
                    "Add", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int position = list.add(text);
        log("Added \"" + text + "\" at position " + position + ".");
        logList();
        addField.setText("");
        addField.requestFocus();
    }

    /** Uses the binary search to report where the searched text is, or would be. */
    private void searchItem()
    {
        String text = searchField.getText().trim();
        if (text.isEmpty())
        {
            JOptionPane.showMessageDialog(this, "Please type a String to search for.",
                    "Search", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (list.isEmpty())
        {
            log("Search for \"" + text + "\": the list is empty, it would be at position 0.");
            return;
        }

        int result = list.binarySearch(text);
        int position = SortedList.positionOf(result);
        if (result >= 0)
        {
            log("Search for \"" + text + "\": FOUND \"" + list.get(position) + "\" at position " + position + ".");
        }
        else
        {
            String where;
            if (position == 0)
            {
                where = "at the start, before \"" + list.get(0) + "\"";
            }
            else if (position == list.size())
            {
                where = "at the end, after \"" + list.get(position - 1) + "\"";
            }
            else
            {
                where = "between \"" + list.get(position - 1) + "\" and \"" + list.get(position) + "\"";
            }
            log("Search for \"" + text + "\": NOT FOUND. It would go at position " + position
                    + " (" + where + ").");
        }
        searchField.requestFocus();
    }

    private void log(String line)
    {
        logArea.append(line + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    /** Shows every element of the list, numbered, on one line. */
    private void logList()
    {
        StringBuilder sb = new StringBuilder("   List (" + list.size() + "): ");
        for (int i = 0; i < list.size(); i++)
        {
            sb.append(i).append(':').append(list.get(i));
            if (i < list.size() - 1)
            {
                sb.append("  ");
            }
        }
        log(sb.toString());
    }

    private void confirmQuit()
    {
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?",
                "Quit", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }
}
