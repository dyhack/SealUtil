package cn.localhost01.seal.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;

/**
 * 状态栏组件
 * 显示应用程序状态信息和提示
 */
public class StatusBar extends JPanel {

    private JLabel messageLabel;
    private JLabel timeLabel;
    private Timer timer;

    public StatusBar() {
        initializeUI();
        startClock();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 0));
        setBackground(new Color(245, 245, 245));
        setBorder(new MatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
        setPreferredSize(new Dimension(getWidth(), 28));

        messageLabel = new JLabel("就绪");
        messageLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        messageLabel.setForeground(new Color(80, 80, 80));
        messageLabel.setBorder(new EmptyBorder(5, 10, 5, 10));

        timeLabel = new JLabel();
        timeLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        timeLabel.setForeground(new Color(80, 80, 80));
        timeLabel.setBorder(new EmptyBorder(5, 10, 5, 10));
        timeLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        add(messageLabel, BorderLayout.WEST);
        add(timeLabel, BorderLayout.EAST);
    }

    private void startClock() {
        updateTime();
        timer = new Timer(1000, e -> updateTime());
        timer.start();
    }

    private void updateTime() {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        String timeStr = now.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        timeLabel.setText(timeStr);
    }

    public void setMessage(String message) {
        messageLabel.setText(message);
    }

    public String getMessage() {
        return messageLabel.getText();
    }

    public void clearMessage() {
        messageLabel.setText("就绪");
    }

    public void stopClock() {
        if (timer != null) {
            timer.stop();
        }
    }
}
