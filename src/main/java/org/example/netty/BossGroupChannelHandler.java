package org.example.netty;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

public class BossGroupChannelHandler extends ChannelInboundHandlerAdapter {

  @Override
  public void channelRegistered(ChannelHandlerContext ctx) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: channelRegistered");
    System.out.println("thread: " + Thread.currentThread().getName());
    super.channelRegistered(ctx);
  }

  @Override
  public void channelUnregistered(ChannelHandlerContext ctx) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: channelUnregistered");
    System.out.println("thread: " + Thread.currentThread().getName());
    super.channelUnregistered(ctx);
  }

  @Override
  public void channelActive(ChannelHandlerContext ctx) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: channelActive");
    System.out.println("thread: " + Thread.currentThread().getName());
    super.channelActive(ctx);
  }

  @Override
  public void channelInactive(ChannelHandlerContext ctx) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: channelInactive");
    System.out.println("thread: " + Thread.currentThread().getName());
    super.channelInactive(ctx);
  }

  @Override
  public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: channelRead");
    System.out.println("thread: " + Thread.currentThread().getName());
    // msg 其实是NioSocketChannel对象
    super.channelRead(ctx, msg);
  }

  @Override
  public void channelReadComplete(ChannelHandlerContext ctx) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: channelReadComplete");
    System.out.println("thread: " + Thread.currentThread().getName());
    super.channelReadComplete(ctx);
  }

  @Override
  public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: userEventTriggered");
    System.out.println("thread: " + Thread.currentThread().getName());
    super.userEventTriggered(ctx, evt);
  }

  @Override
  public void channelWritabilityChanged(ChannelHandlerContext ctx) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: channelWritabilityChanged");
    System.out.println("thread: " + Thread.currentThread().getName());
    super.channelWritabilityChanged(ctx);
  }

  @Override
  public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
    System.out.println("handler: " + this);
    System.out.println("method: exceptionCaught");
    System.out.println("thread: " + Thread.currentThread().getName());
    super.exceptionCaught(ctx, cause);
  }
}
