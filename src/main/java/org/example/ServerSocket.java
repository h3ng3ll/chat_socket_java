package org.example;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ServerSocket {
    public static final int SERVER_PORT = 50001;

    public static void main (String [] args ) {
        init();
    }
    public static void init() {
        try {
            java.net.ServerSocket server = new java.net.ServerSocket(
                    SERVER_PORT
            );
            Socket clientConn = server.accept();
            OutputStream outputStream = clientConn.getOutputStream();
            outputStream.write(
                    "Java revisited \n"
                            .getBytes(
                                    StandardCharsets.UTF_8
                            )
            );
            outputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
