/**
 * Описує активне TCP-з’єднання з дозволеною передачею та прийомом даних.
 */
public class EstablishedState implements ConnectionState {

    @Override
    public void open(TCPConnection connection) {
        System.out.println("З’єднання вже встановлене.");
    }

    @Override
    public void close(TCPConnection connection) {
        System.out.println("З’єднання закрито.");
        connection.setState(new ClosedState());
    }

    @Override
    public void send(TCPConnection connection, String data) {
        System.out.println("Відправка даних: " + data);
    }

    @Override
    public void receive(TCPConnection connection) {
        System.out.println("Отримання даних.");
    }
}
