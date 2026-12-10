import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BookWindow extends JFrame {
    private DefaultListModel<String> booksModel, readingModel;
    private JList<String> booksList, readingList;
    private JButton takeButton, takeAllButton, returnButton, returnAllButton;
    private JButton saveButton, resetButton;

    public BookWindow() {
        setTitle("Список книг для чтения");
        setSize(760, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        createMenubar();
        createToolbar();
        createListsPanel();
        createButtonsListeners();
        createToolbarListeners();
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                confirmExit();
            }
        });
        setVisible(true);
    }

    private void createMenubar() {
        JMenuBar menubar = new JMenuBar();
        JMenu menu = new JMenu("Файл");
        JMenuItem exit = new JMenuItem("Выход");
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
        exit.addActionListener(e -> confirmExit());
        menu.add(exit);
        menubar.add(menu);
        setJMenuBar(menubar);
    }

    private void confirmExit() {
        int option = JOptionPane.showConfirmDialog(this,
                "Вы действительно хотите выйти?", "Подтверждение выхода",
                JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            dispose();
        }
    }

    private void createToolbar() {
        JPanel toolbar = new JPanel(new FlowLayout());
        saveButton = new JButton("Сохранить");
        resetButton = new JButton("Сбросить");
        toolbar.add(saveButton);
        toolbar.add(resetButton);
        add(toolbar, BorderLayout.NORTH);
    }

    private void createListsPanel() {
        booksModel = new DefaultListModel<>();
        readingModel = new DefaultListModel<>();
        for (String book : BooksBase.getBooks()) {
            booksModel.addElement(book);
        }
        booksList = new JList<>(booksModel);
        readingList = new JList<>(readingModel);
        JPanel panel = new JPanel(new GridLayout(1, 3, 5, 0));
        JScrollPane available = new JScrollPane(booksList);
        available.setBorder(BorderFactory.createTitledBorder("Доступные книги"));
        JScrollPane selected = new JScrollPane(readingList);
        selected.setBorder(BorderFactory.createTitledBorder("Буду читать"));
        panel.add(available);
        panel.add(createButtonsPanel());
        panel.add(selected);
        add(panel, BorderLayout.CENTER);
    }

    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 1));
        takeButton = new JButton(">");
        takeAllButton = new JButton(">>");
        returnButton = new JButton("<");
        returnAllButton = new JButton("<<");
        takeButton.setToolTipText("Добавить выбранные книги");
        takeAllButton.setToolTipText("Добавить все книги");
        returnButton.setToolTipText("Вернуть выбранные книги");
        returnAllButton.setToolTipText("Вернуть все книги");
        panel.add(takeButton);
        panel.add(takeAllButton);
        panel.add(returnButton);
        panel.add(returnAllButton);
        return panel;
    }

    private void createButtonsListeners() {
        takeButton.addActionListener(e -> {
            for (String book : booksList.getSelectedValuesList()) {
                readingModel.addElement(book);
                booksModel.removeElement(book);
            }
        });
        returnButton.addActionListener(e -> {
            for (String book : readingList.getSelectedValuesList()) {
                booksModel.addElement(book);
                readingModel.removeElement(book);
            }
        });
        takeAllButton.addActionListener(e -> {
            for (int i = 0; i < booksModel.size(); i++) {
                readingModel.addElement(booksModel.getElementAt(i));
            }
            booksModel.clear();
        });
        returnAllButton.addActionListener(e -> {
            for (int i = 0; i < readingModel.size(); i++) {
                booksModel.addElement(readingModel.getElementAt(i));
            }
            readingModel.clear();
        });
    }

    private void createToolbarListeners() {
        saveButton.addActionListener(e -> {
            String all = "";
            for (int i = 0; i < readingModel.size(); i++) {
                all += readingModel.getElementAt(i) + "\n";
            }
            if (all.isEmpty()) {
                all = "Вы пока не выбрали книги.";
            }
            JOptionPane.showMessageDialog(this, all,
                    "Список книг для чтения", JOptionPane.INFORMATION_MESSAGE);
        });
        resetButton.addActionListener(e -> {
            readingModel.clear();
            booksModel.clear();
            for (String book : BooksBase.getBooks()) {
                booksModel.addElement(book);
            }
        });
    }
}
