import javax.swing.SwingUtilities;

public class TopFiveDestinationList {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TopDestinationListFrame frame = new TopDestinationListFrame();
            frame.setTitle("Top 5 Destination List");
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
