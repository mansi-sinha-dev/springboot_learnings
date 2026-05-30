package com.springboot.tutorial.module1Introduction;

import com.springboot.tutorial.module1Introduction.impl.EmailNotificationService;
import com.springboot.tutorial.module1Introduction.impl.SmsNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
//	@Autowired
//	PaymentService paymentServiceObj1;
//	@Autowired
//	PaymentService paymentServiceObj2;
//	@Autowired
//    final NotificationService notificationServiceObj; //dependency injection
////	public Module1IntroductionApplication(@Qualifier("emailNotif") NotificationService notificationServiceObj){
//	public Module1IntroductionApplication(NotificationService notificationServiceObj){
//		this.notificationServiceObj = notificationServiceObj; //constructor DI - prefered way of injection
//
//	}
		@Autowired
    Map<String, NotificationService> notificationServiceMap = new HashMap<>();


	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);

	}

//	run method by spring framework on behalf of us when all the initialisation and all beans are created
	@Override
	public void run(String... args) throws Exception {
//		System.out.println(paymentServiceObj1.hashCode()); //670996243
//		System.out.println(paymentServiceObj2.hashCode()); //670996243
//		paymentServiceObj1.pay();
//		paymentServiceObj2.pay();
//		notificationServiceObj.send("Heeelllu");

		for (var notificationService: notificationServiceMap.entrySet()){
			System.out.println(notificationService.getKey());
			notificationService.getValue().send("Heeelllluuu");
		}
	}
}
