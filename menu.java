class Menu {
    //variabel/Attribute
    String nama;
    double harga;
    String kategori; //makanan/minuman


//constructor
    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

//method
    public String getNama() {
        return nama;
    }
    public double getHarga() {
        return harga;
    }
    public String getKategori() {
        return kategori;
    }
}