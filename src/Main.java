import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        double[][] test1 = {
                {0,2,3},
                {2,0,1},
                {3,1,0}
        };

        double[][] test2 = {
                {0, 4, 3, 1, 7},
                {4, 0, 5, 3, 2},
                {3, 5, 0, 2, 1},
                {1, 3, 2, 0, 5},
                {7, 2, 1, 5, 0}
        };

        //System.out.println(createSets(5, 2, 0));
        //System.out.println(createSets(5, 3, 0));

        System.out.println(heldKarp(test1));
        System.out.println(heldKarp(test2));
    }

    public static double heldKarp(double[][] distance) {
        int n = distance.length;

        HashMap<MyTuple, Double> states = new HashMap<MyTuple, Double>();

        // ArrayList<MyTuple> states = new ArrayList<>();

        // set up base cases for distances
        for (int i = 1; i < n; i++) {
            HashSet<Integer> setToAdd = new HashSet<Integer>();
            setToAdd.add(i);
            MyTuple stateToAdd = new MyTuple(setToAdd, i);
            states.put(stateToAdd, distance[0][i]);
        }

        // for each set size
        for (int i = 2; i < n; i++) {
            ArrayList<HashSet<Integer>> sets = new ArrayList<>();

            // create each possible set with size i; this line could be bad for runtime
            sets.addAll(createSets(n, i, 0));

            // for each set
            for (HashSet<Integer> set : sets) {

                // for each element (city) of the set
                for (int k : set) {
                    MyTuple stateToAdd = new MyTuple(set, k);

                    // find min with ___
                    double minDist = Double.MAX_VALUE;
                    for (int m : set) {
                        if (m != k) {
                            HashSet<Integer> setToTest = new HashSet<>();
                            setToTest.addAll(set);
                            setToTest.remove(k);
                            MyTuple tupleToTest = new MyTuple(setToTest, m);
                            double testDist = states.get(tupleToTest);
                            if (testDist < minDist) {
                                minDist = testDist + distance[m][k];
                            }
                        }
                    }
                    states.put(stateToAdd, minDist);
                }
            }
        }

        // find ultimate min
        double answer = Double.MAX_VALUE;
        HashSet<Integer> finalSet = new HashSet<>();
        for (int i = 1; i < n; i++) {
            finalSet.add(i);
        }
        for (int k : finalSet) {
            MyTuple tupleToTest = new MyTuple(finalSet, k);
            double testDist = states.get(tupleToTest);
            if (testDist < answer) {
                answer = testDist + distance[k][0];
            }

        }

        return answer;
    }

    public static ArrayList<HashSet<Integer>> createSets(int numCities, int numElements, int previousMin) {
        ArrayList<HashSet<Integer>> toReturn = new ArrayList<HashSet<Integer>>();

        // base case
        if (numElements == 0) {
            HashSet<Integer> toAdd = new HashSet<Integer>();
            toReturn.add(toAdd);
            return toReturn;
        }

        //
        for (int i = previousMin + 1; i < numCities - numElements + 1; i++) {
            ArrayList<HashSet<Integer>> recursiveReturn = createSets(numCities, numElements - 1, i);
            for (HashSet<Integer> set : recursiveReturn) {
                HashSet<Integer> toAdd = new HashSet<Integer>();
                toAdd.add(i);
                toAdd.addAll(set);
                toReturn.add(toAdd);
            }
        }

        return toReturn;
    }

    public static void stupidAllPaths(double[][] distance) {

    }
}