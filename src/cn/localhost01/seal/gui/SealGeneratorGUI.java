package cn.localhost01.seal.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;

/**
 * 印章生成器主窗口
 * 提供现代化的图形用户界面用于生成公章和私章
 */
public class SealGeneratorGUI extends JFrame {

    private static final String TITLE = "印章生成器";
    private static final int MIN_WIDTH = 1000;
    private static final int MIN_HEIGHT = 700;
    private static final int PREFERRED_WIDTH = 1200;
    private static final int PREFERRED_HEIGHT = 800;

    private JTabbedPane tabbedPane;
    private OfficialSealPanel officialSealPanel;
    private PersonalSealPanel personalSealPanel;
    private PreviewPanel previewPanel;
    private StatusBar statusBar;

    public SealGeneratorGUI() {
        initializeUI();
        setupLayout();
        setupEventHandlers();
    }

    /**
     * 初始化UI组件
     */
    private void initializeUI() {
        setTitle(TITLE);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(MIN_WIDTH, MIN_HEIGHT));
        setPreferredSize(new Dimension(PREFERRED_WIDTH, PREFERRED_HEIGHT));
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("无法设置系统外观: " + e.getMessage());
        }

        setIconImage(createApplicationIcon());
    }

    /**
     * 设置布局
     */
    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));

        ((JPanel) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));
        getContentPane().setBackground(new Color(245, 245, 245));

        add(createMenuBar(), BorderLayout.NORTH);

        add(createMainContentPanel(), BorderLayout.CENTER);

        statusBar = new StatusBar();
        add(statusBar, BorderLayout.SOUTH);
    }

    /**
     * 创建菜单栏
     */
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(240, 240, 240));
        menuBar.setBorder(new EmptyBorder(5, 5, 5, 5));

        JMenu fileMenu = new JMenu("文件(F)");
        fileMenu.setMnemonic('F');

        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.setAccelerator(KeyStroke.getKeyStroke("alt F4"));
        exitItem.addActionListener(e -> confirmExit());
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("帮助(H)");
        helpMenu.setMnemonic('H');

        JMenuItem aboutItem = new JMenuItem("关于");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        return menuBar;
    }

    /**
     * 创建主内容面板
     */
    private JPanel createMainContentPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setOpaque(false);

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        officialSealPanel = new OfficialSealPanel(this);
        personalSealPanel = new PersonalSealPanel(this);

        tabbedPane.addTab("公章生成", createTabIcon("公"), officialSealPanel, "生成圆形公章");
        tabbedPane.addTab("私章生成", createTabIcon("私"), personalSealPanel, "生成方形私章");

        previewPanel = new PreviewPanel();
        previewPanel.setBorder(BorderFactory.createTitledBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            "预览区域",
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            new Font("微软雅黑", Font.BOLD, 14),
            new Color(80, 80, 80)
        ));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, tabbedPane, previewPanel);
        splitPane.setResizeWeight(0.6);
        splitPane.setDividerLocation(0.6);
        splitPane.setBorder(null);
        splitPane.setOpaque(false);

        mainPanel.add(splitPane, BorderLayout.CENTER);

        return mainPanel;
    }

    /**
     * 创建标签页图标
     */
    private Icon createTabIcon(String text) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(70, 130, 180));
                g2d.fillRoundRect(x, y, 20, 20, 5, 5);
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("微软雅黑", Font.BOLD, 12));
                FontMetrics fm = g2d.getFontMetrics();
                int textX = x + (20 - fm.stringWidth(text)) / 2;
                int textY = y + (20 + fm.getAscent() - fm.getDescent()) / 2;
                g2d.drawString(text, textX, textY);
                g2d.dispose();
            }

            @Override
            public int getIconWidth() {
                return 20;
            }

            @Override
            public int getIconHeight() {
                return 20;
            }
        };
    }

    /**
     * 创建应用程序图标
     */
    private Image createApplicationIcon() {
        BufferedImage image = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(new Color(200, 50, 50));
        g2d.fillOval(2, 2, 28, 28);

        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawOval(6, 6, 20, 20);

        g2d.setFont(new Font("宋体", Font.BOLD, 14));
        FontMetrics fm = g2d.getFontMetrics();
        String text = "印";
        int x = (32 - fm.stringWidth(text)) / 2;
        int y = (32 + fm.getAscent() - fm.getDescent()) / 2;
        g2d.drawString(text, x, y);

        g2d.dispose();
        return image;
    }

    /**
     * 设置事件处理器
     */
    private void setupEventHandlers() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmExit();
            }
        });
    }

    /**
     * 确认退出
     */
    private void confirmExit() {
        int result = JOptionPane.showConfirmDialog(
            this,
            "确定要退出印章生成器吗？",
            "确认退出",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        if (result == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    /**
     * 显示关于对话框
     */
    private void showAboutDialog() {
        JOptionPane.showMessageDialog(
            this,
            "印章生成器 v1.0\n\n" +
            "一个基于Java Swing的图形化印章生成工具\n" +
            "支持公章和私章的生成与导出\n\n" +
            "作者: Ran.chunlin",
            "关于",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    /**
     * 更新预览图像
     */
    public void updatePreview(BufferedImage image) {
        previewPanel.setImage(image);
        statusBar.setMessage("预览已更新");
    }

    /**
     * 设置状态栏消息
     */
    public void setStatusMessage(String message) {
        statusBar.setMessage(message);
    }

    /**
     * 获取预览面板
     */
    public PreviewPanel getPreviewPanel() {
        return previewPanel;
    }

    /**
     * 主入口
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SealGeneratorGUI gui = new SealGeneratorGUI();
            gui.setVisible(true);
        });
    }
}
