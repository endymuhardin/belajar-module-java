package com.muhardin.endy.belajar.module;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TerbilangTest {

    @Test
    void testNol() {
        assertEquals("nol", Terbilang.konversi(BigDecimal.ZERO));
    }

    @Test
    void testSatuan() {
        assertEquals("satu", Terbilang.konversi(new BigDecimal("1")));
        assertEquals("dua", Terbilang.konversi(new BigDecimal("2")));
        assertEquals("tiga", Terbilang.konversi(new BigDecimal("3")));
        assertEquals("empat", Terbilang.konversi(new BigDecimal("4")));
        assertEquals("lima", Terbilang.konversi(new BigDecimal("5")));
        assertEquals("enam", Terbilang.konversi(new BigDecimal("6")));
        assertEquals("tujuh", Terbilang.konversi(new BigDecimal("7")));
        assertEquals("delapan", Terbilang.konversi(new BigDecimal("8")));
        assertEquals("sembilan", Terbilang.konversi(new BigDecimal("9")));
    }

    @Test
    void testSepuluhSebelas() {
        assertEquals("sepuluh", Terbilang.konversi(new BigDecimal("10")));
        assertEquals("sebelas", Terbilang.konversi(new BigDecimal("11")));
    }

    @Test
    void testBelasan() {
        assertEquals("dua belas", Terbilang.konversi(new BigDecimal("12")));
        assertEquals("tiga belas", Terbilang.konversi(new BigDecimal("13")));
        assertEquals("sembilan belas", Terbilang.konversi(new BigDecimal("19")));
    }

    @Test
    void testPuluhan() {
        assertEquals("dua puluh", Terbilang.konversi(new BigDecimal("20")));
        assertEquals("dua puluh satu", Terbilang.konversi(new BigDecimal("21")));
        assertEquals("tiga puluh lima", Terbilang.konversi(new BigDecimal("35")));
        assertEquals("sembilan puluh sembilan", Terbilang.konversi(new BigDecimal("99")));
    }

    @Test
    void testRatusan() {
        assertEquals("seratus", Terbilang.konversi(new BigDecimal("100")));
        assertEquals("seratus satu", Terbilang.konversi(new BigDecimal("101")));
        assertEquals("seratus sebelas", Terbilang.konversi(new BigDecimal("111")));
        assertEquals("dua ratus", Terbilang.konversi(new BigDecimal("200")));
        assertEquals("dua ratus lima puluh", Terbilang.konversi(new BigDecimal("250")));
        assertEquals("sembilan ratus sembilan puluh sembilan", Terbilang.konversi(new BigDecimal("999")));
    }

    @Test
    void testRibuan() {
        assertEquals("seribu", Terbilang.konversi(new BigDecimal("1000")));
        assertEquals("seribu satu", Terbilang.konversi(new BigDecimal("1001")));
        assertEquals("seribu lima ratus", Terbilang.konversi(new BigDecimal("1500")));
        assertEquals("dua ribu", Terbilang.konversi(new BigDecimal("2000")));
        assertEquals("dua ribu lima ratus", Terbilang.konversi(new BigDecimal("2500")));
        assertEquals("sepuluh ribu", Terbilang.konversi(new BigDecimal("10000")));
        assertEquals("seratus ribu", Terbilang.konversi(new BigDecimal("100000")));
        assertEquals("sembilan ratus sembilan puluh sembilan ribu sembilan ratus sembilan puluh sembilan",
                Terbilang.konversi(new BigDecimal("999999")));
    }

    @Test
    void testJutaan() {
        assertEquals("satu juta", Terbilang.konversi(new BigDecimal("1000000")));
        assertEquals("satu juta lima ratus ribu", Terbilang.konversi(new BigDecimal("1500000")));
        assertEquals("dua puluh lima juta", Terbilang.konversi(new BigDecimal("25000000")));
        assertEquals("seratus juta", Terbilang.konversi(new BigDecimal("100000000")));
    }

    @Test
    void testMiliaran() {
        assertEquals("satu miliar", Terbilang.konversi(new BigDecimal("1000000000")));
        assertEquals("dua miliar", Terbilang.konversi(new BigDecimal("2000000000")));
        assertEquals("lima miliar tiga ratus juta", Terbilang.konversi(new BigDecimal("5300000000")));
    }

    @Test
    void testTriliunan() {
        assertEquals("satu triliun", Terbilang.konversi(new BigDecimal("1000000000000")));
        assertEquals("tiga triliun dua ratus miliar", Terbilang.konversi(new BigDecimal("3200000000000")));
    }

    @Test
    void testAngkaNegatif() {
        assertEquals("minus satu", Terbilang.konversi(new BigDecimal("-1")));
        assertEquals("minus seribu", Terbilang.konversi(new BigDecimal("-1000")));
        assertEquals("minus dua juta lima ratus ribu", Terbilang.konversi(new BigDecimal("-2500000")));
    }

    @Test
    void testAngkaKompleks() {
        assertEquals("satu juta dua ratus tiga puluh empat ribu lima ratus enam puluh tujuh",
                Terbilang.konversi(new BigDecimal("1234567")));
        assertEquals("sembilan ratus delapan puluh tujuh juta enam ratus lima puluh empat ribu tiga ratus dua puluh satu",
                Terbilang.konversi(new BigDecimal("987654321")));
    }

    @Test
    void testDesimal() {
        assertEquals("satu koma lima", Terbilang.konversi(new BigDecimal("1.5")));
        assertEquals("dua koma tujuh lima", Terbilang.konversi(new BigDecimal("2.75")));
        assertEquals("seratus dua puluh tiga koma empat lima enam", Terbilang.konversi(new BigDecimal("123.456")));
        assertEquals("nol koma satu", Terbilang.konversi(new BigDecimal("0.1")));
        assertEquals("nol koma nol satu", Terbilang.konversi(new BigDecimal("0.01")));
        assertEquals("nol koma nol nol lima", Terbilang.konversi(new BigDecimal("0.005")));
    }

    @Test
    void testDesimalNegatif() {
        assertEquals("minus satu koma dua lima", Terbilang.konversi(new BigDecimal("-1.25")));
        assertEquals("minus nol koma lima", Terbilang.konversi(new BigDecimal("-0.5")));
    }

    @Test
    void testBulatTanpaDesimal() {
        assertEquals("sepuluh", Terbilang.konversi(new BigDecimal("10.00")));
        assertEquals("seribu", Terbilang.konversi(new BigDecimal("1000.0")));
    }
}
