package org.example;

public class LazyString {
    private String source; // ссылка на исходную строку
    private int start, end; // границы нашей подстроки
    private int hash; // запоминаем хеш чтобы не пересчитывать

    private LazyString() {
    }

    public LazyString(String source, int start, int end) {
        this.source = source;
        this.start = start;
        this.end = end;


        int h = 0;
        for (int i = start; i < end; i++) {
            h += source.charAt(i);
        }
        this.hash = h;
    }

    private LazyString(String source) {// конструктор для создания LazyString из строки
    }

    public LazyString shiftRight() {
        LazyString shifted = new LazyString();
        shifted.source = this.source;
        shifted.start = this.start + 1;
        shifted.end = this.end + 1;
        shifted.hash = this.hash - source.charAt(start) + this.source.charAt(end);
        return shifted;
    }

    public int length() {
        return end - start;
    }

    public boolean equals(LazyString that) {
        if (this.length() != that.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (this.source.charAt(start + i) != that.source.charAt(that.start + i)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        return hash;
    }

@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LazyString that = (LazyString) o;
        return this.equals(that);
    }
}

