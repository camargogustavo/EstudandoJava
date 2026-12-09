package ZZFThreads.test;

import ZZFThreads.dominio.Account;

public class ThreadAccountTest01 implements Runnable {
    private Account account = new Account();

    public static void main(String[] args) {
        ThreadAccountTest01 threadAccountTest01 = new ThreadAccountTest01();
        Thread t1 = new Thread(threadAccountTest01, "Hestia");
        Thread t2 = new Thread(threadAccountTest01, "Bell Cranel");
        t1.start();
        t2.start();

    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            withdrawal(10);
            if (account.getBalance() < 0) {
                System.out.println("FODEO");
            }
        }
    }

    private void withdrawal(int amount) {
        System.out.println(getThreadName() + "### fora do synchronized");
        synchronized (account) {
            System.out.println(getThreadName() + "*** dentro do synchronized");
            if (account.getBalance() >= amount) {
                System.out.println(getThreadName() + " Esta indo sacar dinheiro: ");
                account.withdrawal(amount);
                System.out.println(getThreadName() + " Saque realizado com sucesso!! | Saldo autal: " + account.getBalance());
            } else {
                System.out.println("Saldo insuficiente " + getThreadName() + " para efetuar o saque: " + account.getBalance());
            }
        }
    }

    private static String getThreadName() {
        return Thread.currentThread().getName();
    }
}
