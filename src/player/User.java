package player;

import cardPack.Card;

import java.util.ArrayList;
import java.util.List;

public class User {
    private List<Card> deck;

    private User(){
        this.deck = new ArrayList<>();
    }

    public static List<User> setPlayers(int players){
        List<User> users = new ArrayList<>();
        for(int i=0;i<players;i++){
            users.add(new User());
        }
        return users;
    }

    public void receiveCard(Card card) {
        this.deck.add(card);
    }

    public List<Card> getDeck() {
        return deck;
    }
}
