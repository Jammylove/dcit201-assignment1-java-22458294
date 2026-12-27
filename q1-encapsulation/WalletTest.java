public class WalletTest {
    public static void main(String[]args) {
        MoMoWallet ama = new
MoMoWallet("Ama Yeboah", "0245749324", "2323");
        MoMoWallet kofi = new 
MoMoWallet("Kofi Osei", "0558854327", "2424");
    System.out.println(ama);
    System.out.println(kofi);
    ama.deposit(500);
    System.out.println("After deposit: " + ama.getBalance());
    ama.withdraw(120, "2323");
    System.out.println("After withdraw: " + ama.getBalance());
    ama.transfer(kofi, 100, "2323");
    System.out.println(ama);
    System.out.println(kofi);
             System.out.println("Deposit -50 accepted? " + ama.deposit(-50));
        System.out.println("Withdraw wrong PIN accepted? " + ama.withdraw(50, "9999"));
        System.out.println("Withdraw 10000 accepted? " + ama.withdraw(10000, "2323"));
        System.out.println("Balance unchanged: " + ama.getBalance());

        System.out.println("Change PIN accepted? " + ama.changePin("2323", "4321"));
        System.out.println("Withdraw with new PIN accepted? " + ama.withdraw(30, "4321"));
        System.out.println(ama);
    }
}
