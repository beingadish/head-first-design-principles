package Ducks;

import Ducks.behaviours.flying.FlyWithWings;
import Ducks.behaviours.quacking.Quack;

public class RedheadDuck extends Duck {

    public RedheadDuck() {
        flyBehaviour = new FlyWithWings();
        quackBehaviour = new Quack();
    }

    @Override
    public void display() {
        System.out.println("redhead-duck Display method implementation");
    }
}
