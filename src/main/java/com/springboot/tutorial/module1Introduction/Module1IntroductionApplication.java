package com.springboot.tutorial.module1Introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
	@Autowired
	PaymentService paymentServiceObj1;
	@Autowired
	PaymentService paymentServiceObj2;

	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);

	}

//	run method by spring framework on behalf of us when all the initialisation and all beans are created
	@Override
	public void run(String... args) throws Exception {
		System.out.println(paymentServiceObj1.hashCode()); //670996243
		System.out.println(paymentServiceObj2.hashCode()); //670996243
		paymentServiceObj1.pay();
		paymentServiceObj2.pay();
	}
}
