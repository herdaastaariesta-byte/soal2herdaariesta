import java.util.Scanner;

public class MainJaket {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Jaket j = new Jaket();

        int A, B, C;

        System.out.print("Jumlah Jaket A: ");
        A = input.nextInt();

        System.out.print("Jumlah Jaket B: ");
        B = input.nextInt();

        System.out.print("Jumlah Jaket C: ");
        C = input.nextInt();

        int total = j.hitungTotal(A, B, C);

        System.out.println("Total harga: Rp " + total);

        input.close(); // biar rapi
    }
}