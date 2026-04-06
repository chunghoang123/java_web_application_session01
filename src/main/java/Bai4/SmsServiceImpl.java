package Bai4;

class SmsServiceImpl implements SmsSender {
    @Override
    public void send(String message) throws ConnectionException {
        if (Math.random() < 0.3) { // 30% chance of failure
            throw new ConnectionException("SMS service unavailable");
        }
        System.out.println("SMS sent: " + message);
    }
}
