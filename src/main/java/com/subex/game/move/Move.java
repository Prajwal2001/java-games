package com.subex.game.move;

import com.subex.game.player.Player;
import com.subex.game.position.Position;

import java.util.Objects;

public abstract class Move {
    protected final Player player;
    protected final Position prevPosition;

    public Move(Player player, Position position) {
        this.player = player;
        this.prevPosition = position;
    }

    public Player getPlayer() {
        return player;
    }

    public Position getPrevPosition() {
        return prevPosition;
    }

    @Override
    public String toString() {
        return "Move{" +
                "player=" + player +
                ", position=" + prevPosition +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Move)) return false;
        Move move = (Move) o;
        return Objects.equals(player, move.player) && Objects.equals(prevPosition, move.prevPosition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(player, prevPosition);
    }
}
