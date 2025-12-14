package inheritance_tasks;

public class Task2 {
    protected double hitungLuas(double alas, double tinggi){
        return 0.5 * alas * tinggi;
    }
    public static void main(String[] args){
        Task2 t = new Task2();
        System.out.println("Luas segitiga = " + t.hitungLuas(10, 5));
    }
}