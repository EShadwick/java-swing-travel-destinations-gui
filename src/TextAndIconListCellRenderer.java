import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class TextAndIconListCellRenderer extends JPanel implements ListCellRenderer<TextAndIcon> {

    private static final int IMAGE_WIDTH = 300;
    private static final int IMAGE_HEIGHT = 170;

    private static final ImageIcon PLACEHOLDER = loadPlaceholder();

    private static ImageIcon loadPlaceholder() {
        // 1) Try classpath: JAR-friendly
        URL[] tries = new URL[] {
                TextAndIconListCellRenderer.class.getClassLoader().getResource("Placeholder.png"),
                TextAndIconListCellRenderer.class.getClassLoader().getResource("Placeholder.jpg"),
                TextAndIconListCellRenderer.class.getResource("/Placeholder.png"),
                TextAndIconListCellRenderer.class.getResource("/Placeholder.jpg"),
                TextAndIconListCellRenderer.class.getClassLoader().getResource("resources/Placeholder.png"),
                TextAndIconListCellRenderer.class.getClassLoader().getResource("resources/Placeholder.jpg")
        };
        for (URL u : tries) {
            if (u != null) {
                ImageIcon raw = new ImageIcon(u);
                if (raw.getIconWidth() > 0) {
                    return new ImageIcon(raw.getImage().getScaledInstance(IMAGE_WIDTH, -1, Image.SCALE_SMOOTH));
                }
            }
        }

        // 2) Try IDE file paths
        String[] paths = {
                "src/resources/Placeholder.png",
                "src/resources/Placeholder.jpg",
                "./src/resources/Placeholder.png",
                "./src/resources/Placeholder.jpg"
        };
        for (String p : paths) {
            File f = new File(p);
            if (f.exists() && f.isFile()) {
                ImageIcon raw = new ImageIcon(f.getAbsolutePath());
                if (raw.getIconWidth() > 0) {
                    return new ImageIcon(raw.getImage().getScaledInstance(IMAGE_WIDTH, -1, Image.SCALE_SMOOTH));
                }
            }
        }

        // 3) Last-resort: draw a visible “No image” tile so you KNOW the code ran
        BufferedImage img = new BufferedImage(IMAGE_WIDTH, IMAGE_HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setColor(new Color(230, 240, 252));
        g.fillRect(0, 0, IMAGE_WIDTH, IMAGE_HEIGHT);
        g.setColor(new Color(150, 170, 190));
        g.drawRect(1, 1, IMAGE_WIDTH - 3, IMAGE_HEIGHT - 3);
        g.setFont(g.getFont().deriveFont(Font.BOLD, 14f));
        String msg = "No image found";
        int w = g.getFontMetrics().stringWidth(msg);
        g.setColor(new Color(90, 110, 130));
        g.drawString(msg, (IMAGE_WIDTH - w) / 2, (IMAGE_HEIGHT / 2));
        g.dispose();
        return new ImageIcon(img);
    }

    private final JLabel pic = new JLabel();
    private final JLabel title = new JLabel();
    private final JTextArea desc = new JTextArea();
    private final JButton link = new JButton("Open page →");

    public TextAndIconListCellRenderer() {
        setLayout(new BorderLayout(12, 8));
        setBorder(new EmptyBorder(10, 12, 10, 12));
        setBackground(Color.white);

        title.setFont(title.getFont().deriveFont(Font.BOLD, 15f));

        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);
        desc.setOpaque(false);
        desc.setFont(desc.getFont().deriveFont(13f));

        JPanel textPanel = new JPanel(new BorderLayout(6, 6));
        textPanel.setOpaque(false);
        textPanel.add(title, BorderLayout.NORTH);
        textPanel.add(desc, BorderLayout.CENTER);

        link.setFocusable(false);
        link.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        JPanel linkRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        linkRow.setOpaque(false);
        linkRow.add(link);
        textPanel.add(linkRow, BorderLayout.SOUTH);

        pic.setPreferredSize(new Dimension(IMAGE_WIDTH, IMAGE_HEIGHT));
        pic.setIcon(PLACEHOLDER); // show something immediately

        add(pic, BorderLayout.WEST);
        add(textPanel, BorderLayout.CENTER);
    }

    @Override
    public Component getListCellRendererComponent(
            JList<? extends TextAndIcon> list, TextAndIcon value, int index,
            boolean isSelected, boolean cellHasFocus) {

        title.setText(value.title);
        desc.setText(value.description);

        // use loaded image if present, else placeholder
        ImageIcon icon = (value.icon != null && value.icon.getIconWidth() > 0) ? value.icon : PLACEHOLDER;
        pic.setIcon(icon);

        setBackground(isSelected ? new Color(245, 250, 255) : Color.white);
        return this;
    }

    public JButton getLinkButton() { return link; }
}
