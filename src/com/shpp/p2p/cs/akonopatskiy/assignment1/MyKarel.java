package com.shpp.p2p.cs.akonopatskiy.assignment1;

import com.shpp.karel.KarelTheRobot;

public class MyKarel extends KarelTheRobot{
    /**
     * Метод для розвороту Карела
     */
    public void turnAround() throws Exception {
        for (int i = 0; i < 2; i++){
            turnLeft();
        }
    }

    /**
     *  Метод для повороту праворуч
     */
    public void turnRight() throws Exception {
        for (int i = 0; i < 3; i++){
            turnLeft();
        }
    }

    // Поаертаємо Карела на схід
    public boolean loockOnEast () throws Exception {
            while (notFacingEast()){
                turnLeft();
            }
            return true;
    }

    // Поаертаємо Карела на захід
    public boolean loockOnWest () throws Exception {
        while (notFacingWest()){
            turnLeft();
        }
        return true;
    }

    // Поаертаємо Карела на північ
    public boolean loockOnNorth () throws Exception {
        while (notFacingNorth()){
            turnLeft();
        }
        return true;
    }

    // Поаертаємо Карела на південь
    public boolean loockOnSouth () throws Exception {
        while (notFacingSouth()){
            turnLeft();
        }
        return true;
    }


}
