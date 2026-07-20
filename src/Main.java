public class Main{
    public static void main(String[] args){

        Telefon telefon = new Telefon(); // encapsulation metodunu istifadə edirik

        telefon.setBatareyaFaizi(75);   // düzgün
        System.out.println("Cari faiz: " + telefon.getBatareyaFaizi() +"%");

        telefon.setBatareyaFaizi(120);  // yanlış

        telefon.setBatareyaFaizi(50);   // düzgün

        System.out.println("Son vəziyyət: " + telefon.getBatareyaFaizi() + "%");
    }
}
