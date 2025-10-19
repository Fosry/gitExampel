package com.NetCode;

import jdk.dynalink.NoSuchDynamicMethodException;
import org.junit.Test;

import java.io.*;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

//模拟客户端发送信息给客户端
public class NetCodeStudy {
    public static void main(String[] args) {
        try {
            InetAddress inet1 = InetAddress.getByName("192.168.23.31");
            System.out.println(inet1.getHostAddress());
            InetAddress inet2 = InetAddress.getByName("www.atguigu.com");
            System.out.println(inet2.getHostAddress());
            InetAddress inet3 = InetAddress.getByName("www.google.com");
            System.out.println(inet3);
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        }
    }
    @Test
    public void client()  {
        //创建一个socket
        Socket socket = null;
        OutputStream os = null;
        try {
            //创建一个socket
            InetAddress inet = InetAddress.getByName("127.0.0.1");
            int port = 8989;
             socket = new Socket(inet, port);
             os = socket.getOutputStream();
             os.write("你好，我是客户端".getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        finally {
            try {
                if(socket != null)
                socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                if(os != null)
                os.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


    }
    @Test
    public void server() throws UnknownHostException {
        //创建ServerSocket
        int port = 8989;
        //调用accept()。接收客户端的Socket
        Socket socket = null;
        InputStream is =  null;
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            socket=serverSocket.accept();
            System.out.println("服务器端已经开启");
            System.out.println(socket.getInetAddress());
            //接收数据
            is = socket.getInputStream();
            byte[] buffer = new byte[5];
            int len;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while((len=is.read(buffer))!=-1)
            {
//                String str = new String(buffer,0,len);
//                System.out.println(str);
                  byteArrayOutputStream.write(buffer,0,len);
            }
            System.out.println(byteArrayOutputStream.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //关闭
        finally {
            {
                try {
                    if(socket != null)
                    socket.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                try {
                    if(is != null)
                    is.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
