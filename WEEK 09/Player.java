public class Player {
    private String name;
    private Dice[] dice;
    private int total;

    public Player(String name, int count, int sides) {
        this.name = name;
        this.dice = new Dice[count];
        this.total = 0;
        for (int i = 0; i < count; i++) {
            this.dice[i] = new Dice(sides);
        }
    }
    public void roll() {
        this.total = 0;
        for (int i = 0; i < dice.length; i++) {
            this.total += dice[i].roll();
        }
    }
    public int getTotal() {
        return total;
    }
   public void rollAgain(int index) {
    total = total + dice[index].roll();
    }
}