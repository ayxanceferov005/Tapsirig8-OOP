public class Main{
    public static void main(String[] args){

Telebe telebe = new Telebe();

telebe.setTelebeAdi("Ayxan");
telebe.setImtahanBali(96);


telebe.getImtahanBali();
telebe.getTelebeAdi();

System.out.println(
        "Ad: " + telebe.getTelebeAdi() + ", Bal: " + telebe.getImtahanBali() + ", Qiymət: " + telebe.getQiymet());
    }
}
