package org.example.StaticProxy;

public class Client {
    public static void main(String[] args) {
        UserService realObj =  new UserServiceImpl();
        UserService proxyObj = new UserServiceProxy(realObj);
        proxyObj.saveUser();
        //realObj.saveUser();
    }
}
