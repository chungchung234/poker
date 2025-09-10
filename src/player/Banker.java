package player;

import cardPack.Card;

import java.util.*;

public class Banker {

    private Queue<Card> cardPack;

    private Banker(List<Card> cardPack) {
        this.cardPack = new LinkedList<>(cardPack);
    }

    public static Banker setPlay(){
        List<Card> cardPack = Card.makeCardPack();
        cardPack = shuffleCardPack(cardPack);
        return new Banker(cardPack);
    }

    public static List<Card> shuffleCardPack(List<Card> cardPack){
        Collections.shuffle(cardPack);
        return cardPack;
    }

    public Card dealCard() {
        return cardPack.poll();
    }

    public int getCardPackCount() {
        return cardPack.size();
    }
}
