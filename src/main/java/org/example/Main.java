package org.example;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello world!");
        System.out.println(numberToWords(192391023));
    }

    public static boolean isPalindrome(int x) {
        String sayi = Integer.toString(x);
        sayi = sayi.replace("-", "");
        String[] sayilar = sayi.split("");
        for(int i = 0; i < sayilar.length; i++) {
            if(!(sayilar[i].equals(sayilar[sayilar.length-1-i]))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPerfectNumber(int x) {
        if(x < 0) {
            return false;
        }

        int toplam = 0;

        for(int i = 1; i <= x; i++) {
            if(x % i == 0) {
                toplam+=i;
                if(toplam == x) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String numberToWords(int x) {
        if (x < 0) {
            return ("Invalid Value");
        }
        String sayi = Integer.toString(x);
        String[] sayilar = sayi.split("");

        StringBuilder toplam = new StringBuilder();

        for (String s : sayilar) {
            switch (s) {
                case "0":
                    toplam.append("Zero ");
                    break;
                case "1":
                    toplam.append("One ");
                    break;
                case "2":
                    toplam.append("Two ");
                    break;
                case "3":
                    toplam.append("Three ");
                    break;
                case "4":
                    toplam.append("Four ");
                    break;
                case "5":
                    toplam.append("Five ");
                    break;
                case "6":
                    toplam.append("Six ");
                    break;
                case "7":
                    toplam.append("Seven ");
                    break;
                case "8":
                    toplam.append("Eight ");
                    break;
                case "9":
                    toplam.append("Nine ");
                    break;
                default:
                    return "Invalid Value";
            }
        }

        String sonuc = toplam.toString();
        return sonuc.trim();
    }
}

