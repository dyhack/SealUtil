package cn.localhost01.seal.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * 预览面板
 * 用于显示生成的印章预览图像
 */
public class PreviewPanel extends JPanel {

    private JLabel imageLabel;
    private JScrollPane scrollPane;
    private BufferedImage currentImage;
    private double zoomLevel = 1.0;

    public PreviewPanel() {
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setVerticalAlignment(SwingConstants.CENTER);
        imageLabel.setBackground(new Color(250, 250, 250));
        imageLabel.setOpaque(true);
        imageLabel.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));

        scrollPane = new JScrollPane(imageLabel);
        scrollPane.setBorder(null);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.getViewport().setBackground(new Color(240, 240, 240));

        add(scrollPane, BorderLayout.CENTER);
        add(createToolbar(), BorderLayout.SOUTH);

        setPlaceholder();
    }

    private JPanel createToolbar() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        toolbar.setBackground(Color.WHITE);
        toolbar.setBorder(new EmptyBorder(5, 0, 5, 0));

        JButton zoomOutButton = createToolButton("缩小", "-");
        JButton zoomInButton = createToolButton("放大", "+");
        JButton fitButton = createToolButton("适应", "Fit");
        JButton actualSizeButton = createToolButton("实际大小", "1:1");

        zoomOutButton.addActionListener(e -> zoom(0.8));
        zoomInButton.addActionListener(e -> zoom(1.25));
        fitButton.addActionListener(e -> fitToWindow());
        actualSizeButton.addActionListener(e -> resetZoom());

        toolbar.add(zoomOutButton);
        toolbar.add(zoomInButton);
        toolbar.add(fitButton);
        toolbar.add(actualSizeButton);

        return toolbar;
    }

    private JButton createToolButton(String tooltip, String text) {
        JButton button = new JButton(text);
        button.setToolTipText(tooltip);
        button.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(70, 30));
        button.setBackground(new Color(240, 240, 240));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            new EmptyBorder(3, 8, 3, 8)
        ));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(230, 230, 230));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(240, 240, 240));
            }
        });

        return button;
    }

    private void setPlaceholder() {
        imageLabel.setText("点击「预览」按钮查看效果");
        imageLabel.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        imageLabel.setForeground(new Color(150, 150, 150));
        imageLabel.setIcon(null);
    }

    public void setImage(BufferedImage image) {
        this.currentImage = image;
        if (image != null) {
            updateImageDisplay();
        } else {
            setPlaceholder();
        }
    }

    private void updateImageDisplay() {
        if (currentImage == null) return;

        int newWidth = (int) (currentImage.getWidth() * zoomLevel);
        int newHeight = (int) (currentImage.getHeight() * zoomLevel);

        Image scaledImage = currentImage.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
        imageLabel.setText(null);
        imageLabel.setIcon(new ImageIcon(scaledImage));
    }

    private void zoom(double factor) {
        if (currentImage == null) return;

        zoomLevel *= factor;
        zoomLevel = Math.max(0.1, Math.min(zoomLevel, 5.0));
        updateImageDisplay();
    }

    private void resetZoom() {
        if (currentImage == null) return;

        zoomLevel = 1.0;
        updateImageDisplay();
    }

    private void fitToWindow() {
        if (currentImage == null) return;

        int viewportWidth = scrollPane.getViewport().getWidth() - 40;
        int viewportHeight = scrollPane.getViewport().getHeight() - 40;

        double widthRatio = (double) viewportWidth / currentImage.getWidth();
        double heightRatio = (double) viewportHeight / currentImage.getHeight();

        zoomLevel = Math.min(widthRatio, heightRatio);
        zoomLevel = Math.max(0.1, Math.min(zoomLevel, 5.0));
        updateImageDisplay();
    }

    public BufferedImage getCurrentImage() {
        return currentImage;
    }

    public void clear() {
        currentImage = null;
        zoomLevel = 1.0;
        setPlaceholder();
    }
}
