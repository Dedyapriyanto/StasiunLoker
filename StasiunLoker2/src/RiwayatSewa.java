/**
 * Kelas untuk mengelola riwayat sewa loker menggunakan linked list.
 */
public class RiwayatSewa {
    private Node head;

    /**
     * Konstruktor: Inisialisasi riwayat kosong.
     */
    public RiwayatSewa() {
        head = null;
    }

    /**
     * Menambah sewa ke riwayat.
     * @param s Objek Sewa
     */
    public void tambah(Sewa s) {
        Node baru = new Node(s);
        if (head == null) {
            head = baru;
        } else {
            Node current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(baru);
        }
    }

    /**
     * Mencari sewa berdasarkan ID penumpang.
     * @param id ID penumpang
     * @return Sewa jika ditemukan, null jika tidak
     */
    public Sewa cari(String id) {
        Node current = head;
        while (current != null) {
            if (current.getData().getIdPenumpang().equals(id)) {
                return current.getData();
            }
            current = current.getNext();
        }
        return null;
    }

    /**
     * Menghapus sewa berdasarkan ID penumpang.
     * @param id ID penumpang
     */
    public void hapus(String id) {
        if (head == null) return;
        if (head.getData().getIdPenumpang().equals(id)) {
            head = head.getNext();
            return;
        }
        Node prev = head;
        Node current = head.getNext();
        while (current != null) {
            if (current.getData().getIdPenumpang().equals(id)) {
                prev.setNext(current.getNext());
                return;
            }
            prev = current;
            current = current.getNext();
        }
    }

    /**
     * Menampilkan riwayat ke konsol.
     */
    public void tampilkan() {
        if (head == null) {
            System.out.println("belum ada penyewaan hari ini.");
            return;
        }
        System.out.println("\nRIWAYAT PENYEWAAN LOKER");
        System.out.println("ID     | Nama      | Loker   | Durasi | Tujuan      | Bayar");
        System.out.println("-------|-----------|---------|--------|-------------|--------");
        Node current = head;
        while (current != null) {
            current.getData().tampilkanDetail();
        }
    }

    /**
     * Mendapatkan string representasi riwayat.
     * @return String riwayat
     */
    public String getRiwayatString() {
        if (head == null) {
            return "belum ada penyewaan hari ini.";
        }
        StringBuilder sb = new StringBuilder("\nRIWAYAT PENYEWAAN LOKER\n");
        sb.append("ID     | Nama      | Loker   | Durasi | Tujuan      | Bayar\n");
        sb.append("-------|-----------|---------|--------|-------------|--------\n");
        Node current = head;
        while (current != null) {
            Sewa s = current.getData();
            sb.append(String.format("%-6s | %-9s | %-7s | %-6d | %-11s | Rp%-6.0f\n",
                s.getIdPenumpang(), s.getNama(), s.getKodeLoker(), s.getDurasi(), s.getTujuan(), s.getTotalBayar()));
            current = current.getNext();
        }
        return sb.toString();
    }
}