package com.it211_ss09_03;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InventoryService {
    public void updateStock(String productId,int qty){
        log.info("Bat dau cap nhat kho cho SP {} so luong {}", productId,qty);
    }
}


