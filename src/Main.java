public class Main{
    public static void main(String[] args){

Bildiris email = new EmailBildiris();
Bildiris push = new PushBildiris();
Bildiris sms = new SmsBildiris();

email.bildirisGonder();
push.bildirisGonder();
sms.bildirisGonder();

    }
}
