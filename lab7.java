class DataItem {
    private int iData;

    public DataItem(int ii) {
        iData = ii;
    }

    public int getKey() {
        return iData;
    }
}

class HashTable {
    private DataItem[] hashArray;
    private int arraySize;
    private DataItem nonItem;

    public HashTable(int size) {
        arraySize = size;
        hashArray = new DataItem[arraySize];
        nonItem = new DataItem(-1);
    }

    public void displayTable() {
        System.out.print("Таблиця: ");
        for (int j = 0; j < arraySize; j++) {
            if (hashArray[j] != null)
                System.out.print(hashArray[j].getKey() + " ");
            else
                System.out.print("** ");
        }
        System.out.println("");
    }

    public int hashFunc(int key) {
        return key % arraySize;
    }

    public void insert(DataItem item) {
        int key = item.getKey();
        int hashVal = hashFunc(key);
        while (hashArray[hashVal] != null && hashArray[hashVal].getKey() != -1) {
            ++hashVal;
            hashVal %= arraySize;
        }
        hashArray[hashVal] = item;
    }

    public DataItem find(int key) {
        int hashVal = hashFunc(key);
        while (hashArray[hashVal] != null) {
            if (hashArray[hashVal].getKey() == key)
                return hashArray[hashVal];
            ++hashVal;
            hashVal %= arraySize;
        }
        return null;
    }
}

public class Lab7 {
    public static void main(String[] args) {
        System.out.println("--- Лабораторна робота №7: Хеш-таблиці ---");
        HashTable theHashTable = new HashTable(11);
        theHashTable.insert(new DataItem(10));
        theHashTable.insert(new DataItem(21));
        theHashTable.insert(new DataItem(32));

        theHashTable.displayTable();

        DataItem found = theHashTable.find(21);
        if (found != null)
            System.out.println("Знайдено елемент з ключем: " + found.getKey());
        else
            System.out.println("Елемент не знайдено");
    }
}