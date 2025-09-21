package com.vik;

import java.util.ArrayList;

public class CustomLogging {

    ArrayList<String> logs = new ArrayList<>();

    void log(String message){
        System.out.println(message);
        logs.add(message);
    }

    String retrieveLog(int index){
        if (index > logs.size()){
            throw new RuntimeException("invalid input to access log");
        }
        return logs.get(index);
    }

    public static void main(String[] args) {
    }
}
