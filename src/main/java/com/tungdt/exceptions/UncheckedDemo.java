package com.tungdt.exceptions;

public class UncheckedDemo {
    public static void main(String[] args) {
        try{
            int result = divide("9", "uuuu");
            System.out.println("Result: " + result);
        }catch(ArithmeticException | NumberFormatException e){
            System.out.println("Loi du lieu hoac phep tinh: " +e.getMessage());
        }finally{
            System.out.println("Block code nay luon chay!");
        }
    }

    private static int divide(String a, String b) {
        int numA = Integer.parseInt(a);
        int numB = Integer.parseInt(b);
        if(numB == 0) {
            throw new ArithmeticException("Khong the chia cho 0");
        }
        return numA/numB;
    }
}
