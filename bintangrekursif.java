public class bintangrekursif {
    public static void cetakbintang(int n){

    if (n == 0) { // base case
    return;
    }
    System.out.println("*");
    cetakbintang(n-1); // pemanggilan rekursif
    }
    public static void main(String[] args) {
        cetakbintang(5);
    }
}
