package org.example.nio;

import java.net.ServerSocket;

public class demo {
    public static void main(String[] args) throws Exception{

        String a = null;
        System.out.println(a.getBytes());
        /**
         * BIO、NIO被称为阻塞IO与非阻塞IO，所谓的阻塞与非阻塞应该说的是“连接”线程的阻塞/非阻塞IO
         * BIO：对于处理连接的线程来说，当read()方法调用时内核空间不一定有数据，有可能发生阻塞等待，
         * 这是一种：主动询问有没有数据，没有数据可以读取的时候就阻塞等待数据直到读取到数据或网络断开连接
         * void* handle_client(void* arg) {
         *     int client_fd = *(int*)arg; 获取文件描述符
         *
         *     while (1) {
         *         // 简单协议：每次读取固定大小
         *         char buffer[256];
         *
         *         // 从内核空间读取256个字节的数据到buffer，有可能读取不到256，没有数据时发生阻塞
         *         int n = read(client_fd, buffer, 256);
         *
         *         // 如果断开连接直接结束
         *         if (n <= 0) break;
         *
         *         // 处理命令
         *         execute_command(buffer);
         *     }
         *
         *     close(client_fd);
         *     return NULL;
         * }
         *
         * NIO
         * // 创建epoll实例
         * epoll_fd = epoll_create(1)
         *
         * // 创建ServerSocket处理ACCEPT事件
         * server_fd = socket(...)
         *
         * // 创建并注册server_fd的EPOLLIN事件用于监听连接事件
         * event.evnets = EPOLLIN
         * events.data.fd = server_fd
         * epoll_ctl(epoll_fd, EPOLL_CTL_ADD, server_fd, events)
         *
         * while(true) {
         *     // 阻塞等待任何被监听的事件
         *     epoll_wait(epoll_fd, events[], events.length, -1)
         *
         *     for (int i = 0; i < count; i++) {
         *         int ready_fd = events[i].data.fd;
         *         // 如果是server_fd，代表这是一个ACCEPT事件
         *         if (ready_fd == server_fd) {
         *             // 获取需要处理的client
         *             int client_fd = accept(server_fd)
         *             // 创建并注册client_fd的EPOLLIN事件用于监读写事件
         *             Revent.events = EPOLLIN
         *             Revent.data.fd = client_fd
         *             Wevent.events = EPOLLOUT
         *             Revent.data.fd = client_fd
         *             epoll_ctr(epoll_fd, EPOLL_CTL_ADD, client_fd, Revent)
         *             epoll_ctr(epoll_fd, EPOLL_CTL_ADD, client_fd, Wevent)
         *         } else {
         *             if (event.events == EPOLLIN) {
         *                 // 处理可读事件
         *             }
         *             if (event.events == EPOLLOUT) {
         *                 // 处理写事件
         *             }
         *             if (event_type == (EPOLLERR | EPOLLHUP)) {
         *                 close(fd);
         *                epoll_ctl(epoll_fd, EPOLL_CTL_DEL, fd, NULL);*           }
         *         }
         *     }
         * }
         *
         *
         *
         *
         *
         *
         *
         *
         */
    }
}


