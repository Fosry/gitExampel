package com.NetCode;

import org.junit.Test;

import java.io.*;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

//模拟客户端发送文件给服务端，服务器端把文件保存在本地
public class NetCodeStudy2 {
    @Test
    public void client()
    {
        //创建Socket

        Socket socket = null;
        FileInputStream is =  null;
        OutputStream os = null;
        InputStream is1 = null;
        try {
            InetAddress address = InetAddress.getByName("127.0.0.1");
            int port = 8989;
            socket = new Socket(address,port);
            //创建file实例，fileInputStream
            File file = new File("my.jpg");
            is = new FileInputStream(file);
            //通过Socket,获取输出流、
            os = socket.getOutputStream();
            byte[] bytes = new byte[10];
            int len;
            while((len=is.read(bytes))!=-1)
            {
                os.write(bytes,0,len);
            }
            System.out.println("数据发送完毕");
            //客户端表明不在发送数据
//            socket.shutdownOutput();
            //接收一下来自服务器端的信息
            is1 = socket.getInputStream();
            //因为采取的是字节流，但接受的是中文信息，因此我们要使用ByteArrayOutputStream来存储接收到的中文字节流
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int len1;
            while((len1=is1.read(buffer))!=-1)
            {
                bos.write(buffer,0,len1);
            }
            System.out.println(bos.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //关闭
        finally {
            try {
                if(socket!=null)
                socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                if(is!=null)
                is.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                if(os!=null)
                os.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
    @Test
    public void Server(){
        //创建SocketSocket
        ServerSocket serverSocket = null;
        Socket socket = null;
        InputStream in = null;
        FileOutputStream out = null;
        OutputStream os = null;
        //接收来自于客户端的socket.accept
        try {
            int port = 8989;
            serverSocket = new ServerSocket(port);
            socket = serverSocket.accept();
            //通过socket获取一个输入流
            in = socket.getInputStream();
            //创建File类的实例、FileOutputStream的实例
            File file = new File("myfromclient.jpg");
            out = new FileOutputStream(file);
            //读写数据
            byte[] bytes = new byte[10];
            int len;
            while((len=in.read(bytes))!=-1)
            {
                out.write(bytes,0,len);
            }
            System.out.println("数据接收完毕");
            //告诉客户端数据接收成功
            os = socket.getOutputStream();
            os.write("我已经成功接收到了你发送的图片".getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //关闭
        finally {
            try {
                if(serverSocket!=null)
                serverSocket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                if(socket!=null)
                socket.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                if(in!=null)
                in.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                if(out!=null)
                out.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                if(os!=null)
                    os.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
