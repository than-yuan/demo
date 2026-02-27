package org.example.netty;

import java.io.BufferedWriter;
import java.io.OutputStream;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("127.0.0.1", 8080);
        OutputStream out = socket.getOutputStream();
        out.write("hello".getBytes("UTF-8"));
        out.close();
    }
}
