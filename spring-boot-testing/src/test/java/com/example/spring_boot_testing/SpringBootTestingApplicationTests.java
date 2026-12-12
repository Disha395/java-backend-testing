package com.example.spring_boot_testing;
import com.example.spring_boot_testing.service.WelcomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import com.example.spring_boot_testing.service.GreetingService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.spring_boot_testing.service.EmailService;
import com.example.spring_boot_testing.service.WelcomeNotificationService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest //- @SpringBootTest loads the Spring ApplicationContext.
class SpringBootTestingApplicationTests {

//	@Autowired //Spring injects the ApplicationContext into your test.
//	private ApplicationContext applicationContext;

	//	@Test
//	void shouldLoadGreetingServiceBean() {
//
//		GreetingService greetingService =
//				applicationContext.getBean(GreetingService.class); //Give me the GreetingService bean that you manage
//
//		assertNotNull(greetingService); //We verify that Spring successfully created and registered the bean.
//	}


	@Autowired
	private GreetingService greetingService;

	@Autowired
	private WelcomeService welcomeService;

	@Autowired
	private WelcomeNotificationService welcomeNotificationService;

	@MockitoBean //mocks email service and replaces the bean in application context
	private EmailService emailService;

	@Test
	void shouldWelcomeUser(){
		String res = welcomeService.welcome("Alex");
		assertEquals("Hello, Alex. Welcome aboard!", res);
	}


	@Test
	void shouldGreetUser() {
		String result = greetingService.greet("Alex");

		assertEquals("Hello, Alex", result);
	}

	@Test
	void shouldUsedMockedEmailService() {
		when(emailService.sendWelcomeEmail("alex@example.com"))
				.thenReturn("Email queued");

		String res = welcomeNotificationService.notifyUser("alex@example.com");

		assertEquals("Email queued", res);

		verify(emailService).sendWelcomeEmail("alex@example.com");
	}

}

