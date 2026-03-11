package cn.localhost01.seal.gui;

import cn.localhost01.seal.SealUtil;
import cn.localhost01.seal.configuration.SealCircle;
import cn.localhost01.seal.configuration.SealConfiguration;
import cn.localhost01.seal.configuration.SealFont;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;

public class SealGeneratorGUI extends JFrame {

    private static final Color PRIMARY_COLOR = new Color(25, 118, 210);
    private static final Color ACCENT_COLOR = new Color(244, 67, 54);
    private static final Color BACKGROUND_COLOR = new Color(250, 250, 250);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(33, 33, 33);
    private static final Color DISABLED_TEXT_COLOR = new Color(117, 117, 117);

    private static final Font TITLE_FONT = new Font("Microsoft YaHei", Font.BOLD, 18);
    private static final Font SUBTITLE_FONT = new Font("Microsoft YaHei", Font.BOLD, 14);
    private static final Font LABEL_FONT = new Font("Microsoft YaHei", Font.PLAIN, 14);
    private static final Font INPUT_FONT = new Font("Microsoft YaHei", Font.PLAIN, 14);
    private static final Font BUTTON_FONT = new Font("Microsoft YaHei", Font.BOLD, 14);

    private JTabbedPane tabbedPane;
    private JLabel previewLabel;
    private BufferedImage currentSealImage;
    private JLabel statusBar;
    private Color currentColor = Color.RED;

    private JTextField officialMainText;
    private JTextField officialViceText;
    private JTextField officialCenterText;
    private JTextField officialTitleText;
    private JComboBox<String> officialFontFamily;
    private JSpinner officialImageSize;
    private JSpinner mainFontSize;
    private JSpinner mainFontMargin;
    private JSpinner mainFontSpace;
    private JSpinner viceFontSize;
    private JSpinner centerFontSize;
    private JCheckBox mainBoldCheckBox;

    private JTextField personNameText;
    private JSpinner personImageSize;
    private JSpinner personFontSize;
    private JSpinner personLineSize;
    private JCheckBox addYinCheckBox;

    private JComboBox<String> sealTypeCombo;
    private JPanel configPanelContainer;
    private CardLayout cardLayout;

    public SealGeneratorGUI() {
        setTitle("电子印章生成器 - SealUtil");
        setSize(1200, 800);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        initComponents();
        initMenuBar();
        initToolBar();
        initLayout();
        initStatusBar();

        setVisible(true);
        autoGeneratePreview();
    }

