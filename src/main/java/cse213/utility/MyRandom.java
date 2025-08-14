package cse213.utility;

import java.util.Random;

public class MyRandom extends Random {

    public MyRandom(){
        super();
    }

    public int nextInt(int lower, int upper){

        return  +lower + nextInt(upper-lower);
    }
}
