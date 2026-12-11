package com.example.__Mockito;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
/*
Five Mockito rules to remember
1. Stub before calling the mock. Set up when(...).thenReturn(...) before executing the code under test.
2. Don't mock the class you're testing. Mock its dependencies instead.
3. Prefer thenReturn() over thenAnswer() unless you need dynamic behaviour.
4. Don't overuse verifyNoMoreInteractions(). It can make tests unnecessarily fragile.
5. Use @InjectMocks thoughtfully. It creates the real object and injects mocks; it does not replace proper dependency design.
 */

@ExtendWith(MockitoExtension.class) //connects mockito with JUnit Jupiter
public class UserServiceTest {
    @Mock //creates a mock implementation of userRepo
    UserRepository userRepository;

    @Mock
    EmailService emailService;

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

    @Test
    void shouldUseRealMethodWithSpy() {

        Calculator cal = new Calculator();

        Calculator spyCal = spy(cal);

        int res = spyCal.multiply(1, 2);

        assertEquals(2, res);

        verify(spyCal).multiply(1, 2);
    }

    @Test
    void shouldStubSpyMethodWithoutCallingRealMethod(){
        Calculator cal = new Calculator();
        Calculator spyCal = spy(cal);

        //not using when.then cause if used then mockito will already run the real method
        doReturn(100).when(spyCal).multiply(5, 4);
        int ans = spyCal.multiply(5, 4);
        assertEquals(100, ans);
        verify(spyCal).multiply(5, 4);

    }

    @Test
    void shouldThrowExceptionUsingDoThrow() {

        Calculator cal = new Calculator();
        Calculator spyCal = spy(cal);

        doThrow(new ArithmeticException("Division by zero"))
                .when(spyCal).divide(10, 0);

        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> spyCal.divide(10, 0)
        );

        assertEquals("Division by zero", exception.getMessage());

        verify(spyCal, times(1)).divide(10, 0);
    }

    @Test
    void shouldDoNothingWhenMethodIsStubbed(){
        /*
        Mockito mocks already do nothing by default when a void method is called.
        doNothing() is particularly useful with spies because real methods execute by default.
         */
        Calculator cal = new Calculator();
        Calculator spyCal = spy(cal);
        doNothing().when(spyCal).printResult(30);
        spyCal.printResult(30);

        verify(spyCal, times(1)).printResult(30);
    }

    @Test
    void shouldSaveUserBeforeSendingWelcomeEmail(){
        userService.registerUserAndSendEmail("Alex", "alex@example.com");
        InOrder inOrder = inOrder(userRepository, emailService);
        inOrder.verify(userRepository).save(any(User.class));

        inOrder.verify(emailService).sendWelcomeEmail("alex@example.com");
    }


    @Test
    void shouldNotSendEmailWhenUserIsInvalid() {

        assertThrows(
                IllegalArgumentException.class,
                () -> userService.registerUserIfValid("Alex", false)
        );

        verifyNoInteractions(emailService, userRepository);
    }

    @Test
    void shouldHaveNoUnexpectedRepositoryInteractions(){
        userService.registerUserAndSendEmail("Alex", "alex@example.com");
        verify(userRepository).save(any(User.class));
        verifyNoMoreInteractions(userRepository);

    }

    @Test
    void shouldReturnCustomAnswer() {
        /*
        thenReturn() returns a predefined value whereas
        thenAnswer() calculates a response dynamically
         */

        // Arrange: Define custom behavior
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User user = invocation.getArgument(0);
            return new User(1L, user.getName());
        });

        // Act: Call the mock
        User result = userRepository.save(new User(null, "Alex"));

        // Assert: Check the returned object
        assertEquals(1L, result.getId());
        assertEquals("Alex", result.getName());
    }

    @Test
    void shouldRegisterUserAndReturnUserWithGeneratedId(){
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> {
                    User user = invocation.getArgument(0);
                    return new User(10L, user.getName());
                });

        User user = userService.registerUser("Disha");
        verify(userRepository).save(captor.capture());

        User capturedUser = captor.getValue();

        assertNull(capturedUser.getId());


        assertEquals(10L, user.getId());
        assertEquals("Disha", user.getName());


    }

    @Test
    void shouldReturnAndVerifyRepoInteraction(){
        User user = new User(1L, "Alex");

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        User findUser = userService.findUser(1L);

        assertEquals("Alex", findUser.getName());
        verify(userRepository).findById(1L);

    }

    @Test
    void shouldReturnAndVerifyRepoInteractionWhenUserDoesNotExist() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> userService.findUser(1L)
        );

        assertEquals("User not found", ex.getMessage());

        verify(userRepository).findById(1L);
    }


}

