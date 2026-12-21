// Name: SALOMEY APPIAH
// Student ID: 22489732
// Question 1: Encapsulation (WalletTest)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("1. Valid deposit of 3000: " + ama.deposit(3000));
        System.out.println("2. Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("3. Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("4. Withdraw 200 with correct PIN: " + ama.withdraw(200, "1234"));
        System.out.println("5. Transfer 500 from Ama to Kofi: " + ama.transfer(kofi, 500, "1234"));
        System.out.println("6. Withdraw 10000 (more than balance): " + ama.withdraw(10000, "1234"));

        kofi.deposit(10000);
        System.out.println("7. Kofi withdraws 4000: " + kofi.withdraw(4000, "4321"));
        System.out.println("   Kofi withdraws 1500 (over daily limit): " + kofi.withdraw(1500, "4321"));

        System.out.println("8. Change PIN with wrong old PIN: " + ama.changePin("9999", "5555"));
        System.out.println("   Change PIN correctly: " + ama.changePin("1234", "5555"));
        System.out.println("   Withdraw with new PIN: " + ama.withdraw(100, "5555"));

        System.out.println("9. Transfer to null: " + ama.transfer(null, 10, "5555"));
        System.out.println("   Transfer to self: " + ama.transfer(ama, 10, "5555"));

        try {
            MoMoWallet bad = new MoMoWallet("Bad User", "12345", "1234");
            System.out.println("Created: " + bad);
        } catch (IllegalArgumentException e) {
            System.out.println("10. Invalid phone caught: " + e.getMessage());
        }

        try {
            MoMoWallet bad = new MoMoWallet("Bad User", "0241112222", "12");
            System.out.println("Created: " + bad);
        } catch (IllegalArgumentException e) {
            System.out.println("    Invalid PIN caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Final wallets:");
        System.out.println(ama);
        System.out.println(kofi);
    }
}
