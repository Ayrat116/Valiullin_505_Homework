package OC;

public class SmsNot implements NotService{

    @Override
    public void send(String message){
        System.out.println("письмо отправлено по смс");
    }

}
