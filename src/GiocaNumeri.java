//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class GiocaNumeri {
    public static void main(String[] args) {
        System.out.printf("Inizia il gioco ");

        Giocatore g1 = new Giocatore("Mario");
        g1.start();

        Giocatore g2 = new Giocatore("Bross");
        g2.start();

        //blocco che gestisce le eccezioni e permette che i Thread di g1 e g2 vengano eseguiti prima del Thread fine gioco

        try {
            g1.join();
            g2.join();
        } catch (InterruptedException e) {
            System.err.println("Errore");
        }
        System.out.println("Fine gioco!!!");
    }
}