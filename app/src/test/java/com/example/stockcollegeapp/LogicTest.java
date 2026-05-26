package com.example.stockcollegeapp;

import com.example.stockcollegeapp.data.FakeDatabase;
import com.example.stockcollegeapp.utils.AppUtils;
import org.junit.Test;
import static org.junit.Assert.*;

public class LogicTest {
    @Test
    public void testInventoryLogic() {
        int total = AppUtils.getTotalProducts();
        System.out.println("Total products: " + total);
        assertTrue(total > 0);

        int lowStock = AppUtils.getLowStockCount();
        System.out.println("Low stock count: " + lowStock);
        
        double value = AppUtils.getInventoryValue();
        System.out.println("Inventory value: " + value);
        assertTrue(value > 0);
    }
}
