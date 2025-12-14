/**
 * Клас стану закритого TCP-з’єднання, у якому всі операції, окрім відкриття, заборонені.
 */
public class ClosedState implements ConnectionState {

    @Override
    public void open(TCPConnection connection) {
        System.out.println("Перехід у стан LISTENING.");
        connection.setState(new ListeningState());
    }

    @Override
    public void close(TCPConnection connection) {
        System.out.println("З’єднання вже закрите.");
    }

    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("Неможливо відправити дані — з’єднання закрите.");
    }

    @Override
    public void receive(TCPConnection connection) {
        System.out.println("Неможливо отримати дані — з’єднання закрите.");
    }
}
