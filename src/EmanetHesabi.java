public class EmanetHesabi extends Hesab{

    public void illikFaiz(double faiz){
        double faizMeblegi = balans*faiz/100;
        balans+=faizMeblegi;
        System.out.println(faiz + "% Tətbiq olundu");
    }

}
