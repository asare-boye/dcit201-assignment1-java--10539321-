//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q4 - Abstraction

public class SmsNotification extends Notification implements Schedulable{
    public SmsNotification(String recipient, String message){
    super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public boolean isValidRecipient(){
        String phone = getRecipient();
        if(phone == null || phone.length() != 10 || !phone.startsWith("0")){
            return false;
        }
        for(char c : phone.toCharArray()){
            if (!Character.isDigit(c)) {
                return false;
                
            }
        }

        return true;
    }
    
    @Override
    public double getCost(){
        int length = getMessage().length();
        if(length == 0){
            return 0.05;
        }
        int segments = length / 160;
        if(length % 160 != 0){
            segments++;
        }
        return segments * 0.05;
    }
    

    @Override
    public String schedule(String dateTime){
        return String.format("[SMS] Scheduled for %s to %s", dateTime, getRecipient());
    }
}
