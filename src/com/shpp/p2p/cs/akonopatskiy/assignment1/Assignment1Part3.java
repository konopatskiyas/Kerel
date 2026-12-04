package com.shpp.p2p.cs.akonopatskiy.assignment1;

public class Assignment1Part3 extends MyKarel {

    /**
     *
     * Рухатись вперед якщо нема перешкоди. Якщо є перешкода визначити напрям руху і повернути на північ.
     */
    private void walk() throws Exception {
        if (frontIsClear()) {
            move();
        } else if (facingEast()) {
            turnLeftOnNorth();
        } else if (facingWest()) {
            turnRightOnNorth();
        }
    }

    /**
     *
     * Повернути Карела на північ через ліве плече зробити крок і повернути на захід
     */
    private void turnLeftOnNorth() throws Exception {
        turnLeft();
        if (frontIsClear()) {
            move();
            turnLeft();
        }
    }

    /**
     *
     * Повернути Карела на північ через праве плече зробити крок і повернути на схід
     */
    private void turnRightOnNorth() throws Exception {
        turnRight();
        if (frontIsClear()) {
            move();
            turnRight();
        }
    }

    public void run() throws Exception {
        putBeeper();                      // південно-західний кут завжди з біпером
        while (notFacingNorth()) {        // Карел на північ = далі йти нікуди
            walk();                       // клітинка без біпера
            if (notFacingNorth()) {
                walk();                   // клітинка з біпером
                if (notFacingNorth()) {   // кладемо, лише якщо крок справді відбувся
                    putBeeper();
                }
            }
        }
    }
}
