package dao;

import entity.Account;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.Persistence;

public class Dao {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("accPU");

    public void persistAccount(Account account) {
        var em = emf.createEntityManager();
        var tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(account);
            tx.commit();
        } catch (OptimisticLockException e) {
            if (tx.isActive()) {
                System.out.println("Optimistic lock exception occurred, rolling back transaction.");
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public double checkBalance(int accountNumber) {
        var em = emf.createEntityManager();
        try {
            var account = em.find(Account.class, accountNumber);
            return account != null ? account.getBalance() : -1;
        } catch (OptimisticLockException e) {
            e.printStackTrace();
            return -1;
        }finally {
            em.close();
        }
    }

    public boolean transfer(int sourceAcc, int destinationAcc, double balance) {
        var em = emf.createEntityManager();
        var tx = em.getTransaction();
        try {
            tx.begin();
            var sourceAccount = em.find(Account.class, sourceAcc);
            var destinationAccount = em.find(Account.class, destinationAcc);

            if (sourceAccount == null || destinationAccount == null) {
                System.out.println("One of the accounts does not exist.");
                tx.rollback();
                return false;
            }

            if (sourceAccount.getBalance() < balance) {
                System.out.println("Insufficient funds in source account.");
                tx.rollback();
                return false;
            }

            sourceAccount.setBalance(sourceAccount.getBalance() - balance);
            destinationAccount.setBalance(destinationAccount.getBalance() + balance);

            em.merge(sourceAccount);
            em.merge(destinationAccount);

            tx.commit();
            return true;
        } catch (OptimisticLockException e) {
            if (tx.isActive()) {
                System.out.println("Optimistic lock exception occurred, rolling back transaction.");
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }
}
