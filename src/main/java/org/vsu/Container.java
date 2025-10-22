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

    @SuppressWarnings("unchecked")
    public T remove(int index){
        if (index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        T removed = (T) elements[index];

        for (int i = index; i < size - 1; i++){
            elements[i] = elements[i+1];
        }

        elements[size-1] = null;
        size--;

        return removed;
    }

    public int size(){
        return size;
    }

    @Override
    public String toString(){
        if (size == 0){
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++){
            if (i > 0){
                sb.append(", ");
            }
            sb.append(elements[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    private void resize(){
        int newCapacity = elements.length * 2;
        Object[] newElements = new Object[newCapacity];
        for (int i = 0; i < elements.length; i++){
            newElements[i] = elements[i];
        }
        elements = newElements;
    }
}
