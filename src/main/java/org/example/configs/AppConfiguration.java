package org.example.configs;

import org.example.Person;
import org.example.service.OrderService;
import org.example.service.CustomerService;
import org.example.service.implement.CustomerServiceImpl;
import org.example.service.implement.OrderServiceImpl;
import org.springframework.context.annotation.Bean;

public class AppConfiguration {
    @Bean
    public Person fullstack(){
        Person vuHongAnh = new Person();
        vuHongAnh.setId(1);
        vuHongAnh.setName("Vu Hong Anh");
        vuHongAnh.setMajor("Fullstack");
        return vuHongAnh;
    }
    @Bean
    public OrderService orderService() {
        return new OrderServiceImpl();
    }
    @Bean
    public CustomerService customerService() {
        return new CustomerServiceImpl();
    }
}
