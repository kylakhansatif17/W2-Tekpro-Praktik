public class Restaurant {
    //encapsulation : attribute dibuat menjadi private 
    private String[] nama_makanan;
    private double[] harga_makanan;
    private int[] stok;
    private static byte id = 0;

    public Restaurant() {
     nama_makanan = new String[10];
     harga_makanan = new double[10];
     stok = new int[10];
    }
    
    //setter yang digunakan untuk memvalidasi stok
    public void setMenuMakanan(String nama, double harga, int stok) {
    
        if(stok>=0){
            nama_makanan[id]= nama;
            harga_makanan[id]= harga;
            this.stok[id] = stok;
            nextId();
        }else{
            System.out.println("Stok tidak boleh negatif");
        }
    }

    public String getNamaMakanan(int index){
        return nama_makanan[index];
    }

    public double getHargaMakanan(int index){
        return harga_makanan[index];
    }

    public int getStockMakanan(int index){
        return stok[index];
    }
    public void tampilMenuMakanan() {
        System.out.println("===== DAFTAR MENU =====");
        for (int i = 0; i<id; i++) {
             if (!isOutOfStock(i)) {
                System.out.println(
                    nama_makanan[i] + "[" + stok[i] + "]" + "\tRp. " + harga_makanan[i]
             );
            }
        }
    }

    private boolean isOutOfStock(int index){
        return stok[index]==0;
    }
        

public void pesanMakanan(String nama, int jumlah){

    boolean ditemukan = false; 

    for(int i=0;i<id; i++){
        if(nama_makanan[i].equalsIgnoreCase(nama)){
            ditemukan = true;
            if(stok[i]>=jumlah){
                stok[i] -= jumlah;

                System.out.println("Pesanan Berhasil Dipesan");
                System.out.println("Pesanan " + jumlah + " " + nama);
                System.out.println("sisa stok: " + stok[i]);
            }else{
                System.out.println("Pesanan gagal untuk " + nama);
                System.out.println("Jumlah yang dipesan: " + jumlah);
                System.out.println("Stok tersedia: " + stok[i]);
            }
        }
    }
    if(!ditemukan){
        System.out.println("Pesanan gagal!");
        System.out.println("Menu " + nama);
        System.out.println("Status Menu tidak ditemukan");
    }
}

private static void nextId(){
    id++;
}

}