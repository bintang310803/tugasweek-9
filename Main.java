public class Main {
    public static void main(String[] args) {
        KendaraanListrik[] kendaraan = {
            new MobilListrik("Tesla Model Y", 80, 20, 10, true),
            new MotorListrik("Yamaha E-Vino", 30, 10, 5, 0.05),
            new MobilListrik("Hyundai Ioniq", 60, 45, 12, false),
            new MotorListrik("Vespa Elettrica", 25, 20, 4, 0.02)
        };

        double totalWaktu = 0;
        double totalEnergi = 0;

        System.out.println("=== DATA PENGISIAN KENDARAAN LISTRIK ===\n");

        for (KendaraanListrik k : kendaraan) {
            k.tampilkanInfo();
            double waktu = k.hitungWaktuPengisian();
            double energi = k.hitungEnergiDibutuhkan();
            System.out.println("   Energi dibutuhkan: " + energi + " kWh");
            System.out.println("   Waktu pengisian: " + String.format("%.2f", waktu) + " jam\n");
            totalWaktu += waktu;
            totalEnergi += energi;
        }

        System.out.println("========================================");
        System.out.println("Total waktu pengisian semua kendaraan: " + String.format("%.2f", totalWaktu) + " jam");
        System.out.println("Total energi yang dibutuhkan: " + totalEnergi + " kWh");
    }
}
