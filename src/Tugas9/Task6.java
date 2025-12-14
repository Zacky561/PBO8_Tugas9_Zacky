package inheritance_tasks;

class Produk6 {
    String judul, penulis;
    Produk6(String judul, String penulis){
        this.judul = judul; this.penulis = penulis;
    }
    String getInfoProduk(){
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik6 extends Produk6 {
    int jumlahHalaman;
    Komik6(String judul, String penulis, int jumlahHalaman){
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }
    @Override
    String getInfoProduk(){
        return super.getInfoProduk() + ", Halaman: " + jumlahHalaman;
    }
}

class Games6 extends Produk6 {
    int waktuMain;
    Games6(String judul, String penulis, int waktuMain){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    @Override
    String getInfoProduk(){
        return super.getInfoProduk() + ", Waktu main: " + waktuMain;
    }
}

public class Task6{
    public static void main(String[] args){
        Komik6 k = new Komik6("One Piece", "Oda", 200);
        Games6 g = new Games6("FIFA 25", "EA", 50);

        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}