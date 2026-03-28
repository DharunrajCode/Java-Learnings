package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sample {
        public static void main(String[] args) {

                List<String> items = Arrays.asList("item1", "item2", "item3");
                ArrayList<String> arrayList = new ArrayList<>(items);
                System.out.println(arrayList);

                // Creating ArrayList
                ArrayList<String> al = new ArrayList<>();

                // 1. add(E element)
                al.add("A");
                al.add("B");
                al.add("C");
                System.out.println("After add(): " + al);

                // 2. add(int index, E element)
                al.add(1, "X");
                System.out.println("After add(index): " + al);

                // 3. addAll(Collection C)
                ArrayList<String> list2 = new ArrayList<>();
                list2.add("D");
                list2.add("E");

                al.addAll(list2);
                System.out.println("After addAll(): " + al);

                // 4. addAll(int index, Collection C)
                ArrayList<String> list3 = new ArrayList<>();
                list3.add("Y");
                list3.add("Z");

                al.addAll(2, list3);
                System.out.println("After addAll(index): " + al);

                // 5. set(int index, E element)
                al.set(0, "AA");
                System.out.println("After set(): " + al);

                // 6. get(int index)
                System.out.println("Element at index 2: " + al.get(2));

                // 7. remove(int index)
                al.remove(1);
                System.out.println("After remove(index): " + al);

                // 8. remove(Object o)
                al.remove("Z");
                System.out.println("After remove(object): " + al);

                // 9. removeAll(Collection C)
                ArrayList<String> removeList = new ArrayList<>();
                removeList.add("D");
                removeList.add("E");

                al.removeAll(removeList);
                System.out.println("After removeAll(): " + al);

                // 10. size()
                System.out.println("Size: " + al.size());

                // 11. isEmpty()
                System.out.println("Is Empty: " + al.isEmpty());

                // 12. contains(Object o)
                System.out.println("Contains 'AA': " + al.contains("AA"));

                // 13. clear()
                ArrayList<String> temp = new ArrayList<>(al);
                System.out.println("Before clear():" + temp);
                temp.clear();
                System.out.println("After clear(): " + temp);

                // 14. clone()
                ArrayList<String> cloned = (ArrayList<String>) al.clone();
                System.out.println("Cloned List: " + cloned);

                // 15. indexOf(Object o)
                System.out.println("Index of 'AA': " + al.indexOf("AA"));

                // 16. toArray()
                Object[] arr = al.toArray();
                System.out.println("Array from list: " + Arrays.toString(arr));
        }
}
