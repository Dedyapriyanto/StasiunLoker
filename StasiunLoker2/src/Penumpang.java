public class Penumpang {
    private String id;
    private String nama;
    private String tujuan;

    public Penumpang(String id, String nama, String tujuan) {
        this.id = id;
        this.nama = nama;
        this.tujuan = tujuan;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getTujuan() { return tujuan; }
}