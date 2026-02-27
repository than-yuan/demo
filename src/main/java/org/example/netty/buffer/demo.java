package org.example.netty.buffer;

import java.io.FileInputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
public class demo {
  public static void main(String[] args) {
    // 堆内存，用户态内存，当使用该buff进行数据传输时，操作系统需要由内
    ByteBuffer buffer = ByteBuffer.allocate(10);
    byte[] bytes = new byte[15];
    try (FileInputStream in = new FileInputStream("/Users/g7/Yuan/selfProject/java/demo/src/main/resources/draft")) {
      while (true) {
        int read = in.read(bytes, 0, 1);
        if (read == 0) {
          break;
        }
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    buffer.flip();
    for (byte a : buffer.array()) {
      System.out.println(a);
    }
    System.out.println(buffer.array().length);
  }
}
