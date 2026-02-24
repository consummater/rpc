package test.tcpDemo;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerDemo {
    public static void main(String[] args) throws IOException {
        try (ServerSocket server = new ServerSocket(10005)) {
            Socket accept = server.accept();

            InputStream inputStream = accept.getInputStream();
            OutputStream outputStream = accept.getOutputStream();
            byte[] buffer=new byte[1024];
            int read = inputStream.read(buffer);
            System.out.println(new String(buffer,0,read));

            outputStream.write("1111111".getBytes());
        }
    }
}
