package com.subex.game.player.snakenladder;

import com.subex.game.player.Player;
import com.subex.game.position.Position;
import com.subex.game.position.snakenladder.SnakeNLadderPosition;

import java.util.Objects;

public class SnakeNLadderPlayer extends Player {
    private Position curPosition;

    public SnakeNLadderPlayer(String name) {
        super(name);
        this.curPosition = new SnakeNLadderPosition(0);
    }

    public SnakeNLadderPosition getCurPosition() {
        return (SnakeNLadderPosition) curPosition;
    }

    public void setCurPosition(Position curPosition) {
        this.curPosition = (SnakeNLadderPosition) curPosition;
    }

    @Override
    public String toString() {
        return "SnakeNLadderPlayer{" +
                "name='" + name + '\'' +
                ", curPosition=" + curPosition +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SnakeNLadderPlayer)) return false;
        SnakeNLadderPlayer that = (SnakeNLadderPlayer) o;
        return Objects.equals(curPosition, that.curPosition);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(curPosition);
    }
}
