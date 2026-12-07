package com.tungdt.exceptions;

public class FakeDbConnection implements AutoCloseable{

    public void query(String sql) {
        System.out.println("Chay cau lenh sql: " + sql);
    }
    @Override
    public void close() throws Exception {
        System.out.println("Đã tự động đóng kết nối DB!");
    }
}
