package ru.netology.game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Game {

    HashMap<String, Player> players = new HashMap();


    public void register(Player player) {
        players.put(player.getName(), player);
    }

    public Player findByName(String name) {
        for (String key : players.keySet()) {
            if (key == name) {
                return players.get(key);
            }
        }
        throw new NotRegisteredException(
                "Игрок с именем " + name + " не зарегистрирован!"
        );
    }

    public int round(String playerName1, String playerName2) {
        Player player1 = findByName(playerName1);
        Player player2 = findByName(playerName2);

        if (player1.getStrength() > player2.getStrength()) {
            return 1;
        }
        if (player1.getStrength() < player2.getStrength()) {
            return 2;
        }
        return 0;
    }
}
