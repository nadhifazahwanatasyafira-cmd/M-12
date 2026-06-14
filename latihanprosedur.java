import java.util.Scanner;
public class latihanprosedur {

        static Scanner sc = new Scanner(System.in);
        static String namaBarang;
        static int jumlahBarang, hargaBarang, total;
        static void InputData(){
            System.out.print("Masukkan Nama Barang : ");
            namaBarang = sc.nextLine();
            System.out.print("Masukkan Jumlah Barang : ");
            jumlahBarang = sc.nextInt();
            System.out.print("Masukkan Harga Barang : ");
            hargaBarang = sc.nextInt();
            System.out.print("Total Pembayaran : "+hitungTotal(hargaBarang, jumlahBarang));
            
        }
        static int hitungTotal (int harga, int jumlah){
            total = harga *jumlah;
            return total;
        }
        static void outputData(){
            System.out.println("\nNama Barang : "+namaBarang);
            System.out.println("Jumlah Barang : "+jumlahBarang);
            System.out.println("Harga Barang : "+hargaBarang);
            System.out.println("Total Pembayaran : "+total);

        }



    public static void main(String[] args) {
        /*
        1. Procedure InputData Penjualan dengan variabel namaBarang, jumlahBarang, hargaBarang
        2. Function untuk hitungTotal dengan parameter harga dan jumlah bertipe int
        3. Total pembayaran diproses pada procedur input
        4. Procedure outputaData untuk menampilkan data barang dan total pembayaran
        */

        InputData();
        outputData();
    }
}
