class ArrayShell {
    private long[] theArray;
    private int nElems;

    public ArrayShell(int max) {
        theArray = new long[max];
        nElems = 0;
    }

    public void insert(long value) {
        theArray[nElems] = value;
        nElems++;
    }

    public void display() {
        System.out.print("Масив: ");
        for (int j = 0; j < nElems; j++) {
            System.out.print(theArray[j] + " ");
        }
        System.out.println("");
    }

    public void shellSort() {
        int inner, outer;
        long temp;
        int h = 1;
        while (h <= nElems / 3) {
            h = h * 3 + 1; // Обчислення початкового інтервалу (послідовність Кнута)
        }

        while (h > 0) {
            for (outer = h; outer < nElems; outer++) {
                temp = theArray[outer];
                inner = outer;
                while (inner > h - 1 && theArray[inner - h] >= temp) {
                    theArray[inner] = theArray[inner - h];
                    inner -= h;
                }
                theArray[inner] = temp;
            }
            h = (h - 1) / 3;
        }
    }
}

public class Lab3 {
    public static void main(String[] args) {
        System.out.println("--- Лабораторна робота №3: Сортування Шелла ---");
        int maxSize = 10;
        ArrayShell arr = new ArrayShell(maxSize);

        for (int j = 0; j < maxSize; j++) {
            long n = (long) (Math.random() * 99);
            arr.insert(n);
        }

        arr.display();
        arr.shellSort();
        arr.display();
    }
}