package Bai3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderFoodService {
    // Tiêm phụ thuộc thông qua Interface (Loose Coupling)
    private final InventoryRepository inventoryRepo;
    private final UserAccountRepository userAccountRepo;

    @Autowired
    public OrderFoodService(InventoryRepository inventoryRepo, UserAccountRepository userAccountRepo) {
        this.inventoryRepo = inventoryRepo;
        this.userAccountRepo = userAccountRepo;
    }

    public void processOrder(String userId, String foodId, int quantity) {
        // 1. Kiểm tra kho
        if (inventoryRepo.getStock(foodId) < quantity) {
            System.out.println("Lỗi: Mon " + foodId + " da het hang!");
            return;
        }

        // 2. Kiểm tra tài khoản
        double price = inventoryRepo.getPrice(foodId);
        double totalCost = price * quantity;
        if (userAccountRepo.getBalance(userId) < totalCost) {
            System.out.println("Lỗi: Tai khoan khong du tien!");
            return;
        }

        // 3. Thực hiện trừ kho và trừ tiền
        inventoryRepo.reduceStock(foodId, quantity);
        userAccountRepo.deductMoney(userId, totalCost);

        System.out.println("Dat mon thanh cong cho user: " + userId);
    }
}
