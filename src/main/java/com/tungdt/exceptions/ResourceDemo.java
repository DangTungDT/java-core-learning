package com.tungdt.exceptions;

public class ResourceDemo {
    public static void main(String[] args) {
        try(FakeDbConnection conn = new FakeDbConnection()){
            conn.query("Select * from users");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
