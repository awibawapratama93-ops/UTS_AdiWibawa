public abstract class MetodePembayaran {
    protected String jenis;
    protected boolean prosesPembayaran;

    public MetodePembayaran(String jenis) {
        this.jenis = jenis;
        this.prosesPembayaran = false;
    }

    public abstract boolean bayar(double total);

    public void getDetails() {
        System.out.println("Metode : " + jenis);
        System.out.println("Status : " + (prosesPembayaran ? "Berhasil" : "Belum"));
    }
}