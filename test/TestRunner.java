import org.junit.platform.console.ConsoleLauncher;

/**
 * 测试运行器
 * 用于运行所有JUnit测试
 */
public class TestRunner {

    public static void main(String[] args) {
        // 运行所有测试
        ConsoleLauncher.main(new String[]{
            "--scan-classpath",
            "--details=verbose",
            "--reports-dir=test-results"
        });
    }
}
