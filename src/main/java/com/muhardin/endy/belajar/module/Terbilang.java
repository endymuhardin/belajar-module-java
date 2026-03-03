package com.muhardin.endy.belajar.module;

import java.math.BigDecimal;
import java.math.BigInteger;

public class Terbilang {

    private static final String[] SATUAN = {
        "", "satu", "dua", "tiga", "empat", "lima",
        "enam", "tujuh", "delapan", "sembilan", "sepuluh", "sebelas"
    };

    private static final String[] DIGIT = {
        "nol", "satu", "dua", "tiga", "empat", "lima",
        "enam", "tujuh", "delapan", "sembilan"
    };

    public static String konversi(BigDecimal angka) {
        if (angka.signum() < 0) {
            return "minus " + konversi(angka.negate());
        }

        BigDecimal stripped = angka.stripTrailingZeros();
        String plain = stripped.toPlainString();
        String[] bagian = plain.split("\\.");

        BigInteger bulat = stripped.toBigInteger();
        String hasilBulat = bulat.signum() == 0 ? "nol" : proses(bulat).trim();

        if (bagian.length == 1) {
            return hasilBulat;
        }

        String desimal = bagian[1];
        StringBuilder hasilDesimal = new StringBuilder();
        for (char c : desimal.toCharArray()) {
            hasilDesimal.append(" ").append(DIGIT[c - '0']);
        }

        return hasilBulat + " koma" + hasilDesimal;
    }

    private static String proses(long angka) {
        if (angka < 1) {
            return "";
        }
        if (angka < 12) {
            return " " + SATUAN[(int) angka];
        }
        if (angka < 20) {
            return proses(angka - 10) + " belas";
        }
        if (angka < 100) {
            return proses(angka / 10) + " puluh" + proses(angka % 10);
        }
        if (angka < 200) {
            return " seratus" + proses(angka - 100);
        }
        if (angka < 1000) {
            return proses(angka / 100) + " ratus" + proses(angka % 100);
        }
        if (angka < 2000) {
            return " seribu" + proses(angka - 1000);
        }
        if (angka < 1_000_000) {
            return proses(angka / 1000) + " ribu" + proses(angka % 1000);
        }
        if (angka < 1_000_000_000) {
            return proses(angka / 1_000_000) + " juta" + proses(angka % 1_000_000);
        }
        if (angka < 1_000_000_000_000L) {
            return proses(angka / 1_000_000_000) + " miliar" + proses(angka % 1_000_000_000);
        }
        if (angka < 1_000_000_000_000_000L) {
            return proses(angka / 1_000_000_000_000L) + " triliun" + proses(angka % 1_000_000_000_000L);
        }
        return proses(angka / 1_000_000_000_000_000L) + " kuadriliun" + proses(angka % 1_000_000_000_000_000L);
    }

    private static String proses(BigInteger angka) {
        if (angka.signum() <= 0) {
            return "";
        }

        BigInteger SERIBU = BigInteger.valueOf(1000);
        BigInteger SEJUTA = BigInteger.valueOf(1_000_000);
        BigInteger SEMILIAR = BigInteger.valueOf(1_000_000_000);
        BigInteger SETRILIUN = BigInteger.valueOf(1_000_000_000_000L);
        BigInteger SEKUADRILIUN = BigInteger.valueOf(1_000_000_000_000_000L);

        if (angka.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0) {
            return proses(angka.longValue());
        }

        if (angka.compareTo(SEKUADRILIUN) >= 0) {
            BigInteger[] bagian = angka.divideAndRemainder(SEKUADRILIUN);
            return proses(bagian[0]) + " kuadriliun" + proses(bagian[1]);
        }
        if (angka.compareTo(SETRILIUN) >= 0) {
            BigInteger[] bagian = angka.divideAndRemainder(SETRILIUN);
            return proses(bagian[0]) + " triliun" + proses(bagian[1]);
        }
        if (angka.compareTo(SEMILIAR) >= 0) {
            BigInteger[] bagian = angka.divideAndRemainder(SEMILIAR);
            return proses(bagian[0]) + " miliar" + proses(bagian[1]);
        }
        if (angka.compareTo(SEJUTA) >= 0) {
            BigInteger[] bagian = angka.divideAndRemainder(SEJUTA);
            return proses(bagian[0]) + " juta" + proses(bagian[1]);
        }
        if (angka.compareTo(SERIBU) >= 0) {
            BigInteger[] bagian = angka.divideAndRemainder(SERIBU);
            return proses(bagian[0]) + " ribu" + proses(bagian[1]);
        }
        return proses(angka.longValue());
    }
}
