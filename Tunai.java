public class Tunai extends MetodePembayaran {
    private double uangDibayar;

    public Tunai(double uangDibayar) {
        super("Tunai");
        this.uangDibayar = uangDibayar;
    }

    @Override
    public boolean bayar(double total) {
        if (uangDibayar >= total) {
            prosesPembayaran = true;
            System.out.println("Kembalian : Rp " + (uangDibayar - total));
            return true;
        }
        System.out.println("Uang kurang!");
        return false;
    }

    @Override
    public void getDetails() {
        super.getDetails();
        System.out.println("Uang Dibayar : Rp " + uangDibayar);
    }
}