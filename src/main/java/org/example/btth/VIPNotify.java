package org.example.btth;

public class VIPNotify implements Notification{
@Override
    public void sendNotify(String username, String message){
    System.out.println("[Popup]" + username + "| Message: " + message);
}
}
