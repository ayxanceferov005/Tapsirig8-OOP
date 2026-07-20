public class Telefon {


    // Telefon batareyası - Task 1

    private int batareyaFaizi;

    public void setBatareyaFaizi(int batareyaFaizi) {
        if (batareyaFaizi >= 0 && batareyaFaizi <= 100) {
            this.batareyaFaizi = batareyaFaizi;
        } else {
            System.out.println("Batareya faizi 0 ilə 100 arasında olmalıdır!");
        }

    }
        public int getBatareyaFaizi () {
        return batareyaFaizi;
        }

}

