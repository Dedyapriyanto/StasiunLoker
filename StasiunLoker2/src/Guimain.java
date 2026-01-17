import javax.swing.SwingUtilities;

/**
 * Kelas utama untuk menjalankan GUI aplikasi StasiunLoker.
 */
public class Guimain {
    /**
     * Main method: Menjalankan GUI di Event Dispatch Thread.
     * @param args Argumen command line (tidak digunakan)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StasiunLokerGUI().setVisible(true);
        });
    }
}