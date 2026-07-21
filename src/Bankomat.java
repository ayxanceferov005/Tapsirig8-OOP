public class Bankomat {


    private double balans = 548.50;

    public void pulCek(double mebleg) {
        yoxlaVeCek(mebleg);
    }

    private void yoxlaVeCek(double mebleg) {
        if (mebleg > balans) {
            System.out.println("Balans kifayət etmir!");
        } else {
            balans -= mebleg;
            System.out.println("Çəkilən məbləğ: " + mebleg);
            System.out.println("Qalıq balans: " + balans);
        }
    }
}
