public class SewaLoker extends Sewa {
    private Penumpang penumpang;
    private int durasiJam;

    public SewaLoker(Penumpang p, String kode, int jam, double tarif) {
        super(kode, jam * tarif);
        this.penumpang = p;
        this.durasiJam = jam;
    }

    @Override
    public String getIdPenumpang() {
        return penumpang.getId();
    }

    @Override
    public String getNama() {
        return penumpang.getNama();
    }

    @Override
    public String getTujuan() {
        return penumpang.getTujuan();
    }

    @Override
    public int getDurasi() {
        return durasiJam;
    }

    @Override
    public void tampilkanDetail() {
        System.out.printf("%-6s | %-9s | %-7s | %2d jam | %-11s | Rp%5.0f\n",
                penumpang.getId(), penumpang.getNama(), kodeLoker, durasiJam,
                penumpang.getTujuan(), totalBayar);
    }
}