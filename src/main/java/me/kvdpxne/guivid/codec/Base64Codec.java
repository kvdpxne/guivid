package me.kvdpxne.guivid.codec;

import java.util.Base64;

/**
 * Real Base64 encoding using URL-safe alphabet (A-Z, a-z, 0-9, '-', '_').
 * No padding ('=').
 * Encodes the 8-byte binary representation of a long.
 */
public final class Base64Codec implements Codec {

  private static final int LENGTH = 12; // 8 bytes → 12 base64url-safe chars (without padding)

  // Pre-configured Base64 URL-safe encoder without padding
  private static final Base64.Encoder ENCODER = Base64.getUrlEncoder().withoutPadding();
  private static final Base64.Decoder DECODER = Base64.getUrlDecoder();

  @Override
  public String encode(final long value) {
    byte[] bytes = new byte[8];
    for (int i = 7; i >= 0; i--) {
      bytes[i] = (byte) (value >> (8 * (7 - i)));
    }
    return new String(ENCODER.encode(bytes));
  }

  @Override
  public long decode(final String encoded) {
    if (encoded == null || encoded.isEmpty()) {
      throw new IllegalArgumentException("Input cannot be null or empty");
    }

    byte[] decoded;
    try {
      decoded = DECODER.decode(encoded);
    } catch (IllegalArgumentException e) {
      throw new IllegalArgumentException("Invalid Base64 string: " + encoded, e);
    }

    if (decoded.length != 8) {
      throw new IllegalArgumentException("Decoded byte array must be 8 bytes long, got " + decoded.length);
    }

    long result = 0;
    for (byte b : decoded) {
      result = (result << 8) | (b & 0xFF);
    }
    return result;
  }
}