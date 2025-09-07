package me.kvdpxne.guivid.codec.decoder;

import me.kvdpxne.guivid.codec.Decoder;

public final class Base62Decoder implements Decoder {

  // Reverse lookup table
  private static final byte[] DECODE_TABLE = new byte[128];

  static {
    // Initialize with -1 (invalid)
    for (int i = 0; i < DECODE_TABLE.length; i++) {
      DECODE_TABLE[i] = -1;
    }

    // Valid characters
    String alphabet = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    for (int i = 0; i < alphabet.length(); i++) {
      DECODE_TABLE[alphabet.charAt(i)] = (byte) i;
    }
  }

  @Override
  public long applyAsLong(final String encoded) {
    if (encoded == null || encoded.length() != 11) {
      throw new IllegalArgumentException("Invalid Base62 string length: " +
        (encoded == null ? "null" : encoded.length()));
    }

    long result = 0;

    for (int i = 0; i < 11; i++) {
      char c = encoded.charAt(i);
      if (c >= 128) {
        throw new IllegalArgumentException("Invalid character: " + c);
      }

      byte value = DECODE_TABLE[c];
      if (value == -1) {
        throw new IllegalArgumentException("Invalid Base62 character: " + c);
      }

      result = result * 62 + value;
    }

    return result;
  }
}
