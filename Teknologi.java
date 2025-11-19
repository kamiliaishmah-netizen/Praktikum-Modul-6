public class Teknologi {
    String Judul;
    String[] Penulis;

    public Teknologi(String Judul, String[] Penulis) {
        this.Judul = Judul;
        this.Penulis = Penulis; 
    }
public void displayInfo() {
        System.out.println("Judul: " + Judul);
        System.out.print("Penulis: ");
        for (String penulis : Penulis) {
            System.out.print(penulis + " ");
        }
        System.out.println();
    }
}