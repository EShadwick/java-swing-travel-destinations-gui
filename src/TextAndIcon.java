import javax.swing.ImageIcon;

/** Data model for one destination. */
public class TextAndIcon {
    public final String title;
    public final String description;
    public final String imageUrl;   // Wikimedia image URL
    public final String pageUrl;    // Page to open when clicked
    public final String credit;     // Attribution text

    public ImageIcon icon;          // Loaded at runtime (may start null)

    public TextAndIcon(String title,
                       String description,
                       String imageUrl,
                       String pageUrl,
                       String credit) {
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.pageUrl = pageUrl;
        this.credit = credit;
    }
}

