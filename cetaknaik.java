public class cetaknaik {
    public static void cetaknaik (int n) {

    if (n == 0) { // base case
    return;
    }
    cetaknaik(n-1); // pemanggilan rekursif
    System.out.println(n);
 
 
    }
    public static void main(String[] args) {
    cetaknaik(5);
    System.out.println("Selesai!");  
    }


}
    

