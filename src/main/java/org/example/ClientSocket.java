package org.example;

import java.io.*;
import java.net.Socket;

public class ClientSocket {

    public static void main(String[] args) {
        connect(
                ServerSocketConn.SERVER_PORT
        );

    }

    public static void connect(int port) {

        try {
            Socket clientSocket = new Socket(
                    "localhost",
                    port
            );

            InputStream inputStream = clientSocket.getInputStream();
            OutputStream outputStream = clientSocket.getOutputStream();

            BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(
                            inputStream
                    )
            );

            var messageReader = new MessageReaderSocket(
                    bufferedReader,
                    "Server: "
            );
            var messageWriter = new MessageWriterSocket(
                    inputStream,
                    outputStream
            );

            new Thread(messageReader).start();
            new Thread(messageWriter).start();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}


