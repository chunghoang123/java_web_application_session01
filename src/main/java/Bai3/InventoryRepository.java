package Bai3;

public interface InventoryRepository {
    int getStock(String foodId);
    double getPrice(String foodId);
    void reduceStock(String foodId, int quantity);
}
