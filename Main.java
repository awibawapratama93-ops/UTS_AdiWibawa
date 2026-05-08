public class Main {
    public static void main(String[] args) {
        Kasir kasir = new Kasir();
        kasir.tambahPesanan(new Pesanan("Nasi Goreng", 2, 35000));
        kasir.tambahPesanan(new Pesanan("Es Teh", 2, 8000));
        kasir.tambahPesanan(new Pesanan("Ayam Bakar", 1, 45000));
        kasir.getDetails();

        System.out.println("\n== Bayar Tunai ==");
        MetodePembayaran tunai = new Tunai(150000);
        tunai.getDetails();
        kasir.checkout(tunai);

        System.out.println("\n== Bayar E-Wallet ==");
        Kasir kasir2 = new Kasir();
        kasir2.tambahPesanan(new Pesanan("Pasta", 1, 55000));
        kasir2.tambahPesanan(new Pesanan("Jus", 1, 18000));
        kasir2.getDetails();

        MetodePembayaran ewallet = new EWallet("GoPay", "TXN-001");
        ewallet.getDetails();
        kasir2.checkout(ewallet);
    }
}