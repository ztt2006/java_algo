package com.itheima.datastructure.stack;

import java.util.LinkedList;

public class E03InfixToSuffix {
    public static void test() {
        int a = 1;
        int b = 2;
        int c = a + b;
    }

    static String infixToSuffix(String exp) {
        LinkedList<Character> stack = new LinkedList<>();
        StringBuilder sb = new StringBuilder(exp.length());
        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);
            switch (c) {
                case '*', '/', '+', '-' -> {
                    if (stack.isEmpty()) {
                        stack.push(c);
                    } else {
                        if (priority(stack.peek()) < priority(c)) {
                            stack.push(c);
                        } else {
                            while (!stack.isEmpty() && priority(stack.peek()) >= priority(c)) {
                                sb.append(stack.pop());
                            }
                            stack.push(c);
                        }
                    }
                }

                case '(' -> {
                    stack.push(c);
                }

                case ')' -> {
                    while (!stack.isEmpty() && stack.peek() != '(') {
                        sb.append(stack.pop());
                    }
                    stack.pop();
                }

                default -> {
                    sb.append(c);
                }
            }
        }
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        return sb.toString();
    }

    static int priority(char c) {
        return switch (c) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '(', ')' -> 0;
            default -> throw new IllegalArgumentException("c is not a operator");
        };
    }

    public static void main(String[] args) {
        String exp = "1+2*3";
        System.out.println(infixToSuffix(exp));
    }
}
