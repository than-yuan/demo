package org.example.bio;

import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

public class demo2 {
    public static void main(String[] args) throws Exception{
        Socket client = new Socket("127.0.0.1", 8080);
        OutputStream writer = client.getOutputStream();
        byte[] bytes = new byte[1024 * 1024 * 5];
        for (int i =0, p = 0; i < 40; i++) {
            Arrays.fill(bytes, p, (p + 128*1024 - 1), (byte) i);
            p = (p + 128*1024 - 1);
        }
        writer.write(bytes);
        writer.write("B".getBytes());
        writer.write("C".getBytes());
        writer.write("D".getBytes());
        writer.write("E".getBytes());
        client.close();
    }
}
