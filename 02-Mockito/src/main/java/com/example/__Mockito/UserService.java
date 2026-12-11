package com.example.__Mockito;

public class UserService {

    private final UserRepository userRepository;
    private final EmailService emailService;

    public UserService(UserRepository userRepository, EmailService emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public void registerUserAndSendEmail(String name, String email) {

        User user = new User(null, name);

        userRepository.save(user);

        emailService.sendWelcomeEmail(email);
    }


    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    public User registerUser(String name) {

        User user = new User(null, name);

        return userRepository.save(user);
    }

    public void registerMultipleUsers() {
        userRepository.save(new User(null, "Alex"));
        userRepository.save(new User(null, "John"));
        userRepository.save(new User(null, "Sam"));
    }

    public void registerUserIfValid(String name, boolean isValid) {

        if (!isValid) {
            throw new IllegalArgumentException("Invalid user");
        }

        User user = new User(null, name);
        userRepository.save(user);
        emailService.sendWelcomeEmail(name + "@example.com");
    }

    public User findUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }


}