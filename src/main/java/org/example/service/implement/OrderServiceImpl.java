package org.example.service.implement;

import org.example.service.OrderService;
import org.springframework.stereotype.Component;

@Component //Khởi tạo
public class OrderServiceImpl implements OrderService {
    @Override
    public void serve(){
    System.out.println("Dang phuc vu khach hang");
    }
}
