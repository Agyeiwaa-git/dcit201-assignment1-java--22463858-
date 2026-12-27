
// LUKEISHIA OSEI AGYEIWAA, 22463858, Q1

public class WalletTest {
  public static void main(String[] args) {

    MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
    MoMoWallet wallet2 = new MoMoWallet("Kojo Mensah", "0207654321", "4321");

    System.out.println("Valid deposit:");
    wallet1.deposit(4000.0);
    System.out.println("Deposit successful. Balance: GHS " + wallet1.getBalance());

    System.out.println("\nInvalid deposit:");
    try {
      wallet1.deposit(0.0);
    } catch (IllegalArgumentException e) {
      System.out.println("Deposit failed: " + e.getMessage());
    }

    System.out.println("\nWrong PIN withdrawal:");
    try {
      wallet1.withdraw(500.0, "9999");
    } catch (IllegalArgumentException e) {
      System.out.println("Withdrawal failed: " + e.getMessage());
    }

    System.out.println("\nSuccessful withdrawal:");
    wallet1.withdraw(1000.0, "1234");
    System.out.println("Withdrawal successful. Balance: GHS " + wallet1.getBalance());

    System.out.println("\nTransfer:");
    wallet1.transfer(wallet2, 500.0, "1234");
    System.out.println("Transfer successful.");
    System.out.println("Sender balance: GHS " + wallet1.getBalance());
    System.out.println("Receiver balance: GHS " + wallet2.getBalance());

    System.out.println("\nWithdrawal above balance:");
    try {
      wallet1.withdraw(3000.0, "1234");
    } catch (IllegalArgumentException e) {
      System.out.println("Withdrawal failed: " + e.getMessage());
    }

    wallet1.deposit(4000.0);

    System.out.println("\nDaily limit test:");
    try {
      wallet1.withdraw(4000.0, "1234");
    } catch (IllegalArgumentException e) {
      System.out.println("Withdrawal failed: " + e.getMessage());
    }

    System.out.println("\nPIN change:");
    if (wallet1.changePin("1234", "5678")) {
      System.out.println("PIN changed successfully.");
    }

    wallet1.withdraw(500.0, "5678");
    System.out.println("Withdrawal using new PIN successful.");

    System.out.println("\nInvalid phone number test:");
    try {
      MoMoWallet wallet3 = new MoMoWallet("Kofi Mensah", "1234567890", "1234");
    } catch (IllegalArgumentException e) {
      System.out.println("Wallet creation failed: " + e.getMessage());
    }

    System.out.println("\nFinal wallet details:");
    System.out.println(wallet1);
    System.out.println(wallet2);
  }
}
