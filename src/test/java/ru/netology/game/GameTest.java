package ru.netology.game;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    Player player1 = new Player(123, "Scar666", 86);
    Player player2 = new Player(234, "voxpuibr", 85);
    Player player3 = new Player(456, "Настенька", 90);
    Player player4 = new Player(567, "Gonna Break U", 91);
    Player player5 = new Player(789, "Scar666", 85);

    Game game = new Game();
    List<Player> playerList = new ArrayList<>();

    // проверка регистрации игроков
    @Test
    public void shouldRegisterOnePlayer() { // должен зарегистрировать одного игрока
        game.register(player1);

        Assertions.assertEquals(1, game.playerList.size());
    }

    @Test
    public void shouldRegisterAFewPlayers() { // должен зарегистрировать нескольких игроков
        game.register(player1);
        game.register(player2);

        Assertions.assertEquals(2, game.playerList.size());
    }

    @Test
    public void shouldRegisterRegisteredPlayer() { // должен зарегистрировать зарегистрированного игрока,
        // так как отсутствует ограничение
        game.register(player1);
        game.register(player1);

        Assertions.assertEquals(2, game.playerList.size());
    }

    // проверка поиска по имени
    @Test
    public void shouldFindByName() { // поиск одного из списка
        game.register(player1);
        game.register(player2);
        game.register(player3);
        game.register(player4);
        game.register(player5);

        Assertions.assertEquals(player3, game.findByName("Настенька"));
    }

    @Test
    public void shouldFindFirstOfSameNames() { // поиск первого из одинаковых имён
        game.register(player1);
        game.register(player2);
        game.register(player3);
        game.register(player4);
        game.register(player5);

        Assertions.assertEquals(player1, game.findByName("Scar666"));
    }

    @Test
    public void shouldFindNotUnregisteredName() { // поиск незарегистрированного игрока
        game.register(player1);
        game.register(player2);
        game.register(player3);
        game.register(player4);
        game.register(player5);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.findByName("cedric_k");
        });
    }

    @Test
    public void shouldFindNotWithCaseError() { // поиск с неверным регистром имени
        game.register(player1);
        game.register(player2);
        game.register(player3);
        game.register(player4);
        game.register(player5);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.findByName("scar666");
        });
    }

    // проверка метода соревнования
    @Test
    public void shoulgGive1WithFirstPlayerWins() { // должен победить первый
        game.register(player3);
        game.register(player4);

        Assertions.assertEquals(1, game.round("Gonna Break U", "Настенька"));
    }

    @Test
    public void shoulgGive2WithSecondPlayerWins() { // должен победить второй
        game.register(player1);
        game.register(player2);

        Assertions.assertEquals(2, game.round("voxpuibr", "Scar666"));
    }

    @Test
    public void shoulgGiveZeroWithDraw() { // ничья
        game.register(player2);
        game.register(player5);

        Assertions.assertEquals(0, game.round("voxpuibr", "Scar666"));
    }

    @Test
    public void shoulgGiveExceptionWithUnregisteredFirst() { // ошибка, если первый незарегистрирован
        game.register(player1);
        game.register(player2);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Настенька", "voxpuibr");
        });
    }

    @Test
    public void shoulgGiveExceptionWithUnregisteredSecond() { // ошибка, если второй незарегистрирован
        game.register(player1);
        game.register(player2);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("voxpuibr", "Настенька");
        });
    }

    @Test
    public void shoulgGiveExceptionWithUnregisteredBoth() { // ошибка, если оба незарегистрированы
        game.register(player1);
        game.register(player2);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Gonna Break U", "Настенька");
        });
    }
}