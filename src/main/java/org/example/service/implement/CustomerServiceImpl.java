package org.example.service.implement;

import org.example.service.CustomerService;
import org.example.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component//Không có ngữ nghĩa nhưng là bean khởi tạo
public class CustomerServiceImpl implements CustomerService {
    // DI tiêm sự phụ thuộc
    @Autowired // Sử dụng annotation @Autowired để DI bằng field
    private OrderService orderService;
    //Cách tiêm DI: 3 cách
    //1.Constructors
//    public CustomerServiceImpl(OrderService orderService){
//        this.orderService = orderService;
//    }
    //2.Setter
//    public void setOrderService(OrderService orderService){
//        this.orderService = orderService;
//    }
    //3.Field
    @Override
    public void eat(){

    }
    public void sleep(){

    }

}
