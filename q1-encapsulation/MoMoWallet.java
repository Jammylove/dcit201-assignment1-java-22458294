//Name:Jamila Ewusi
//Student ID: 22458294
//Question 1: Encapsulation

public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;


    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new 
    IllegalArgumentException("Invalid phone number");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new 
    IllegalArgumentException("Invalid PIN");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    public String getOwnerName() {
        return ownerName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public double getBalance() {
        return balance;
    }

    public boolean deposit (double amount) {
        if (amount <= 0) {
        return false; 
        }
       balance += amount;
        transactionCount ++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!pin.equals(enteredPin)) {
        return false;
    }
        if (amount <= 0) {
        return false;
        }
        if (amount > balance) {
        return false;
        }
    if (withdrawnToday + amount > DAILY_LIMIT) {
        return false;
    }
    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;
    return true;
}

public int getTransactionCount(){
    return transactionCount;
}

public boolean transfer(MoMoWallet receiver, double amount, String enteredPin) {
    if (receiver == null|| receiver== this) {
     return false;
    }
   if (!withdraw(amount, enteredPin)) {
     return false;
   }
    receiver.deposit(amount);
    return true;
}

public boolean changePin(String oldPin, String newPin) {
    if (oldPin == null || !pin.equals(oldPin)) {
        return false;
    }
    if (newPin == null || !newPin.matches("\\d{4}")) {
        return false;
    }
    pin = newPin;
        return true;
}

public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
}

public String toString() {
    return "MoMoWallet[owner=" + ownerName + ",phone=" + getMaskedPhone() + ", balance=GHS " + balance + "]";
    
} 

}