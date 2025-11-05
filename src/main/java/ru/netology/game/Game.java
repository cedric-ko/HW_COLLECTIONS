package ru.netology.game;

import java.util.ArrayList;
import java.util.List;

public class Game {

    List<Player> playerList = new ArrayList<>();


    public void register(Player player) {
        playerList.add(player);
    }

    public Player findByName(String name) {
        for (Player player : playerList) {
            if (player.getName().equals(name)) {
                return player;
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
