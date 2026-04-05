package org.example.btth;

import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class AppConfig {
    //Bean - NormalNotify
    @Bean
    public NormalNotify normalNotify(){
        return new NormalNotify();
    }
    //Bean - VIPNotify
    @Bean
    public VIPNotify vipNotify(){
        return new VIPNotify();
    }
    //Bean - AccountManagement
    @Bean
    public AccountManagement accountManagement(){
        Map<String, Double> students = new HashMap<>();
        students.put("Dinh Quoc Khanh", 1000.0);
        students.put("Doan Ngoc Duy", 5000.0);
        students.put("Nguyen Tien Minh", 3600.0);
    }
}
