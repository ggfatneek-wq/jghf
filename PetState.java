package virtualpet;

enum Care {
    FEED, PLAY, WATER
}

enum PetState {
    AWAKE {
        @Override
        void handle(Pet pet, Care action) {
            pet.applyCare(action);
        }

        @Override
        PetState next() {
            return SLEEPING;
        }
    },

    SLEEPING {
        @Override
        void handle(Pet pet, Care action) {
            System.out.println(pet.name + " is asleep. Wake your pet first.");
        }

        @Override
        PetState next() {
            return AWAKE;
        }
    };

    abstract void handle(Pet pet, Care action);

    abstract PetState next();
}
