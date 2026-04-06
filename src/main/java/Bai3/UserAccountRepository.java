package Bai3;

public interface UserAccountRepository {
    double getBalance(String userId);
    void deductMoney(String userId, double amount);
}
