/**
 * Клас для демонстрації
 */
public class Main {

    public static void main(String[] args) {

        TCPConnection connection = new TCPConnection(new ListeningState());

        connection.send("Hello");
        connection.open();
        connection.send("Hello");
        connection.receive();
        connection.close();
        connection.receive();
    }
}