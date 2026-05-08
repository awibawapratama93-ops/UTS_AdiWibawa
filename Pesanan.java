public class Pesanan {
    private String menu;
    private int jumlah;
    private double harga;

    public Pesanan(String menu, int jumlah, double harga) {
        this.menu = menu;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public double getSubtotal() { return jumlah * harga; }
    public String getMenu() { return menu; }
    public int getJumlah() { return jumlah; }
    public double getHarga() { return harga; }

    public void getDetails() {
        System.out.println(menu + " x" + jumlah + " = Rp " + getSubtotal());
    }
}