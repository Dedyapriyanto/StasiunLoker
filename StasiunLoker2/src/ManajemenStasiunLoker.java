/**
 * Kelas utama untuk mengelola stasiun loker.
 * Menangani penyewaan, pengembalian, tampilan denah, dan riwayat sewa.
 *
 * Struktur loker: 3 zona, 4 baris, 5 kolom per zona.
 */
public class ManajemenStasiunLoker {
    // Konstanta untuk dimensi loker
    private static final int JUMLAH_ZONA = 3;
    private static final int JUMLAH_BARIS = 4;
    private static final int JUMLAH_KOLOM = 5;

    // Array 3D untuk loker: zona[baris][kolom]
    private Locker[][][] loker;
    private RiwayatSewa riwayat;
    private double[] tarifZona = {3000.0, 4000.0, 5000.0}; // Tarif per jam per zona

    /**
     * Konstruktor: Inisialisasi loker dan riwayat.
     */
    public ManajemenStasiunLoker() {
        loker = new Locker[JUMLAH_ZONA][JUMLAH_BARIS][JUMLAH_KOLOM];
        for (int z = 0; z < JUMLAH_ZONA; z++)
            for (int i = 0; i < JUMLAH_BARIS; i++)
                for (int j = 0; j < JUMLAH_KOLOM; j++)
                    loker[z][i][j] = new Locker(z + 1, i, j);
        riwayat = new RiwayatSewa();
    }

    /**
     * Menampilkan denah loker ke konsol.
     */
    public void tampilkanDenah() {
        for (int z = 0; z < JUMLAH_ZONA; z++) {
            System.out.println("\nZona " + (z+1) + " — " + (z==0?"Parkir":z==1?"Tiket":"Peron"));
            System.out.print("    ");
            for (int j = 0; j < JUMLAH_KOLOM; j++) System.out.printf(" %02d ", j+1);
            System.out.println();
            for (int i = 0; i < JUMLAH_BARIS; i++) {
                System.out.print(" " + (char)('A'+i) + "  ");
                for (int j = 0; j < JUMLAH_KOLOM; j++)
                    System.out.print(loker[z][i][j].isTerisi() ? " [X] " : " [ ] ");
                System.out.println();
            }
        }
        System.out.println("[ ]=Tersedia | [X]=Terisi");
    }

    /**
     * Menyewa loker untuk penumpang.
     * @param zona Zona loker (1-3)
     * @param p Objek Penumpang
     * @param jam Durasi sewa dalam jam
     * @return true jika berhasil, false jika zona penuh
     */
    public boolean sewa(int zona, Penumpang p, int jam) {
        if (zona < 1 || zona > JUMLAH_ZONA) return false;
        for (int i = 0; i < JUMLAH_BARIS; i++) {
            for (int j = 0; j < JUMLAH_KOLOM; j++) {
                if (!loker[zona-1][i][j].isTerisi()) {
                    Locker l = loker[zona-1][i][j];
                    l.setTerisi(true, p.getId());
                    SewaLoker s = new SewaLoker(p, l.getKode(), jam, tarifZona[zona-1]);
                    riwayat.tambah(s);
                    System.out.println("Sukses! " + l.getKode() + " — " + jam + " jam → Rp" + (int)(jam * tarifZona[zona-1]));
                    return true;
                }
            }
        }
        System.out.println("Zona " + zona + " penuh.");
        return false;
    }

    /**
     * Mengembalikan loker berdasarkan ID penumpang.
     * @param id ID penumpang
     * @return true jika berhasil, false jika ID tidak ditemukan
     */
    public boolean kembalikan(String id) {
        Sewa s = riwayat.cari(id);
        if (s == null) {
            System.out.println("ID tidak ditemukan: " + id);
            return false;
        }
        String kode = s.getKodeLoker();
        int z = kode.charAt(1) - '0';
        char brs = kode.charAt(3);
        int klm = Integer.parseInt(kode.substring(4));
        int i = brs - 'A', j = klm - 1;
        if (z >= 1 && z <= JUMLAH_ZONA && i >= 0 && i < JUMLAH_BARIS && j >= 0 && j < JUMLAH_KOLOM) {
            loker[z-1][i][j].setTerisi(false, "");
            riwayat.hapus(id);
            System.out.println("Loker " + kode + " dikosongkan.");
            return true;
        }
        return false;
    }

    /**
     * Mendapatkan objek RiwayatSewa.
     * @return RiwayatSewa
     */
    public RiwayatSewa getRiwayat() { return riwayat; }

    /**
     * Mengecek apakah loker di posisi tertentu terisi.
     * @param zona Zona (1-3)
     * @param baris Baris (0-3)
     * @param kolom Kolom (0-4)
     * @return true jika terisi
     */
    public boolean isTerisi(int zona, int baris, int kolom) {
        if (zona < 1 || zona > JUMLAH_ZONA || baris < 0 || baris >= JUMLAH_BARIS || kolom < 0 || kolom >= JUMLAH_KOLOM) return false;
        return loker[zona-1][baris][kolom].isTerisi();
    }
    /**
     * Mendapatkan string representasi denah loker.
     * @return String denah
     */    public String getDenahString() {
        StringBuilder sb = new StringBuilder();
        for (int z = 0; z < JUMLAH_ZONA; z++) {
            sb.append("\nZona ").append(z+1).append(" — ").append(z==0?"Parkir":z==1?"Tiket":"Peron").append("\n");
            sb.append("    ");
            for (int j = 0; j < JUMLAH_KOLOM; j++) sb.append(String.format(" %02d ", j+1));
            sb.append("\n");
            for (int i = 0; i < JUMLAH_BARIS; i++) {
                sb.append(" ").append((char)('A'+i)).append("  ");
                for (int j = 0; j < JUMLAH_KOLOM; j++)
                    sb.append(loker[z][i][j].isTerisi() ? " [X] " : " [ ] ");
                sb.append("\n");
            }
        }
        sb.append("[ ]=Tersedia | [X]=Terisi\n");
        return sb.toString();
    }
}
