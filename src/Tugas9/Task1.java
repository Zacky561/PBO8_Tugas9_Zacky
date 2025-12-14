package Tugas9;

class Hewan {
    String jenis;
    Hewan(String jenis){ this.jenis = jenis; }
    void tampil(){ System.out.println(jenis); }
}

class DuaKaki extends Hewan {
    DuaKaki(){ super("Hewan berkaki dua: kangguru, ayam, bebek, dll"); }
}

class EnamKaki extends Hewan {
    EnamKaki(){ super("Hewan berkaki enam: capung, nyamuk, kupu-kupu, dll"); }
}

class EmpatKaki extends Hewan {
    EmpatKaki(){ super("Hewan berkaki empat: kucing, anjing, kuda, dll"); }
}

class DelapanKaki extends Hewan {
    DelapanKaki(){ super("Hewan berkaki delapan: kepiting, belalang, laba-laba, dll"); }
}

public class Task1{
    public static void main(String[] args){
        new DuaKaki().tampil();
        new EnamKaki().tampil();
        new EmpatKaki().tampil();
        new DelapanKaki().tampil();
    }
}