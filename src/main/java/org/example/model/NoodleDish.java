package org.example.model;

public class NoodleDish {
    private final int noodleMass;
    private final int waterVolume;
    private final int brothVolume;
    private final int vegetableMass;

    public NoodleDish(Builder builder) {
        this.noodleMass = builder.noodleMass;
        this.waterVolume = builder.waterVolume;
        this.brothVolume = builder.brothVolume;
        this.vegetableMass = builder.vegetableMass;
    }

    public String toCommand() {
        return String.format("%dg %dml %dml %dg", noodleMass, waterVolume, brothVolume, vegetableMass);
    }

    public static class Builder {
        private int noodleMass;
        private int waterVolume;
        private int brothVolume;
        private int vegetableMass;

        public Builder noodleMass(int mass) {
            this.noodleMass = mass;
            return this;
        }

        public Builder waterVolume(int vol) {
            this.waterVolume = vol;
            return this;
        }

        public Builder brothVolume(int vol) {
            this.brothVolume = vol;
            return this;
        }

        public Builder vegetableMass(int mass) {
            this.vegetableMass = mass;
            return this;
        }

        public NoodleDish build() {
            return new NoodleDish(this);
        }
    }
}
