import dao.Dao;
import entity.Account;

public class Main {

    public static void main(String[] args) {
        Dao dao = new Dao();

        Account account = new Account(1234.56);
        Account account2 = new Account(500.00);
        Account account3 = new Account(300.00);

        dao.persistAccount(account);
        dao.persistAccount(account2);
        dao.persistAccount(account3);

        double balance = dao.checkBalance(1);
        System.out.println("Balance: " + balance);

        // Transfer #1, accs 1 and 2 new versions
        boolean success = dao.transfer(1, 2, 200.00);
        balance = dao.checkBalance(1);
        double balance2 = dao.checkBalance(2);
        System.out.println("Transfer successful: " + success + ", New Balance Account 1: "
                + balance + ", New Balance Account 2: " + balance2);

        // Transfer #2, accs 1 and 3 new versions
        success = dao.transfer(1, 3, 200.00);
        balance = dao.checkBalance(1);
        balance2 = dao.checkBalance(3);
        System.out.println("Transfer successful: " + success + ", New Balance Account 1: "
                + balance + ", New Balance Account 3: " + balance2);
    }
}
