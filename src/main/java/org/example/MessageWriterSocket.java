package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class MessageWriterSocket implements Runnable {

    final InputStream inputStream;
    final OutputStream outputStream;
    final BufferedReader consoleReader;

    public MessageWriterSocket(
            InputStream inputStream,
            OutputStream outputStream
    ) {
        this.inputStream = inputStream;
        this.outputStream = outputStream;
        consoleReader = new BufferedReader(
                new InputStreamReader(
                        System.in
                )
        );
    }

    @Override
    public void run() {
        try {
            String message = "";
            while ((message = consoleReader.readLine()) != null) {
                outputStream.write(
                        (message + "\n")
                                .getBytes(
                                        StandardCharsets.UTF_8
                                )
                );
                boolean isExit = "exit".equalsIgnoreCase(
                        message
                );
                if (isExit) {
                    outputStream.close();
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
