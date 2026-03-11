package cn.localhost01.seal.gui;

import cn.localhost01.seal.SealUtil;
import cn.localhost01.seal.configuration.SealCircle;
import cn.localhost01.seal.configuration.SealConfiguration;
import cn.localhost01.seal.configuration.SealFont;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * 公章生成面板
 * 提供圆形公章的参数配置和生成功能
 */
public class OfficialSealPanel extends JPanel {

    private SealGeneratorGUI parent;

    private JTextField mainTextField;
    private JComboBox<String> mainFontFamilyCombo;
    private JSpinner mainFontSizeSpinner;
    private JSpinner mainFontSpaceSpinner;
    private JCheckBox mainBoldCheck;

    private JTextField viceTextField;
    private JComboBox<String> viceFontFamilyCombo;
    private JSpinner viceFontSizeSpinner;
    private JSpinner viceFontSpaceSpinner;
    private JCheckBox viceBoldCheck;

    private JTextField centerTextField;
    private JComboBox<String> centerFontFamilyCombo;
    private JSpinner centerFontSizeSpinner;
    private JCheckBox centerBoldCheck;

    private JSpinner imageSizeSpinner;
    private JComboBox<String> colorCombo;

    private JSpinner borderLineSizeSpinner;
    private JSpinner borderWidthSpinner;
    private JSpinner borderHeightSpinner;

    private JSpinner innerBorderLineSizeSpinner;
    private JSpinner innerBorderWidthSpinner;
    private JSpinner innerBorderHeightSpinner;

    private JSpinner innerCircleLineSizeSpinner;
    private JSpinner innerCircleWidthSpinner;
    private JSpinner innerCircleHeightSpinner;

    private static final String[] FONT_FAMILIES = {"宋体", "楷体", "黑体", "微软雅黑", "仿宋", "隶书"};
    private static final String[] COLORS = {"红色", "蓝色", "黑色"};

