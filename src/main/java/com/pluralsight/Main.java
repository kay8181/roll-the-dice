package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Dice dice = new Dice();

        int roll1;
        int roll2;
        int twoCounter = 0;
        int fourCounter = 0;
        int sixCounter = 0;
        int sevenCounter = 0;
        int result;

        for(int r = 1; r <= 100; r++ ) {
            roll1 = dice.roll();
            roll2 = dice.roll();

            result = roll1 + roll2;
            switch(result) {
                case 2:
                    twoCounter++;
                case 4:
                    fourCounter++;
                case 6:
                    sixCounter++;
                case 7:
                    sevenCounter++;

            }
            System.out.println("Roll " + r + ":" + roll1 + "-" + roll2 + " Sum: " + result);
        }
        System.out.println("Twos rolled:" + twoCounter);
        System.out.println("Fours rolled:" + fourCounter);
        System.out.println("Sixes rolled:" + sixCounter);
        System.out.println("Sevens rolled:" + sevenCounter);

    }
}