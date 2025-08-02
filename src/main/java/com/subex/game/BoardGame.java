package com.subex.game;

import com.subex.game.move.Move;
import com.subex.game.player.Player;

import java.util.*;

public abstract class BoardGame {
    protected Queue<Player> players;
    private boolean isGameOver;
    protected final Stack<Move> undoStack, redoStack;

    public BoardGame() {
        isGameOver = false;
        undoStack = new Stack<>();
        redoStack = new Stack<>();
        players = new ArrayDeque<>();
    }

    public abstract void initializeGame();
    public abstract void startGame();

    public Move undoLastMove() {
        Move lastMove = undoStack.pop();
        redoStack.push(lastMove);
        return lastMove;
    }

    public Move redoLastMove() {
        Move lastMove = redoStack.pop();
        undoStack.push(lastMove);
        return lastMove;
    }

    public void trackMove(Move move) {
        undoStack.push(move);
    }

    public Collection<Player> getPlayers() {
        return Collections.unmodifiableCollection(players);
    }

    public void removePlayer(Player player) {
        players.remove(player);
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public void setGameOver(boolean gameOver) {
        isGameOver = gameOver;
    }

    public Player switchPlayer() {
        Player player = players.poll();
        players.add(player);
        return player;
    }

    public Player getCurPlayer() {
        return players.peek();
    }
}
