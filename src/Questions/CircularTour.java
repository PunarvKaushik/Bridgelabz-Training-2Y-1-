package Questions;
import java.util.*;
public class CircularTour {

        public static int findStartingPump(int[] petrol, int[] distance) {
            if (petrol == null || distance == null || petrol.length == 0 || petrol.length != distance.length) {
                return -1;
            }
            int n = petrol.length;
            Queue<Integer> queue = new ArrayDeque<>();
            int currentPetrol = 0;
            int i = 0;
            int visited = 0;

            while (queue.size() < n && visited < 2 * n) {
                int pumpIdx = i % n;
                queue.offer(pumpIdx);
                currentPetrol += petrol[pumpIdx] - distance[pumpIdx];
                visited++;
                i++;

                while (!queue.isEmpty() && currentPetrol < 0) {
                    int removedIdx = queue.poll();
                    currentPetrol -= (petrol[removedIdx] - distance[removedIdx]);
                }
            }

            return (queue.size() == n && currentPetrol >= 0) ? queue.peek() : -1;
        }

        public static void main(String[] args) {
            int[] petrol = {4, 6, 7, 4};
            int[] distance = {6, 5, 3, 5};

            int start = findStartingPump(petrol, distance);
            System.out.println("Starting pump index: " + start);
        }
    }

