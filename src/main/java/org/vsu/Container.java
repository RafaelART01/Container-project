package org.vsu;

public class Container<T> {
    private Object[] elements;
    private int size;

    public Container(){
        this.elements = new Object[10]; //initial size
        this.size = 0; //amount of used spots
    }

    public void add(T item){
        if (size == elements.length){
            resize();
        }
        elements[size] = item;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T get(int index){
        if (index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return (T) elements[index];
    }

    public int size(){
        return size;
    }

    private void resize(){
        int newCapacity = elements.length;
        Object[] newElements = new Object[newCapacity];
        for (int i = 0; i < elements.length; i++){
            newElements[i] = elements[i];
        }
        elements = newElements;
    }
}
