
public class MotorListrik extends KendaraanListrik {

    public MotorListrik(String nama, double kapasitasBaterai, double dayaSaatIni, double kecepatanPengisian) {
        super(nama, kapasitasBaterai, dayaSaatIni, kecepatanPengisian);
    }

    @Override
    public double hitungWaktuPengisian() {
        double waktuDasar = (kapasitasBaterai - dayaSaatIni) / kecepatanPengisian;
        return waktuDasar * 1.05; 
    }
}
