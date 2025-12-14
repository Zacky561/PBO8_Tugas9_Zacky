
package inheritance_tasks;

class Hewan4 {
    String nama;
    Hewan4(String nama){ this.nama = nama; }
    String makan(){ return nama + " sedang makan"; }
}

class Kucing4 extends Hewan4 {
    Kucing4(String nama){ super(nama); }
    String display(){ return "Nama hewan: " + nama; }
}

public class Task4{
    public static void main(String[] args){
        Kucing4 k = new Kucing4("Kucing");
        System.out.println(k.display());
        System.out.println(k.makan());
    }
}
