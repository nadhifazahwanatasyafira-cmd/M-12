public class latihanmath {
    public static void main(String[] args) {
        /*
        Hitung luas lingkaran dengan jari-jari = 7
        hasilnya dibulatkan hingga 2 angka dibelakang koma

        rumus = pi* r *r
        Math, 
        Stack & Queque, Vector >> Arraylist
        */

        //double jari= 7;
        //double luas = Math.PI * (Math.pow(jari, 2));

        // membulatkan ke atas hingga 2 angka dibelakang koma
        //double hasil = Math.round(luas);
        //double hasil2 = Math.round(luas*100.0)/100.0;
        //System.out.println("Hasil : "+ hasil);
        //System.out.println("Hasil 2 angka dibelakang koma : "+hasil2);
        luaslingkaran();
    }

    static double luaslingkaran(){
        double jari= 7;
        double luas = Math.PI * (Math.pow(jari, 2));

        //membulatkan ke atas hingga 2 angka dibelakang koma
        double hasil = Math.round(luas);
        double hasil2 = Math.round(luas*100.0)/100.0;
        System.out.println("Hasil : "+ hasil);
        System.out.println("Hasil 2 angka dibelakang koma : "+hasil2);
        return hasil;

    }
}

