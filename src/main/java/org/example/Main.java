package org.example;

import org.example.controller.NoodleMachineController;
import org.example.controller.NoodleMachineControllerImpl;
import org.example.factories.ThailandNoodleFactory;
import org.example.machine.NoodleMachineConnector;
import org.example.machine.NoodleMachineV17;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        NoodleMachineV17 machine = NoodleMachineConnector.getInstance();
        NoodleMachineController controller =
                new NoodleMachineControllerImpl(new ThailandNoodleFactory(), machine);

        String[] order = {"ramen", "spaghetti", "chowmein"};
        controller.processOrder(order);
    }
}