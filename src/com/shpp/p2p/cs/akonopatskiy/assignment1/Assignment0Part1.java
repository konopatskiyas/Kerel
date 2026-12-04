package com.shpp.p2p.cs.akonopatskiy.assignment1;

import com.shpp.karel.KarelTheRobot;

public class Assignment0Part1 extends KarelTheRobot {

    // Праворуч
    public void turnRight() throws Exception {
        turnLeft();
        turnLeft();
        turnLeft();
    }

    // Назад
    public void turnArround() throws Exception {
        turnLeft();
        turnLeft();
    }

    public void goToThePapper() throws Exception {
        while (noBeepersPresent()) {
            if (leftIsBlocked() && frontIsClear()) {
                move();
            } else if (frontIsBlocked()) {
                turnRight();
                move();
            } else if (leftIsClear()) {
                turnLeft();
                move();
            }
        }
    }

    public void pickNewspaper() throws Exception {
        while (beepersPresent()) {
            pickBeeper();
        }
    }

    public void goBack() throws Exception {

        if (notFacingWest()) {
            while (notFacingWest()) {
                turnLeft();
            }
            while (frontIsClear()) {
                move();
            }
        } else {
            while (frontIsClear()) {
                move();
            }
        }
        turnRight();
        while (frontIsClear()) {
            move();
        }
        turnRight();
    }

    public void run() throws Exception {
        goToThePapper();
        pickNewspaper();
        //turnArround();
        goBack();

    }

}
