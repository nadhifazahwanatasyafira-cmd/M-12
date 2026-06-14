public class hitungmundur {
    public static void hitungMundur (int n) {
 if (n == 0) { // base case
 System.out.println("Selesai!");
 return;
 }
 System.out.println(n);
 hitungMundur (n - 1); // pemanggilan rekursif
 }
 public static void main(String[] args) {
 hitungMundur(5);
 }
 

}
