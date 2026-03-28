package ArrayList;

import java.util.Arrays;

public class MyArrayList {
   private Object[] elementData;
   private int size;
   private static final int capacity = 10;

   public MyArrayList(){
       elementData = new Object[capacity];
       size = 0;
   }

   public int size(){
       return size;
   }

   public boolean isEmpty(){
       return size == 0;
   }

   public int capacity(){
       return elementData.length;
   }

   public void add(Object element){
       if(size == elementData.length){
           grow();
       }
       elementData[size] = element;
       size++;
   }

    public void add(int index, Object element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (size == elementData.length) {
            grow();
        }
        for (int i = size; i > index; i--) {
            elementData[i] = elementData[i - 1];
        }
        elementData[index] = element;
        size++;
    }

   public Object get(int index){
       if(index < 0 || index >= size){
           throw new IndexOutOfBoundsException("Index: "+index+", Size: "+size);
       }
       return elementData[index];
   }

   public void set(int index, Object element){
       if(index < 0 || index >= size){
           throw new IndexOutOfBoundsException("Index: "+index+", Size: "+size);
       }
       elementData[index] = element;
   }

   public void remove(int index){
       if(index < 0 || index >= size){
           throw new IndexOutOfBoundsException("Index: "+index+", Size: "+size);
       }
       for(int i=index; i<size-1; i++){
           elementData[i] = elementData[i+1];
       }
       elementData[size-1] = null;
       size--;
   }

   public boolean contains(Object element){
       for(int i=0; i<size; i++){
           if(elementData[i].equals(element)){
               return true;
           }
       }
       return false;
   }

   public int indexOf(Object element){
       for(int i=0; i<size; i++){
           if(elementData[i].equals(element)){
               return i;
           }
       }
       return -1;
   }

   public void clear(){
       for(int i=0; i<size; i++){
           elementData[i] = null;
       }
       size = 0;
   }

   public void grow(){
       int oldCap = elementData.length;
       int newCap = oldCap + (oldCap/2);
       elementData = Arrays.copyOf(elementData, newCap);
//       Object[] newarray = new Object[newCap];
//       for(int i=0; i<size; i++){
//           newarray[i] = elementData[i];
//       }
//       elementData = newarray;
       System.out.println("Resized: "+oldCap+" -> "+newCap);
   }

   public void ensureCapacity(int minCapacity) {
       if(minCapacity > elementData.length){
           elementData = Arrays.copyOf(elementData, minCapacity); // // grow to exactly minCapacity instead of 1.5x
           System.out.println("EnsureCapacity -> " + minCapacity);
       }
   }

    public void trimToSize() {
        if (size < elementData.length) {
            elementData = Arrays.copyOf(elementData, size);  // new array exactly = size
            System.out.println("Trimmed → capacity now " + elementData.length);
        }
    }

   public void print() {
       System.out.print("[");
       for(int i=0; i<size; i++){
           System.out.print(elementData[i]);
           if(i < size - 1) {
               System.out.print(", ");
           }
       }
       System.out.println("]");
   }

   public static void main(String[] args){
       MyArrayList list = new MyArrayList();

       list.add(10);
       list.add(20);
       list.add(30);
       list.add(40);
       list.print();

       System.out.println(list.get(0));
       System.out.println(list.get(2));

       System.out.println(list.contains(30));
       System.out.println(list.contains(99));

       System.out.println(list.indexOf(30));
       System.out.println(list.indexOf(99));

       list.add(2, 99);
       list.print();

       list.set(1,99);
       list.print();

       list.remove(1);
       list.print();

       System.out.println("Before: " + list.capacity());
       list.ensureCapacity(50);
       System.out.println("After : " + list.capacity());

       list.trimToSize();
       System.out.println("After trim: " + list.capacity());

       try {
           list.get(10);
       } catch(IndexOutOfBoundsException e) {
           System.out.println("Caught: "+e.getMessage());
       }

       System.out.println("Adding 1 to 15");
       for(int i=1; i<=15; i++){
           list.add(i);
           System.out.println("Added " + (i) +
                   " | size=" + list.size() +
                   " | capacity=" + list.capacity());
       }

       System.out.println("Final list:");
       list.print();

       System.out.println("Size: "+list.size());
       System.out.println("Capacity: "+list.capacity());
       System.out.println("isEmpty?: "+list.isEmpty());
       list.print();

       list.clear();
       System.out.println("Size after clear : " + list.size());      // 0
       System.out.println("Empty?           : " + list.isEmpty());   // true
       list.print();
   }
}
