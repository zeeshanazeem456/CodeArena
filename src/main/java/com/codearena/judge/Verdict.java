package com.codearena.judge;

public enum Verdict {
    AC,
    WA,
    TLE,
    CE,
    RE,
    MLE;

    /**
     * Severity used to pick the overall verdict: the highest value across all
     * test cases wins, so one CE or RE outranks any number of WAs.
     */
    public int priority() {
        return switch (this) {
            case CE -> 5;
            case RE -> 4;
            case TLE -> 3;
            case WA -> 2;
            case MLE -> 1;
            case AC -> 0;
        };
    }

    public String getDisplayName() {
        return switch (this) {
            case AC -> "Accepted";
            case WA -> "Wrong Answer";
            case TLE -> "Time Limit Exceeded";
            case CE -> "Compilation Error";
            case RE -> "Runtime Error";
            case MLE -> "Memory Limit Exceeded";
        };
    }

    public String getColor() {
        return switch (this) {
            case AC -> "#3FB950";
            case WA -> "#F85149";
            case TLE -> "#D29922";
            case CE -> "#BC8CFF";
            case RE -> "#FF6B6B";
            case MLE -> "#D29922";
        };
    }

    // A compile error means no test case can run, so judging stops right away.
    public boolean isTerminal() {
        return this == CE;
    }
}
