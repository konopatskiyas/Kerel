package com.shpp.p2p.cs.akonopatskiy.assignment1;

public class Assignment1Part1 extends MyKarel {

    /**
     * Цей метод направляє Карела на північ до стелі щоб побудувати колону та розвертається
     */
    private void goToTheWall() throws Exception {
        loockOnNorth();
        while (frontIsClear()) {
            move();
        }
        turnAround();
    }

    /**
     * Цей метод будує опору (колону) і по закінченню повертається на схід
     */
    private void build() throws Exception {
        while (frontIsClear()){
            if (noBeepersPresent()) putBeeper();
            else move();
        }
        if (noBeepersPresent()) putBeeper();
        loockOnEast();

    }
    @Override
    public void run() throws Exception {

        while (loockOnEast() && frontIsClear()){
            goToTheWall();
            build();
            for (int i = 0; i < 4; i++){
                move();
            }
        }
        goToTheWall();
        build();

        /**
         * Наступні три кроки повертають Карела на місце старту і розвертає його
         *  в тому напрямку що і на початку
         */
        loockOnWest();
        while (frontIsClear()){
            move();
        }
        turnAround();

    }
}
