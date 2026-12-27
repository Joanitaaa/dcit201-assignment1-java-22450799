// Name: Khadijatu Joanita Alhassan | Student ID: 22450799 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet joanita = new MoMoWallet("Khadijatu Joanita Alhassan", "0241234567", "1234");
        MoMoWallet friend = new MoMoWallet("Ama Mensah", "0559876543", "5678");

        System.out.println("Valid deposit: " + joanita.deposit(4000));
        System.out.println("Invalid deposit: " + joanita.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + joanita.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + joanita.withdraw(500, "1234"));
        System.out.println("Transfer: " + joanita.transfer(friend, 1000, "1234"));
        System.out.println("Transfer to same wallet: " + joanita.transfer(joanita, 100, "1234"));
System.out.println("Transfer to null wallet: " + joanita.transfer(null, 100, "1234"));
        System.out.println("Withdrawal above balance: " + joanita.withdraw(99999, "1234"));
        joanita.deposit(4000);
        System.out.println("Daily limit exceeded: " + joanita.withdraw(4000, "1234"));
        System.out.println("PIN change: " + joanita.changePin("1234", "4321"));

        try {
            new MoMoWallet("Invalid", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("\\nFinal wallets:");
        System.out.println(joanita);
        System.out.println(friend);
    }
}
