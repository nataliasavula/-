class HighArray {
    private long[] a;
    private int nElems;

    public HighArray(int max) {
        a = new long[max];
        nElems = 0;
    }

    public boolean find(long searchKey) {
        int j;
        for (j = 0; j < nElems; j++) {
            if (a[j] == searchKey) {
                break;
            }
        }
        return j != nElems;
    }

    public void insert(long value) {
        a[nElems] = value;
        nElems++;
    }

    public boolean delete(long value) {
        int j;
        for (j = 0; j < nElems; j++) {
            if (a[j] == value) {
                break;
            }
        }
        if (j == nElems) {
            return false;
        } else {
            for (int k = j; k < nElems - 1; k++) {
                a[k] = a[k + 1];
            }
            nElems--;
            return true;
        }
    }

    public void display() {
        for (int j = 0; j < nElems; j++) {
            System.out.print(a[j] + " ");
        }
        System.out.println("");
    }
}

public class Lab1 {
    public static void main(String[] args) {
        System.out.println("--- Лабораторна робота №1: Масиви та інкапсуляція ---");
        
        int maxSize = 100;
        HighArray arr = new HighArray(maxSize);

        arr.insert(77);
        arr.insert(99);
        arr.insert(44);
        arr.insert(55);
        arr.insert(22);

        System.out.print("Початковий вміст масиву: ");
        arr.display();

        long searchKey = 35;
        if (arr.find(searchKey)) {
            System.out.println("Знайдено елемент: " + searchKey);
        } else {
            System.out.println("Не вдалося знайти елемент: " + searchKey);
        }

        arr.delete(55);
        arr.delete(99);

        System.out.print("Вміст масиву після видалення: ");
        arr.display();
    }
}