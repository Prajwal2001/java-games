package com.subex.game.objects.snakenladder;

public class Snake {
    private final int startPos, endPos;

    public Snake(int startPos, int endPos) {
        this.startPos = startPos;
        this.endPos = endPos;
    }

    public int getStartPos() {
        return startPos;
    }

    public int getEndPos() {
        return endPos;
    }
}
