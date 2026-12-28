//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q4 - Abstraction

public class EmailNotification extends Notification implements Schedule{
    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "Email";
    }

    @Override 
    public boolean isValidRecipient(){
        String r = getRecipient();
        if(r == null || !r.contains("@")){
            return false;
        }

        String[] parts = r.split("@");
        if(parts.length != 2 || parts[0].isEmpty()){
            return false;
        }
        String domain = parts[1];
        return domain.contains(".") && !domain.startsWith(".") && !domain.endsWith(".");
    }

    @Override
    public double getCost(){
        return 0.0;
    }

    @Override
    public String schedule(String dateTime){
        return String.format("[Email] Scheduled for %s to %s", dateTime, getRecipient());
    }
    
}
