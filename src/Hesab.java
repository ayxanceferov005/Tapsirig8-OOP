public class Hesab {

    String sahibinAdi;
    double balans;
    public void balansArtirma(double mebleg){
        balans= balans+mebleg;
        System.out.println("Balans " + balans + "AZN artırıldı");
    }

}
