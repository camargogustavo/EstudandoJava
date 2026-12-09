package ZZFThreads.test;
//um objeto
//Um processo sistema de execucao
// Daemon x User
// o Java encerra o programa quando todas threads do tipo user sao terminadas
//a Thread do tipo Daemon nao tem tanta prioridade

class ThreadExempleRunnable2 implements Runnable{
    private String c;

    public ThreadExempleRunnable2 (String c){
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
            Thread.yield();
        }
    }
}
public class ThreadTest02 {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new ThreadExempleRunnable2("KA"));
        Thread t2 = new Thread(new ThreadExempleRunnable2("ME"));
        t1.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t1.join();
        t2.start();
    }
}
