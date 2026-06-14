import java.util.Scanner;
public class prosedurarray {
   
        static Scanner sc = new Scanner(System.in);
        static String namaBarang [];
        static int jumlahBarang [], hargaBarang[];
        static int total, jumlahData;
        static void InputData(){
            System.out.print("Berapa jumlah Data : ");
            jumlahData = sc.nextInt();
            sc.nextLine();
            namaBarang = new String [jumlahData];
            jumlahBarang = new int [jumlahData];
            hargaBarang = new int [jumlahData];
            for (int i = 0; i < namaBarang.length; i++) {
            System.out.print("\nMasukkan Nama Barang : ");
            namaBarang[i] = sc.nextLine();
            System.out.print("Masukkan Jumlah Barang : ");
            jumlahBarang[i] = sc.nextInt();
            System.out.print("Masukkan Harga Barang : ");
            hargaBarang [i] = sc.nextInt();
            sc.nextLine();
            System.out.println();
            } System.out.println("Total Pembayaran : "+hitungTotal());
           
        }
        static int hitungTotal (){
            for (int i = 0; i < namaBarang.length; i++) {
            total = total + jumlahBarang[i] * hargaBarang[i];
            }
            
            return total;
        }
        static void outputData(){
            System.out.println("\n===== STRUK PEMBELIAN =====");
            
            for (int i = 0; i < namaBarang.length; i++) {
            System.out.println("\nNama Barang : "+namaBarang[i]);
            System.out.println("Jumlah Barang : "+jumlahBarang[i]);
            System.out.println("Harga Barang : "+hargaBarang[i]);
            
            } System.out.println("Total Pembayaran : "+total);
            

        }

    public static void main(String[] args) {
         InputData();
        outputData();
    }
}
