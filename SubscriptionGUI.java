
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.border.LineBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.CompoundBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

public class SubscriptionGUI extends JFrame implements ActionListener {

    // ArrayList for storing object of AIModel
    private ArrayList<AIModel> planList = new ArrayList<AIModel>();

    // Colour palette
    private static final Color SIDEBAR_BG = new Color(0x39303F);
    private static final Color SIDEBAR_ACCENT = new Color(0xF3A6C6);
    private static final Color SIDEBAR_TEXT = new Color(0xEDE8EE);
    private static final Color SIDEBAR_MUTED = new Color(0xA79AB0);
    private static final Color SIDEBAR_HOVER = new Color(0x4C4155);
    private static final Color SIDEBAR_LINE = new Color(0x554A5F);

    private static final Color PINK_DARK = new Color(0xCE6F94);
    private static final Color MINT = new Color(0x6FBE9C);
    private static final Color MINT_DARK = new Color(0x4FA07E);
    private static final Color RUST = new Color(0xD9645B);
    private static final Color RUST_DARK = new Color(0xBE4B43);

    private static final Color PAGE_BG_A = new Color(0xFCEFF4);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color FIELD_BG = new Color(0xF3FBF7);
    private static final Color BORDER_COLOR = new Color(0xC9BFCB);
    private static final Color INK = new Color(0x332E38);
    private static final Color MUTED_TEXT = new Color(0x7A7183);

    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 12);
    private static final Font BTN_FONT = new Font("SansSerif", Font.BOLD, 12);
    private static final Font SECTION_FONT = new Font("SansSerif", Font.BOLD, 18);
    private static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 24);
    private static final Font SUBTITLE_FONT = new Font("SansSerif", Font.PLAIN, 15);
    private static final Font SIDEBAR_TITLE_FONT = new Font("SansSerif", Font.BOLD, 22);
    private static final Font SIDEBAR_SECTION_FONT = new Font("SansSerif", Font.BOLD, 11);
    private static final Font SIDEBAR_ITEM_FONT = new Font("SansSerif", Font.PLAIN, 13);

    // ---- Fields ----
    private JTextField modelNameField;
    private JTextField priceField;
    private JTextField parameterCountField;
    private JTextField contextWindowField;
    private JTextField promptsQuotaField;
    private JTextField teamSlotsField;
    private JTextField indexField;
    private JTextField responseLengthField;
    private JTextField teamMemberNameField;
    private JTextArea promptInputArea;
    private JTextArea outputArea;

    // ---- Buttons ----
    private JButton addPersonalPlanBtn;
    private JButton addProPlanBtn;
    private JButton displayAllBtn;
    private JButton checkPlanTypeBtn;
    private JButton clearBtn;
    private JButton givePromptBtn;
    private JButton addTeamMemberBtn;
    private JButton removeTeamMemberBtn;
    private JButton exportBtn;
    private JButton loadBtn;
    private JButton exitBtn;

    // ---- Radio buttons for plan type (mirrors the prototype's Gender radios) ----
    private JRadioButton personalRadio;
    private JRadioButton proRadio;

    // ---- Navigation / paging ----
    private CardLayout quotaCards;
    private JPanel quotaSwitchPanel;
    private CardLayout pageCards;
    private JPanel pagePanel;
    private JLabel subtitleLabel;

    public SubscriptionGUI() {
        super("AI Subscription Management System");
        setLayout(new BorderLayout());

        // SIDEBAR 
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setBorder(new EmptyBorder(22, 22, 22, 22));
        sidebar.setPreferredSize(new Dimension(240, 10));

        JLabel dash = new JLabel("Dashboard");
        dash.setFont(SIDEBAR_TITLE_FONT);
        dash.setForeground(SIDEBAR_ACCENT);
        dash.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(dash);
        sidebar.add(Box.createVerticalStrut(10));

        JSeparator sepTop = new JSeparator();
        sepTop.setForeground(SIDEBAR_LINE);
        sepTop.setBackground(SIDEBAR_LINE);
        sepTop.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sepTop.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(sepTop);
        sidebar.add(Box.createVerticalStrut(16));

        JLabel managePlansLabel = new JLabel("MANAGE PLANS");
        managePlansLabel.setFont(SIDEBAR_SECTION_FONT);
        managePlansLabel.setForeground(SIDEBAR_MUTED);
        managePlansLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        managePlansLabel.setBorder(new EmptyBorder(0, 0, 6, 0));
        sidebar.add(managePlansLabel);

        final JButton addPersonalPlanNav = new JButton("Add Personal Plan");
        addPersonalPlanNav.setFont(SIDEBAR_ITEM_FONT);
        addPersonalPlanNav.setForeground(SIDEBAR_TEXT);
        addPersonalPlanNav.setBackground(SIDEBAR_BG);
        addPersonalPlanNav.setOpaque(true);
        addPersonalPlanNav.setFocusPainted(false);
        addPersonalPlanNav.setBorderPainted(false);
        addPersonalPlanNav.setContentAreaFilled(true);
        addPersonalPlanNav.setHorizontalAlignment(SwingConstants.LEFT);
        addPersonalPlanNav.setAlignmentX(Component.LEFT_ALIGNMENT);
        addPersonalPlanNav.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        addPersonalPlanNav.setBorder(new EmptyBorder(6, 8, 6, 8));
        addPersonalPlanNav.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addPersonalPlanNav.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                addPersonalPlanNav.setBackground(SIDEBAR_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                addPersonalPlanNav.setBackground(SIDEBAR_BG);
            }
        });
        addPersonalPlanNav.addActionListener(e
                -> {
            pageCards.show(pagePanel, "addplan");
            subtitleLabel.setText("Add Personal Plan");
            personalRadio.setSelected(true);
            quotaCards.show(quotaSwitchPanel, "personal");
        });
        sidebar.add(addPersonalPlanNav);

        final JButton addProPlanNav = new JButton("Add Pro Plan");
        addProPlanNav.setFont(SIDEBAR_ITEM_FONT);
        addProPlanNav.setForeground(SIDEBAR_TEXT);
        addProPlanNav.setBackground(SIDEBAR_BG);
        addProPlanNav.setOpaque(true);
        addProPlanNav.setFocusPainted(false);
        addProPlanNav.setBorderPainted(false);
        addProPlanNav.setContentAreaFilled(true);
        addProPlanNav.setHorizontalAlignment(SwingConstants.LEFT);
        addProPlanNav.setAlignmentX(Component.LEFT_ALIGNMENT);
        addProPlanNav.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        addProPlanNav.setBorder(new EmptyBorder(6, 8, 6, 8));
        addProPlanNav.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addProPlanNav.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                addProPlanNav.setBackground(SIDEBAR_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                addProPlanNav.setBackground(SIDEBAR_BG);
            }
        });
        addProPlanNav.addActionListener(e
                -> {
            pageCards.show(pagePanel, "addplan");
            subtitleLabel.setText("Add Pro Plan");
            proRadio.setSelected(true);
            quotaCards.show(quotaSwitchPanel, "pro");
        });
        sidebar.add(addProPlanNav);

        sidebar.add(Box.createVerticalStrut(12));
        JSeparator sep1 = new JSeparator();
        sep1.setForeground(SIDEBAR_LINE);
        sep1.setBackground(SIDEBAR_LINE);
        sep1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep1.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(sep1);
        sidebar.add(Box.createVerticalStrut(12));

        JLabel planControlLabel = new JLabel("PLAN CONTROL");
        planControlLabel.setFont(SIDEBAR_SECTION_FONT);
        planControlLabel.setForeground(SIDEBAR_MUTED);
        planControlLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        planControlLabel.setBorder(new EmptyBorder(0, 0, 6, 0));
        sidebar.add(planControlLabel);

        final JButton checkPlanTypeNav = new JButton("Check Plan Type");
        checkPlanTypeNav.setFont(SIDEBAR_ITEM_FONT);
        checkPlanTypeNav.setForeground(SIDEBAR_TEXT);
        checkPlanTypeNav.setBackground(SIDEBAR_BG);
        checkPlanTypeNav.setOpaque(true);
        checkPlanTypeNav.setFocusPainted(false);
        checkPlanTypeNav.setBorderPainted(false);
        checkPlanTypeNav.setContentAreaFilled(true);
        checkPlanTypeNav.setHorizontalAlignment(SwingConstants.LEFT);
        checkPlanTypeNav.setAlignmentX(Component.LEFT_ALIGNMENT);
        checkPlanTypeNav.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        checkPlanTypeNav.setBorder(new EmptyBorder(6, 8, 6, 8));
        checkPlanTypeNav.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        checkPlanTypeNav.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                checkPlanTypeNav.setBackground(SIDEBAR_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                checkPlanTypeNav.setBackground(SIDEBAR_BG);
            }
        });
        checkPlanTypeNav.addActionListener(e
                -> {
            pageCards.show(pagePanel, "plancontrol");
            subtitleLabel.setText("Plan Control");
        });
        sidebar.add(checkPlanTypeNav);

        final JButton displayAllNav = new JButton("Display All");
        displayAllNav.setFont(SIDEBAR_ITEM_FONT);
        displayAllNav.setForeground(SIDEBAR_TEXT);
        displayAllNav.setBackground(SIDEBAR_BG);
        displayAllNav.setOpaque(true);
        displayAllNav.setFocusPainted(false);
        displayAllNav.setBorderPainted(false);
        displayAllNav.setContentAreaFilled(true);
        displayAllNav.setHorizontalAlignment(SwingConstants.LEFT);
        displayAllNav.setAlignmentX(Component.LEFT_ALIGNMENT);
        displayAllNav.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        displayAllNav.setBorder(new EmptyBorder(6, 8, 6, 8));
        displayAllNav.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        displayAllNav.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                displayAllNav.setBackground(SIDEBAR_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                displayAllNav.setBackground(SIDEBAR_BG);
            }
        });
        displayAllNav.addActionListener(e
                -> {
            pageCards.show(pagePanel, "plancontrol");
            subtitleLabel.setText("Plan Control");
        });
        sidebar.add(displayAllNav);

        sidebar.add(Box.createVerticalStrut(12));
        JSeparator sep2 = new JSeparator();
        sep2.setForeground(SIDEBAR_LINE);
        sep2.setBackground(SIDEBAR_LINE);
        sep2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep2.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(sep2);
        sidebar.add(Box.createVerticalStrut(12));

        JLabel promptingLabel = new JLabel("AI PROMPTING");
        promptingLabel.setFont(SIDEBAR_SECTION_FONT);
        promptingLabel.setForeground(SIDEBAR_MUTED);
        promptingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        promptingLabel.setBorder(new EmptyBorder(0, 0, 6, 0));
        sidebar.add(promptingLabel);

        final JButton givePromptNav = new JButton("Give Prompt");
        givePromptNav.setFont(SIDEBAR_ITEM_FONT);
        givePromptNav.setForeground(SIDEBAR_TEXT);
        givePromptNav.setBackground(SIDEBAR_BG);
        givePromptNav.setOpaque(true);
        givePromptNav.setFocusPainted(false);
        givePromptNav.setBorderPainted(false);
        givePromptNav.setContentAreaFilled(true);
        givePromptNav.setHorizontalAlignment(SwingConstants.LEFT);
        givePromptNav.setAlignmentX(Component.LEFT_ALIGNMENT);
        givePromptNav.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        givePromptNav.setBorder(new EmptyBorder(6, 8, 6, 8));
        givePromptNav.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        givePromptNav.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                givePromptNav.setBackground(SIDEBAR_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                givePromptNav.setBackground(SIDEBAR_BG);
            }
        });
        givePromptNav.addActionListener(e
                -> {
            pageCards.show(pagePanel, "prompting");
            subtitleLabel.setText("AI Prompting");
        });
        sidebar.add(givePromptNav);

        sidebar.add(Box.createVerticalStrut(12));
        JSeparator sep3 = new JSeparator();
        sep3.setForeground(SIDEBAR_LINE);
        sep3.setBackground(SIDEBAR_LINE);
        sep3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep3.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(sep3);
        sidebar.add(Box.createVerticalStrut(12));

        JLabel teamLabel = new JLabel("TEAM MANAGEMENT");
        teamLabel.setFont(SIDEBAR_SECTION_FONT);
        teamLabel.setForeground(SIDEBAR_MUTED);
        teamLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        teamLabel.setBorder(new EmptyBorder(0, 0, 6, 0));
        sidebar.add(teamLabel);

        final JButton addTeamMemberNav = new JButton("Add Team Member");
        addTeamMemberNav.setFont(SIDEBAR_ITEM_FONT);
        addTeamMemberNav.setForeground(SIDEBAR_TEXT);
        addTeamMemberNav.setBackground(SIDEBAR_BG);
        addTeamMemberNav.setOpaque(true);
        addTeamMemberNav.setFocusPainted(false);
        addTeamMemberNav.setBorderPainted(false);
        addTeamMemberNav.setContentAreaFilled(true);
        addTeamMemberNav.setHorizontalAlignment(SwingConstants.LEFT);
        addTeamMemberNav.setAlignmentX(Component.LEFT_ALIGNMENT);
        addTeamMemberNav.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        addTeamMemberNav.setBorder(new EmptyBorder(6, 8, 6, 8));
        addTeamMemberNav.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addTeamMemberNav.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                addTeamMemberNav.setBackground(SIDEBAR_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                addTeamMemberNav.setBackground(SIDEBAR_BG);
            }
        });
        addTeamMemberNav.addActionListener(e
                -> {
            pageCards.show(pagePanel, "team");
            subtitleLabel.setText("Team Management");
        });
        sidebar.add(addTeamMemberNav);

        final JButton removeTeamMemberNav = new JButton("Remove Team Member");
        removeTeamMemberNav.setFont(SIDEBAR_ITEM_FONT);
        removeTeamMemberNav.setForeground(SIDEBAR_TEXT);
        removeTeamMemberNav.setBackground(SIDEBAR_BG);
        removeTeamMemberNav.setOpaque(true);
        removeTeamMemberNav.setFocusPainted(false);
        removeTeamMemberNav.setBorderPainted(false);
        removeTeamMemberNav.setContentAreaFilled(true);
        removeTeamMemberNav.setHorizontalAlignment(SwingConstants.LEFT);
        removeTeamMemberNav.setAlignmentX(Component.LEFT_ALIGNMENT);
        removeTeamMemberNav.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        removeTeamMemberNav.setBorder(new EmptyBorder(6, 8, 6, 8));
        removeTeamMemberNav.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        removeTeamMemberNav.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                removeTeamMemberNav.setBackground(SIDEBAR_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                removeTeamMemberNav.setBackground(SIDEBAR_BG);
            }
        });
        removeTeamMemberNav.addActionListener(e
                -> {
            pageCards.show(pagePanel, "team");
            subtitleLabel.setText("Team Management");
        });
        sidebar.add(removeTeamMemberNav);

        sidebar.add(Box.createVerticalGlue());

        add(sidebar, BorderLayout.WEST);

        // MAIN CANVAS - hero section
        JPanel main = new JPanel();
        main.setLayout(new BorderLayout());
        main.setOpaque(true);
        main.setBackground(PAGE_BG_A);
        main.setBorder(new EmptyBorder(22, 28, 22, 28));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 0, 20, 0));

        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("AI Subscription Manager");
        title.setFont(TITLE_FONT);
        title.setForeground(INK);
        subtitleLabel = new JLabel("Add Personal Plan");
        subtitleLabel.setFont(SUBTITLE_FONT);
        subtitleLabel.setForeground(PINK_DARK);
        titleBlock.add(title);
        titleBlock.add(subtitleLabel);
        header.add(titleBlock, BorderLayout.WEST);

        JPanel rightBlock = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightBlock.setOpaque(false);

        JPanel indexBlock = new JPanel();
        indexBlock.setOpaque(false);
        indexBlock.setLayout(new BoxLayout(indexBlock, BoxLayout.Y_AXIS));
        JLabel targetIndexLabel = new JLabel("Target Index");
        targetIndexLabel.setFont(LABEL_FONT);
        targetIndexLabel.setForeground(MUTED_TEXT);
        indexBlock.add(targetIndexLabel);
        indexField = new JTextField();
        indexField.setFont(LABEL_FONT);
        indexField.setBackground(FIELD_BG);
        indexField.setForeground(INK);
        indexField.setCaretColor(INK);
        indexField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        indexField.setPreferredSize(new Dimension(indexField.getPreferredSize().width, 32));
        indexField.setColumns(4);
        indexField.setMaximumSize(new Dimension(70, 32));
        indexBlock.add(indexField);
        rightBlock.add(indexBlock);

        clearBtn = new JButton("Clear");
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setBackground(MINT);
        clearBtn.setOpaque(true);
        clearBtn.setContentAreaFilled(true);
        clearBtn.setFocusPainted(false);
        clearBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        clearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                clearBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                clearBtn.setBackground(MINT);
            }
        });
        clearBtn.setFont(BTN_FONT);
        rightBlock.add(clearBtn);

        final JButton helpBtn = new JButton("!");
        helpBtn.setForeground(Color.WHITE);
        helpBtn.setBackground(MINT);
        helpBtn.setOpaque(true);
        helpBtn.setContentAreaFilled(true);
        helpBtn.setFocusPainted(false);
        helpBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        helpBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        helpBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                helpBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                helpBtn.setBackground(MINT);
            }
        });
        helpBtn.setFont(BTN_FONT);
        helpBtn.setToolTipText("Set the Target Index before using Check, Prompt, or Team actions.");
        helpBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Set the Target Index field to the number shown when a plan is added (see Output),\n"
                + "then use Check Plan Type, Give Prompt, or Add/Remove Team Member for that plan.",
                "How to use Target Index", JOptionPane.INFORMATION_MESSAGE));
        rightBlock.add(helpBtn);

        header.add(rightBlock, BorderLayout.EAST);
        main.add(header, BorderLayout.NORTH);

        // Paged content
        pageCards = new CardLayout();
        pagePanel = new JPanel(pageCards);
        pagePanel.setOpaque(false);

        // Page: Add Plan
        JPanel addPlanPage = new JPanel();
        addPlanPage.setOpaque(false);
        addPlanPage.setLayout(new BoxLayout(addPlanPage, BoxLayout.Y_AXIS));
        addPlanPage.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel detailsCard = new JPanel();
        detailsCard.setOpaque(true);
        detailsCard.setBackground(CARD_BG);
        detailsCard.setLayout(new BorderLayout(0, 14));
        detailsCard.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(20, 22, 20, 22)));
        JLabel detailsTitle = new JLabel("Model Details");
        detailsTitle.setFont(SECTION_FONT);
        detailsTitle.setForeground(INK);
        detailsCard.add(detailsTitle, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(1, 4, 16, 14));
        grid.setOpaque(false);

        modelNameField = new JTextField();
        modelNameField.setFont(LABEL_FONT);
        modelNameField.setBackground(FIELD_BG);
        modelNameField.setForeground(INK);
        modelNameField.setCaretColor(INK);
        modelNameField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        modelNameField.setPreferredSize(new Dimension(modelNameField.getPreferredSize().width, 32));
        JPanel modelNamePanel = new JPanel(new BorderLayout(0, 6));
        modelNamePanel.setOpaque(false);
        JLabel modelNameLabel = new JLabel("Model Name");
        modelNameLabel.setFont(LABEL_FONT);
        modelNameLabel.setForeground(INK);
        modelNamePanel.add(modelNameLabel, BorderLayout.NORTH);
        modelNamePanel.add(modelNameField, BorderLayout.CENTER);
        grid.add(modelNamePanel);

        priceField = new JTextField();
        priceField.setFont(LABEL_FONT);
        priceField.setBackground(FIELD_BG);
        priceField.setForeground(INK);
        priceField.setCaretColor(INK);
        priceField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        priceField.setPreferredSize(new Dimension(priceField.getPreferredSize().width, 32));
        JPanel pricePanel = new JPanel(new BorderLayout(0, 6));
        pricePanel.setOpaque(false);
        JLabel priceLabel = new JLabel("Price / 1L Tokens");
        priceLabel.setFont(LABEL_FONT);
        priceLabel.setForeground(INK);
        pricePanel.add(priceLabel, BorderLayout.NORTH);
        pricePanel.add(priceField, BorderLayout.CENTER);
        grid.add(pricePanel);

        parameterCountField = new JTextField();
        parameterCountField.setFont(LABEL_FONT);
        parameterCountField.setBackground(FIELD_BG);
        parameterCountField.setForeground(INK);
        parameterCountField.setCaretColor(INK);
        parameterCountField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        parameterCountField.setPreferredSize(new Dimension(parameterCountField.getPreferredSize().width, 32));
        JPanel paramPanel = new JPanel(new BorderLayout(0, 6));
        paramPanel.setOpaque(false);
        JLabel paramLabel = new JLabel("Parameters (B)");
        paramLabel.setFont(LABEL_FONT);
        paramLabel.setForeground(INK);
        paramPanel.add(paramLabel, BorderLayout.NORTH);
        paramPanel.add(parameterCountField, BorderLayout.CENTER);
        grid.add(paramPanel);

        contextWindowField = new JTextField();
        contextWindowField.setFont(LABEL_FONT);
        contextWindowField.setBackground(FIELD_BG);
        contextWindowField.setForeground(INK);
        contextWindowField.setCaretColor(INK);
        contextWindowField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        contextWindowField.setPreferredSize(new Dimension(contextWindowField.getPreferredSize().width, 32));
        JPanel contextPanel = new JPanel(new BorderLayout(0, 6));
        contextPanel.setOpaque(false);
        JLabel contextLabel = new JLabel("Context Window");
        contextLabel.setFont(LABEL_FONT);
        contextLabel.setForeground(INK);
        contextPanel.add(contextLabel, BorderLayout.NORTH);
        contextPanel.add(contextWindowField, BorderLayout.CENTER);
        grid.add(contextPanel);

        detailsCard.add(grid, BorderLayout.CENTER);
        detailsCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel typeCard = new JPanel();
        typeCard.setOpaque(true);
        typeCard.setBackground(CARD_BG);
        typeCard.setLayout(new BorderLayout(0, 14));
        typeCard.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(20, 22, 20, 22)));
        JLabel typeTitle = new JLabel("Plan Type & Quota");
        typeTitle.setFont(SECTION_FONT);
        typeTitle.setForeground(INK);
        typeCard.add(typeTitle, BorderLayout.NORTH);

        JPanel typeBody = new JPanel(new BorderLayout(24, 0));
        typeBody.setOpaque(false);

        JPanel radioCol = new JPanel();
        radioCol.setOpaque(false);
        radioCol.setLayout(new BoxLayout(radioCol, BoxLayout.Y_AXIS));
        personalRadio = new JRadioButton("Personal Plan", true);
        proRadio = new JRadioButton("Pro Plan");
        personalRadio.setOpaque(false);
        personalRadio.setFont(LABEL_FONT);
        personalRadio.setForeground(INK);
        personalRadio.setFocusPainted(false);
        personalRadio.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        proRadio.setOpaque(false);
        proRadio.setFont(LABEL_FONT);
        proRadio.setForeground(INK);
        proRadio.setFocusPainted(false);
        proRadio.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        ButtonGroup grp = new ButtonGroup();
        grp.add(personalRadio);
        grp.add(proRadio);
        JLabel planTypeLabel = new JLabel("Plan Type");
        planTypeLabel.setFont(LABEL_FONT);
        planTypeLabel.setForeground(MUTED_TEXT);
        radioCol.add(planTypeLabel);
        radioCol.add(Box.createVerticalStrut(4));
        radioCol.add(personalRadio);
        radioCol.add(Box.createVerticalStrut(4));
        radioCol.add(proRadio);
        typeBody.add(radioCol, BorderLayout.WEST);

        quotaCards = new CardLayout();
        quotaSwitchPanel = new JPanel(quotaCards);
        quotaSwitchPanel.setOpaque(false);

        JPanel personalQuota = new JPanel(new BorderLayout(0, 14));
        personalQuota.setOpaque(false);
        promptsQuotaField = new JTextField();
        promptsQuotaField.setFont(LABEL_FONT);
        promptsQuotaField.setBackground(FIELD_BG);
        promptsQuotaField.setForeground(INK);
        promptsQuotaField.setCaretColor(INK);
        promptsQuotaField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        promptsQuotaField.setPreferredSize(new Dimension(promptsQuotaField.getPreferredSize().width, 32));
        JPanel promptsQuotaPanel = new JPanel(new BorderLayout(0, 6));
        promptsQuotaPanel.setOpaque(false);
        JLabel promptsQuotaLabel = new JLabel("Initial Prompt Quota");
        promptsQuotaLabel.setFont(LABEL_FONT);
        promptsQuotaLabel.setForeground(INK);
        promptsQuotaPanel.add(promptsQuotaLabel, BorderLayout.NORTH);
        promptsQuotaPanel.add(promptsQuotaField, BorderLayout.CENTER);
        personalQuota.add(promptsQuotaPanel, BorderLayout.NORTH);
        addPersonalPlanBtn = new JButton("Add Personal Plan");
        addPersonalPlanBtn.setForeground(Color.WHITE);
        addPersonalPlanBtn.setBackground(MINT);
        addPersonalPlanBtn.setOpaque(true);
        addPersonalPlanBtn.setContentAreaFilled(true);
        addPersonalPlanBtn.setFocusPainted(false);
        addPersonalPlanBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        addPersonalPlanBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addPersonalPlanBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                addPersonalPlanBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                addPersonalPlanBtn.setBackground(MINT);
            }
        });
        addPersonalPlanBtn.setFont(BTN_FONT);
        JPanel pRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 8));
        pRow.setOpaque(false);
        pRow.add(addPersonalPlanBtn);
        personalQuota.add(pRow, BorderLayout.SOUTH);

        JPanel proQuota = new JPanel(new BorderLayout(0, 14));
        proQuota.setOpaque(false);
        teamSlotsField = new JTextField();
        teamSlotsField.setFont(LABEL_FONT);
        teamSlotsField.setBackground(FIELD_BG);
        teamSlotsField.setForeground(INK);
        teamSlotsField.setCaretColor(INK);
        teamSlotsField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        teamSlotsField.setPreferredSize(new Dimension(teamSlotsField.getPreferredSize().width, 32));
        JPanel teamSlotsPanel = new JPanel(new BorderLayout(0, 6));
        teamSlotsPanel.setOpaque(false);
        JLabel teamSlotsLabel = new JLabel("Initial Team Slots");
        teamSlotsLabel.setFont(LABEL_FONT);
        teamSlotsLabel.setForeground(INK);
        teamSlotsPanel.add(teamSlotsLabel, BorderLayout.NORTH);
        teamSlotsPanel.add(teamSlotsField, BorderLayout.CENTER);
        proQuota.add(teamSlotsPanel, BorderLayout.NORTH);
        addProPlanBtn = new JButton("Add Pro Plan");
        addProPlanBtn.setForeground(Color.WHITE);
        addProPlanBtn.setBackground(MINT);
        addProPlanBtn.setOpaque(true);
        addProPlanBtn.setContentAreaFilled(true);
        addProPlanBtn.setFocusPainted(false);
        addProPlanBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        addProPlanBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addProPlanBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                addProPlanBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                addProPlanBtn.setBackground(MINT);
            }
        });
        addProPlanBtn.setFont(BTN_FONT);
        JPanel prRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 8));
        prRow.setOpaque(false);
        prRow.add(addProPlanBtn);
        proQuota.add(prRow, BorderLayout.SOUTH);

        quotaSwitchPanel.add(personalQuota, "personal");
        quotaSwitchPanel.add(proQuota, "pro");

        personalRadio.addActionListener(e -> quotaCards.show(quotaSwitchPanel, "personal"));
        proRadio.addActionListener(e -> quotaCards.show(quotaSwitchPanel, "pro"));

        typeBody.add(quotaSwitchPanel, BorderLayout.CENTER);
        typeCard.add(typeBody, BorderLayout.CENTER);
        typeCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        addPlanPage.add(detailsCard);
        addPlanPage.add(Box.createVerticalStrut(16));
        addPlanPage.add(typeCard);

        pagePanel.add(addPlanPage, "addplan");

        // Page: Plan Control
        JPanel planControlPage = new JPanel();
        planControlPage.setOpaque(false);
        planControlPage.setLayout(new BoxLayout(planControlPage, BoxLayout.Y_AXIS));
        planControlPage.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel planControlCard = new JPanel();
        planControlCard.setOpaque(true);
        planControlCard.setBackground(CARD_BG);
        planControlCard.setLayout(new BorderLayout(0, 14));
        planControlCard.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(20, 22, 20, 22)));
        JLabel planControlTitle = new JLabel("Plan Control");
        planControlTitle.setFont(SECTION_FONT);
        planControlTitle.setForeground(INK);
        planControlCard.add(planControlTitle, BorderLayout.NORTH);

        JPanel planControlBody = new JPanel(new BorderLayout(0, 14));
        planControlBody.setOpaque(false);
        JPanel planControlBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        planControlBtnRow.setOpaque(false);
        checkPlanTypeBtn = new JButton("Check Plan Type");
        checkPlanTypeBtn.setForeground(Color.WHITE);
        checkPlanTypeBtn.setBackground(MINT);
        checkPlanTypeBtn.setOpaque(true);
        checkPlanTypeBtn.setContentAreaFilled(true);
        checkPlanTypeBtn.setFocusPainted(false);
        checkPlanTypeBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        checkPlanTypeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        checkPlanTypeBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                checkPlanTypeBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                checkPlanTypeBtn.setBackground(MINT);
            }
        });
        checkPlanTypeBtn.setFont(BTN_FONT);
        displayAllBtn = new JButton("Display All");
        displayAllBtn.setForeground(Color.WHITE);
        displayAllBtn.setBackground(MINT);
        displayAllBtn.setOpaque(true);
        displayAllBtn.setContentAreaFilled(true);
        displayAllBtn.setFocusPainted(false);
        displayAllBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        displayAllBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        displayAllBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                displayAllBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                displayAllBtn.setBackground(MINT);
            }
        });
        displayAllBtn.setFont(BTN_FONT);
        planControlBtnRow.add(checkPlanTypeBtn);
        planControlBtnRow.add(displayAllBtn);
        JLabel planControlHint = new JLabel("Uses the Target Index field at the top of the screen.");
        planControlHint.setFont(LABEL_FONT);
        planControlHint.setForeground(MUTED_TEXT);
        planControlBody.add(planControlHint, BorderLayout.NORTH);
        planControlBody.add(planControlBtnRow, BorderLayout.CENTER);
        planControlCard.add(planControlBody, BorderLayout.CENTER);
        planControlCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        planControlPage.add(planControlCard);
        pagePanel.add(planControlPage, "plancontrol");

        // Page: AI Prompting
        JPanel promptingPage = new JPanel();
        promptingPage.setOpaque(false);
        promptingPage.setLayout(new BoxLayout(promptingPage, BoxLayout.Y_AXIS));
        promptingPage.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel promptingCard = new JPanel();
        promptingCard.setOpaque(true);
        promptingCard.setBackground(CARD_BG);
        promptingCard.setLayout(new BorderLayout(0, 14));
        promptingCard.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(20, 22, 20, 22)));
        JLabel promptingTitle = new JLabel("AI Prompting");
        promptingTitle.setFont(SECTION_FONT);
        promptingTitle.setForeground(INK);
        promptingCard.add(promptingTitle, BorderLayout.NORTH);

        JPanel promptingBody = new JPanel(new BorderLayout(0, 14));
        promptingBody.setOpaque(false);

        promptInputArea = new JTextArea(5, 10);
        promptInputArea.setLineWrap(true);
        promptInputArea.setWrapStyleWord(true);
        promptInputArea.setFont(LABEL_FONT);
        promptInputArea.setBackground(FIELD_BG);
        promptInputArea.setBorder(new EmptyBorder(8, 8, 8, 8));
        JScrollPane promptScroll = new JScrollPane(promptInputArea);
        promptScroll.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));

        JPanel promptBlock = new JPanel(new BorderLayout(0, 6));
        promptBlock.setOpaque(false);
        JLabel promptInputLabel = new JLabel("Prompt Input");
        promptInputLabel.setFont(LABEL_FONT);
        promptInputLabel.setForeground(MUTED_TEXT);
        promptBlock.add(promptInputLabel, BorderLayout.NORTH);
        promptBlock.add(promptScroll, BorderLayout.CENTER);

        JPanel promptBottomRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        promptBottomRow.setOpaque(false);
        responseLengthField = new JTextField();
        responseLengthField.setFont(LABEL_FONT);
        responseLengthField.setBackground(FIELD_BG);
        responseLengthField.setForeground(INK);
        responseLengthField.setCaretColor(INK);
        responseLengthField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        responseLengthField.setPreferredSize(new Dimension(responseLengthField.getPreferredSize().width, 32));
        responseLengthField.setColumns(6);
        JPanel responseLengthPanel = new JPanel(new BorderLayout(0, 6));
        responseLengthPanel.setOpaque(false);
        JLabel responseLengthLabel = new JLabel("Response Length");
        responseLengthLabel.setFont(LABEL_FONT);
        responseLengthLabel.setForeground(INK);
        responseLengthPanel.add(responseLengthLabel, BorderLayout.NORTH);
        responseLengthPanel.add(responseLengthField, BorderLayout.CENTER);
        promptBottomRow.add(responseLengthPanel);

        givePromptBtn = new JButton("Give Prompt");
        givePromptBtn.setForeground(Color.WHITE);
        givePromptBtn.setBackground(MINT);
        givePromptBtn.setOpaque(true);
        givePromptBtn.setContentAreaFilled(true);
        givePromptBtn.setFocusPainted(false);
        givePromptBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        givePromptBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        givePromptBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                givePromptBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                givePromptBtn.setBackground(MINT);
            }
        });
        givePromptBtn.setFont(BTN_FONT);
        JPanel givePromptWrap = new JPanel();
        givePromptWrap.setOpaque(false);
        givePromptWrap.setLayout(new BoxLayout(givePromptWrap, BoxLayout.Y_AXIS));
        givePromptWrap.add(Box.createVerticalStrut(18));
        givePromptWrap.add(givePromptBtn);
        promptBottomRow.add(givePromptWrap);

        promptingBody.add(promptBlock, BorderLayout.CENTER);
        promptingBody.add(promptBottomRow, BorderLayout.SOUTH);
        promptingCard.add(promptingBody, BorderLayout.CENTER);
        promptingCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        promptingPage.add(promptingCard);
        pagePanel.add(promptingPage, "prompting");

        // Page: Team Management
        JPanel teamPage = new JPanel();
        teamPage.setOpaque(false);
        teamPage.setLayout(new BoxLayout(teamPage, BoxLayout.Y_AXIS));
        teamPage.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel teamCard = new JPanel();
        teamCard.setOpaque(true);
        teamCard.setBackground(CARD_BG);
        teamCard.setLayout(new BorderLayout(0, 14));
        teamCard.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(20, 22, 20, 22)));
        JLabel teamTitle = new JLabel("Team Management");
        teamTitle.setFont(SECTION_FONT);
        teamTitle.setForeground(INK);
        teamCard.add(teamTitle, BorderLayout.NORTH);

        JPanel teamBody = new JPanel(new BorderLayout(0, 14));
        teamBody.setOpaque(false);

        teamMemberNameField = new JTextField();
        teamMemberNameField.setFont(LABEL_FONT);
        teamMemberNameField.setBackground(FIELD_BG);
        teamMemberNameField.setForeground(INK);
        teamMemberNameField.setCaretColor(INK);
        teamMemberNameField.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));
        teamMemberNameField.setPreferredSize(new Dimension(teamMemberNameField.getPreferredSize().width, 32));
        teamMemberNameField.setColumns(16);
        JPanel teamMemberNamePanel = new JPanel(new BorderLayout(0, 6));
        teamMemberNamePanel.setOpaque(false);
        JLabel teamMemberNameLabel = new JLabel("Member Name");
        teamMemberNameLabel.setFont(LABEL_FONT);
        teamMemberNameLabel.setForeground(INK);
        teamMemberNamePanel.add(teamMemberNameLabel, BorderLayout.NORTH);
        teamMemberNamePanel.add(teamMemberNameField, BorderLayout.CENTER);

        JPanel teamFieldRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        teamFieldRow.setOpaque(false);
        teamFieldRow.add(teamMemberNamePanel);

        JPanel teamBtnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        teamBtnRow.setOpaque(false);
        addTeamMemberBtn = new JButton("Add Member");
        addTeamMemberBtn.setForeground(Color.WHITE);
        addTeamMemberBtn.setBackground(MINT);
        addTeamMemberBtn.setOpaque(true);
        addTeamMemberBtn.setContentAreaFilled(true);
        addTeamMemberBtn.setFocusPainted(false);
        addTeamMemberBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        addTeamMemberBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addTeamMemberBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                addTeamMemberBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                addTeamMemberBtn.setBackground(MINT);
            }
        });
        addTeamMemberBtn.setFont(BTN_FONT);
        removeTeamMemberBtn = new JButton("Remove Member");
        removeTeamMemberBtn.setForeground(Color.WHITE);
        removeTeamMemberBtn.setBackground(MINT);
        removeTeamMemberBtn.setOpaque(true);
        removeTeamMemberBtn.setContentAreaFilled(true);
        removeTeamMemberBtn.setFocusPainted(false);
        removeTeamMemberBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        removeTeamMemberBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        removeTeamMemberBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                removeTeamMemberBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                removeTeamMemberBtn.setBackground(MINT_DARK);
            }
        });
        removeTeamMemberBtn.setFont(BTN_FONT);
        teamBtnRow.add(addTeamMemberBtn);
        teamBtnRow.add(removeTeamMemberBtn);

        JLabel teamHint = new JLabel("Uses the Target Index field at the top of the screen.");
        teamHint.setFont(LABEL_FONT);
        teamHint.setForeground(MUTED_TEXT);

        teamBody.add(teamFieldRow, BorderLayout.NORTH);
        teamBody.add(teamBtnRow, BorderLayout.CENTER);
        teamBody.add(teamHint, BorderLayout.SOUTH);
        teamCard.add(teamBody, BorderLayout.CENTER);
        teamCard.setAlignmentX(Component.LEFT_ALIGNMENT);

        teamPage.add(teamCard);
        pagePanel.add(teamPage, "team");

        // Output card
        JPanel outputCard = new JPanel();
        outputCard.setOpaque(true);
        outputCard.setBackground(CARD_BG);
        outputCard.setLayout(new BorderLayout(0, 14));
        outputCard.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(20, 22, 20, 22)));
        JLabel outputTitle = new JLabel("Output");
        outputTitle.setFont(SECTION_FONT);
        outputTitle.setForeground(INK);
        outputCard.add(outputTitle, BorderLayout.NORTH);

        outputArea = new JTextArea(12, 60);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        outputArea.setBackground(FIELD_BG);
        outputArea.setForeground(INK);
        outputArea.setBorder(new EmptyBorder(8, 8, 8, 8));
        JScrollPane outScroll = new JScrollPane(outputArea);
        outScroll.setBorder(new CompoundBorder(new LineBorder(BORDER_COLOR, 1, true), new EmptyBorder(6, 10, 6, 10)));

        JPanel fileRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        fileRow.setOpaque(false);
        exportBtn = new JButton("Export to File");
        exportBtn.setForeground(Color.WHITE);
        exportBtn.setBackground(MINT);
        exportBtn.setOpaque(true);
        exportBtn.setContentAreaFilled(true);
        exportBtn.setFocusPainted(false);
        exportBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        exportBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        exportBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                exportBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                exportBtn.setBackground(MINT);
            }
        });
        exportBtn.setFont(BTN_FONT);
        loadBtn = new JButton("Load From File");
        loadBtn.setForeground(Color.WHITE);
        loadBtn.setBackground(MINT);
        loadBtn.setOpaque(true);
        loadBtn.setContentAreaFilled(true);
        loadBtn.setFocusPainted(false);
        loadBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        loadBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loadBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                loadBtn.setBackground(MINT_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                loadBtn.setBackground(MINT);
            }
        });
        loadBtn.setFont(BTN_FONT);
        exitBtn = new JButton("Exit");
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setBackground(RUST);
        exitBtn.setOpaque(true);
        exitBtn.setContentAreaFilled(true);
        exitBtn.setFocusPainted(false);
        exitBtn.setBorder(new EmptyBorder(9, 20, 9, 20));
        exitBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        exitBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                exitBtn.setBackground(RUST_DARK);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                exitBtn.setBackground(RUST);
            }
        });
        exitBtn.setFont(BTN_FONT);
        fileRow.add(exportBtn);
        fileRow.add(loadBtn);
        fileRow.add(exitBtn);

        outputCard.add(outScroll, BorderLayout.CENTER);
        outputCard.add(fileRow, BorderLayout.SOUTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        pagePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(pagePanel);
        center.add(Box.createVerticalStrut(18));
        outputCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(outputCard);

        JScrollPane scroll = new JScrollPane(center);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        main.add(scroll, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);

        // action listeners
        addPersonalPlanBtn.addActionListener(this);
        addProPlanBtn.addActionListener(this);
        displayAllBtn.addActionListener(this);
        checkPlanTypeBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        givePromptBtn.addActionListener(this);
        addTeamMemberBtn.addActionListener(this);
        removeTeamMemberBtn.addActionListener(this);
        exportBtn.addActionListener(this);
        loadBtn.addActionListener(this);
        exitBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 820);
        setMinimumSize(new Dimension(1000, 700));
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // index validation method
    private int getDisplayNumber() {
        int displayNumber = -1;
        try {
            int value = Integer.parseInt(indexField.getText().trim());
            if (value >= 0 && value < planList.size()) {
                displayNumber = value;
            } else {
                JOptionPane.showMessageDialog(this,
                        "Index out of range. Valid range is 0 to " + (planList.size() - 1) + ".",
                        "Invalid Index", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid integer for the index number.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
        return displayNumber;
    }

    // Action handling
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == addPersonalPlanBtn) {
            addPersonalPlan();
        } else if (source == addProPlanBtn) {
            addProPlan();
        } else if (source == displayAllBtn) {
            displayAll();
        } else if (source == checkPlanTypeBtn) {
            int index = getDisplayNumber();
            if (index != -1) {
                checkPlanType(index);
            }
        } else if (source == clearBtn) {
            clearAllFields();
        } else if (source == givePromptBtn) {
            givePrompt();
        } else if (source == addTeamMemberBtn) {
            addTeamMember();
        } else if (source == removeTeamMemberBtn) {
            removeTeamMember();
        } else if (source == exportBtn) {
            exportToFile();
        } else if (source == loadBtn) {
            loadFromFile();
        } else if (source == exitBtn) {
            System.exit(0);
        }
    }

    private void addPersonalPlan() {
        try {
            String name = modelNameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int paramCount = Integer.parseInt(parameterCountField.getText().trim());
            String contextWindow = contextWindowField.getText().trim();
            int promptsQuota = Integer.parseInt(promptsQuotaField.getText().trim());

            // Store the new object in the single parent-type ArrayList.
            AIModel plan = new PersonalPlan(name, price, paramCount, contextWindow, promptsQuota);
            planList.add(plan);
            outputArea.append("Personal Plan added at index " + (planList.size() - 1) + ".\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric values for price, parameter count and prompts quota.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addProPlan() {
        try {
            String name = modelNameField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int paramCount = Integer.parseInt(parameterCountField.getText().trim());
            String contextWindow = contextWindowField.getText().trim();
            int teamSlots = Integer.parseInt(teamSlotsField.getText().trim());

            // Store the new object in the single parent-type ArrayList.
            AIModel plan = new ProPlan(name, price, paramCount, contextWindow, teamSlots);
            planList.add(plan);
            outputArea.append("Pro Plan added at index " + (planList.size() - 1) + ".\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric values for price, parameter count and team slots.",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayAll() {
        outputArea.setText("");
        if (planList.isEmpty()) {
            outputArea.append("No plans available.\n");
            return;
        }
        for (int i = 0; i < planList.size(); i++) {
            outputArea.append("Index: " + i + 1 + "\n");
            outputArea.append(planList.get(i).display() + "\n");
            outputArea.append("------------------------------\n");
        }
    }

    private void checkPlanType(int index) {
        AIModel model = planList.get(index);
        if (model instanceof PersonalPlan) {
            outputArea.append("Index " + index + " is a Personal Plan.\n");
        } else if (model instanceof ProPlan) {
            outputArea.append("Index " + index + " is a Pro Plan.\n");
        } else {
            outputArea.append("Index " + index + " is neither a Personal Plan nor a Pro Plan.\n");
        }
        
    }

    private void givePrompt() {
        int index = getDisplayNumber();
        if (index != -1) {
            AIModel model = planList.get(index);
            if (model instanceof PersonalPlan) {
                PersonalPlan personalPlan = (PersonalPlan) model;
                try {
                    String promptText = promptInputArea.getText().trim();
                    int responseLength = Integer.parseInt(responseLengthField.getText().trim());
                    String result = personalPlan.enterPrompt(promptText, responseLength);
                    outputArea.append(result + "\n------------------------------\n");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a valid integer for response length.",
                            "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this,
                        "Giving a prompt is only available for Personal Plan subscriptions.",
                        "Invalid Operation", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void addTeamMember() {
        int index = getDisplayNumber();
        if (index != -1) {
            AIModel model = planList.get(index);
            if (model instanceof ProPlan) {
                ProPlan proPlan = (ProPlan) model;
                String memberName = teamMemberNameField.getText().trim();
                String result = proPlan.addTeamMember(memberName);
                outputArea.append(result + "\n------------------------------\n");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Team collaboration is only available for Pro Plan subscriptions.",
                        "Invalid Operation", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void removeTeamMember() {
        int index = getDisplayNumber();
        if (index != -1) {
            AIModel model = planList.get(index);
            if (model instanceof ProPlan) {
                ProPlan proPlan = (ProPlan) model;
                String memberName = teamMemberNameField.getText().trim();
                String result = proPlan.removeTeamMember(memberName);
                outputArea.append(result + "\n------------------------------\n");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Team collaboration is only available for Pro Plan subscriptions.",
                        "Invalid Operation", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void exportToFile() {
        if (planList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "There are no plans to export.",
                    "Nothing to Export", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try (PrintWriter writer = new PrintWriter(new FileOutputStream("subscriptions.txt"))) {
            for (int i = 0; i < planList.size(); i++) {
                AIModel model = planList.get(i);
                writer.println("Index: " + i);
                writer.println(model.display());
                writer.println("------------------------------");
            }
            outputArea.append("Data exported successfully to subscriptions.txt\n");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error exporting data: " + ex.getMessage(),
                    "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadFromFile() {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream("subscriptions.txt")))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error loading file: " + ex.getMessage(),
                    "Load Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JTextArea loadedArea = new JTextArea(content.toString(), 20, 50);
        loadedArea.setEditable(false);
        loadedArea.setBackground(FIELD_BG);
        loadedArea.setForeground(INK);
        JFrame loadFrame = new JFrame("Loaded Subscriptions");
        loadFrame.getContentPane().setBackground(PAGE_BG_A);
        loadFrame.add(new JScrollPane(loadedArea));
        loadFrame.pack();
        loadFrame.setLocationRelativeTo(this);
        loadFrame.setVisible(true);
    }

    private void clearAllFields() {
        modelNameField.setText("");
        priceField.setText("");
        parameterCountField.setText("");
        contextWindowField.setText("");
        promptsQuotaField.setText("");
        teamSlotsField.setText("");
        indexField.setText("");
        promptInputArea.setText("");
        responseLengthField.setText("");
        teamMemberNameField.setText("");
    }

    // main function calls constructor
    public static void main(String[] args) {
        new SubscriptionGUI();
    }
}
