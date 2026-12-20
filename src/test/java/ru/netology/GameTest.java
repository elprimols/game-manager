package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    Game game = new Game();

    Player player1 = new Player(1, "Alexander", 150);
    Player player2 = new Player(2, "Maxim", 100);
    Player player3 = new Player(3, "Dmitry", 150);

    @Test
    void shouldWinFirstPlayer() {
        game.register(player1);
        game.register(player2);

        int expected = 1;
        int actual = game.round("Alexander", "Maxim");

        assertEquals(expected, actual);
    }

    @Test
    void shouldWinSecondPlayer() {
        game.register(player1);
        game.register(player2);

        int expected = 2;
        int actual = game.round("Maxim", "Alexander");

        assertEquals(expected, actual);
    }

    @Test
    void shouldBeDraw() {
        game.register(player1);
        game.register(player3);

        int expected = 0;
        int actual = game.round("Alexander", "Dmitry");

        assertEquals(expected, actual);
    }

    @Test
    void shouldThrowExceptionWhenFirstPlayerNotRegistered() {
        game.register(player2);

        assertThrows(NotRegisteredException.class,
                () -> game.round("Alexander", "Maxim"));
    }

    @Test
    void shouldThrowExceptionWhenSecondPlayerNotRegistered() {
        game.register(player1);

        assertThrows(NotRegisteredException.class,
                () -> game.round("Alexander", "Maxim"));
    }

    @Test
    void shouldThrowExceptionWhenBothPlayersNotRegistered() {
        game.register(player3);

        assertThrows(NotRegisteredException.class,
                () -> game.round("Alexander", "Maxim"));
    }

    @Test
    void shouldThrowExceptionWhenNoPlayersRegistered() {
        assertThrows(NotRegisteredException.class,
                () -> game.round("Alexander", "Maxim"));
    }

    @Test
    void shouldGetPlayerFields() {
        assertEquals(1, player1.getId());
        assertEquals("Alexander", player1.getName());
        assertEquals(150, player1.getStrength());
    }
}