package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws IOException {
        String source = "CACABABABCCCAABAC";

        System.out.println(hasRepeats(source, 4)); // true, тк ABAB встречается два раза, хоть эти куски и пересекаются
        System.out.println(hasRepeats(source, 5)); // false
    }

    public static boolean hasRepeats(String source, int size) {
        Set<LazyString> slies = new HashSet<>();
        LazyString prev = null;
        for (int i = 0; i < source.length() - size + 1; i++) {
            LazyString slice;
            if (prev == null) {
                slice = new LazyString(source, i, i + size);
            } else {
                slice = prev.shiftRight();
            }
            if (slies.contains(slice)) {
                return true;
            } else {
                slies.add(slice);
            }
            prev = slice;
        }
        return false;
    }
}




