import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama barang: ");
        String nama = input.nextLine();

        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();

        System.out.print("Masukkan jumlah beli: ");
        int jumlah = input.nextInt();

        double total = harga * jumlah;
        double diskon;

        // Diskon 6%
        if (total > 100000) {
            diskon = total * 0.06;
        } else {
            diskon = 0;
        }

        double totalBayar = total - diskon;

        System.out.println("\n===== STRUK PEMBELIAN =====");
        System.out.println("Nama Barang     : " + nama);
        System.out.println("Harga Satuan    : " + harga);
        System.out.println("Jumlah Beli     : " + jumlah);
        System.out.println("Total Harga     : " + total);
        System.out.println("Diskon (6%)     : " + diskon);
        System.out.println("Total Bayar     : " + totalBayar);
        System.out.println("===========================");

        input.close();
    }
}

