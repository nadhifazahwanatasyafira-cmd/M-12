public class latihan1math {
    public static void main(String[] args) {
        hipotenusaSegitiga();  
    }
    static double hipotenusaSegitiga(){

    
    double sisiA =6, sisiB =8;
    double hipotenusa = Math.sqrt(Math.pow(sisiA, 2)+ Math.pow(sisiB, 2));
    System.out.println("Hipotenusa Segitiga Siku-siku : "+hipotenusa);
    return hipotenusa;
    }
}
