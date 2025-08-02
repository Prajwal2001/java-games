package com.subex;

import com.subex.game.BoardGame;
import com.subex.game.snakenladder.SnakeNLadderGame;

public class Main {
    public static void main(String[] args) {
        BoardGame boardGame = new SnakeNLadderGame();
        boardGame.initializeGame();
        boardGame.startGame();
    }
}