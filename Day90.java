public class day90 {

    public static void cetakRentan(int awal, int akhir) {
        System.out.println("Angka "+awal+" - "+akhir+":");
        for (int i = awal; i <=akhir; i++) {
            System.out.print(i+" ");
            
        }
        System.out.println();
    }

    public static void main(String[] args) {
        cetakRentan(1, 5);
        cetakRentan(2, 7);
        cetakRentan(10, 100);
    }
    
}
