package com.codearena.util;

/**
 * XP rewards and rank titles.
 * Ranks: Novice < 500 <= Apprentice < 1500 <= Warrior < 3500 <= Elite
 *        < 7000 <= Champion < 12000 <= Legend.
 */
public final class XPCalculator {

    private XPCalculator() {
    }

    public static int forSolvingProblem(String difficulty) {
        if (difficulty == null) {
            return 0;
        }

        return switch (difficulty.trim().toUpperCase()) {
            case "EASY" -> 10;
            case "MEDIUM" -> 25;
            case "HARD" -> 50;
            default -> 0;
        };
    }

    public static String getRankTitle(int xp) {
        if (xp >= 12000) {
            return "Legend";
        }
        if (xp >= 7000) {
            return "Champion";
        }
        if (xp >= 3500) {
            return "Elite";
        }
        if (xp >= 1500) {
            return "Warrior";
        }
        if (xp >= 500) {
            return "Apprentice";
        }
        return "Novice";
    }

    public static int forWinningBattle() {
        return 75;
    }

    public static int forDailyStreak() {
        return 20;
    }

    public static int nextRankThreshold(int xp) {
        if (xp < 500) {
            return 500;
        }
        if (xp < 1500) {
            return 1500;
        }
        if (xp < 3500) {
            return 3500;
        }
        if (xp < 7000) {
            return 7000;
        }
        if (xp < 12000) {
            return 12000;
        }
        // Already Legend: there is no higher rank, so the threshold is the current XP.
        return xp;
    }
}
