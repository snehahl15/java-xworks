package com.xworkz.exception;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileRunner {
    public static void main(String[] args) throws IOException {
        File file  = new File("D:\\sneha.txt");
        try {


            boolean isCreated = file.createNewFile();
            if (isCreated) {
                System.out.println("The file created successfully");


            } else {
                System.out.println("The file already exists");

            }
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write("My name is Sneha.\n");
            fileWriter.write("i am graduated .\n ");
            fileWriter.write("today ia m going to learn file concept");
            fileWriter.close();

            System.out.println("content creation successfully");

            Path source = Path.of("D:\\Sneha.txt");
            Path destination = Path.of("S:\\Sneha.txt");
            Files.move(Path.of("D:\\Sneha.txt"), Path.of("S:\\Sneha.txt"));
            System.out.println("file moved successfully");
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
