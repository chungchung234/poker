package cardPack;

import java.util.ArrayList;
import java.util.List;

public class Card {
    private final CardNum cardNum;
    private final Pattern pattern;

    private Card(CardNum cardNum, Pattern pattern) {
        this.cardNum = cardNum;
        this.pattern = pattern;
    }

    public static List<Card> makeCardPack() {
        List<Card> cardPack = new ArrayList<>();
        for(Pattern p : Pattern.values()){
            for (CardNum n : CardNum.values()){
                cardPack.add(new Card(n,p));
            }
        }
        return cardPack;
    }

    public Pattern getPattern() {
        return pattern;
    }

    public CardNum getCardNum() {
        return cardNum;
    }
}
