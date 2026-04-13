import java.util.Random;
import java.util.Scanner;

public class LuckyNine {
    public static void main(String[] args) {	
        Scanner userInput = new Scanner(System.in);
        Random randomValue = new Random();
		
		String[] topDealerNames = new String[10];
		double[] topDealerFunds = new double[10];

		int totalCardPoints = 0;
		String card = "";
		int cardPoints = 0;
		int randomCardValue;
		int dealerTotalPoints = 0;
		double cashFund = 0;
		String dealerName = "";

		while(true){
			System.out.println("Welcome to Lucky 9!" + "\n");
			System.out.println("[1] Start Game");
			System.out.println("[2] View Leader Board");
			System.out.println("[3] Exit");
			System.out.print("Select your action: ");
			int userChoice = userInput.nextInt();

			switch (userChoice) { // switch para sa play, leaderboard, quit
				case 1:
					System.out.print("Enter your dealer name: ");
					userInput.nextLine();
					dealerName = userInput.nextLine();

					System.out.print("Enter your cash fund: $");
					cashFund = userInput.nextDouble();

					System.out.print("Enter number of player(s) (max: 20): ");
					int numberOfPlayers = userInput.nextInt();
					userInput.nextLine();

					if (numberOfPlayers <= 20 && numberOfPlayers >= 1) { // if para malaman kung <,> 20 ba
						int playerNumber;
						int playerBet []= new int[numberOfPlayers]; 
					
						for (playerNumber = 0; playerNumber < numberOfPlayers; playerNumber++) { // loop for player numbers
							playerBet[playerNumber] = randomValue.nextInt(81) + 20;
							System.out.println("Player " + (playerNumber+1)+ " bet: $" + playerBet[playerNumber]);
						}
						System.out.println();
						System.out.println("[1] Play");
						System.out.println("[2] Quit");
						System.out.print("Select your action: ");
						userChoice = userInput.nextInt();
						userInput.nextLine(); // Consume newline

						switch (userChoice) {
							case 1: // pagbunot ng cards
								boolean playAgain = true; // Now correctly resets per game session
								while (playAgain) {
									playAgain = false; // Reset to prevent infinite loop
									String cardSuit[] = {"Spade", "Diamond", "Heart", "Club"};
										//Dealers Card
									for (int cardDraw = 1; cardDraw <= 2; cardDraw++) {
										randomCardValue = randomValue.nextInt(13) + 1;
										if (randomCardValue == 1) {
											card = "A";
											cardPoints = 1;
										} else if (randomCardValue >= 10) {
											if (randomCardValue == 10) {
												card = "10";
											} else if (randomCardValue == 11) {
												card = "J";
											} else if (randomCardValue == 12) {
												card = "Q";
											} else {
												card = "K";
											}
											cardPoints = 0;
										} else {
											card = "" + randomCardValue;
											cardPoints = randomCardValue;
										}

										String randomSuit = cardSuit[randomValue.nextInt(cardSuit.length)];
										dealerTotalPoints += cardPoints;

										if (cardDraw == 1) {
											System.out.println("Your " + cardDraw + "st card: " + card + " of " + randomSuit);
										} else if (cardDraw == 2) {
											System.out.println("Your " + cardDraw + "nd card: " + card + " of " + randomSuit);
										}
									}

									// Asking dealer if he/he want to draw the 3rd card
									System.out.print("Draw another card [Y/N]: ");
									String userInputChoice = userInput.nextLine().toUpperCase();
	
									if (userInputChoice.equals("Y")) {
										randomCardValue = randomValue.nextInt(13) + 1;

										if (randomCardValue == 1) {
											card = "A";
											cardPoints = 1;
										} else if (randomCardValue >= 10) {
											if (randomCardValue == 10) {
												card = "10";
											} else if (randomCardValue == 11) {
												card = "J";
											} else if (randomCardValue == 12) {
												card = "Q";
											} else {
												card = "K";
											}
												cardPoints = 0;
										} else {
											card = "" + randomCardValue;
											cardPoints = randomCardValue;
										}
							
										String randomSuit = cardSuit[randomValue.nextInt(cardSuit.length)];
										dealerTotalPoints += cardPoints;

										System.out.println("Your 3rd card: " + card + " of " + randomSuit + "\n");
									}
						
									//Total points of Dealer
									System.out.println("Your total value: " + (dealerTotalPoints % 10) + "\n"); // Print total points
									if (dealerTotalPoints % 10 == 9) {
										System.out.println("You have a Lucky 9!");
									}
									System.out.print("Press Enter to view player's card...");
									userInput.nextLine(); // user press enter
									System.out.println("-------------------------------");
									
									int playersFinalCardValues [] = new int[numberOfPlayers];
						
									for (playerNumber = 1; playerNumber <= numberOfPlayers; playerNumber++) { // Revealing other players' cards
										System.out.println();
										System.out.println("Player " + playerNumber);
										System.out.println();

										totalCardPoints = 0; // reseter

										for (int cardDraw = 1; cardDraw <= 2; cardDraw++) { //bunutan ng card ng ibang player
											randomCardValue = randomValue.nextInt(13) + 1;
											if (randomCardValue == 1) {
												card = "A";
												cardPoints = 1;
											} else if (randomCardValue >= 10) {
												if (randomCardValue == 10) {
													card = "10";
												} else if (randomCardValue == 11) {
													card = "J";
												} else if (randomCardValue == 12) {
													card = "Q";
												} else {
													card = "K";
												}
													cardPoints = 0;
											} else {
												card = "" + randomCardValue;
												cardPoints = randomCardValue;
											}
											String randomSuit = cardSuit[randomValue.nextInt(cardSuit.length)];
											totalCardPoints += cardPoints;

											if (cardDraw == 1) {
												System.out.println(cardDraw + "st card: " + card + " of " + randomSuit);
											} else if (cardDraw == 2) {
												System.out.println(cardDraw + "nd card: " + card + " of " + randomSuit + "\n");
											}
										}	
										// pag less than 7 yung value tsaka lang mag draw ng another card
										if ((totalCardPoints % 10) < 7 ){ 
											randomCardValue = randomValue.nextInt(13) + 1;
												if (randomCardValue == 1) {
													card = "A";
													cardPoints = 1;
												} else if (randomCardValue >= 10) {
													if (randomCardValue == 10) {
														card = "10";
													} else if (randomCardValue == 11) {
														card = "J";
													} else if (randomCardValue == 12) {
														card = "Q";
													} else {
														card = "K";
													}
														cardPoints = 0;
												} else {
													card = "" + randomCardValue;
													cardPoints = randomCardValue;
												}
											String randomSuit = cardSuit[randomValue.nextInt(cardSuit.length)];
												totalCardPoints += cardPoints;
											System.out.println("3rd card: " + card + " of " + randomSuit + "\n");
										}
										//printing total points
										System.out.println("Player " + playerNumber + " value: " + (totalCardPoints % 10) + "\n");	
										if (totalCardPoints % 10 == 9) {
											System.out.println("Player " + playerNumber + " have a Lucky 9!");
										}
										System.out.println("-------------------------------");
									
										// Store each player's final card value
										playersFinalCardValues[playerNumber - 1] = totalCardPoints % 10;
									}

									// Find the highest card value among players
									int highestCardValue = 0;
									boolean tieBetweenPlayers = false;

									for (playerNumber = 0; playerNumber < numberOfPlayers; playerNumber++) {
										if (playersFinalCardValues[playerNumber] > highestCardValue) {
											highestCardValue = playersFinalCardValues[playerNumber];
											tieBetweenPlayers = false;
										} else if (playersFinalCardValues[playerNumber] == highestCardValue) {
											tieBetweenPlayers = true;
										}
									}

									// Display the winners
									System.out.println("\nWinner(s):");
									boolean haveWinner = false;
									boolean luckyNineExists = false;
									int totalDealerLosses = 0;
									int totalDealerWinnings = 0;

									// Check if any player has a Lucky 9
									for (playerNumber = 0; playerNumber < numberOfPlayers; playerNumber++) {
										if (playersFinalCardValues[playerNumber] == 9) {
											luckyNineExists = true;
											if (dealerTotalPoints % 10 == 9) { // Tie with dealer
												System.out.println("Player " + (playerNumber + 1) + " (Tie)");
											} else { // Player with Lucky 9 wins
												int playerWinnings = playerBet[playerNumber] * 3;
												totalDealerLosses += playerWinnings; 
												System.out.println("Player " + (playerNumber + 1) + " ($" + playerWinnings + ")");
												haveWinner = true;
											}
										}
									}

									// pag walang player ang may lucky 9
									if (!luckyNineExists) {
										for (playerNumber = 0; playerNumber < numberOfPlayers; playerNumber++) {
											if (playersFinalCardValues[playerNumber] > dealerTotalPoints % 10) { // Player beats dealer
												int playerWinnings = playerBet[playerNumber] * 2; // Normal win
												totalDealerLosses += playerWinnings;
												System.out.println("Player " + (playerNumber + 1) + " ($" + playerWinnings + ")");
												haveWinner = true;
											}
										}
									}

									// pag tie 
									if (!haveWinner) {
										System.out.println("players tied with dealer.");
									}

									//talo na player
									System.out.println("\nLoser(s):");
									boolean haveLoser = false;
									for (playerNumber = 0; playerNumber < numberOfPlayers; playerNumber++) {
										if (playersFinalCardValues[playerNumber] < dealerTotalPoints % 10) { // Player loses to dealer
											System.out.println("Player " + (playerNumber + 1));
											totalDealerWinnings += playerBet[playerNumber];
											haveLoser = true;
										}
									}

									// pag tie ang everybody
									if (!haveLoser && haveWinner) {
										System.out.println("No direct losers; all tied.");
									}

									//updating dealer cash fund
									cashFund = cashFund + totalDealerWinnings - totalDealerLosses;
									//display dealer result
									System.out.println("-------------------------------");
									System.out.println("Dealer Result:" + "\n");
									System.out.println("Win: $" + totalDealerWinnings + "\n");
									System.out.println("Loss: $" + totalDealerLosses + "\n");
									System.out.println("Dealer Total Fund: $" + cashFund);
									System.out.println("-------------------------------");
							
							
									System.out.println("\n[1] Play Again");
									System.out.println("[2] Quit");
									System.out.print("Select your action: ");
									userChoice = userInput.nextInt();
									userInput.nextLine(); 
								
									if (userChoice == 1) {
										System.out.println();
										dealerTotalPoints = 0;
										totalCardPoints = 0;
										playAgain = true; //start ulit sa dealers card TyL
										continue;
									} else if (userChoice == 2) {
										main(args);
										continue;
									} else {
										System.out.println("Invalid choice. Please enter 1 or 2.");
									}
									
									for (int rank = 0; rank< 10; rank++) {
										if (topDealerFunds[rank] < cashFund) { // Use cashFund
											for (int rankIndex = 9; rankIndex > rank; rankIndex--) {
												topDealerFunds[rankIndex] = topDealerFunds[rankIndex - 1];
												topDealerNames[rankIndex] = topDealerNames[rankIndex - 1];
												}
											topDealerFunds[rank] = cashFund; // Use cashFund
											topDealerNames[rank] = dealerName; // Use dealerName
											break;
										}
									}

								}
							case 2:
								main(args);
								continue;
							default:
						}		System.out.println("Invalid Choice");
					
					} else {
						System.out.println("Invalid number of players!");
					}
					break;
				case 2:
					//System.out.println("Leader Board Top 10");
					
					// Display leaderboard
					System.out.println("\nLEADERBOARD (TOP 10)");
					System.out.println("---------------------------------");
					for (int rank = 0; rank < 10; rank++) {
						if (topDealerNames[rank] != null) {
							System.out.println((rank + 1) + ".) " + topDealerNames[rank] + " ($" + topDealerFunds[rank] + ")"); // Cast to int to match original format
						} else {
							System.out.println((rank + 1) + ".)");
						}
					}
					System.out.println("---------------------------------");


					break;

				case 3:
					System.out.println("Game Over!");
					System.exit(0);
					break;

				default:
					System.out.println("Invalid Choice");
			}
		}
	}
}
