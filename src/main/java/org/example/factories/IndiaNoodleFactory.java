package org.example.factories;

import org.example.model.NoodleDish;

public class IndiaNoodleFactory implements RegionalNoodleFactory {
    @Override
    public NoodleDish createRamen() {
        return new NoodleDish.Builder()
                .noodleMass(120)
                .waterVolume(300)
                .brothVolume(150)
                .vegetableMass(70)
                .build();
    }

    @Override
    public NoodleDish createSpaghetti() {
        return new NoodleDish.Builder()
                .noodleMass(140)
                .waterVolume(120)
                .brothVolume(60)
                .vegetableMass(60)
                .build();
    }

    @Override
    public NoodleDish createChowMein() {
        return new NoodleDish.Builder()
                .noodleMass(130)
                .waterVolume(100)
                .brothVolume(70)
                .vegetableMass(40)
                .build();
    }
}
