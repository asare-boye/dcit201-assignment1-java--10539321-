//Name: Nana Akua Agyeibea Asare-Boye | Student ID: 10539321 | Q1 - Encapsulation
public class WalletTest{
    public static void main(String[] args){
        System.out.println("MoMoWallet Testing\n");

        // Test for Valid Wallets
        MoMoWallet boye = new MoMoWallet("Boye Nana", "0245082764", "0001");
        MoMoWallet nii = new MoMoWallet("Nii Okai", "0260970650", "0002");
        
        double amount;

        //Test for Valid and Invalid Deposits

        amount = 5500.0;
        System.out.println("This is a Valid Deposit of " + amount + ": " + boye.deposit(amount));

        amount = -75.0;
        System.out.println("This is an Invalid Deposit of " + amount + ": " + nii.deposit(amount));
        
        //Test for Withdrawal with wrong Pin
        amount = 120.0;
        System.out.println("This Pin is Invalid: " + boye.withdraw(amount, "0006"));
        
        //Test for Successful Withdrawal
        amount = 1200.0;
        System.out.println("You have successfully withdrawn an amount of " + amount + ": " + boye.withdraw(amount, "0001"));

        // Test for Transfer between Wallets
        amount = 30.0;
        System.out.println("Transfer an amount of " + amount + " to " + nii.getOwnerName() + ": " + boye.transfer(nii, amount, "0001"));

        //Test for Withdrawal Larger than Balance
        amount = 4800.0;
        System.out.println("The amount of " + amount + " is larger than your balance of " + boye.getBalance() + ": " + boye.withdraw(amount, "0001"));

        //Test for exceeding Daily Limit
        amount = 4500.0;
        System.out.println("You have exceeded your daily limit: " + boye.withdraw(amount, "0001"));

        //Test for Pin Change
        String oldPin = "0001";
        String newPin = "0011";
        System.out.println("Your pin change from " + oldPin + " to " + newPin + " is successful: " + boye.changePin(oldPin, newPin));

        //Test for Pin Change with Wrong Pin
        String wrongPin = "0006";
        System.out.println("Your pin change from " + wrongPin + " to " + newPin + " is unsuccessful: " + boye.changePin(oldPin, newPin));

        //Testing Withdrawal with New Pin
        amount = 2000.0;
        System.out.println("An anoumt of " + amount + " is withdrawn using new set pin: " + boye.withdraw(amount, newPin));

        //Test for Invalid Phone Number
        try{
        MoMoWallet errorFiifi = new MoMoWallet("Fiifi Doe", "2452764", "0001");
        System.out.println("Invalid Phone Number Detected!");
        } catch (IllegalArgumentException e){
            System.out.println("Caught an expection: " + e.getMessage());
        }

        //Test to Print Both Wallets
        System.out.println("\nLatest Wallet Records:\n");
        System.out.println(boye + "\nTransaction History: " + boye.getTransactionCount());
        System.out.println(nii + "\nTransaction History: " + nii.getTransactionCount());
    }

}
