public class Locker {
    private int zona, baris, kolom;
    private boolean terisi;
    private String idPenumpang;

    public Locker(int z, int i, int j) {
        zona = z; baris = i; kolom = j;
        terisi = false; idPenumpang = "";
    }

    public boolean isTerisi() { return terisi; }
    public String getIdPenumpang() { return idPenumpang; }
    public String getKode() {
        return "Z" + zona + "-" + (char)('A' + baris) + String.format("%02d", kolom + 1);
    }

    public void setTerisi(boolean s, String id) {
        terisi = s;
        idPenumpang = s ? id : "";
    }
}