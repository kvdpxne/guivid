package me.kvdpxne.guivid.codec.encoder;

import me.kvdpxne.guivid.codec.Encoder;

public final class Base62Encoder implements Encoder {

  private static final int LENGTH = 11;
  private static final char[] ALPHABET =
    "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();

  @Override
  public String apply(final long value) {
    if (value == 0) {
      return "00000000000";
    }

    final char[] buffer = new char[LENGTH];
    long remaining = value;
    int pos = LENGTH - 1;

    // Bitowe podejście: dziel przez 62 używając 6-bitowych operacji
    while (remaining > 0 && pos >= 0) {
      int digit = (int) (remaining % 62);
      buffer[pos--] = ALPHABET[digit];
      remaining /= 62;
    }

    // Wypełnij zerami z lewej
    while (pos >= 0) {
      buffer[pos--] = '0';
    }

    return new String(buffer);
  }
}
