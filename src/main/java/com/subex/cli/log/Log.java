package com.subex.cli.log;

import java.io.PrintStream;

public class Log {
    private static final PrintStream LOG = System.out;

    public static void println(String msg) {
        LOG.println(msg);
    }

    public static void print(String msg) {
        LOG.print(msg);
    }
}