    private void initComponents() {
        previewLabel = new JLabel();
        previewLabel.setHorizontalAlignment(JLabel.CENTER);
        previewLabel.setVerticalAlignment(JLabel.CENTER);
        previewLabel.setBackground(Color.WHITE);
        previewLabel.setOpaque(true);
        previewLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10),
                BorderFactory.createLineBorder(new Color(224, 224, 224))
        ));

        officialMainText = createStyledTextField("欢乐无敌制图网淘宝店专用章");
        officialViceText = createStyledTextField("正版认证");
        officialCenterText = createStyledTextField("★");
        officialTitleText = createStyledTextField("");

        String[] fontNames = SealFont.getSupportFontNames();
        officialFontFamily = new JComboBox<>(fontNames);
        officialFontFamily.setFont(INPUT_FONT);
        officialFontFamily.setSelectedItem("宋体");

        officialImageSize = new JSpinner(new SpinnerNumberModel(300, 200, 800, 10));
        officialImageSize.setFont(INPUT_FONT);

        mainFontSize = new JSpinner(new SpinnerNumberModel(25, 10, 100, 1));
        viceFontSize = new JSpinner(new SpinnerNumberModel(20, 10, 80, 1));
        viceFontSize.setFont(INPUT_FONT);
        centerFontSize = new JSpinner(new SpinnerNumberModel(25, 10, 150, 1));
        centerFontSize.setFont(INPUT_FONT);
        mainFontSize.setFont(INPUT_FONT);

        mainFontMargin = new JSpinner(new SpinnerNumberModel(10, 0, 100, 1));
        mainFontMargin.setFont(INPUT_FONT);

        mainFontSpace = new JSpinner(new SpinnerNumberModel(12.0, 0.0, 100.0, 0.5));
        mainFontSpace.setFont(INPUT_FONT);

        mainBoldCheckBox = new JCheckBox("粗体", true);
        mainBoldCheckBox.setFont(LABEL_FONT);
        mainBoldCheckBox.setBackground(CARD_COLOR);

        personNameText = createStyledTextField("张三");
        personImageSize = new JSpinner(new SpinnerNumberModel(300, 200, 600, 10));
        personImageSize.setFont(INPUT_FONT);
        personFontSize = new JSpinner(new SpinnerNumberModel(120, 50, 200, 5));
        personFontSize.setFont(INPUT_FONT);
        personLineSize = new JSpinner(new SpinnerNumberModel(16, 1, 50, 1));
        personLineSize.setFont(INPUT_FONT);
        addYinCheckBox = new JCheckBox("添加\"印\"字", true);
        addYinCheckBox.setFont(LABEL_FONT);
        addYinCheckBox.setBackground(CARD_COLOR);

        String[] sealTypes = {"圆形公章", "椭圆公章", "方形私章"};
        sealTypeCombo = new JComboBox<>(sealTypes);
        sealTypeCombo.setFont(SUBTITLE_FONT);
        sealTypeCombo.setSelectedIndex(0);
        sealTypeCombo.addActionListener(e -> switchSealType());
    }

    private JTextField createStyledTextField(String text) {
        JTextField field = new JTextField(text, 20);
        field.setFont(INPUT_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
                        BorderFactory.createEmptyBorder(4, 7, 4, 7)
                ));
            }

            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200)),
                        BorderFactory.createEmptyBorder(5, 8, 5, 8)
                ));
            }
        });
        return field;
    }

    private void initMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(BACKGROUND_COLOR);

        JMenu fileMenu = new JMenu("文件");
        fileMenu.setFont(SUBTITLE_FONT);

        JMenuItem newItem = new JMenuItem("新建");
        newItem.setFont(LABEL_FONT);

        JMenuItem saveItem = new JMenuItem("保存印章");
        saveItem.setFont(LABEL_FONT);
        saveItem.addActionListener(e -> saveSealImage());

        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.setFont(LABEL_FONT);
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu editMenu = new JMenu("编辑");
        editMenu.setFont(SUBTITLE_FONT);
        JMenuItem resetItem = new JMenuItem("重置");
        resetItem.setFont(LABEL_FONT);
        editMenu.add(resetItem);

        JMenu helpMenu = new JMenu("帮助");
        helpMenu.setFont(SUBTITLE_FONT);
        JMenuItem aboutItem = new JMenuItem("关于");
        aboutItem.setFont(LABEL_FONT);
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void initToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBackground(BACKGROUND_COLOR);
        toolBar.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        JLabel typeLabel = new JLabel("印章类型: ");
        typeLabel.setFont(SUBTITLE_FONT);
        typeLabel.setForeground(TEXT_COLOR);

        JButton saveBtn = createStyledButton("保存印章", PRIMARY_COLOR);
        saveBtn.addActionListener(e -> saveSealImage());

        JButton previewBtn = createStyledButton("刷新预览", PRIMARY_COLOR);
        previewBtn.addActionListener(e -> refreshPreview());

        JButton colorBtn = createStyledButton("选择颜色", ACCENT_COLOR);
        colorBtn.addActionListener(e -> chooseColor());

        toolBar.add(typeLabel);
        toolBar.add(Box.createHorizontalStrut(10));
        toolBar.add(sealTypeCombo);
        toolBar.add(Box.createHorizontalGlue());
        toolBar.add(previewBtn);
        toolBar.add(Box.createHorizontalStrut(10));
        toolBar.add(colorBtn);
        toolBar.add(Box.createHorizontalStrut(10));
        toolBar.add(saveBtn);

        add(toolBar, BorderLayout.NORTH);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        return button;
    }

    private void initLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(BACKGROUND_COLOR);

        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.setBackground(BACKGROUND_COLOR);

        cardLayout = new CardLayout();
        configPanelContainer = new JPanel(cardLayout);
        configPanelContainer.setBackground(BACKGROUND_COLOR);

        configPanelContainer.add(createOfficialSealPanel(), "OFFICIAL");
        configPanelContainer.add(createPersonSealPanel(), "PERSON");

        leftPanel.add(configPanelContainer, BorderLayout.CENTER);

        JPanel previewPanel = new JPanel(new BorderLayout(10, 10));
        previewPanel.setBorder(createTitledBorder("实时预览"));
        previewPanel.setBackground(BACKGROUND_COLOR);

        JScrollPane previewScroll = new JScrollPane(previewLabel);
        previewScroll.setBorder(null);
        previewScroll.getViewport().setBackground(Color.WHITE);
        previewPanel.add(previewScroll, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        actionPanel.setBackground(BACKGROUND_COLOR);

        JButton generateBtn = createStyledButton("生成印章", PRIMARY_COLOR);
        generateBtn.setPreferredSize(new Dimension(150, 45));
        generateBtn.addActionListener(e -> refreshPreview());

        actionPanel.add(generateBtn);
        previewPanel.add(actionPanel, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, previewPanel);
        splitPane.setDividerLocation(500);
        splitPane.setResizeWeight(0.4);
        splitPane.setBackground(BACKGROUND_COLOR);
        splitPane.setBorder(null);

        mainPanel.add(splitPane, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }

    private void initStatusBar() {
        statusBar = new JLabel("就绪");
        statusBar.setFont(LABEL_FONT);
        statusBar.setForeground(DISABLED_TEXT_COLOR);
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(224, 224, 224)),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        statusBar.setBackground(BACKGROUND_COLOR);
        statusBar.setOpaque(true);
        add(statusBar, BorderLayout.SOUTH);
    }

    private TitledBorder createTitledBorder(String title) {
        TitledBorder border = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(224, 224, 224)),
                title,
                TitledBorder.LEFT,
                TitledBorder.TOP,
                SUBTITLE_FONT,
                PRIMARY_COLOR
        );
        return border;
    }

    private JPanel createOfficialSealPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(10, 0, 10, 0));

        JPanel basicPanel = createSectionPanel("基本设置");
        basicPanel.add(createInputRow("主文字", officialMainText, "印章外圈弧形文字"));
        basicPanel.add(createInputRow("副文字", officialViceText, "印章底部文字"));
        basicPanel.add(createInputRow("中心文字", officialCenterText, "印章中心内容（如★）"));
        basicPanel.add(createInputRow("标题文字", officialTitleText, "顶部标题文字（可选）"));

        JPanel fontPanel = createSectionPanel("字体设置");
        fontPanel.add(createComboRow("字体", officialFontFamily));
        fontPanel.add(createSpinnerRow("主文字大小", mainFontSize, "pt"));
        fontPanel.add(createSpinnerRow("主文字边距", mainFontMargin, "px"));
        fontPanel.add(createDoubleSpinnerRow("主文字间距", mainFontSpace, "pt"));
        fontPanel.add(createSpinnerRow("副文字大小", viceFontSize, "pt"));
        fontPanel.add(createSpinnerRow("中心文字大小", centerFontSize, "pt"));
        fontPanel.add(createCheckBoxRow(mainBoldCheckBox));

        JPanel sizePanel = createSectionPanel("尺寸与颜色");
        sizePanel.add(createSpinnerRow("图片尺寸", officialImageSize, "px"));
        JPanel colorRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        colorRow.setBackground(CARD_COLOR);
        JLabel colorLabel = new JLabel("印章颜色:");
        colorLabel.setFont(LABEL_FONT);
        JButton colorBtn = new JButton("选择颜色");
        colorBtn.setFont(LABEL_FONT);
        colorBtn.setBackground(ACCENT_COLOR);
        colorBtn.setForeground(Color.WHITE);
        colorBtn.setFocusPainted(false);
        colorBtn.setBorderPainted(false);
        colorBtn.addActionListener(e -> chooseColor());
        colorRow.add(colorLabel);
        colorRow.add(colorBtn);
        sizePanel.add(colorRow);

        mainPanel.add(basicPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(fontPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(sizePanel);
        mainPanel.add(Box.createVerticalGlue());

        return mainPanel;
    }

    private JPanel createPersonSealPanel() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(10, 0, 10, 0));

        JPanel basicPanel = createSectionPanel("基本设置");
        basicPanel.add(createInputRow("姓名", personNameText, "请输入2-4个汉字"));

        JPanel sizePanel = createSectionPanel("尺寸设置");
        sizePanel.add(createSpinnerRow("图片尺寸", personImageSize, "px"));
        sizePanel.add(createSpinnerRow("字体大小", personFontSize, "pt"));
        sizePanel.add(createSpinnerRow("边框宽度", personLineSize, "px"));
        sizePanel.add(createCheckBoxRow(addYinCheckBox));

        mainPanel.add(basicPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(sizePanel);
        mainPanel.add(Box.createVerticalGlue());

        return mainPanel;
    }

    private JPanel createSectionPanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
                createTitledBorder(title),
                new EmptyBorder(10, 15, 15, 15)
        ));
        return panel;
    }

    private JPanel createInputRow(String labelText, JTextField textField, String tooltip) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(CARD_COLOR);
        panel.setMaximumSize(new Dimension(450, 45));

        JLabel label = new JLabel(labelText + ":");
        label.setFont(LABEL_FONT);
        label.setPreferredSize(new Dimension(100, 25));
        textField.setToolTipText(tooltip);

        panel.add(label);
        panel.add(textField);

        return panel;
    }

    private JPanel createSpinnerRow(String labelText, JSpinner spinner, String unit) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(CARD_COLOR);
        panel.setMaximumSize(new Dimension(450, 45));

        JLabel label = new JLabel(labelText + ":");
        label.setFont(LABEL_FONT);
        label.setPreferredSize(new Dimension(100, 25));

        panel.add(label);
        panel.add(spinner);
        panel.add(new JLabel(unit));

        return panel;
    }

    private JPanel createDoubleSpinnerRow(String labelText, JSpinner spinner, String unit) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(CARD_COLOR);
        panel.setMaximumSize(new Dimension(450, 45));

        JLabel label = new JLabel(labelText + ":");
        label.setFont(LABEL_FONT);
        label.setPreferredSize(new Dimension(100, 25));

        JSpinner.NumberEditor editor = new JSpinner.NumberEditor(spinner, "0.0");
        spinner.setEditor(editor);

        panel.add(label);
        panel.add(spinner);
        panel.add(new JLabel(unit));

        return panel;
    }

    private JPanel createComboRow(String labelText, JComboBox<String> combo) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panel.setBackground(CARD_COLOR);
        panel.setMaximumSize(new Dimension(450, 45));

        JLabel label = new JLabel(labelText + ":");
        label.setFont(LABEL_FONT);
        label.setPreferredSize(new Dimension(100, 25));

        panel.add(label);
        panel.add(combo);

        return panel;
    }

    private JPanel createCheckBoxRow(JCheckBox checkBox) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 110, 8));
        panel.setBackground(CARD_COLOR);
        panel.setMaximumSize(new Dimension(450, 45));
        panel.add(checkBox);
        return panel;
    }

    private void switchSealType() {
        int index = sealTypeCombo.getSelectedIndex();
        if (index == 2) {
            cardLayout.show(configPanelContainer, "PERSON");
        } else {
            cardLayout.show(configPanelContainer, "OFFICIAL");
        }
        autoGeneratePreview();
    }

    private void chooseColor() {
        Color selectedColor = JColorChooser.showDialog(this, "选择印章颜色", currentColor);
        if (selectedColor != null) {
            currentColor = selectedColor;
            setStatus("颜色已选择: RGB(" + currentColor.getRed() + "," +
                    currentColor.getGreen() + "," + currentColor.getBlue() + ")");
        }
    }

    private void autoGeneratePreview() {
        SwingUtilities.invokeLater(this::refreshPreview);
    }

    private void refreshPreview() {
        try {
            if (sealTypeCombo.getSelectedIndex() == 2) {
                generatePersonSeal();
            } else {
                generateOfficialSeal();
            }

            if (currentSealImage != null) {
                ImageIcon icon = new ImageIcon(currentSealImage);
                previewLabel.setIcon(icon);
                previewLabel.setText("");
            }

            setStatus("印章生成成功！");
        } catch (Exception e) {
            setStatusError("生成失败: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void generateOfficialSeal() throws Exception {
        SealConfiguration configuration = new SealConfiguration();
        int imageSize = (int) officialImageSize.getValue();
        int radius = imageSize / 2 - 10;

        SealFont mainFont = new SealFont();
        mainFont.setBold(mainBoldCheckBox.isSelected());
        mainFont.setFontFamily((String) officialFontFamily.getSelectedItem());
        mainFont.setFontText(officialMainText.getText());
        mainFont.setFontSize((int) mainFontSize.getValue());
        mainFont.setMarginSize((int) mainFontMargin.getValue());
        mainFont.setFontSpace((Double) mainFontSpace.getValue());

        SealFont viceFont = new SealFont();
        viceFont.setBold(true);
        viceFont.setFontFamily((String) officialFontFamily.getSelectedItem());
        viceFont.setFontText(officialViceText.getText());
        viceFont.setFontSize((int) viceFontSize.getValue());
        viceFont.setMarginSize(5);
        viceFont.setFontSpace(12.0);

        SealFont centerFont = new SealFont();
        centerFont.setBold(true);
        centerFont.setFontFamily((String) officialFontFamily.getSelectedItem());
        centerFont.setFontText(officialCenterText.getText());
        centerFont.setFontSize((int) centerFontSize.getValue());

        configuration.setMainFont(mainFont);
        configuration.setViceFont(viceFont);
        configuration.setCenterFont(centerFont);

        if (!officialTitleText.getText().trim().isEmpty()) {
            SealFont titleFont = new SealFont();
            titleFont.setBold(true);
            titleFont.setFontFamily((String) officialFontFamily.getSelectedItem());
            titleFont.setFontText(officialTitleText.getText());
            titleFont.setFontSize(22);
            titleFont.setMarginSize(27);
            configuration.setTitleFont(titleFont);
        }

        configuration.setImageSize(imageSize);
        configuration.setBackgroudColor(currentColor);

        if (sealTypeCombo.getSelectedIndex() == 0) {
            int circleRadius = 140;
            if (imageSize != 300) {
                circleRadius = imageSize * 140 / 300;
            }
            configuration.setBorderCircle(new SealCircle(3, circleRadius, circleRadius));
            configuration.setBorderInnerCircle(new SealCircle(1, circleRadius - 5, circleRadius - 5));
            int innerRadius = circleRadius - 35;
            configuration.setInnerCircle(new SealCircle(2, innerRadius, innerRadius));
        } else {
            configuration.setBorderCircle(new SealCircle(3, 140, 100));
            configuration.setBorderInnerCircle(new SealCircle(1, 135, 95));
            configuration.setInnerCircle(new SealCircle(2, 85, 45));
        }

        currentSealImage = SealUtil.buildSeal(configuration);
    }

    private void generatePersonSeal() throws Exception {
        String name = personNameText.getText().trim();
        if (name.length() < 2 || name.length() > 4) {
            throw new Exception("姓名必须是2-4个汉字！");
        }

        int imageSize = (int) personImageSize.getValue();
        int lineSize = (int) personLineSize.getValue();
        SealFont font = new SealFont();
        font.setFontSize((int) personFontSize.getValue())
                .setBold(true)
                .setFontText(name);

        String addString = addYinCheckBox.isSelected() ? "印" : null;
        currentSealImage = SealUtil.buildPersonSeal(imageSize, lineSize, font, addString);
    }

    private void saveSealImage() {
        if (currentSealImage == null) {
            showWarning("请先生成印章！");
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("PNG图片 (*.png)", "png"));
        fileChooser.setSelectedFile(new File("印章.png"));

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                if (!file.getName().toLowerCase().endsWith(".png")) {
                    file = new File(file.getAbsolutePath() + ".png");
                }
                ImageIO.write(currentSealImage, "png", file);
                setStatus("印章已保存: " + file.getName());
                showStatus("印章成功保存到: " + file.getAbsolutePath());
            } catch (IOException e) {
                setStatusError("保存失败");
                showError("保存失败: " + e.getMessage());
            }
        }
    }

    private void setStatus(String message) {
        statusBar.setText(message);
        statusBar.setForeground(DISABLED_TEXT_COLOR);
    }

    private void setStatusError(String message) {
        statusBar.setText("错误: " + message);
        statusBar.setForeground(ACCENT_COLOR);
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
                "电子印章生成器 v2.0\n\n" +
                        "基于 SealUtil 核心库开发\n\n" +
                        "功能特性:\n" +
                        "✓ 圆形公章生成\n" +
                        "✓ 椭圆公章生成\n" +
                        "✓ 方形私章生成\n" +
                        "✓ 实时预览\n" +
                        "✓ 自定义颜色和字体",
                "关于",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void showStatus(String message) {
        JOptionPane.showMessageDialog(this, message, "提示", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "警告", JOptionPane.WARNING_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "错误", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new SealGeneratorGUI();
        });
    }
}
