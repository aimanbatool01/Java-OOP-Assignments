                    //HANDOUT
public class Main {
    public static void main(String[] args) {
        Player player = new Player("Sara", 2, 6);

        player.roll();                         
        System.out.println("Initial total: " + player.getTotal());
        player.rollAgain(1);
        System.out.println("New total    : " + player.getTotal());
    }
}