# Terbilang

Utility Java untuk mengkonversi angka (`BigDecimal`) menjadi kata-kata dalam Bahasa Indonesia.

## Fitur

- Input `BigDecimal` — mendukung bilangan bulat dan desimal
- Bilangan negatif (prefix "minus")
- Desimal dieja per digit setelah "koma"
- Trailing zeros diabaikan (`10.00` → "sepuluh")
- Special case: seribu, seratus, sebelas
- Mendukung satuan hingga kuadriliun
- Mendukung `BigInteger` secara internal untuk angka yang sangat besar

## Penggunaan

```java
import com.muhardin.endy.belajar.module.Terbilang;
import java.math.BigDecimal;

Terbilang.konversi(new BigDecimal("1234567"));
// "satu juta dua ratus tiga puluh empat ribu lima ratus enam puluh tujuh"

Terbilang.konversi(new BigDecimal("2500.75"));
// "dua ribu lima ratus koma tujuh lima"

Terbilang.konversi(new BigDecimal("-100"));
// "minus seratus"

Terbilang.konversi(BigDecimal.ZERO);
// "nol"
```

## Build & Test

```bash
mvn test
```

## Lisensi

[Apache License 2.0](LICENSE)
