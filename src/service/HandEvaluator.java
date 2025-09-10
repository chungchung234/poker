package service;

import cardPack.Card;
import cardPack.CardNum;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HandEvaluator {

    public HandRank evaluateHand(List<Card> hand) {
        if (isRoyalFlush(hand)) return HandRank.ROYAL_FLUSH;
        if (isStraightFlush(hand)) return HandRank.STRAIGHT_FLUSH;
        if (isFourOfAKind(hand)) return HandRank.FOUR_OF_A_KIND;
        if (isFullHouse(hand)) return HandRank.FULL_HOUSE;
        if (isFlush(hand)) return HandRank.FLUSH;
        if (isStraight(hand)) return HandRank.STRAIGHT;
        if (isThreeOfAKind(hand)) return HandRank.THREE_OF_A_KIND;
        if (isTwoPair(hand)) return HandRank.TWO_PAIR;
        if (isOnePair(hand)) return HandRank.ONE_PAIR;
        return HandRank.HIGH_CARD;
    }

    private boolean isOnePair(List<Card> hand) {
        return getRankCounts(hand).containsValue(2L);
    }

    private boolean isTwoPair(List<Card> hand) {
        return Collections.frequency(getRankCounts(hand).values(), 2L) == 2;
    }

    private boolean isThreeOfAKind(List<Card> hand) {
        return getRankCounts(hand).containsValue(3L);
    }

    private boolean isStraight(List<Card> hand) {
        List<Integer> ranks = hand.stream().map(c -> c.getCardNum().getValue()).sorted().collect(Collectors.toList());
        if (ranks.size() != 5) return false;

        // Ace-low straight (A, 2, 3, 4, 5) -> (1, 2, 3, 4, 13)
        boolean isAceLow = ranks.get(0) == 1 && ranks.get(1) == 2 && ranks.get(2) == 3 && ranks.get(3) == 4 && ranks.get(4) == 13;
        if(isAceLow) return true;

        for (int i = 0; i < ranks.size() - 1; i++) {
            if (ranks.get(i+1) - ranks.get(i) != 1) {
                return false;
            }
        }
        return true;
    }

    private boolean isFlush(List<Card> hand) {
        return hand.stream().map(Card::getPattern).distinct().count() == 1;
    }

    private boolean isFullHouse(List<Card> hand) {
        Map<CardNum, Long> rankCounts = getRankCounts(hand);
        return rankCounts.containsValue(3L) && rankCounts.containsValue(2L);
    }

    private boolean isFourOfAKind(List<Card> hand) {
        return getRankCounts(hand).containsValue(4L);
    }

    private boolean isStraightFlush(List<Card> hand) {
        return isStraight(hand) && isFlush(hand);
    }

    private boolean isRoyalFlush(List<Card> hand) {
        if (!isStraightFlush(hand)) return false;
        List<CardNum> ranks = hand.stream().map(Card::getCardNum).sorted().toList();
        return ranks.get(0) == CardNum.TEN && ranks.get(4) == CardNum.A;
    }

    private Map<CardNum, Long> getRankCounts(List<Card> hand) {
        Map<CardNum, Long> rankCounts = new HashMap<>();
        for (Card card : hand) {
            rankCounts.put(card.getCardNum(), rankCounts.getOrDefault(card.getCardNum(), 0L) + 1);
        }
        return rankCounts;
    }
}
