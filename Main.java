
package circlegame;


public class Main {

   
    public static void main(String[] args) {
        int[] initialPlayers = {2, -1, 3, 1, -2};
        CircleGame game = new CircleGame(initialPlayers);

        System.out.println("Initial circle size: " + game.size());
        System.out.println("Starting player value: " + game.current());
        
        game.insertAfter(4);
        System.out.print("Players in circle after insertion: ");
        for (int val : game.toArray()) {
            System.out.print(val + " ");
        }
        System.out.println();
        
        int[] eliminationOrder = game.eliminateAll();
        System.out.print("Elimination order: ");
        for (int val : eliminationOrder) {
            System.out.print(val + " ");
        }
        System.out.println();
        System.out.println("Is circle empty now? " + game.isEmpty());
    }
    
}
