package org.example.factories;

import org.example.model.NoodleDish;

public interface RegionalNoodleFactory {
    NoodleDish createRamen();
    NoodleDish createSpaghetti();
    NoodleDish createChowMein();
}
