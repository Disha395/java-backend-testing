package com.example.__Mockito;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.ArgumentCaptor;

@ExtendWith(MockitoExtension.class) //connects mockito with JUnit Jupiter
public class UserServiceTest {
    @Mock //creates a mock implementation of userRepo
    UserRepository userRepository;

    @InjectMocks //creates a userService instance and injects the mock repo into it
    UserService userService;

    @Test
    void shouldReturnUserWhenUserExists() {

        // Arrange
        User user = new User(1L, "Alex");

        // Stub the repository
        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        // Act
        User result = userService.getUserById(1L);

        // Assert
        assertEquals("Alex", result.getName());
        verify(userRepository).findById(1L); //confirms it was called on mock
        verify(userRepository, times(1)).findById(1L); //called exactly one times
        verify(userRepository, atLeastOnce()).findById(1L);
    }

    @Test
    void shouldCallRepositoryExactlyOnce(){
        // Arrange
        User user = new User(1L, "Alex");

        // Stub the repository
        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        //Act
        User result = userService.getUserById(1L);

        // Assert
        assertEquals("Alex", result.getName());

        // Verify
        verify(userRepository, times(1)).findById(1L);


    }

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {

        // Arrange

        // Stub the repository
        when(userRepository.findById(99L))
                .thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.getUserById(99L)
        );

        assertEquals("User not found", exception.getMessage());

        // Verify
        verify(userRepository, times(1)).findById(99L);
    }

    @Test
    void shouldReturnUserForAnyId() {

        // Arrange
        User user = new User(1L, "Alex");

        // Stub the repository using anyLong()
        when(userRepository.findById(anyLong()))
                .thenReturn(Optional.of(user));

        // Act
        User result = userService.getUserById(99L);

        // Assert
        assertEquals("Alex", result.getName());

        verify(userRepository, times(1)).findById(99L);
    }

    @Test
    void shouldFindUserByEmailAndAnyStatus(){
        // Arrange
        User user = new User(1L, "Alex");

        // Stub the repository using anyLong()
        /*
        when(userRepository.findByEmailAndStatus(
        "alex@example.com",
        anyString()
        )).thenReturn(Optional.of(user));

this is wrong if using argument matchers in any one argument must have in all arguments
         */
        when(userRepository.findByEmailAndStatus(eq("alex@example.com"),
                        anyString()))
                .thenReturn(Optional.of(user));

        Optional<User> result = userRepository.findByEmailAndStatus(
                "alex@example.com",
                "ACTIVE"
        );

        assertTrue(result.isPresent());

        assertEquals("Alex", result.get().getName());

    }

    @Captor
    ArgumentCaptor<User> captor;


    @Test
    void shouldCaptureUserWhenRegistering() {

        //argument captor captures the argument that is passed to be inspected later on
        // Arrange
//        ArgumentCaptor<User> captor =
//                ArgumentCaptor.forClass(User.class);

        // Act
        userService.registerUser("Alex");

        // Capture the argument
        verify(userRepository).save(captor.capture());

        // Assert
        //getValue() returns the latest captured argument.
        User capturedUser = captor.getValue();

        assertEquals("Alex", capturedUser.getName());

        assertNull(capturedUser.getId());
    }

    @Test
    void shouldCaptureAllUsersWhenRegisteringMultipleUsers(){
        userService.registerMultipleUsers();

        verify(userRepository, times(3)).save(captor.capture());

        List<User> capturedUsers = captor.getAllValues(); //all values instead of latest one

        assertEquals(3, capturedUsers.size());
        assertEquals("Alex", capturedUsers.get(0).getName());
        assertEquals("John", capturedUsers.get(1).getName());
        assertEquals("Sam", capturedUsers.get(2).getName());


    }


}

