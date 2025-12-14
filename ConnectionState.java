/**
 * Описує набір дій, які можуть виконуватися над TCP-з’єднанням, незалежно від його поточного стану.
 */
public interface ConnectionState {

    void open(TCPConnection connection);

    void close(TCPConnection connection);

    void send(TCPConnection connection, String data);

    void receive(TCPConnection connection);
}

