package Ducks;

import Ducks.behaviours.flying.FlyNoWay;
import Ducks.behaviours.quacking.MuteQuack;
import Ducks.behaviours.quacking.SqueakQuack;

public class RubberDuck extends Duck {

    public RubberDuck() {
        quackBehaviour = new SqueakQuack();
        flyBehaviour = new FlyNoWay();
    }

    @Override
    public void display() {
        System.out.println("Rubber Duck Display");
    }
}
