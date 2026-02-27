package org.example.netty;


import io.netty.buffer.ByteBuf;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;

import java.nio.charset.StandardCharsets;

/**
 * Handles a server-side channel.
 */
@ChannelHandler.Sharable
public class DiscardServerHandler extends ChannelInboundHandlerAdapter { // (1)

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) { // (2)
        // Discard the received data silently.
        // 如果使用了StringDeccode不需要手动release
//        ByteBuf in = (ByteBuf) msg;
//        int i = in.readableBytes();
//        byte[] bArray = new byte[i];
//        in.readBytes(bArray, 0, i);
        try {

          String s = (String) msg;
          System.out.println("handler is: "+ this);
          System.out.println(s+ ":" + Thread.currentThread().getName());

//          System.out.println("handler is: "+ this);
//          System.out.println(new String(bArray, StandardCharsets.UTF_8) + ":" + Thread.currentThread().getName());
        } catch (Exception e) {

        } finally {
            ReferenceCountUtil.release(msg);
        }
        ChannelFuture bock = ctx.writeAndFlush("bock");
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) { // (4)
        // Close the connection when an exception is raised.
        cause.printStackTrace();
        ctx.close();
    }
}
