package test.tcpDemo;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ClientDemo {
    public static void main(String[] args) throws IOException {
        try (Socket client = new Socket("127.0.0.1", 10005)) {
            OutputStream outputStream = client.getOutputStream();
            String message="Java YYDS!";
            outputStream.write(message.getBytes());

            InputStream inputStream = client.getInputStream();
            byte[] buffer=new byte[1024];
            int len = inputStream.read(buffer);
            System.out.println(new String(buffer,0,len));
        }
    }
}
