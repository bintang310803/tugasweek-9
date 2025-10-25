public class MobilListrik extends KendaraanListrik {

    private boolean fiturCepat;

    public MobilListrik(String nama, double kapasitasBaterai, double dayaSaatIni, double kecepatanPengisian, boolean fiturCepat) {
        super(nama, kapasitasBaterai, dayaSaatIni, kecepatanPengisian);
        this.fiturCepat = fiturCepat;
    }

    @Override
    public double hitungWaktuPengisian() {
        double waktuDasar = (kapasitasBaterai - dayaSaatIni) / kecepatanPengisian;
        // mobil punya mode pengisian cepat (fast charging)
        if (fiturCepat) {
            return waktuDasar * 0.8; // lebih cepat 20%
        }
        return waktuDasar * 1.1; // default mobil sedikit lebih lambat
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("🚗 " + nama + " (Mobil Listrik)");
        System.out.println("   Kapasitas: " + kapasitasBaterai + " kWh");
        System.out.println("   Daya saat ini: " + dayaSaatIni + " kWh");
        System.out.println("   Fast Charging: " + (fiturCepat ? "Aktif ⚡" : "Nonaktif"));
    }
}
