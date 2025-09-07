package org.example;

public class GroceryCounter {
    private int counter;
    private int timesOverflow;
    private int maxCounter;

    public GroceryCounter(int i, int x){
        maxCounter = 9999;
        if(i >= 0){
            maxCounter = i;
        }
        if(x >= 0 && x <= maxCounter){
            counter = x;
        }
    }

    public GroceryCounter() {
        maxCounter = 9999;
    }
    public void tens(){
        counter = counter + 1000;
        // check for overflow
        if(counter > maxCounter){
            timesOverflow++;
            counter = counter - 10000;
        }
    }
    public void ones(){
        counter = counter + 100;
        // check for overflow
        if(counter > maxCounter){
            timesOverflow++;
            counter = counter - 10000;
        }
    }
    public void tenths(){
        counter = counter + 10;
        // check for overflow
        if(counter > maxCounter){
            timesOverflow++;
            counter = counter - 10000;
        }
    }
    public void hundreths(){
        counter++;
        // check for overflow
        if(counter > maxCounter){
            timesOverflow++;
            counter = counter - 10000;
        }

    }

    public String total(){
        // shows the current monetary amount in a nicely formatted fashion. For example, displays 1234 as $12.34
        return String.format("$%.2f", (counter/100.0));
    }
    public int overflows(){
        // returns the number  of times a user has overflowed the counter
        return timesOverflow;

    }
    public void clear(){
        counter = 0;
        timesOverflow = 0;
    }

}
