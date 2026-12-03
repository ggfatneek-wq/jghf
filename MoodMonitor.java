
package virtualpet;

interface StatObserver {
    void update(int hunger, int thirst, int energy);
}

class MoodMonitor implements StatObserver {
    private boolean hungry;
    private boolean thirsty;
    private boolean tired;

    @Override
    public void update(int hunger, int thirst, int energy) {
        if (hunger >= 80 && !hungry) {
            System.out.println("ALERT: Your pet needs food!");
        }

        if (thirst >= 80 && !thirsty) {
            System.out.println("ALERT: Your pet needs water!");
        }

        if (energy <= 20 && !tired) {
            System.out.println("ALERT: Your pet needs sleep!");
        }

        hungry = hunger >= 80;
        thirsty = thirst >= 80;
        tired = energy <= 20;
    }
}
