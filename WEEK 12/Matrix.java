//Handout
public class Matrix implements Cloneable {
    private int rows;
    private int columns;
    private int[] data;

    public Matrix(int rows, int columns, int[] source) {
        if (rows < 1 || columns < 1 || source == null || source.length != rows * columns) {
            throw new IllegalArgumentException("Invalid input");
        }
        this.rows = rows;
        this.columns = columns;
        this.data = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            this.data[i] = source[i];
        }
    }
    public int get(int row, int column) {
        if (row < 0 || row >= rows || column < 0 || column >= columns) {
            throw new IndexOutOfBoundsException();
        }
        int index = row * columns + column;
        return data[index];
    }
    public void set(int row, int column, int value) {
        if (row < 0 || row >= rows || column < 0 || column >= columns) {
            throw new IndexOutOfBoundsException();
        }
        int index = row * columns + column;
        data[index] = value;
    }
    public Matrix clone() throws CloneNotSupportedException {
        return (Matrix) super.clone();
    }
    public Matrix deepCopy() {
        return new Matrix(rows, columns, data);
    }
    public String toString() {
        String result = "[";
        for (int i = 0; i < rows; i++) {
            result += "[";
            for (int j = 0; j < columns; j++) {
                result += get(i, j);
                if (j < columns - 1) {
                    result += ", ";
                }
            }
            result += "]";
            if (i < rows - 1) {
                result += ", ";
            }
        }
        result += "]";
        return result;
    }
}