class ArrayBub {
    private long[] a;
    private int nElems;

    // Конструктор для створення масиву заданого розміру
    public ArrayBub(int max) {
        a = new long[max];
        nElems = 0;
    }

    // Вставка елемента в масив
    public void insert(long value) {
        a[nElems] = value;
        nElems++;
    }

    // Виведення масиву на екран
    public void display() {
        for (int j = 0; j < nElems; j++) {
            System.out.print(a[j] + " ");
        }
        System.out.println("");
    }

    // 1. Бульбашкове сортування (Bubble Sort)
    public void bubbleSort() {
        int out, in;
        for (out = nElems - 1; out > 0; out--) {
            for (in = 0; in < out; in++) {
                if (a[in] > a[in + 1]) {
                    long temp = a[in];
                    a[in] = a[in + 1];
                    a[in + 1] = temp;
                }
            }
        }
    }

    // 2. Сортування методом вибору (Selection Sort)
    public void selectSort() {
        int out, in, min;
        for (out = 0; out < nElems - 1; out++) {
            min = out;
            for (in = out + 1; in < nElems; in++) {
                if (a[in] < a[min]) {
                    min = in;
                }
            }
            long temp = a[out];
            a[out] = a[min];
            a[min] = temp;
        }
    }

    // 3. Сортування методом вставки (Insertion Sort)
    public void insertionSort() {
        int in, out;
        for (out = 1; out < nElems; out++) {
            long temp = a[out];
            in = out;
            while (in > 0 && a[in - 1] >= temp) {
                a[in] = a[in - 1];
                --in;
            }
            a[in] = temp;
        }
    }
}

public class Lab2 {
    public static void main(String[] args) {
        System.out.println("--- Лабораторна робота №2: Прості сортування ---");

        int maxSize = 100;
        ArrayBub arr = new ArrayBub(maxSize);

        // Заповнюємо масив тестовими даними
        arr.insert(77);
        arr.insert(99);
        arr.insert(44);
        arr.insert(55);
        arr.insert(22);
        arr.insert(88);
        arr.insert(11);

        System.out.print("Вихідний масив:       ");
        arr.display();

        // Можете протестувати будь-який метод, розкоментувавши потрібний:
        // arr.bubbleSort();
        // arr.selectSort();
        arr.insertionSort(); // Використовуємо сортування вставками

        System.out.print("Відсортований масив: ");
        arr.display();
    }
}