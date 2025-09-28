import java.awt.*;
import javax.swing.*;
import java.io.File;
import java.net.URL;

/** Small UI helpers used by the app. */
public class UiUtils {

    /** Simple vertical gradient for header/splash. */
    public static class GradientPanel extends JPanel {
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            int w = getWidth(), h = getHeight();
            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(18, 87, 122),
                    0, h, new Color(30, 136, 229));
            g2.setPaint(gp);
            g2.fillRect(0, 0, w, h);
            g2.dispose();
        }
    }

    /** Load & scale an image from the web. */
    public static ImageIcon loadScaledImageIcon(String url, int maxW) {
        try {
            ImageIcon raw = new ImageIcon(new java.net.URL(url));
            if (raw.getIconWidth() > 0) {
                Image scaled = raw.getImage().getScaledInstance(maxW, -1, Image.SCALE_SMOOTH);
                return new ImageIcon(scaled);
            }
        } catch (Exception ignored) {}
        return new ImageIcon(new byte[0]); // harmless blank
    }

    /** Load & scale an image bundled with the project/JAR, with IDE-friendly fallbacks. */
    public static ImageIcon loadResourceIcon(String resourceName, int maxW) {
        // 1) Try classpath (works when resources are marked or inside the JAR)
        URL url = UiUtils.class.getClassLoader().getResource(resourceName);
        if (url == null) url = UiUtils.class.getResource(resourceName);
        if (url == null) url = UiUtils.class.getResource("/" + resourceName);
        if (url == null) url = UiUtils.class.getClassLoader().getResource("resources/" + resourceName);

        if (url != null) {
            ImageIcon icon = new ImageIcon(url);
            if (icon.getIconWidth() > 0) {
                Image scaled = icon.getImage().getScaledInstance(maxW, -1, Image.SCALE_SMOOTH);
                return new ImageIcon(scaled);
            }
        }

        // 2) Fall back to common IDE paths (works even if not marked as Resources Root)
        String[] guesses = new String[] {
                "src/resources/" + resourceName,
                "resources/" + resourceName,
                "./src/resources/" + resourceName,
                "./resources/" + resourceName
        };
        for (String guess : guesses) {
            File f = new File(guess);
            if (f.exists() && f.isFile()) {
                ImageIcon icon = new ImageIcon(f.getAbsolutePath());
                if (icon.getIconWidth() > 0) {
                    Image scaled = icon.getImage().getScaledInstance(maxW, -1, Image.SCALE_SMOOTH);
                    return new ImageIcon(scaled);
                }
            }
        }

        // 3) Still nothing: return a blank (prevents NPEs)
        return new ImageIcon(new byte[0]);
    }

    /** Open a URL in the system browser. */
    public static void openInBrowser(String url) {
        try {
            Desktop.getDesktop().browse(new java.net.URI(url));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Couldn't open browser:\n" + ex.getMessage(),
                    "Open Link", JOptionPane.WARNING_MESSAGE);
        }
    }
}
