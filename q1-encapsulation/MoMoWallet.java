// LUKEISHIA OSEI AGYEIWAA, 22463858  , Q1\\

public class MoMoWallet {
  private String ownerName;
  private final String phoneNumber;
  private String pin;
  private double balance = 0.0;
  private double withdrawnToday;
  private int transactionCount;
  public static final double DAILY_LIMIT = 5000.0;

  public MoMoWallet(String ownerName, String phoneNumber, String pin) {
    this.ownerName = ownerName;
    if (phoneNumber == null || pin == null || !phoneNumber.matches("0\\d{9}") || !pin.matches("\\d{4}")) {
      throw new IllegalArgumentException(
          "Phone number must be 10 digits starting with 0 and pin must be 4 characters.");
    }
    this.phoneNumber = phoneNumber;
    this.pin = pin;
  }

  public boolean deposit(double amount) {
    if (amount <= 0.0) {
      throw new IllegalArgumentException("Amount must be greater than 0");

    } else {
      balance += amount;
      transactionCount++;
      return true;
    }
  }

  public boolean withdraw(double amount, String pin) {
    if (!this.pin.equals(pin)) {
      throw new IllegalArgumentException("Incorrect pin");
    } else if (amount <= 0.0) {
      throw new IllegalArgumentException("Amount must be greater than 0");
    } else if (amount > balance) {
      throw new IllegalArgumentException("Insufficient balance");
    } else if (withdrawnToday + amount > DAILY_LIMIT) {
      throw new IllegalArgumentException("Daily withdrawal limit exceeded");
    } else {
      withdrawnToday += amount;
      balance -= amount;
      transactionCount++;
      return true;
    }
  }

  public boolean transfer(MoMoWallet to, double amount, String pin) {
    if (to == this || to == null) {
      throw new IllegalArgumentException("Invalid transfer.");
    } else {
      withdraw(amount, pin);
      to.deposit(amount);
      return true;
    }

  }

  public boolean changePin(String oldPin, String newPin) {
    if (this.pin.equals(oldPin) && newPin != null && newPin.matches("\\d{4}")) {
      pin = newPin;
      return true;
    } else {
      throw new IllegalArgumentException("Invalid pin.");
    }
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

  public int getTransactionCount() {
    return transactionCount;
  }

  public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
  }

  @Override
  public String toString() {
    return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
  }

}
