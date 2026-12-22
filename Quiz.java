import java.util.Scanner;

public class rentalkendaraan {
    static String[] namaKendaraan = {
        "Toyota Avanza",
        "Honda Brio",
        "Honda Beat",
        "Yamaha R15",
        "Kawasaki Ninja"
    };
    static String[] jenisKendaraan = {
        "Mobil",
        "Mobil",
        "Motor",
        "Motor",
        "Motor"
    };
    static String[] infoKendaraan = {
        "7 kursi",
        "5 kursi",
        "Matic",
        "Sport",
        "Sport"
    };
    static int[] hargaPerHari = {
        350000,
        300000,
        80000,
        150000,
        200000
    };
    static int[] unitTersedia = {
        3,
        0,
        5,
        2,
        2
    };
    static String[] kondisiKendaraan = {
        "Baik",
        "Baik",
        "Baik",
        "Rusak",
        "Baik"
    };

    // Rekap transaksi
    static int transaksiBerhasil = 0;
    static int transaksiGagal = 0;
    static long totalPendapatan = 0;

    static final int TAMBAHAN_MOBIL_7_KURSI = 50000;
    static final int TAMBAHAN_MOTOR_SPORT = 25000;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama petugas: ");
        String petugas = input.nextLine();

        int pilihan;
        do {
            System.out.println();
            System.out.println("=== RENTAL KENDARAAN (Petugas: \"" + petugas + "\") ===");
            System.out.println("1. Daftar kendaraan");
            System.out.println("2. Sewa kendaraan");
            System.out.println("3. Rekap transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine(); // buang newline

            if (pilihan == 1) {
                tampilkanDaftar();
            } else if (pilihan == 2) {
                System.out.print("Nama pelanggan : ");
                String pelanggan = input.nextLine();
                System.out.print("Nomor kendaraan: ");
                int nomor = input.nextInt();
                System.out.print("Lama sewa (hari): ");
                int hari = input.nextInt();
                input.nextLine();

                prosesSewa(pelanggan, nomor, hari);
            } else if (pilihan == 3) {
                tampilkanRekap();
            } else if (pilihan == 0) {
                System.out.println("Selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }

    static void tampilkanDaftar() {
        System.out.printf("%-3s %-16s %-7s %-9s %-10s %-4s %-7s%n",
                "No", "Nama", "Jenis", "Info", "Harga", "Unit", "Kondisi");
        for (int i = 0; i < namaKendaraan.length; i++) {
            System.out.printf("%-3d %-16s %-7s %-9s %-10d %-4d %-7s%n",
                    (i + 1),
                    namaKendaraan[i],
                    jenisKendaraan[i],
                    infoKendaraan[i],
                    hargaPerHari[i],
                    unitTersedia[i],
                    kondisiKendaraan[i]);
        }
    }

    static double hitungBiaya(int harga, int hari) {
        double total = (double) harga * hari;
        if (hari >= 5) {
            total = total * 0.9;
        }
        return total;
    }

    static double hitungBiaya(int harga, int hari, int tambahan) {
        double total = (double) (harga + tambahan) * hari;
        if (hari >= 5) {
            total = total * 0.9;
        }
        return total;
    }

    static String cekSyarat(int indeks, int hari) {
        if (indeks < 0 || indeks >= namaKendaraan.length) {
            return "Nomor kendaraan tidak valid";
        }
        if (unitTersedia[indeks] <= 0) {
            return "Unit kendaraan tidak tersedia";
        }
        if (!kondisiKendaraan[indeks].equalsIgnoreCase("Baik")) {
            return "Kondisi kendaraan tidak layak";
        }
        if (hari < 1 || hari > 30) {
            return "Jumlah hari sewa tidak valid";
        }
        return "OK";
    }

    static void tampilkanRekap() {
        System.out.println("=== REKAP TRANSAKSI ===");
        System.out.println("Transaksi berhasil: " + transaksiBerhasil + " Transaksi");
        System.out.println("Transaksi gagal   : " + transaksiGagal + " Transaksi");
        System.out.println("Total pendapatan  : Rp" + totalPendapatan);
    }

    static void prosesSewa(String pelanggan, int nomor, int hari) {
        int indeks = nomor - 1;
        String statusCek = cekSyarat(indeks, hari);

        System.out.println("Pelanggan : " + pelanggan);
        if (indeks >= 0 && indeks < namaKendaraan.length) {
            System.out.println("Kendaraan : " + namaKendaraan[indeks] + " (" + jenisKendaraan[indeks] + ", " + infoKendaraan[indeks] + ")");
        } else {
            System.out.println("Kendaraan : Tidak diketahui");
        }

        if (!statusCek.equals("OK")) {
            transaksiGagal++;
            System.out.println("Status    : GAGAL");
            System.out.println("Alasan    : " + statusCek);
            return;
        }

        double biaya;
        if (jenisKendaraan[indeks].equalsIgnoreCase("Mobil") && infoKendaraan[indeks].equalsIgnoreCase("7 kursi")) {
            biaya = hitungBiaya(hargaPerHari[indeks], hari, TAMBAHAN_MOBIL_7_KURSI);
        } else if (jenisKendaraan[indeks].equalsIgnoreCase("Motor") && infoKendaraan[indeks].equalsIgnoreCase("Sport")) {
            biaya = hitungBiaya(hargaPerHari[indeks], hari, TAMBAHAN_MOTOR_SPORT);
        } else {
            biaya = hitungBiaya(hargaPerHari[indeks], hari);
        }

        long totalBayar = Math.round(biaya);
        unitTersedia[indeks]--;
        transaksiBerhasil++;
        totalPendapatan += totalBayar;

        System.out.println("Status    : BERHASIL");
        System.out.println("Total     : Rp" + totalBayar);
        System.out.println("Sisa unit : " + unitTersedia[indeks]);
    }
}