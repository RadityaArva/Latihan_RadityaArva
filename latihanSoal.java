import java.util.Scanner;

public class latihanSoal {
    Scanner input = new Scanner(System.in);

    String[] dataNama = new String[3];
    int[] dataNilai = new int[3];
    boolean dataAda = false;
    boolean lanjut = true;

    public void jalankan() {

        do {
            System.out.println("== Menu ==");
            System.out.println("1. Inputkan nilai mahasiswa :");
            System.out.println("2. Tampilkan semua nilai mahasiswa");
            System.out.println("3. Rekap kelulusan mahasiswa :");
            System.out.println("4. Keluar");
            System.out.print("Masukan Pilihan : ");

            int pilihan = input.nextInt();
            input.nextLine(); // membersihkan buffer

            switch (pilihan) {
                case 1:
                    inputData();
                    break;
                case 2:
                    lihatData();
                    break;
                case 3:
                    rekapData();
                    break;
                case 4:
                    lanjut = false;
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid!");
            }

            if (lanjut) {
                ulangiProgram();
            }

        } while (lanjut);
    }

    public void inputData() {
        for (int i = 0; i < dataNama.length; i++) {
            System.out.print("Masukkan nama mahasiswa ke-" + (i + 1) + ": ");
            dataNama[i] = input.nextLine();

            System.out.print("Masukkan nilai akhir: ");
            dataNilai[i] = input.nextInt();
            input.nextLine();
        }
        dataAda = true;
    }

    public void lihatData() {
        if (!dataAda) {
            System.out.println("Belum ada data yang dimasukkan.");
        } else {
            for (int i = 0; i < dataNama.length; i++) {
                System.out.println((i + 1) + ". " + dataNama[i]
                        + " | Nilai: " + dataNilai[i]);
            }
        }
    }

    public void rekapData() {
        if (!dataAda) {
            System.out.println("Data kosong, silakan input terlebih dahulu.");
        } else {
            int lulus = 0;
            int tidakLulus = 0;

            for (int i = 0; i < dataNilai.length; i++) {
                if (dataNilai[i] >= 60) {
                    lulus++;
                } else {
                    tidakLulus++;
                }
            }

            System.out.println("Mahasiswa Lulus      : " + lulus);
            System.out.println("Mahasiswa Tidak Lulus: " + tidakLulus);
        }
    }

    public void ulangiProgram() {
        System.out.print("Apa ingin mengulang program? (ya/tidak): ");
        String jawab = input.nextLine();
        if (!jawab.equalsIgnoreCase("ya")) {
            lanjut = false;
        }
    }

    public static void main(String[] args) {
        latihanSoal obj = new latihanSoal();
        obj.jalankan();
    }
}
