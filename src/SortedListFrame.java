import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class SortedListFrame extends JFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {SortedListFrame frame = new SortedListFrame();});
    }

    JPanel pnlMain, pnlMenu, pnlContent;
    JButton btnQuit, btnSearch, btnAddString;
    JLabel lblTitle, lblSearchString, lblAddString;
    JTextField txfSearchString, txfAddString;
    JTextArea txaSearchOutput;
    JScrollPane scrSearchOutput;

    Font titleFont = new Font("Sans-Serif", Font.BOLD, 40);

    SortedList list = new SortedList();

    public SortedListFrame() {
        setupMainPanel();
        setupEntryPanel();
        setupMenuPanel();
        setFrameOptions();
    }

    private void setFrameOptions() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screen.width * .6);
        int height = (int) (screen.height * .6);
        this.setSize(width, height);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void setupMainPanel() {
        pnlMain = new JPanel();
        pnlMain.setLayout(new BorderLayout());
        lblTitle = new JLabel("Sorted List", SwingConstants.CENTER);
        lblTitle.setFont(titleFont);
        pnlMain.add(lblTitle, BorderLayout.NORTH);
        this.add(pnlMain);
    }

    private void setupMenuPanel() {
        pnlMenu = new JPanel(new GridBagLayout());
        btnQuit = new JButton("Exit");

        btnQuit.addActionListener(e -> {System.exit(0);});

        pnlMenu.add(btnQuit);
        pnlMain.add(pnlMenu, BorderLayout.SOUTH);
    }

    private void setupEntryPanel() {
        pnlContent = new JPanel();
        pnlContent.setLayout(new BoxLayout(pnlContent, BoxLayout.Y_AXIS));
        // wrappers for the search components
        JPanel pnlAdd = new JPanel(new FlowLayout());
        JPanel pnlResults = new JPanel(new FlowLayout());
        JPanel pnlSearch = new JPanel(new FlowLayout());

        lblAddString = new JLabel("Add String To List:");
        pnlAdd.add(lblAddString);
        txfAddString = new JTextField(15);
        pnlAdd.add(txfAddString);
        btnAddString = new JButton("Add");
        pnlAdd.add(btnAddString);

        txaSearchOutput = new JTextArea(15,30);
        txaSearchOutput.setEditable(false);
        scrSearchOutput = new JScrollPane(txaSearchOutput);
        pnlResults.add(scrSearchOutput);

        lblSearchString = new JLabel("Find String Location:");
        pnlSearch.add(lblSearchString);
        txfSearchString = new JTextField(15);
        pnlSearch.add(txfSearchString);
        btnSearch = new JButton("Search");
        pnlSearch.add(btnSearch);

        btnAddString.addActionListener(ActionEvent -> {handleAddString();});
        btnSearch.addActionListener(ActionEvent -> {handleSearch();});

        pnlContent.add(pnlAdd);
        pnlContent.add(pnlResults);
        pnlContent.add(pnlSearch);
        pnlMain.add(pnlContent);
    }

    private void handleSearch() {
        String s = txfSearchString.getText();
        if (s.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Cannot search for empty String.");
            return;
        }
        txaSearchOutput.append("\n\n");
        int index = list.searchList(s);
        if (index == list.getSize() || !list.getString(index).equals(s)) {
            txaSearchOutput.append("String: " + s + ", Would be at position: " + index);
        } else {
            txaSearchOutput.append("String: " + s + ", Found at position: " + index);
        }
        txfSearchString.setText("");
    }

    private void handleAddString() {
        String s = txfAddString.getText();
        if (s.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Cannot add an empty String.");
            return;
        }
        list.insertString(txfAddString.getText());
        txaSearchOutput.append("Added String: " + s);
        txaSearchOutput.append("\n");
        txfAddString.setText("");
    }
}
