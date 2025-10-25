public class MotorListrik extends KendaraanListrik {

    private double efisiensi; // faktor efisiensi tambahan

    public MotorListrik(String nama, double kapasitasBaterai, double dayaSaatIni, double kecepatanPengisian, double efisiensi) {
        super(nama, kapasitasBaterai, dayaSaatIni, kecepatanPengisian);
        this.efisiensi = efisiensi;
    }

    @Override
    public double hitungWaktuPengisian() {
        double waktuDasar = (kapasitasBaterai - dayaSaatIni) / kecepatanPengisian;
        // motor punya efisiensi lebih tinggi (1 - efisiensi)
        return waktuDasar * (1.05 - efisiensi);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("🏍️ " + nama + " (Motor Listrik)");
        System.out.println("   Kapasitas: " + kapasitasBaterai + " kWh");
        System.out.println("   Daya saat ini: " + dayaSaatIni + " kWh");
        System.out.println("   Efisiensi tambahan: " + (efisiensi * 100) + "%");
    }
}
