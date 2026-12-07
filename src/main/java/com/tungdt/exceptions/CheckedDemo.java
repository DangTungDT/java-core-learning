package com.tungdt.exceptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CheckedDemo {
    public static void main(String[] args){
        try{
            String content = readConfig("khong-co-that.txt");
            System.out.println(content);
        }catch(IOException ex) {
            System.out.println("khong doc duoc file: " + ex.getMessage());
        }
    }

    private static String readConfig(String filePath) throws IOException{
        return Files.readString(Path.of(filePath));
    }
}
