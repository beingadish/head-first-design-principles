import Ducks.*;
import Ducks.behaviours.flying.FlyRocketPowered;

public class SimUDuck {
    public static void main(String[] args) {


        Duck rubberDuck = new RubberDuck();
        rubberDuck.display();
        rubberDuck.performFly();
        rubberDuck.performQuack();

        Duck woodenDuck = new WoodenDuck();
        woodenDuck.display();
        woodenDuck.performFly();
        woodenDuck.performQuack();

        Duck mallardDuck = new MallardDuck();
        mallardDuck.display();
        mallardDuck.performFly();
        mallardDuck.performQuack();
        mallardDuck.swim();


        Duck modelDuck = new ModelDuck();
        modelDuck.display();
        modelDuck.performFly();
        // Giving Model Duck superpowers
        modelDuck.setFlyBehaviour(new FlyRocketPowered());
        // now try flying again
        modelDuck.performFly();
    }
}
