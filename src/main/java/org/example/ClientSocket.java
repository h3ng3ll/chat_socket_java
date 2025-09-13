package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;

public class ClientSocket {

    public static void main(String[] args) {
        connect(
                ServerSocket.SERVER_PORT
        );
    }

    public static void connect(int port) {
        try {
            try (Socket clientSocket = new Socket(
                    "localhost",
                    port
            )) {
                InputStream is = clientSocket.getInputStream();
                BufferedReader br = new BufferedReader(new InputStreamReader(is));
                String receivedData = br.readLine();
                System.out.printf(
                        "Received Data: %s",
                        receivedData
                );
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
