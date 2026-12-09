package ZZFThreads.test;
//um objeto
//Um processo sistema de execucao
// Daemon x User
// o Java encerra o programa quando todas threads do tipo user sao terminadas
//a Thread do tipo Daemon nao tem tanta prioridade

class ThreadExemple extends Thread {
    private char c;

    public ThreadExemple (char c){
        this.c = c;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        for (int i = 0; i < 10; i++) {
            System.out.print(c);
            if (i %100 == 0){
                System.out.println();
            }
        }
    }
}

class ThreadExempleRunnable implements Runnable{
    private char c;

    public ThreadExempleRunnable (char c){
        this.c = c;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
        for (int i = 0; i < 10; i++) {
            System.out.print(c);
            if (i %100 == 0){
                System.out.println();
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class ThreadTest01 {
    public static void main(String[] args) {
//        ThreadExemple t1 = new ThreadExemple('A');
//        ThreadExemple t2 = new ThreadExemple('B');
//        ThreadExemple t3 = new ThreadExemple('C');
//        ThreadExemple t4 = new ThreadExemple('D');
        Thread t1 = new Thread(new ThreadExempleRunnable('a'), "T1A");
        Thread t2 = new Thread(new ThreadExempleRunnable('b'),  "T2B");
        Thread t3 = new Thread(new ThreadExempleRunnable('c'), "T3C");
        Thread t4 = new Thread(new ThreadExempleRunnable('d'), "T4D");
        t4.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
