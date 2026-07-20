public class Main{
    public static void main(String[] args){

EmanetHesabi emanet = new EmanetHesabi();
emanet.sahibinAdi="Oliver";
emanet.balansArtirma(100.0);
emanet.illikFaiz(10);

        System.out.println("Hesab sahibi: " + emanet.sahibinAdi);
        System.out.println("Son balans: " + emanet.balans);
    }
}
