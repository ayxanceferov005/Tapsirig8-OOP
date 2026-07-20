public class Telebe {

    // Tələbə balı - Task 2


private String telebeAdi;    // Gizli saxlanıldı
private int imtahanBali;     // Gizli saxlanıldı



    public void  setTelebeAdi(String telebeAdi) {
        this.telebeAdi=telebeAdi;
    }
//setter və getterlərdən istifadə olundu şərtə uyğun olaraq
    public String getTelebeAdi() {
        return telebeAdi;
    }

    public void setImtahanBali(int imtahanBali) {
        if (imtahanBali >= 0 && imtahanBali <= 100) {
            this.imtahanBali = imtahanBali;              // Bal şərtləri qeyd edildi
        } else {
            System.out.println("Xəta: Bal 0-100 aralığında olmalıdır!");
        }
    }
    public String getQiymet() {
        if (imtahanBali >= 90) {
            return "Əla";
        } else if (imtahanBali >= 70) {
            return "Yaxşı";                         // Qiymət şərtləri qeyd edildi
        } else if (imtahanBali >= 50) {
            return "Kafi";
        } else {
            return "Qeyri-kafi";
        }

}

    public int getImtahanBali() {
        return imtahanBali;
    }

}
