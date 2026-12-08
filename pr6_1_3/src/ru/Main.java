package ru;

public class Main {

    static class MyArrayList<T> {

        private Object[] data = new Object[2];
        private int size = 0;

        public void add(T element) {

            if (size == data.length) {
                Object[] newData = new Object[data.length * 2];

                for (int i = 0; i < data.length; i++) {
                    newData[i] = data[i];
                }

                data = newData;
            }

            data[size] = element;
            size++;
        }

        @SuppressWarnings("unchecked")
        public T get(int index) {

            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException();
            }

            return (T) data[index];
        }

        public int size() {
            return size;
        }

        public void remove(int index) {

            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException();
            }

            for (int i = index; i < size - 1; i++) {
                data[i] = data[i + 1];
            }

            size--;
            data[size] = null;
        }
    }

    public static void main(String[] args) {

        MyArrayList<String> list = new MyArrayList<>();

        list.add("Иван");
        list.add("Анна");
        list.add("Олег");
        list.add("Мария");

        System.out.println("До удаления:");

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        list.remove(1);

        System.out.println("После удаления:");

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}
