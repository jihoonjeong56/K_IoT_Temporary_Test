package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class DummyService {
    Scanner sc = new Scanner(System.in);

    public void checkNull() {
        System.out.println("아무거나 입력하세요");
        String str = sc.nextLine();
        System.out.println(str.length());
    }

// 해제 후 현재파일 실행!

//    public static void main(String[] args) {
//        DummyService dummyService = new DummyService();
//        dummyService.checkNull();
//    }
}
