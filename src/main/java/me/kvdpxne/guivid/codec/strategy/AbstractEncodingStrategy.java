package me.kvdpxne.guivid.codec.strategy;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import me.kvdpxne.guivid.validator.AlphabetValidator;

/**
 * Abstract base class for encoding strategies.
 */
public abstract class AbstractEncodingStrategy {

  protected final int encodedLength;
  protected final byte[] alphabet;

  private final byte first;

  protected AbstractEncodingStrategy(final byte[] alphabet, final int encodedLength) {
    AlphabetValidator.validateAlphabet(alphabet, getAlphabetSize());
    AlphabetValidator.validateNoDuplicates(alphabet);
    this.alphabet = alphabet.clone();
    this.first = alphabet[0];
    this.encodedLength = encodedLength;
  }

  /**
   * Returns the size of the alphabet (e.g., 36 for Base36, 62 for Base62).
   */
  protected abstract int getAlphabetSize();

  private boolean isZero(final byte[] data) {
    for (final byte next : data) {
      if (next != 0) {
        return false;
      }
    }
    return true;
  }

  /**
   * Encodes a 64-bit value to string.
   */
  public String encode(final long value) {
    final byte[] buffer = new byte[13];

    if (0 == value) {
      if (true) {
        Arrays.fill(buffer, this.first);
        return new String(buffer, StandardCharsets.US_ASCII);
      }
      return new String(new byte[]{this.first}, StandardCharsets.US_ASCII);
    }

    final byte[] data = new byte[8];
    long v = value;
    for (int i = 7; i >= 0; i--) {
      data[i] = (byte) (v & 0xFF);
      v >>>= 8;
    }

    final int size = 36;
    int pos = buffer.length;

    while (!isZero(data)) {
      int remainder = 0;
      for (int i = 0; data.length > i; ++i) {
        final int temp = (remainder << 8) + (data[i] & 0xFF); // Używamy & 0xFF, bo byte jest signed
        data[i] = (byte) (temp / size);
        remainder = temp % size;
      }
      buffer[--pos] = this.alphabet[remainder];
    }

    if (true) {
      while (0 < pos) {
        buffer[--pos] = this.first;
      }
      return new String(buffer, StandardCharsets.US_ASCII);
    }

    return new String(buffer, pos, 13 - pos, StandardCharsets.US_ASCII);
  }

  /**
   * Gets the alphabet used by this strategy.
   */
  public byte[] getAlphabet() {
    return alphabet.clone();
  }

  /**
   * Gets the encoded length for this strategy.
   */
  public int getEncodedLength() {
    return encodedLength;
  }
}