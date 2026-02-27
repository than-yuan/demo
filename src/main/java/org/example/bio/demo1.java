package org.example.bio;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.Buffer;

public class demo1 {
    public static void main(String[] args) throws Exception{
        Socket client = new ServerSocket(8080).accept();
        InputStream in = client.getInputStream();
        byte[] buffers = new byte[1024*1024*11];
        int read = 0;
        int t = 0;
        while (true) {
            read = in.read(buffers);
            if(t == 38) {
                System.out.println("38");
            }
            if (t == 41) {
                break;
            }
            t++;
        }
//        System.out.print(new String(buffers, 0, read));
        client.close();
    }
}
