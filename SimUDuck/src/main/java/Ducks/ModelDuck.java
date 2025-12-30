package Ducks;

import Ducks.behaviours.flying.FlyNoWay;
import Ducks.behaviours.quacking.Quack;

public class ModelDuck extends Duck {

    public ModelDuck() {
        flyBehaviour = new FlyNoWay();
        quackBehaviour = new Quack();
    }

    @Override
    public void display() {
        System.out.println("Model Duck Display");
    }
}
