public abstract class Sewa {
    protected String kodeLoker;
    protected double totalBayar;

    public Sewa(String kode, double bayar) {
        this.kodeLoker = kode;
        this.totalBayar = bayar;
    }

    public String getKodeLoker() { return kodeLoker; }
    public double getTotalBayar() { return totalBayar; }

    public abstract String getIdPenumpang();
    public abstract String getNama();
    public abstract String getTujuan();
    public abstract int getDurasi();
    public abstract void tampilkanDetail();
}