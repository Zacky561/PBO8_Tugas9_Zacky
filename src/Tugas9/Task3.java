package inheritance_tasks;

public class Task3 {
    private double sisi;
    public Task3(double sisi){ this.sisi = sisi; }
    public double volume(){ return sisi*sisi*sisi; }
    public static void main(String[] args){
        Task3 k = new Task3(5);
        System.out.println("Volume kubus = " + k.volume());
    }
}