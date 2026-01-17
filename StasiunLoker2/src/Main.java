import javax.swing.*;
import java.util.Scanner;

public class Main {
    private JPanel jsFirstName;

    public static void main(String[] args) {
        ManajemenStasiunLoker stasiun = new ManajemenStasiunLoker();
        Scanner sc = new Scanner(System.in);

        System.out.println("🚉 StasiunLoker — Sistem Sewa Loker Penumpang");

        while (true) {
            System.out.println("\n1. Denah\n2. Sewa\n3. Kembalikan\n4. Riwayat\n5. Keluar");
            System.out.print("Pilih: ");
            int p = sc.nextInt();
            sc.nextLine();

            switch (p) {
                case 1:
                    stasiun.tampilkanDenah();
                    break;
                case 2:
                    System.out.print("Nama: ");
                    String n = sc.nextLine();
                    System.out.print("Tujuan: ");
                    String t = sc.nextLine();
                    System.out.print("Zona (1-3): ");
                    int z = sc.nextInt();
                    System.out.print("Durasi (1/2/4/8/24): ");
                    int j = sc.nextInt();
                    if (j != 1 && j != 2 && j != 4 && j != 8 && j != 24) {
                        System.out.println("⚠️ Durasi hanya 1,2,4,8,24");
                        break;
                    }
                    String id = "P" + (System.currentTimeMillis() % 10000);
                    Penumpang psg = new Penumpang(id, n, t);
                    stasiun.sewa(z, psg, j);
                    break;
                case 3:
                    System.out.print("ID: ");
                    String idk = sc.nextLine();
                    stasiun.kembalikan(idk);
                    break;
                case 4:
                    stasiun.getRiwayat().tampilkan();
                    break;
                case 5:
                    System.out.println("Terima kasih! 🚉");
                    sc.close();
                    return;
                default:
                    System.out.println("❌ Pilihan salah.");
            }
        }
    }
}