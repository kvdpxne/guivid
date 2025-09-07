package me.kvdpxne.guivid.codec.encoder;

import me.kvdpxne.guivid.codec.Encoder;

/**
 * Highly optimized Base58 encoder using bit operations.
 * Encodes 64-bit values to 11-character strings.
 * Alphabet: 123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz
 * Avoids: 0, O, I, l
 */
public final class Base58Encoder implements Encoder {

  private static final int MAX_LENGTH = 11;
  private static final char[] ALPHABET = 
    "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz".toCharArray();

  @Override
  public String apply(final long value) {
    if (value == 0) {
      return "11111111111";
    }

    final char[] buffer = new char[MAX_LENGTH];
    long remaining = value;
    int pos = MAX_LENGTH - 1;

    // Bitowe podejście: dziel przez 58
    while (remaining > 0 && pos >= 0) {
      int digit = (int) (remaining % 58);
      buffer[pos--] = ALPHABET[digit];
      remaining /= 58;
    }

    // Wypełnij jedynkami z lewej (Base58 używa '1' jako padding)
    while (pos >= 0) {
      buffer[pos--] = '1';
    }

    return new String(buffer);
  }
}