package ZZFThreads.dominio.services;

import ZZFThreads.dominio.Members;

public class EmailDeliveryService implements Runnable{
    private final Members members;

    public EmailDeliveryService(Members members) {
        this.members = members;
    }

    @Override
    public void run() {
        String threadname = Thread.currentThread().getName();
        System.out.println(threadname + "start deliver emails... " );
        while (members.isOpen() || members.pendingEmails() > 0){
            try {
                String email = members.retriveEmail();
                if (email ==  null) continue;
                System.out.println(threadname + "Enviando email para: " + email);
                Thread.sleep(2000);
                System.out.println(threadname + "enviou email com sucesso para" +email);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Todos os emails foram enviados com sucesso");
    }
}
