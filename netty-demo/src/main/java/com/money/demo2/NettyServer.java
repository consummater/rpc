package com.money.demo2;

import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.codec.string.StringEncoder;

public class NettyServer {
    public static void main(String[] args) throws InterruptedException {
        // 1. 创建两个线程组
        // Boss 只负责 Accept 连接
        EventLoopGroup bossGroup = new NioEventLoopGroup(1);
        // Worker 负责 IO 读写
        EventLoopGroup workerGroup = new NioEventLoopGroup();

        try {
            ServerBootstrap b = new ServerBootstrap();
            b.group(bossGroup, workerGroup)
             .channel(NioServerSocketChannel.class) // 指定 NIO 模型
             .childHandler(new ChannelInitializer<SocketChannel>() {
                 @Override
                 public void initChannel(SocketChannel ch) {
                     ChannelPipeline p = ch.pipeline();
                     // 2. 添加 Handler (责任链)
                     
                     // 解决粘包: 设置分隔符解码器 (此处仅作演示，简单使用 String编解码)
                     // 实际生产通常用 LengthFieldBasedFrameDecoder
                     p.addLast(new StringDecoder()); 
                     p.addLast(new StringEncoder());
                     
                     // 自定义业务 Handler
                     p.addLast(new ServerHandler());
                 }
             })
             // 设置 TCP 参数
             .option(ChannelOption.SO_BACKLOG, 128) 
             .childOption(ChannelOption.SO_KEEPALIVE, true);

            // 3. 绑定端口，同步等待成功
            ChannelFuture f = b.bind(8080).sync();
            System.out.println("Netty Server 启动成功，端口: 8080");

            // 4. 等待服务端监听端口关闭
            f.channel().closeFuture().sync();
        } finally {
            workerGroup.shutdownGracefully();
            bossGroup.shutdownGracefully();
        }
    }

    // 业务逻辑 Handler
    static class ServerHandler extends ChannelInboundHandlerAdapter {
        @Override
        public void channelRead(ChannelHandlerContext ctx, Object msg) {
            String body = (String) msg;
            System.out.println("服务端收到: " + body);

            // 异步发送响应
            ctx.writeAndFlush("Server Echo: " + body);
        }

        @Override
        public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
            cause.printStackTrace();
            ctx.close();
        }
    }
}