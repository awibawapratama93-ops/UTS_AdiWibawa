public class Transaksi {
    private MetodePembayaran metodePembayaran;
    private String struk;
    private boolean hasilPembayaran;

    public Transaksi(MetodePembayaran metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public boolean proses(double total) {
        hasilPembayaran = metodePembayaran.bayar(total);
        if (hasilPembayaran) {
            struk = "LUNAS - " + metodePembayaran.jenis + " - Rp " + total;
        }
        return hasilPembayaran;
    }

    public void getDetails() {
        System.out.println("Struk  : " + struk);
        System.out.println("Hasil  : " + (hasilPembayaran ? "BERHASIL" : "GAGAL"));
    }
}