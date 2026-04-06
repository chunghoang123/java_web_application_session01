package Bai4;

class EmailServiceImpl implements EmailSender {
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
