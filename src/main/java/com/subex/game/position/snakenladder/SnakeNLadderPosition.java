package com.subex.game.position.snakenladder;

import com.subex.game.position.Position;

import java.util.Objects;

public class SnakeNLadderPosition extends Position {
    private int position;

    public SnakeNLadderPosition(int position) {
        this.position = position;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "SnakeNLadderPosition{" +
                "position=" + position +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SnakeNLadderPosition)) return false;
        SnakeNLadderPosition that = (SnakeNLadderPosition) o;
        return position == that.position;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(position);
    }

    @Override
    public int compareTo(Position o) {
        SnakeNLadderPosition o1 = (SnakeNLadderPosition) o;
        return this.getPosition() - o1.getPosition();
    }
}
