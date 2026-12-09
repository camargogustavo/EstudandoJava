package ZZFThreads.dominio;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Members {
    private final Queue<String> emails = new ArrayBlockingQueue<>(10);
    private boolean open = true;

    public void addMembers(String email) {
        synchronized (this.emails) {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + "Adicionou emails na lista");
            this.emails.add(email);
            this.emails.notifyAll();
            //
        }

    }

    public String retriveEmail() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + "checking if there are emails");
        synchronized (this.emails) {
            while (this.emails.size() == 0) {
                if (!open) return null;
                System.out.println(Thread.currentThread().getName() + " Não tem email disponivel na lista, entrando em modo de espera");
                this.emails.wait();
            }
            return this.emails.poll();
        }
    }

    public void closed() {
        open = false;
        synchronized (this.emails) {
            System.out.println(Thread.currentThread().getName() + "Notificando todo mundo que nao estamos mais pegando emails");
        }
    }

    public int pendingEmails() {
        synchronized (emails) {
            return emails.size();
        }
    }

    public boolean isOpen() {
        return open;
    }
}
