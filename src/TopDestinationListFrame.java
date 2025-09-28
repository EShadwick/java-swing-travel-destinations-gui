import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;

/** Main window: header + list of 5 destinations with local images and a footer. */
public class TopDestinationListFrame extends JFrame {
    private final DefaultListModel<TextAndIcon> model = new DefaultListModel<>();
    private final JList<TextAndIcon> list = new JList<>(model);
    private final TextAndIconListCellRenderer renderer = new TextAndIconListCellRenderer();

    public TopDestinationListFrame() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(980, 720);
        setTitle("Top 5 Destinations — Wikimedia Showcase");

        // Root layout for header, list, and footer
        JPanel root = new JPanel(new BorderLayout());
        setContentPane(root);

        // ----- Header -----
        UiUtils.GradientPanel header = new UiUtils.GradientPanel();
        header.setLayout(new BorderLayout());
        JLabel h1 = new JLabel("  Top 5 Destinations — Wikimedia Showcase");
        h1.setForeground(Color.white);
        h1.setFont(h1.getFont().deriveFont(Font.BOLD, 20f));
        header.add(h1, BorderLayout.WEST);
        header.setPreferredSize(new Dimension(10, 64));
        root.add(header, BorderLayout.NORTH);

        // ----- List & renderer -----
        list.setCellRenderer(renderer);
        list.setFixedCellHeight(210); // room for 300x170 image + text + button
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Open page if user clicks the "Open page →" button area in a row
        list.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int idx = list.locationToIndex(e.getPoint());
                if (idx < 0) return;

                Rectangle cell = list.getCellBounds(idx, idx);
                Dimension btnSize = renderer.getLinkButton().getPreferredSize();
                int paddingRight = 24;
                int paddingBottom = 14;

                // image width (~300) + gap 12 → left of text area where the button lives
                int btnX = cell.x + 300 + 12;
                int btnY = cell.y + cell.height - btnSize.height - paddingBottom;
                Rectangle btnRect = new Rectangle(btnX, btnY, btnSize.width, btnSize.height);

                if (btnRect.contains(e.getPoint())) {
                    TextAndIcon item = model.getElementAt(idx);
                    UiUtils.openInBrowser(item.pageUrl);
                }
            }
        });

        JScrollPane scroller = new JScrollPane(
                list,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        );
        root.add(scroller, BorderLayout.CENTER);

        // ----- Footer -----
        JLabel footer = new JLabel(
                "<html><div style='text-align:center;'>"
                        + "Designed by: <b>Eric Shadwick</b> (For proposal for SNHU Travel Agency)"
                        + "</div></html>",
                SwingConstants.CENTER
        );
        footer.setBorder(new javax.swing.border.EmptyBorder(8, 12, 10, 12));
        footer.setForeground(new Color(90, 110, 130));
        footer.setFont(footer.getFont().deriveFont(12f));
        root.add(footer, BorderLayout.SOUTH);

        // ----- Data (local images; offline-ready) -----
        for (TextAndIcon t : buildData()) model.addElement(t);

        // We’re fully local now; no web image loader needed
        // new Thread(this::loadIcons, "image-loader").start();  // <- not needed

        // ----- Menu for credits -----
        JMenuBar mb = new JMenuBar();
        JMenu help = new JMenu("Help");
        JMenuItem credits = new JMenuItem("Image Credits");
        credits.addActionListener(e -> showCredits());
        help.add(credits);
        mb.add(help);
        setJMenuBar(mb);
    }

    /** Build data with local resource images in src/resources (lowercase .jpg names). */
    private java.util.List<TextAndIcon> buildData() {
        java.util.List<TextAndIcon> items = new ArrayList<>();

        TextAndIcon paris = new TextAndIcon(
                "Paris, France",
                "The City of Light—art, architecture, and pastries you’ll dream about.",
                null,
                "https://en.wikipedia.org/wiki/Paris",
                "Local image (resources/paris.jpg)"
        );
        paris.icon = UiUtils.loadResourceIcon("paris.jpg", 300);
        items.add(paris);

        TextAndIcon kyoto = new TextAndIcon(
                "Kyoto, Japan",
                "Temples, tea houses, and maple leaves that make autumn jealous.",
                null,
                "https://en.wikipedia.org/wiki/Kyoto",
                "Local image (resources/kyoto.jpg)"
        );
        kyoto.icon = UiUtils.loadResourceIcon("kyoto.jpg", 300);
        items.add(kyoto);

        TextAndIcon nyc = new TextAndIcon(
                "New York City, USA",
                "Skylines, slices, and subways—if it exists, it’s here (twice).",
                null,
                "https://en.wikipedia.org/wiki/New_York_City",
                "Local image (resources/nyc.jpg)"
        );
        nyc.icon = UiUtils.loadResourceIcon("nyc.jpg", 300);
        items.add(nyc);

        TextAndIcon santorini = new TextAndIcon(
                "Santorini, Greece",
                "Blue domes, white walls, and sunsets that flex on Instagram.",
                null,
                "https://en.wikipedia.org/wiki/Santorini",
                "Local image (resources/santorini.jpg)"
        );
        santorini.icon = UiUtils.loadResourceIcon("santorini.jpg", 300);
        items.add(santorini);

        TextAndIcon cairo = new TextAndIcon(
                "Cairo, Egypt",
                "Pyramids, pharaohs, and 5,000 years of serious street cred.",
                null,
                "https://en.wikipedia.org/wiki/Cairo",
                "Local image (resources/cairo.jpg)"
        );
        cairo.icon = UiUtils.loadResourceIcon("cairo.jpg", 300);
        items.add(cairo);

        return items;
    }

    /** No-op because we’re not downloading images anymore. */
    private void loadIcons() { /* not used in offline/local mode */ }

    private void showCredits() {
        StringBuilder sb = new StringBuilder("<html><body style='width:560px'>");
        sb.append("<h2>Image Credits</h2>");
        sb.append("<p>All images are bundled locally for this demo build.</p>");
        for (int i = 0; i < model.getSize(); i++) {
            TextAndIcon t = model.getElementAt(i);
            sb.append("<p><b>").append(escape(t.title)).append("</b>: ")
                    .append(escape(t.credit)).append("</p>");
        }
        sb.append("</body></html>");
        JOptionPane.showMessageDialog(this, new JLabel(sb.toString()), "Credits", JOptionPane.PLAIN_MESSAGE);
    }

    private static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
