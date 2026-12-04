package com.shpp.p2p.cs.akonopatskiy.assignment1;

public class Assignment1Part2 extends MyKarel{

    // Ідти до стіни.
    private void goToWall() throws Exception {
        while (frontIsClear()){
            move();
        }
    }

    // Ідти поки нема біпера.
    private void moveToNextBeeper() throws Exception {
        while (noBeepersPresent()){
            move();
        }
    }

    @Override
    public void run() throws Exception {

        /**
         * Якщо світ 1 клітинка - покласти біпер. Це і буде половина! Інакше - шукати центр.
         */
        if (frontIsBlocked()){
            putBeeper();
        } else {
            /**
             * Кладемо біпер в першу клітинку та крокуємо до стіни де кладемо ще один біпер
             * розвертаємось та робимо крок в напрямку центра
             */
            putBeeper();
            goToWall();
            putBeeper();
            turnAround();
            move();

            /**
             * Крокуємо від біпера до біпера зсуваючи їх на зустріч один одному доки вони не будуть поруч.
             * Для не парного світу - залишиться 1 біпер по середині.
             * Для парного один біпер біля середини.
             */
            while (noBeepersPresent() && frontIsClear()) {
                moveToNextBeeper();
                pickBeeper();
                turnAround();
                move();
                putBeeper();
                move();
            }
            if (beepersPresent()) pickBeeper();
        }


    }
}
