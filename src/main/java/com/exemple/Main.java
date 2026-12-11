package com.exemple;

import org.apache.commons.lang3.StringUtils;

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(StringUtils.center(" Demo Gradle ", 30, '*'));
        System.out.println("7 + 5 = " + c.addition(7, 5));
        System.out.println("9 / 2 = " + c.division(9, 2));
        System.out.println("6 x 7 = " + c.multiplication(6, 7));
    }
}
