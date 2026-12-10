package com.example.__Mockito;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    public void registerUser(String name) {

        User user = new User(null, name);

        userRepository.save(user);
    }

    public void registerMultipleUsers() {
        userRepository.save(new User(null, "Alex"));
        userRepository.save(new User(null, "John"));
        userRepository.save(new User(null, "Sam"));
    }


}