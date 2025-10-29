package com.example.bms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BmsApplication {
	public static void main(String[] args) {



	// COntroller
	// post api (req body)-> upi

		SpringApplication.run(BmsApplication.class, args);
		/**
		 *
		 *
		 * DAta persist-> yes
		 * input -> rest api
		 *
		 * Requirements
		 * 1) user should to book a ticket
		 * 2) no 2 user should get same seat
		 * 3) city ->theatres -> audi -> shows -> movie
		 *
		 *
		 * model
		 * 1)  City
		 * 2)  Theatre
		 * 3)  Movie
		 * 4)  Show
		 * 5)  Auditorium / Screen
		 * 6)  ShowSeat
		 * 7)  Ticket
		 * 8)  User
		 *
		 *  Strategies
		 *  1) PaymentStrategy
		 *
		 *
		 *
		 *
		 *
		 *
		 *
		 */
	}

}
