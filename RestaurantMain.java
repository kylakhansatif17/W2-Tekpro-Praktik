public class RestaurantMain {
    public static void main(String[] args) {
    Restaurant menu = new Restaurant();

    //tambah menu menggunakan setter
    menu.setMenuMakanan("Pizza",250000, 20);
    menu.setMenuMakanan("Spaghetti", 80000, 20);
    menu.setMenuMakanan("Tenderloin steak", 60000, 30);
    menu.setMenuMakanan("Chicken", 45000, 30);

    //tampilkan menu makanan
    menu.tampilMenuMakanan();

    System.out.println("\n==== PEMESANAN ====");

    //pemesanan berhasil
    menu.pesanMakanan("Pizza", 3);

    // pemesanan gagal (stok tidak cukup)
    menu.pesanMakanan("Tenderloin Steak", 33);

    // pemesanan menu tidak ada
    menu.pesanMakanan("Burger", 2);

    // tampilkan menu setelah pemesanan
    System.out.println("\n===== MENU SETELAH PEMESANAN =====");
    menu.tampilMenuMakanan();

    }
}