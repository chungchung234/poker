package service;

import cardPack.Card;
import player.Banker;
import player.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class PokerGame {

    private static final int MIN_PLAYER = 2;
    private static final int MAX_PLAYER = 6;
    private static final int INITIAL_CARDS = 5;

    private final Scanner in = new Scanner(System.in);
    private final HandEvaluator handEvaluator = new HandEvaluator();

    public void start(){
        while (keepPlay()){
            int n = readPlayers();
            play(n);
        }
    }

    private boolean keepPlay() {
        System.out.print("게임을 시작할까요? (Y/N): ");
        String ans = in.next().trim().toLowerCase();
        return ans.equals("y");
    }

    private void play(int players){
        Banker banker = Banker.setPlay();
        List<User> users = User.setPlayers(players);

        // Deal initial cards
        for (int i = 0; i < INITIAL_CARDS; i++) {
            for (User user : users) {
                user.receiveCard(banker.dealCard());
            }
        }

        displayPlayerHands(users);
        List<HandRank> handRanks = evaluateHands(users);
        determineWinner(handRanks);
    }

    private List<HandRank> evaluateHands(List<User> users) {
        List<HandRank> handRanks = new ArrayList<>();
        for (int i = 0; i < users.size(); i++) {
            HandRank rank = handEvaluator.evaluateHand(users.get(i).getDeck());
            System.out.printf("플레이어 %d의 핸드: %s%n", i + 1, rank);
            handRanks.add(rank);
        }
        return handRanks;
    }

    private void determineWinner(List<HandRank> handRanks) {
        HandRank maxRank = Collections.max(handRanks, (r1, r2) -> r1.getValue() - r2.getValue());
        int winnerIndex = handRanks.indexOf(maxRank);
        System.out.printf("플레이어 %d가 승리했습니다!%n", winnerIndex + 1);
    }

    private void displayPlayerHands(List<User> users) {
        for (int i = 0; i < users.size(); i++) {
            System.out.printf("플레이어 %d의 카드: ", i + 1);
            for (Card card : users.get(i).getDeck()) {
                System.out.printf("%s %s, ", card.getPattern(), card.getCardNum());
            }
            System.out.println();
        }
    }

    private int readPlayers() {
        while (true) {
            System.out.printf("몇 명이서 게임을 플레이 하시겠습니까? (%d~%d명): ", MIN_PLAYER, MAX_PLAYER);
            if (in.hasNextInt()) {
                int n = in.nextInt();
                if (n >= MIN_PLAYER && n <= MAX_PLAYER) {
                    return n;
                }
                System.out.printf("유효하지 않은 플레이어 수입니다. %d~%d 사이로 입력하세요.%n", MIN_PLAYER, MAX_PLAYER);
            } else {
                System.out.printf("유효하지 않은 입력값입니다. %d~%d 사이의 숫자를 입력하세요.%n", MIN_PLAYER, MAX_PLAYER);
                in.next(); // 잘못된 토큰 소비
            }
        }
    }
}
