package org.example.StaticProxy;

public class UserServiceImpl implements UserService {
    @Override
    public void saveUser() {
        System.out.println("Saving user to the database ");

    }
}
