import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * GUI utama untuk aplikasi StasiunLoker.
 * Menyediakan interface grafis untuk mengelola sewa dan pengembalian loker,
 * menampilkan denah, riwayat, dan log aktivitas.
 *
 * @author Generated
 */
public class StasiunLokerGUI extends JFrame {
    // Komponen utama
    private ManajemenStasiunLoker stasiun;
    private JTextArea outputArea;
    private JPanel denahPanel;
    private JTabbedPane tabbedPane;

    /**
     * Konstruktor: Inisialisasi GUI.
     */
    public StasiunLokerGUI() {
        stasiun = new ManajemenStasiunLoker();
        initializeGUI();
    }

    /**
     * Menginisialisasi komponen GUI utama: header, menu, tab, dan event listeners.
     */
    private void initializeGUI() {
        setTitle("🚉 StasiunLoker — Sewa Loker Mudah & Cepat");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(new Color(70, 130, 180)); // Steel Blue
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Logo
        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new BorderLayout());
        logoPanel.setBackground(new Color(70, 130, 180));
        JLabel logoLabel = new JLabel("🚉 STASIUN", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
        logoLabel.setForeground(Color.WHITE);
        logoPanel.add(logoLabel, BorderLayout.CENTER);
        headerPanel.add(logoPanel, BorderLayout.WEST);

        // Title and Subtitle
        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(new Color(70, 130, 180));

        JLabel titleLabel = new JLabel("StasiunLoker", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Sistem Sewa Loker Penumpang - Mudah, Cepat, Aman", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        subtitleLabel.setForeground(Color.LIGHT_GRAY);

        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);

        // Info Panel
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        infoPanel.setBackground(new Color(70, 130, 180));
        JLabel infoLabel = new JLabel("📞 081295282843 | 📧 14.dedyapriyanto@gmail.com");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        infoLabel.setForeground(Color.LIGHT_GRAY);
        infoPanel.add(infoLabel);

        headerPanel.add(infoPanel, BorderLayout.EAST);
        headerPanel.add(titlePanel, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);

        // Panel untuk tombol menu
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(5, 1, 10, 10));
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu Utama"));
        menuPanel.setBackground(Color.WHITE);
        menuPanel.setPreferredSize(new Dimension(250, 0));

        JButton denahButton = new JButton("📍 Lihat Denah");
        JButton sewaButton = new JButton("🎫 Sewa Loker");
        JButton kembalikanButton = new JButton("🔓 Kembalikan Loker");
        JButton riwayatButton = new JButton("📋 Riwayat Sewa");
        JButton keluarButton = new JButton("❌ Keluar");

        denahButton.setBackground(new Color(135, 206, 235)); // Sky Blue
        sewaButton.setBackground(new Color(144, 238, 144)); // Light Green
        kembalikanButton.setBackground(new Color(255, 218, 185)); // Peach Puff
        riwayatButton.setBackground(new Color(255, 255, 224)); // Light Yellow
        keluarButton.setBackground(new Color(255, 182, 193)); // Light Pink

        denahButton.setFont(new Font("Arial", Font.BOLD, 14));
        sewaButton.setFont(new Font("Arial", Font.BOLD, 14));
        kembalikanButton.setFont(new Font("Arial", Font.BOLD, 14));
        riwayatButton.setFont(new Font("Arial", Font.BOLD, 14));
        keluarButton.setFont(new Font("Arial", Font.BOLD, 14));

        menuPanel.add(denahButton);
        menuPanel.add(sewaButton);
        menuPanel.add(kembalikanButton);
        menuPanel.add(riwayatButton);
        menuPanel.add(keluarButton);

