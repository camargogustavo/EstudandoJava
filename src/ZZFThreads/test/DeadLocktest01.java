package ZZFThreads.test;

public class DeadLocktest01 {
    public static void main(String[] args) {
        Object lock1 = new Object();
        Object lock2 = new Object();
        Runnable r1 = () -> {
          synchronized (lock1){
              System.out.println("Thread 1: segurando lock1");
              System.out.println("Thread 1: Esperando lock2");
              synchronized (lock2){
                  System.out.println("Thread: segurando lock2");
              }
          }
        };

        Runnable r2 = () -> {
            synchronized (lock2){
                System.out.println("Thread 2: segurando lock2");
                System.out.println("Thread 2: Esperando lock1");
                synchronized (lock1){
                    System.out.println("Thread 2: segurando lock1");
                }
            }
        };
        new Thread(r1).start();
        new Thread(r2).start();
    }
}
