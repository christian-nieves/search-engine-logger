package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SearchEngine {
    public static void log(String input) {
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("logs.txt", true));
            LocalDateTime localDateTime = LocalDateTime.now();
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timeStamp = dateTimeFormatter.format(localDateTime);

            bufferedWriter.write(timeStamp + " " + input);
            bufferedWriter.newLine();

            bufferedWriter.close();
        } catch (Exception ex) {
            System.out.println("Error logging message");
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


    }
}
