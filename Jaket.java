public class Jaket {

    final int hargaA = 100000;
    final int hargaB = 125000;
    final int hargaC = 175000;

    public int hitungTotal(int A, int B, int C) {

        int hargaJaketA;
        int hargaJaketB;
        int hargaJaketC;

        // Diskon Jaket A
        if (A > 100) {
            hargaJaketA = 95000;
        } else {
            hargaJaketA = hargaA;
        }

        // Diskon Jaket B
        if (B > 100) {
            hargaJaketB = 120000;
        } else {
            hargaJaketB = hargaB;
        }

        // Diskon Jaket C
        if (C > 100) {
            hargaJaketC = 160000;
        } else {
            hargaJaketC = hargaC;
        }

        int total = (A * hargaJaketA) + (B * hargaJaketB) + (C * hargaJaketC);

        return total;
    }
}