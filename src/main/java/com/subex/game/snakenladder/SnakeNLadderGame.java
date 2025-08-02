package com.subex.game.snakenladder;

import com.subex.cli.input.CommandLineInput;
import com.subex.cli.log.Log;
import com.subex.game.BoardGame;
import com.subex.game.move.Move;
import com.subex.game.move.snakenladder.SnakeNLadderMove;
import com.subex.game.objects.Dice;
import com.subex.game.objects.snakenladder.Ladder;
import com.subex.game.objects.snakenladder.Snake;
import com.subex.game.player.Player;
import com.subex.game.player.snakenladder.SnakeNLadderPlayer;
import com.subex.game.position.snakenladder.SnakeNLadderPosition;

import java.util.*;

public class SnakeNLadderGame extends BoardGame {
    private final int BOARD_SIZE = 100;
    private final SnakeNLadderPosition finalPosition = new SnakeNLadderPosition(BOARD_SIZE);
    private final List<Ladder> ladders = new ArrayList<>();
    private final List<Snake> snakes = new ArrayList<>();

    @Override
    public void initializeGame() {
//        loadLadders();

        loadSnakes();

        Log.println("Number of snakes: " + snakes.size() + ", ladders: " + ladders.size());

        boolean displayOptions = true;
        while (displayOptions) {
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    getPlayerDetails();
                    break;
                case 2:
                    if (players.size() > 1) {
                        displayOptions = false;
                    } else {
                        Log.println("A minimum of 2 players are required");
                    }
                    break;
                default:
                    Log.println("Chose invalid option");
            }

            if (players.size() == 6) {
                displayOptions = false;
                Log.println("Maximum player count achieved");
            }
        }
    }

    private void loadSnakes() {
        snakes.add(new Snake(12, 1));
        snakes.add(new Snake(22, 6));
        snakes.add(new Snake(30, 10));
        snakes.add(new Snake(39, 15));
        snakes.add(new Snake(48, 29));
        snakes.add(new Snake(58, 31));
        snakes.add(new Snake(67, 31));
        snakes.add(new Snake(76, 45));
        snakes.add(new Snake(83, 28));
        snakes.add(new Snake(86, 55));
        snakes.add(new Snake(96, 71));
    }

    private void loadLadders() {
        ladders.add(new Ladder(10, 20));
        ladders.add(new Ladder(19, 25));
        ladders.add(new Ladder(35, 42));
        ladders.add(new Ladder(58, 69));
        ladders.add(new Ladder(85, 99));
    }

    private int getUserChoice() {
        Log.println("Choose one of the options: ");
        Log.println("1. Enter player " + (players.size() + 1) + " details");
        Log.println("2. Start game");
        Log.print("Please enter the choice: ");
        return CommandLineInput.getInteger();
    }

    private void getPlayerDetails() {
        Log.print("Enter " + (players.size() + 1) + " name: ");
        String name = CommandLineInput.getString();
        Player player = new SnakeNLadderPlayer(name);
        players.add(player);
    }

    @Override
    public void startGame() {
        while (!isGameOver()) {
            sleep();
            SnakeNLadderPlayer curPlayer = (SnakeNLadderPlayer) switchPlayer();
            int diceNumber = Dice.roll();
            SnakeNLadderPosition newPosition = new SnakeNLadderPosition(curPlayer.getCurPosition().getPosition() + diceNumber);
            Move move = new SnakeNLadderMove(curPlayer, curPlayer.getCurPosition());
            trackMove(move);
            Log.println("Player " + curPlayer + ", got " + diceNumber + " from dice roll, total moves: " + undoStack.size());
            if (isValidMove(curPlayer, newPosition)) {
                makeMove(curPlayer, newPosition);
                if (winCheck(curPlayer)) {
                    removePlayer(curPlayer);
                    Log.println("Player " + curPlayer.getName() + " won");
                    sleep();
                    if (players.isEmpty()) {
                        setGameOver(true);
                    }
                }
            }
        }
        final Map<String, Integer> playersMovesCntMap = new HashMap<>();
        undoStack
                .forEach(move -> {
                    String name = move.getPlayer().getName();
                    playersMovesCntMap.compute(name, (k, cnt) -> (cnt == null ? 0 : cnt) + 1);
                });
        Log.println("Stats: " + playersMovesCntMap + ", total number of moves: " + undoStack.size());
    }

    private void sleep() {
        try {
            Thread.sleep(350);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean isValidMove(SnakeNLadderPlayer player, SnakeNLadderPosition newPosition) {
        boolean isWithinBoundary = finalPosition.compareTo(newPosition) >= 0;
        boolean isValidNewPosition = newPosition.compareTo(player.getCurPosition()) > 0;
        return isWithinBoundary && isValidNewPosition;
    }

    private void makeMove(SnakeNLadderPlayer player, SnakeNLadderPosition position) {
        Optional<Snake> optionalSnake = snakes.stream().filter(s -> s.getStartPos() == position.getPosition()).findFirst();
        optionalSnake.ifPresent(snake -> {
            Log.println("Player " + player.getName() + " bitten by snake at " + snake.getStartPos() + " and reached " + snake.getEndPos());
            position.setPosition(snake.getEndPos());
        });

        Optional<Ladder> optionalLadder = ladders.stream().filter(l -> l.getStartPos() == position.getPosition()).findFirst();
        optionalLadder.ifPresent(ladder -> {
            Log.println("Player " + player.getName() + " climbed ladder at " + ladder.getStartPos() + " and reached " + ladder.getEndPos());
            position.setPosition(ladder.getEndPos());
        });

        player.setCurPosition(position);
    }

    private boolean winCheck(SnakeNLadderPlayer player) {
        return player.getCurPosition().equals(finalPosition);
    }
}
