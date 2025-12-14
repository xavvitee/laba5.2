/**
 * Реалізує стан очікування підключення та обмежує передачу і прийом даних.
 */
public class ListeningState implements ConnectionState {

    @Override
    public void open(TCPConnection connection) {
        System.out.println("З’єднання встановлено.");
        connection.setState(new EstablishedState());
    }

    @Override
    public void close(TCPConnection connection) {
        System.out.println("З’єднання закрито з режиму LISTENING.");
        connection.setState(new ClosedState());
    }

    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("Неможливо відправити дані у стані LISTENING.");
    }

    @Override
    public void receive(TCPConnection connection) {
        System.out.println("Неможливо отримати дані у стані LISTENING.");
    }
}
