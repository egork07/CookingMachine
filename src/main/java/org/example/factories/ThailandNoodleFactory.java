package org.example.factories;

import org.example.model.NoodleDish;

public class ThailandNoodleFactory implements RegionalNoodleFactory {
    @Override
    public NoodleDish createRamen() {
        return new NoodleDish.Builder()
                .noodleMass(110)
                .waterVolume(350)
                .brothVolume(220)
                .vegetableMass(80)
                .build();
    }

    @Override
    public NoodleDish createSpaghetti() {
        return new NoodleDish.Builder()
                .noodleMass(120)
                .waterVolume(150)
                .brothVolume(70)
                .vegetableMass(50)
                .build();
    }

    @Override
    public NoodleDish createChowMein() {
        return new NoodleDish.Builder()
                .noodleMass(140)
                .waterVolume(120)
                .brothVolume(80)
                .vegetableMass(70)
                .build();
    }
}
