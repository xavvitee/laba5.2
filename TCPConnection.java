/**
 * зберігає поточний стан TCP-з’єднання та делегує виконання дій відповідному стану.
 */
public class TCPConnection {

    private ConnectionState state;

    public TCPConnection(ConnectionState state) {
        this.state = state;
    }

    public void setState(ConnectionState state) {
        this.state = state;
    }

    public void open() {
        state.open(this);
    }

    public void close() {
        state.close(this);
    }

    public void send(String data) {
        state.send(this, data);
    }

    public void receive() {
        state.receive(this);
    }
}
