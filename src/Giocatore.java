import java.util.Scanner;

public class Giocatore extends Thread{
    // attributi

    int punteggio;
    private String nome;
    public int num;

    // metodi

    public Giocatore (String nome){
        this.punteggio = 0;
        this.nome = nome;
    }

    private void gioca(){
        // chiedere in input un numero
        System.out.println("Inserisci un numero: ");

        //leggere il numero inserito
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        input.close();

        // visualizza il numero scelto
        System.out.println("Ho scelto il numero " + num);

        // gm.verifica(num);
    }

    private void comunica() {
        System.out.println("Sono il giocatore " + nome + " e ho iniziato il gioco!");
        System.out.println(this);
    }

    @Override
    public void run(){
        comunica();

        // gestisce l'eccezione e aspetta 5s prima di concludere il processo
        try {
            sleep(5000);
        } catch (InterruptedException e) {
            System.out.println("Errore nella fase di sleeping");
        }
        gioca();
    }
}
