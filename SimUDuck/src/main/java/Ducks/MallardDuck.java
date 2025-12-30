package Ducks;

import Ducks.behaviours.flying.FlyWithWings;
import Ducks.behaviours.quacking.Quack;

public class MallardDuck extends Duck {

    public MallardDuck() {
        flyBehaviour = new FlyWithWings();
        quackBehaviour = new Quack();
    }

    @Override
    public void display() {
        System.out.println("mallard-duck display method implementation");
    }
}
