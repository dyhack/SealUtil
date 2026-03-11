import cn.localhost01.seal.gui.SealGeneratorGUI;

import javax.swing.*;

/**
 * 应用程序入口
 * 启动印章生成器的图形用户界面
 */
public class Main {

    public static void main(String[] args) {
        // 设置系统外观
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("无法设置系统外观: " + e.getMessage());
        }

        // 在事件调度线程中启动GUI
        SwingUtilities.invokeLater(() -> {
            SealGeneratorGUI gui = new SealGeneratorGUI();
            gui.setVisible(true);
        });
    }
}
