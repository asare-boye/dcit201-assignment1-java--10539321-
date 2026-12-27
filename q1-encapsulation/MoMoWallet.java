//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q1 - Encapsulation
public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        if (phoneNumber == null || phoneNumber.length() != 10 || !phoneNumber.startsWith("0")) {
            throw new IllegalArgumentException("Your phone number must start with 0 and be ten digits.");
        }

        for (int i = 0; i < phoneNumber.length(); i++){
            if (!Character.isDigit(phoneNumber.charAt(i))){
                throw new IllegalArgumentException("Your phone number must contain only digits");
            }
        }

        if (pin == null || pin.length() != 4){
            throw new IllegalArgumentException("Your pin must be four digits long.");
        }

        for (int i = 0; i < pin.length(); i++){
            if (!Character.isDigit(pin.charAt(i))){
                throw new IllegalArgumentException("Your pin must be four digits long.");
            }
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount){
        if(amount <= 0){
            return false;
        }
        this.balance += amount;
        this.transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin){
        if (pin == null || !this.pin.equals(pin) && amount <= 0 || amount > balance || (withdrawnToday + amount) > DAILY_LIMIT){
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (to == null || to == this){
            return false;
        }
        balance -= amount;
        transactionCount++;
        return withdraw(amount, pin) && to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin){
        if (oldPin == null || !this.pin.equals(oldPin)){
            return false;
        }
        if (newPin == null || newPin.length() != 4){
            return false;
        }
        this.pin = newPin;
        return true;

    }

    public String getOwnerName(){
        return ownerName;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public double getBalance(){
        return balance;
    }

    public int getTransactionCount(){
        return transactionCount;
    }

    public String getMaskedPhone(){
        char[] digits = phoneNumber.toCharArray();
        for (int i = 3; i < 7; i++){
            digits[i] = '*';
        }
        return new String(digits);
    }

    @Override
    public String toString(){
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }



}
