package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		System.out.println("Hello ! my name is cedric and I am a chat bot !   what is your name ?");

		Scanner inputReader = new Scanner(System.in);

		String userInput = inputReader.nextLine();
		String userName = userInput;

		System.out.println("hey " + userInput + "  its nice to meet you !");


		while(!userInput.contains("bye") && !userInput.contains("bye")){
			System.out.println("how can  i help you?");

			userInput = inputReader.nextLine();
			if (userInput.toLowerCase().contains("bye")){
				break;
			}
			System.out.println(getResponst(userInput));
			System.out.println("is there anything else you want is share?");
		}
		System.out.println("bye " + userName + "!");
	}

	public static String getResponst (String userInput){
		String[] unhappykeywords={
				"sad" , "bad", "angry", "upset" , "tired","not happy"
		};

		String[] happykeywords={
				"happy" , "good", "great", "awesome" , "amazing"
		};
		String output = " " ;

		for(String keyword: unhappykeywords){
			if (userInput.contains(keyword)){
				output="i am  sorry you feel" + keyword + "." + generateSadResponses();
				return output;
			}
		}

		for(String keyword: unhappykeywords){
			if (userInput.contains(keyword)){
				output="i am  glad you are " + keyword + "."  + generateHappyResponses() ;
				return output;
			}
	}

		return " i  don't think  understand what do you mean";
}

	public static  String generateSadResponses(){
		String[] unhappyResponses = {
				"I am here if you want to talk.",
				"It's okay not to be okay sometimes.",
				"You are not alone. I am here for you.",
				"Take your time. Everything will be alright.",
				"Don't be too hard on yourself.",
				"You are stronger than you think.",
				"I wish I could make you smile.",
				"It's okay to take a break.",
				"You don't have to face everything alone.",
				"Tomorrow is a new beginning.",
				"I believe in you.",
				"Your feelings are valid.",
				"It's okay to cry. Let it all out.",
				"You deserve happiness.",
				"One bad day doesn't mean a bad life.",
				"Don't lose hope. Better days are coming.",
				"You matter more than you know.",
				"I'm always ready to listen.",
				"Take a deep breath. Everything takes time.",
				"You are doing better than you think.",
				"It's okay to ask for help.",
				"Even the darkest night ends with sunrise.",
				"You don't need to pretend to be happy.",
				"Be patient with yourself.",
				"Small steps are still progress.",
				"You deserve love, peace, and happiness.",
				"Whatever happens, don't give up.",
				"I'm sending you a big virtual hug.",
				"Your story isn't over yet.",
				"Keep smiling. You have so much potential."
		};
		Random randomGenerator = new Random ();
		int index = randomGenerator.nextInt(unhappyResponses.length);
		return unhappyResponses[index];

	}
	public static String generateHappyResponses() {

		String[] happyResponses = {
				"That's wonderful! Keep smiling!",
				"I'm so happy to hear that!",
				"Your happiness makes the world brighter.",
				"Keep spreading positive vibes!",
				"Today is a beautiful day to smile.",
				"You deserve all the happiness in the world.",
				"Your smile is your superpower!",
				"That's amazing! Keep it up!",
				"Happiness looks good on you!",
				"Stay happy and keep shining!",
				"I'm glad things are going well!",
				"Enjoy every little moment.",
				"Keep smiling and chasing your dreams!",
				"Your positive energy is contagious!",
				"That's great news!",
				"May your happiness last forever!",
				"Life is better when you're smiling.",
				"Keep enjoying the beautiful moments!",
				"You have so many reasons to smile.",
				"Let your happiness shine!",
				"That's the spirit! Stay positive!",
				"I'm proud of your progress!",
				"Make today another beautiful memory.",
				"Keep shining like a star!",
				"Your happiness matters!",
				"Celebrate every little success!",
				"Smile more, worry less!",
				"I'm glad you're feeling great!",
				"May your day be filled with joy!",
				"Keep that beautiful smile alive!"
		};

		Random randomGenerator = new Random();
		int index = randomGenerator.nextInt(happyResponses.length);

		return happyResponses[index];
	}

}
