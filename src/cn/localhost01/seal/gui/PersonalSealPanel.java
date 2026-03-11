package cn.localhost01.seal.gui;

import cn.localhost01.seal.SealUtil;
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
 * 私章生成面板
 * 提供方形私章的参数配置和生成功能
 */
public class PersonalSealPanel extends JPanel {

    private SealGeneratorGUI parent;

    private JTextField nameTextField;
    private JComboBox<String> fontFamilyCombo;
    private JSpinner fontSizeSpinner;
    private JCheckBox boldCheck;

    private JTextField addStringField;
    private JSpinner imageSizeSpinner;
    private JSpinner lineSizeSpinner;

    private static final String[] FONT_FAMILIES = {"宋体", "楷体", "黑体", "微软雅黑", "仿宋", "隶书"};

    public PersonalSealPanel(SealGeneratorGUI parent) {
        this.parent = parent;
        initializeUI();
        setupLayout();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(15, 15, 15, 15));
        setBackground(Color.WHITE);

        nameTextField = createTextField("诸葛孔明", 20);
        fontFamilyCombo = new JComboBox<>(FONT_FAMILIES);
        fontFamilyCombo.setSelectedItem("楷体");
        fontSizeSpinner = new JSpinner(new SpinnerNumberModel(120, 50, 200, 5));
        boldCheck = new JCheckBox("加粗", true);

        addStringField = createTextField("印", 10);
        imageSizeSpinner = new JSpinner(new SpinnerNumberModel(300, 100, 800, 10));
        lineSizeSpinner = new JSpinner(new SpinnerNumberModel(16, 1, 30, 1));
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
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(createLabel("姓名:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        panel.add(nameTextField, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 4;
        panel.add(createLabel("字体:"), gbc);
        gbc.gridx = 5;
        panel.add(fontFamilyCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(createLabel("字号:"), gbc);
        gbc.gridx = 1;
        panel.add(fontSizeSpinner, gbc);

        gbc.gridx = 2;
        panel.add(boldCheck, gbc);

        gbc.gridx = 3; gbc.gridy = 1;
        panel.add(createLabel("追加字:"), gbc);
        gbc.gridx = 4;
        panel.add(addStringField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 6;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(new JSeparator(), gbc);
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.NONE;

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 6;
        panel.add(createNoteLabel("说明: 姓名为2-4个字；2-3字时可加追加字，4字时追加字不生效"), gbc);

        return panel;
    }

    private JPanel createImageSettingsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(createSectionBorder("图像设置"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(createLabel("图像尺寸:"), gbc);
        gbc.gridx = 1;
        panel.add(imageSizeSpinner, gbc);
        gbc.gridx = 2;
        panel.add(createLabel("像素"), gbc);

        gbc.gridx = 3;
        panel.add(createLabel("边框粗细:"), gbc);
        gbc.gridx = 4;
        panel.add(lineSizeSpinner, gbc);
        gbc.gridx = 5;
        panel.add(createLabel("像素"), gbc);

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

    private JLabel createNoteLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        label.setForeground(new Color(100, 100, 100));
        return label;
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

    private void onPreview(ActionEvent e) {
        try {
            validateInput();
            BufferedImage image = generateSeal();
            parent.updatePreview(image);
        } catch (Exception ex) {
            showError("预览失败: " + ex.getMessage());
        }
    }

    private void validateInput() throws Exception {
        String name = nameTextField.getText().trim();
        String addString = addStringField.getText().trim();

        if (name.length() < 2 || name.length() > 4) {
            throw new Exception("姓名长度必须为2-4个字");
        }

        if (name.length() == 4 && !addString.isEmpty()) {
            throw new Exception("姓名为4个字时，追加字不会生效");
        }
    }

    private void onSave(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("保存私章");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PNG图片", "png"));
        fileChooser.setSelectedFile(new File("私章.png"));

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String path = file.getAbsolutePath();
            if (!path.toLowerCase().endsWith(".png")) {
                path += ".png";
            }

            try {
                validateInput();
                SealFont font = createFont();
                int imageSize = (Integer) imageSizeSpinner.getValue();
                int lineSize = (Integer) lineSizeSpinner.getValue();
                String addString = addStringField.getText().trim();
                if (addString.isEmpty()) {
                    addString = null;
                }

                SealUtil.buildAndStorePersonSeal(imageSize, lineSize, font, addString, path);
                showSuccess("私章已保存到: " + path);
            } catch (Exception ex) {
                showError("保存失败: " + ex.getMessage());
            }
        }
    }

    private void onReset(ActionEvent e) {
        nameTextField.setText("诸葛孔明");
        fontFamilyCombo.setSelectedItem("楷体");
        fontSizeSpinner.setValue(120);
        boldCheck.setSelected(true);
        addStringField.setText("印");
        imageSizeSpinner.setValue(300);
        lineSizeSpinner.setValue(16);

        parent.setStatusMessage("已重置为默认值");
    }

    private BufferedImage generateSeal() throws Exception {
        SealFont font = createFont();
        int imageSize = (Integer) imageSizeSpinner.getValue();
        int lineSize = (Integer) lineSizeSpinner.getValue();
        String addString = addStringField.getText().trim();
        if (addString.isEmpty()) {
            addString = null;
        }

        return SealUtil.buildPersonSeal(imageSize, lineSize, font, addString);
    }

    private SealFont createFont() {
        SealFont font = new SealFont();
        font.setFontText(nameTextField.getText());
        font.setFontFamily((String) fontFamilyCombo.getSelectedItem());
        font.setFontSize((Integer) fontSizeSpinner.getValue());
        font.setBold(boldCheck.isSelected());
        return font;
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
