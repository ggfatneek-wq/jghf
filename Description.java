package virtualpet;

interface Description {
    String describe();
}

class Clothing implements Description {
    private final Description previous;
    private final String item;

    Clothing(Description previous, String item) {
        this.previous = previous;
        this.item = item;
    }

    @Override
    public String describe() {
        return previous.describe() + " + " + item;
    }
}
