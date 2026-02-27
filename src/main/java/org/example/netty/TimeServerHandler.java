package org.example.netty;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

public class TimeServerHandler extends ChannelInboundHandlerAdapter {

  @Override
  public void channelActive(ChannelHandlerContext ctx) throws Exception {
    ChannelFuture future = ctx.writeAndFlush("get it when coming");
    ByteBuf buffer = ctx.alloc().buffer(4);
    buffer.writeInt(8848);
    future.addListener((ChannelFutureListener) channelFuture -> {
      System.out.println(buffer);
    });
    buffer.writeInt(1);
  }
}
