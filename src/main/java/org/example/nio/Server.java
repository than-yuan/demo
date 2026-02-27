package org.example.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.util.Iterator;
import java.util.Set;

public class Server {
    private static final int PORT = 8080;
    private static final int BUFFER_SIZE = 1024;
//
//    public static void main(String[] args) {
//        try {
//            // 创建Selector
//            Selector selector = Selector.open();
//
//            // 创建ServerSocketChannel
//            ServerSocketChannel serverChannel = ServerSocketChannel.open();
//            serverChannel.bind(new InetSocketAddress(PORT));
//            serverChannel.configureBlocking(false);
//
//            // 注册到Selector，监听ACCEPT事件
//            serverChannel.register(selector, SelectionKey.OP_ACCEPT);
//
//            System.out.println("NIO Server started on port " + PORT);
//
//            while (true) {
//                // 阻塞等待事件
//                selector.select();
//
//                // 获取所有就绪的事件
//                Iterator<SelectionKey> keyIterator = selector.selectedKeys().iterator();
//
//                while (keyIterator.hasNext()) {
//                    SelectionKey key = keyIterator.next();
//                    keyIterator.remove();
//
//                    if (key.isAcceptable()) {
//                        handleAccept(key, selector);
//                    } else if (key.isReadable()) {
//                        handleRead(key);
//                    }
//                }
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    private static void handleAccept(SelectionKey key, Selector selector) throws IOException {
//        ServerSocketChannel serverChannel = (ServerSocketChannel) key.channel();
//        SocketChannel clientChannel = serverChannel.accept();
//        clientChannel.configureBlocking(false);
//        clientChannel.register(selector, SelectionKey.OP_READ);
//        System.out.println("Client connected: " + clientChannel.getRemoteAddress());
//    }
//
//    private static void handleRead(SelectionKey key) throws IOException {
//        SocketChannel clientChannel = (SocketChannel) key.channel();
//        ByteBuffer buffer = ByteBuffer.allocate(BUFFER_SIZE);
//
//        int bytesRead = clientChannel.read(buffer);
//
//        if (bytesRead == -1) {
//            System.out.println("Client disconnected: " + clientChannel.getRemoteAddress());
//            clientChannel.close();
//            return;
//        }
//
//        buffer.flip();
//        byte[] data = new byte[buffer.remaining()];
//        buffer.get(data);
//        String message = new String(data);
//
//        System.out.println("Received from client: " + message);
//
//        // 回复客户端
//        String response = "Server received: " + message;
//        ByteBuffer responseBuffer = ByteBuffer.wrap(response.getBytes());
//        clientChannel.write(responseBuffer);
//    }

    public static void main(String[] args) throws Exception {
        ServerSocketChannel serverChannel = ServerSocketChannel.open();
        serverChannel.configureBlocking(false);
        Selector selector = Selector.open();
        serverChannel.bind(new InetSocketAddress(PORT));
        serverChannel.register(selector, SelectionKey.OP_ACCEPT);
        while (true) {
            int select = selector.select();
            if (select <=0 ) {
                continue;
            }
            Set<SelectionKey> selectionKeys = selector.selectedKeys();
            Iterator<SelectionKey> iterator = selectionKeys.iterator();
            while (iterator.hasNext()) {
                SelectionKey selectionKey = iterator.next();
                if (selectionKey.isAcceptable()) {
                    ServerSocketChannel serverSocketChannel = (ServerSocketChannel) selectionKey.channel();
                    SocketChannel socketChannel = serverSocketChannel.accept();
                    if (socketChannel != null) {
                        socketChannel.configureBlocking(false);
                        socketChannel.register(selector, SelectionKey.OP_READ);
                    }

                } else if (selectionKey.isReadable()) {

                    SocketChannel channel = (SocketChannel) selectionKey.channel();
//                    channel.read()
                }
                iterator.remove();
            }
        }
    }
}


