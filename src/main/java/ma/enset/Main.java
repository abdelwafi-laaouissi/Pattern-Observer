package ma.enset;

import obs.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ObservableImpl observable = new ObservableImpl();
        Observer o1 = new ObserverImpl1();
        Observer o2 = new ObserverImpl2();
        observable.subscribe(o1);
        observable.setState(44);
        observable.setState(30);
        observable.subscribe(o2);
        observable.setState(45);
        observable.setState(60);
        observable.unsubscribe(o1);

        observable.subscribe(newSate -> {
            System.out.println("      #");
            System.out.println("    ####");
            System.out.println("  #########");
            System.out.println("#############");
        });
        observable.subscribe(new Observer() {
            @Override
            public void update(Observable o) {
                System.out.println("|||||||||||||||||");
                System.out.println("#############");
                System.out.println("  #########");
                System.out.println("    ####");
                System.out.println("      #");
            }
        });
        observable.setState(100);

    }
}