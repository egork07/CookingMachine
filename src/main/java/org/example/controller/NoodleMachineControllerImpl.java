package org.example.controller;

import org.example.factories.RegionalNoodleFactory;
import org.example.machine.NoodleMachineV17;
import org.example.model.NoodleDish;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NoodleMachineControllerImpl implements NoodleMachineController {

    private static final Logger logger = LoggerFactory.getLogger(NoodleMachineControllerImpl.class);
    private final RegionalNoodleFactory factory;
    private final NoodleMachineV17 machine;

    public NoodleMachineControllerImpl(RegionalNoodleFactory factory, NoodleMachineV17 machine) {
        this.factory = factory;
        this.machine = machine;
    }

    @Override
    public void processOrder(String[] orders) {
        if (orders == null || orders.length == 0) {
            logger.warn("No order found.");
            return;
        }

        for (String dish : orders) {
            NoodleDish noodleDish = switch (dish.toLowerCase()) {
                case "ramen" -> factory.createRamen();
                case "spaghetti" -> factory.createSpaghetti();
                case "chowmein" -> factory.createChowMein();
                default -> {
                    logger.error("Unknown dish type: " + dish);
                    yield null;
                }
            };

            if (noodleDish != null) {
                String command = noodleDish.toCommand();
                logger.info("Processing order '" + dish + "': " + command);
                machine.send(command);
            }
        }
    }
}
