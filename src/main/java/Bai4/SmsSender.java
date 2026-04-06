package Bai4;

public interface SmsSender {
    void send(String message) throws ConnectionException;
}