        // Tabbed pane untuk konten
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 14));

        // Panel denah visual
        denahPanel = new JPanel();
        denahPanel.setLayout(new BoxLayout(denahPanel, BoxLayout.Y_AXIS));
        tabbedPane.addTab("Denah", denahPanel);

        // Panel output
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        outputPanel.add(scrollPane, BorderLayout.CENTER);
        tabbedPane.addTab("Log", outputPanel);

        // Panel riwayat
        JPanel riwayatPanel = new JPanel(new BorderLayout());
        JTextArea riwayatArea = new JTextArea();
        riwayatArea.setEditable(false);
        riwayatArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane riwayatScroll = new JScrollPane(riwayatArea);
        riwayatPanel.add(riwayatScroll, BorderLayout.CENTER);
        tabbedPane.addTab("Riwayat", riwayatPanel);

        // Panel tentang
        JPanel tentangPanel = new JPanel();
        tentangPanel.setLayout(new BoxLayout(tentangPanel, BoxLayout.Y_AXIS));
        tentangPanel.setBackground(Color.WHITE);
        tentangPanel.add(new JLabel("🚉 Tentang StasiunLoker", SwingConstants.CENTER));
        tentangPanel.add(new JLabel("Sistem manajemen loker modern untuk penumpang stasiun.", SwingConstants.CENTER));
        tentangPanel.add(new JLabel("Fitur: Sewa loker cepat, denah real-time, riwayat lengkap.", SwingConstants.CENTER));
        tentangPanel.add(new JLabel("Dikelola oleh Tim IT Stasiun.", SwingConstants.CENTER));
        tabbedPane.addTab("Tentang", tentangPanel);

        // Split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, menuPanel, tabbedPane);
        splitPane.setDividerLocation(280);
        add(splitPane, BorderLayout.CENTER);

        // Action listeners
        denahButton.addActionListener(e -> tampilkanDenah());
        sewaButton.addActionListener(e -> sewaLoker());
        kembalikanButton.addActionListener(e -> kembalikanLoker());
        riwayatButton.addActionListener(e -> tampilkanRiwayat(riwayatArea));
        keluarButton.addActionListener(e -> System.exit(0));

        // Status bar
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBackground(new Color(240, 240, 240));
        statusPanel.setBorder(BorderFactory.createEtchedBorder());
        JLabel statusLabel = new JLabel("Selamat datang di StasiunLoker! Pilih menu untuk memulai.");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusPanel.add(statusLabel);
        add(statusPanel, BorderLayout.SOUTH);

        // Tampilkan denah awal
        tampilkanDenah();
    }

    /**
     * Menampilkan denah loker secara visual dengan grid label.
     */
    private void tampilkanDenah() {
        denahPanel.removeAll();
        denahPanel.add(new JLabel("[ ] = Tersedia, [X] = Terisi", SwingConstants.CENTER));
        denahPanel.add(Box.createVerticalStrut(10));
        for (int z = 0; z < 3; z++) {
            JPanel zonaPanel = new JPanel();
            zonaPanel.setLayout(new BorderLayout());
            zonaPanel.setBorder(BorderFactory.createTitledBorder("Zona " + (z+1) + " — " + (z==0?"[P] Parkir":z==1?"[T] Tiket":"[R] Peron")));
            zonaPanel.setBackground(Color.WHITE);

            JPanel gridPanel = new JPanel(new GridLayout(4, 5, 5, 5));
            gridPanel.setBackground(Color.WHITE);
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 5; j++) {
                    JLabel label = new JLabel("[" + (char)('A'+i) + (j+1) + "]", SwingConstants.CENTER);
                    label.setOpaque(true);
                    label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    if (stasiun.isTerisi(z+1, i, j)) {
                        label.setBackground(Color.RED);
                        label.setText("[X]");
                        label.setForeground(Color.WHITE);
                    } else {
                        label.setBackground(Color.GREEN);
                        label.setText("[ ]");
                        label.setForeground(Color.BLACK);
                    }
                    label.setFont(new Font("Arial", Font.BOLD, 12));
                    gridPanel.add(label);
                }
            }
            zonaPanel.add(gridPanel, BorderLayout.CENTER);
            denahPanel.add(zonaPanel);
            denahPanel.add(Box.createVerticalStrut(10));
        }
        denahPanel.revalidate();
        denahPanel.repaint();
    }

    /**
     * Menangani proses sewa loker dengan dialog input.
     */
    private void sewaLoker() {
        JTextField namaField = new JTextField();
        JTextField tujuanField = new JTextField();
        JComboBox<Integer> zonaBox = new JComboBox<>(new Integer[]{1, 2, 3});
        JComboBox<Integer> durasiBox = new JComboBox<>(new Integer[]{1, 2, 4, 8, 24});

        JPanel panel = new JPanel(new GridLayout(5, 2));
        panel.add(new JLabel("Nama:"));
        panel.add(namaField);
        panel.add(new JLabel("Tujuan:"));
        panel.add(tujuanField);
        panel.add(new JLabel("Zona:"));
        panel.add(zonaBox);
        panel.add(new JLabel("Durasi (jam):"));
        panel.add(durasiBox);

        int result = JOptionPane.showConfirmDialog(this, panel, "Sewa Loker", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String nama = namaField.getText().trim();
                String tujuan = tujuanField.getText().trim();
                if (nama.isEmpty() || tujuan.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Nama dan Tujuan tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int zona = (Integer) zonaBox.getSelectedItem();
                int durasi = (Integer) durasiBox.getSelectedItem();

                String id = "P" + (System.currentTimeMillis() % 10000);
                Penumpang psg = new Penumpang(id, nama, tujuan);
                boolean sukses = stasiun.sewa(zona, psg, durasi);
                if (sukses) {
                    outputArea.append("Sukses! Loker disewa untuk " + nama + " (ID: " + id + ")\n");
                    tampilkanDenah();
                    tabbedPane.setSelectedIndex(0);
                } else {
                    outputArea.append("Zona " + zona + " penuh.\n");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                outputArea.append("Error saat sewa: " + e.getMessage() + "\n");
            }
        }
    }

    /**
     * Menangani proses pengembalian loker dengan input ID.
     */
    private void kembalikanLoker() {
        String id = JOptionPane.showInputDialog(this, "Masukkan ID Penumpang:");
        if (id != null && !id.trim().isEmpty()) {
            try {
                boolean sukses = stasiun.kembalikan(id.trim());
                if (sukses) {
                    outputArea.append("Loker berhasil dikembalikan untuk ID: " + id.trim() + "\n");
                    tampilkanDenah();
                    tabbedPane.setSelectedIndex(0);
                } else {
                    outputArea.append("ID tidak ditemukan atau loker sudah kosong.\n");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                outputArea.append("Error saat kembalikan: " + e.getMessage() + "\n");
            }
        }
    }

    /**
     * Menampilkan riwayat sewa di tab riwayat.
     */
    private void tampilkanRiwayat(JTextArea riwayatArea) {
        riwayatArea.setText(stasiun.getRiwayat().getRiwayatString());
        tabbedPane.setSelectedIndex(2); // Pilih tab riwayat
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StasiunLokerGUI().setVisible(true);
        });
    }
}
