package edu.tp1.simple;

public class StringHelper {
    public boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    public String reverse(String s) {
        if (s == null){
            return null;
        }

        StringBuilder sb = new StringBuilder(s);
        return sb.reverse().toString();
    }

    public boolean isPalindrome(String s) {
        if (s == null) return false;
        String normalized = s.replaceAll("\\s+", "").toLowerCase();
        return normalized.equals(new StringBuilder(normalized).reverse().toString());
    }

    public String repeat(String s, int n){
        if (n < 0) {
        throw new IllegalArgumentException("Repeat count must be non-negative.");
        }

        String str = (s == null) ? "null" : s;

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            sb.append(str);
        }
        return sb.toString();
    }

    public String capitalize(String s) {
        if (s == null) return null;
        if (s.isEmpty()) return "";
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }

    public String[] splitWords(String s) {
        if (s == null || s.isBlank()) {
            return new String[0];
        }
        return s.trim().split("\\s+");
    }
}
