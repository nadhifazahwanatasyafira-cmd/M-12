import java.util.Scanner;
public class prosedur {
    // blok class
    // membuat procedure / function, serta vaiabel class-level
    // variabel class - level : static
    static Scanner sc = new Scanner(System.in);
    // procedure input >> ada scanner
    static void inputData(){
        // nilai tugas, nilai uts, nilai uas
        System.out.print("Masukkan nilai tugas : ");
        int nTugas = sc.nextInt();
        System.out.print("Masukkan nilai uts : ");
        int nUts = sc.nextInt();
        System.out.print("Masukkan nilai uas : ");
        int nUas = sc.nextInt();
        // panggil function
        nilaiAkhir(nTugas, nUts, nUas);

    }
    //Function
    static int nilaiAkhir(int tg, int uts, int uas){
        // NA = (30%* tugas)+(30%*uts)+(40%*uas)
        int NA = (tg *30/100  )+(uts* 30/100 )+( uas * 40/100);
        System.out.println("Nilai Akhir : "+NA);
        return NA;
    }
    public static void main(String[] args) {
        // perbedaan signifikan antara procedure & function
        /*
        1. Procedure : void, function : Tipe data & return
        2. Procedure tdk return value, Function return value
         */
        // memanggil prosedur dan fungsi
        inputData();
        
    }
}
