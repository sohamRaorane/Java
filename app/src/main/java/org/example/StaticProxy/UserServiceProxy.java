package org.example.StaticProxy;

public class UserServiceProxy implements UserService {
    private final UserService userService;
    public UserServiceProxy(UserService userServices) {
        this.userService = userServices;
    }
    @Override
    public void saveUser() {

        System.out.println("========== LOGGING START ==========");

        System.out.println("Authenticating User...");

        System.out.println("Starting Transaction...");

        // Delegate the actual work to the real object
        userService.saveUser();

        System.out.println("Committing Transaction...");

        System.out.println("========== LOGGING END ==========");

    }


}
