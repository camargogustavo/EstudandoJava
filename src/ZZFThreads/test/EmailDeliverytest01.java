package ZZFThreads.test;

import ZZFThreads.dominio.Members;
import ZZFThreads.dominio.services.EmailDeliveryService;

import javax.swing.*;

public class EmailDeliverytest01 {
    public static void main(String[] args) {
        Members members = new Members();
        Thread jiraya = new Thread(new EmailDeliveryService(members), "Jiraya");
        Thread kakashi = new Thread(new EmailDeliveryService(members), "Kakashi");
        jiraya.start();
        kakashi.start();

        while (true){
            String email = JOptionPane.showInputDialog("Entre com seu emial");
            if (email == null || email.isEmpty()) {
                members.closed();
                break;
            }
            members.addMembers(email);
        }

    }
}
