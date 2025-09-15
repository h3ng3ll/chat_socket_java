package org.example;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerSocketConn {

    public static final int SERVER_PORT = 50001;

    public static void main(String[] args) {
        init();
    }

    public static void init() {
        try {
            ServerSocket serverSocket = new ServerSocket(
                    SERVER_PORT
            );
            System.out.print(
                    "Ready for connection"
            );
            Socket clientConn = serverSocket.accept();
            System.out.printf(
                    "Accept connection: %s\n",
                    clientConn.getInetAddress()
            );
            OutputStream outputStream = clientConn.getOutputStream();
            InputStream inputStream = clientConn.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(
                            inputStream
                    )
            );
            var messageReader = new MessageReaderSocket(
                    bufferedReader,
                    "Client: "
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
