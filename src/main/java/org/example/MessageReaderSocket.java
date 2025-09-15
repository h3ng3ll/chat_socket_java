package org.example;

import java.io.BufferedReader;
import java.io.IOException;

record MessageReaderSocket(
        BufferedReader bufferedReader,
        String title
) implements Runnable {

    @Override
    public void run() {
        String message;
        try {
            while ((message = bufferedReader.readLine()) != null) {
                System.out.println(title + message);
            }
        } catch (IOException e) {
            System.out.println("Соединение закрыто.");
        }
    }
}