    public OfficialSealPanel(SealGeneratorGUI parent) {
        this.parent = parent;
        initializeUI();
        setupLayout();
        setupDefaultValues();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(Color.WHITE);

        mainTextField = createTextField("欢乐无敌制图网淘宝店专用章", 20);
        mainFontFamilyCombo = new JComboBox<>(FONT_FAMILIES);
        mainFontFamilyCombo.setSelectedItem("楷体");
        mainFontSizeSpinner = new JSpinner(new SpinnerNumberModel(25, 10, 100, 1));
        mainFontSpaceSpinner = new JSpinner(new SpinnerNumberModel(12.0, 0.0, 50.0, 1.0));
        mainBoldCheck = new JCheckBox("加粗", true);

        viceTextField = createTextField("正版认证", 20);
        viceFontFamilyCombo = new JComboBox<>(FONT_FAMILIES);
        viceFontFamilyCombo.setSelectedItem("宋体");
        viceFontSizeSpinner = new JSpinner(new SpinnerNumberModel(22, 10, 100, 1));
        viceFontSpaceSpinner = new JSpinner(new SpinnerNumberModel(12.0, 0.0, 50.0, 1.0));
        viceBoldCheck = new JCheckBox("加粗", true);

        centerTextField = createTextField("发货专用", 20);
        centerFontFamilyCombo = new JComboBox<>(FONT_FAMILIES);
        centerFontFamilyCombo.setSelectedItem("宋体");
        centerFontSizeSpinner = new JSpinner(new SpinnerNumberModel(25, 10, 100, 1));
        centerBoldCheck = new JCheckBox("加粗", true);

        imageSizeSpinner = new JSpinner(new SpinnerNumberModel(300, 100, 800, 10));
        colorCombo = new JComboBox<>(COLORS);
        colorCombo.setSelectedItem("红色");

        borderLineSizeSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 10, 1));
        borderWidthSpinner = new JSpinner(new SpinnerNumberModel(140, 50, 400, 5));
        borderHeightSpinner = new JSpinner(new SpinnerNumberModel(100, 50, 400, 5));

        innerBorderLineSizeSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        innerBorderWidthSpinner = new JSpinner(new SpinnerNumberModel(135, 50, 400, 5));
        innerBorderHeightSpinner = new JSpinner(new SpinnerNumberModel(95, 50, 400, 5));

        innerCircleLineSizeSpinner = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
        innerCircleWidthSpinner = new JSpinner(new SpinnerNumberModel(85, 20, 300, 5));
        innerCircleHeightSpinner = new JSpinner(new SpinnerNumberModel(45, 20, 300, 5));
    }

    private JTextField createTextField(String text, int columns) {
        JTextField field = new JTextField(text, columns);
        field.setFont(new Font("微软雅黑", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(5, 8, 5, 8)
        ));
        return field;
    }

    private void setupLayout() {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        contentPanel.add(createTextSettingsPanel());
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(createCircleSettingsPanel());
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(createImageSettingsPanel());
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(createButtonPanel());
        contentPanel.add(Box.createVerticalGlue());

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createTextSettingsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(createSectionBorder("文字设置"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("主文字:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        panel.add(mainTextField, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 4; gbc.gridy = row;
        panel.add(createLabel("字体:"), gbc);
        gbc.gridx = 5;
        panel.add(mainFontFamilyCombo, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("字号:"), gbc);
        gbc.gridx = 1;
        panel.add(mainFontSizeSpinner, gbc);

        gbc.gridx = 2;
        panel.add(createLabel("间距:"), gbc);
        gbc.gridx = 3;
        panel.add(mainFontSpaceSpinner, gbc);

        gbc.gridx = 4;
        panel.add(mainBoldCheck, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 6;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(new JSeparator(), gbc);
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("副文字:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        panel.add(viceTextField, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 4;
        panel.add(createLabel("字体:"), gbc);
        gbc.gridx = 5;
        panel.add(viceFontFamilyCombo, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("字号:"), gbc);
        gbc.gridx = 1;
        panel.add(viceFontSizeSpinner, gbc);

        gbc.gridx = 2;
        panel.add(createLabel("间距:"), gbc);
        gbc.gridx = 3;
        panel.add(viceFontSpaceSpinner, gbc);

        gbc.gridx = 4;
        panel.add(viceBoldCheck, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 6;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(new JSeparator(), gbc);
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("中心文字:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        panel.add(centerTextField, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 4;
        panel.add(createLabel("字体:"), gbc);
        gbc.gridx = 5;
        panel.add(centerFontFamilyCombo, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("字号:"), gbc);
        gbc.gridx = 1;
        panel.add(centerFontSizeSpinner, gbc);

        gbc.gridx = 2;
        panel.add(centerBoldCheck, gbc);

        return panel;
    }

    private JPanel createCircleSettingsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(createSectionBorder("圆圈设置"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("外边框:"), gbc);
        gbc.gridx = 1;
        panel.add(createLabel("线宽"), gbc);
        gbc.gridx = 2;
        panel.add(borderLineSizeSpinner, gbc);
        gbc.gridx = 3;
        panel.add(createLabel("宽度"), gbc);
        gbc.gridx = 4;
        panel.add(borderWidthSpinner, gbc);
        gbc.gridx = 5;
        panel.add(createLabel("高度"), gbc);
        gbc.gridx = 6;
        panel.add(borderHeightSpinner, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("内边框:"), gbc);
        gbc.gridx = 1;
        panel.add(createLabel("线宽"), gbc);
        gbc.gridx = 2;
        panel.add(innerBorderLineSizeSpinner, gbc);
        gbc.gridx = 3;
        panel.add(createLabel("宽度"), gbc);
        gbc.gridx = 4;
        panel.add(innerBorderWidthSpinner, gbc);
        gbc.gridx = 5;
        panel.add(createLabel("高度"), gbc);
        gbc.gridx = 6;
        panel.add(innerBorderHeightSpinner, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(createLabel("内环线:"), gbc);
        gbc.gridx = 1;
        panel.add(createLabel("线宽"), gbc);
        gbc.gridx = 2;
        panel.add(innerCircleLineSizeSpinner, gbc);
        gbc.gridx = 3;
        panel.add(createLabel("宽度"), gbc);
        gbc.gridx = 4;
        panel.add(innerCircleWidthSpinner, gbc);
        gbc.gridx = 5;
        panel.add(createLabel("高度"), gbc);
        gbc.gridx = 6;
        panel.add(innerCircleHeightSpinner, gbc);

        return panel;
    }

    private JPanel createImageSettingsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(createSectionBorder("图像设置"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(createLabel("图像尺寸:"), gbc);
        gbc.gridx = 1;
        panel.add(imageSizeSpinner, gbc);
        gbc.gridx = 2;
        panel.add(createLabel("像素"), gbc);

        gbc.gridx = 3;
        panel.add(createLabel("颜色:"), gbc);
        gbc.gridx = 4;
        panel.add(colorCombo, gbc);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBackground(Color.WHITE);

        JButton previewButton = createStyledButton("预览", new Color(70, 130, 180));
        JButton saveButton = createStyledButton("保存", new Color(46, 139, 87));
        JButton resetButton = createStyledButton("重置", new Color(220, 20, 60));

        previewButton.addActionListener(this::onPreview);
        saveButton.addActionListener(this::onSave);
        resetButton.addActionListener(this::onReset);

        panel.add(previewButton);
        panel.add(saveButton);
        panel.add(resetButton);

        return panel;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("微软雅黑", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(100, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });

        return button;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("微软雅黑", Font.PLAIN, 13));
        return label;
    }

    private JSeparator createSeparator() {
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(220, 220, 220));
        return sep;
    }

    private TitledBorder createSectionBorder(String title) {
        return BorderFactory.createTitledBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            title,
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("微软雅黑", Font.BOLD, 14),
            new Color(70, 130, 180)
        );
    }

    private void setupDefaultValues() {
    }

    private void onPreview(ActionEvent e) {
        try {
            BufferedImage image = generateSeal();
            parent.updatePreview(image);
        } catch (Exception ex) {
            showError("预览失败: " + ex.getMessage());
        }
    }

    private void onSave(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("保存公章");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PNG图片", "png"));
        fileChooser.setSelectedFile(new File("公章.png"));

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String path = file.getAbsolutePath();
            if (!path.toLowerCase().endsWith(".png")) {
                path += ".png";
            }

            try {
                BufferedImage image = generateSeal();
                SealUtil.buildAndStoreSeal(createConfiguration(), path);
                showSuccess("公章已保存到: " + path);
            } catch (Exception ex) {
                showError("保存失败: " + ex.getMessage());
            }
        }
    }

    private void onReset(ActionEvent e) {
        mainTextField.setText("欢乐无敌制图网淘宝店专用章");
        mainFontFamilyCombo.setSelectedItem("楷体");
        mainFontSizeSpinner.setValue(25);
        mainFontSpaceSpinner.setValue(12.0);
        mainBoldCheck.setSelected(true);

        viceTextField.setText("正版认证");
        viceFontFamilyCombo.setSelectedItem("宋体");
        viceFontSizeSpinner.setValue(22);
        viceFontSpaceSpinner.setValue(12.0);
        viceBoldCheck.setSelected(true);

        centerTextField.setText("发货专用");
        centerFontFamilyCombo.setSelectedItem("宋体");
        centerFontSizeSpinner.setValue(25);
        centerBoldCheck.setSelected(true);

        imageSizeSpinner.setValue(300);
        colorCombo.setSelectedItem("红色");

        borderLineSizeSpinner.setValue(3);
        borderWidthSpinner.setValue(140);
        borderHeightSpinner.setValue(100);

        innerBorderLineSizeSpinner.setValue(1);
        innerBorderWidthSpinner.setValue(135);
        innerBorderHeightSpinner.setValue(95);

        innerCircleLineSizeSpinner.setValue(2);
        innerCircleWidthSpinner.setValue(85);
        innerCircleHeightSpinner.setValue(45);

        parent.setStatusMessage("已重置为默认值");
    }

    private BufferedImage generateSeal() throws Exception {
        return SealUtil.buildSeal(createConfiguration());
    }

    private SealConfiguration createConfiguration() {
        SealConfiguration config = new SealConfiguration();

        SealFont mainFont = new SealFont();
        mainFont.setFontText(mainTextField.getText());
        mainFont.setFontFamily((String) mainFontFamilyCombo.getSelectedItem());
        mainFont.setFontSize((Integer) mainFontSizeSpinner.getValue());
        mainFont.setFontSpace((Double) mainFontSpaceSpinner.getValue());
        mainFont.setBold(mainBoldCheck.isSelected());
        mainFont.setMarginSize(10);
        config.setMainFont(mainFont);

        SealFont viceFont = new SealFont();
        viceFont.setFontText(viceTextField.getText());
        viceFont.setFontFamily((String) viceFontFamilyCombo.getSelectedItem());
        viceFont.setFontSize((Integer) viceFontSizeSpinner.getValue());
        viceFont.setFontSpace((Double) viceFontSpaceSpinner.getValue());
        viceFont.setBold(viceBoldCheck.isSelected());
        viceFont.setMarginSize(5);
        config.setViceFont(viceFont);

        SealFont centerFont = new SealFont();
        centerFont.setFontText(centerTextField.getText());
        centerFont.setFontFamily((String) centerFontFamilyCombo.getSelectedItem());
        centerFont.setFontSize((Integer) centerFontSizeSpinner.getValue());
        centerFont.setBold(centerBoldCheck.isSelected());
        config.setCenterFont(centerFont);

        config.setImageSize((Integer) imageSizeSpinner.getValue());
        config.setBackgroudColor(getSelectedColor());

        SealCircle borderCircle = new SealCircle(
            (Integer) borderLineSizeSpinner.getValue(),
            (Integer) borderWidthSpinner.getValue(),
            (Integer) borderHeightSpinner.getValue()
        );
        config.setBorderCircle(borderCircle);

        SealCircle borderInnerCircle = new SealCircle(
            (Integer) innerBorderLineSizeSpinner.getValue(),
            (Integer) innerBorderWidthSpinner.getValue(),
            (Integer) innerBorderHeightSpinner.getValue()
        );
        config.setBorderInnerCircle(borderInnerCircle);

        SealCircle innerCircle = new SealCircle(
            (Integer) innerCircleLineSizeSpinner.getValue(),
            (Integer) innerCircleWidthSpinner.getValue(),
            (Integer) innerCircleHeightSpinner.getValue()
        );
        config.setInnerCircle(innerCircle);

        return config;
    }

    private Color getSelectedColor() {
        String colorName = (String) colorCombo.getSelectedItem();
        switch (colorName) {
            case "蓝色":
                return Color.BLUE;
            case "黑色":
                return Color.BLACK;
            case "红色":
            default:
                return Color.RED;
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "错误", JOptionPane.ERROR_MESSAGE);
        parent.setStatusMessage(message);
    }

    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "成功", JOptionPane.INFORMATION_MESSAGE);
        parent.setStatusMessage(message);
    }
}
