package Ducks;

import Ducks.behaviours.flying.FlyNoWay;
import Ducks.behaviours.quacking.MuteQuack;

public class WoodenDuck extends Duck {

    public WoodenDuck() {
        flyBehaviour = new FlyNoWay();
        quackBehaviour = new MuteQuack();
    }

    @Override
    public void display() {
        System.out.println("Wooden Duck Display");
    }
}
