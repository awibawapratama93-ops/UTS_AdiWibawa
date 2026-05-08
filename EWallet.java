public class EWallet extends MetodePembayaran {
    private String scanBarcode;
    private String namaWallet;

    public EWallet(String namaWallet, String scanBarcode) {
        super("E-Wallet");
        this.namaWallet = namaWallet;
        this.scanBarcode = scanBarcode;
    }

    @Override
    public boolean bayar(double total) {
        System.out.println("Scan barcode : " + scanBarcode);
        System.out.println("Bayar via " + namaWallet + " : Rp " + total);
        prosesPembayaran = true;
        return true;
    }

    @Override
    public void getDetails() {
        super.getDetails();
        System.out.println("Wallet  : " + namaWallet);
        System.out.println("Barcode : " + scanBarcode);
    }
}