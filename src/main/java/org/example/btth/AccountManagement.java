package org.example.btth;

import java.util.HashMap;
import java.util.Map;

public class AccountManagement {
    private Map<String, Double> persons = new HashMap<>();
    public AccountManagement(Map<String, Double> person){
        this.persons = persons;
    }
    public void checkYourComputer(String username, String area){
        if (username == null || username.isEmpty()){
            System.out.println("[EMPTY] khong duoc de trong");
            return;
        }
        //Kiem tra user co ton tai khong
        if (!persons.containsKey(username)){
            System.err.println("[ERROR] khong ton tai nguoi dung nay");
            return;
        }
        //Kiem tra tien
        //Thuc hien lay tien
        Double balance = persons.get(username);
        if (balance <0){
            System.err.println("[ERROR] khong du tien choi game");
        }
        //Kiem tra <5000 thong bao
        if (balance < 5000) {
            if (area.equals("VIP")){

            }
        }
    }
}
