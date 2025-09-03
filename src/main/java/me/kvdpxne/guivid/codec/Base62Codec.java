package me.kvdpxne.guivid.codec;

public final class Base62Codec implements Codec {

  private static final int LENGTH = 11; // base62(2^64) max 11 znaków
  private static final char PAD = '0';

  // Base62 alphabet: 0-9 (10), A-Z (26), a-z (26) → 62 znaków
  private static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
  private static final char[] ENCODING = ALPHABET.toCharArray();
  private static final int BASE = 62;

  // Reverse map: char → index
  private static final int[] DECODING = new int[128]; // ASCII only

  static {
    // Initialize decoding map
    for (int i = 0; i < DECODING.length; i++) {
      DECODING[i] = -1; // invalid
    }
    for (int i = 0; i < BASE; i++) {
      DECODING[ENCODING[i]] = i;
    }
  }

  @Override
  public String encode(final long value) {
    if (value == 0) return "0".repeat(LENGTH);

    long n = value;
    final StringBuilder sb = new StringBuilder();

    while (n > 0) {
      sb.append(ENCODING[(int) (n % BASE)]);
      n /= BASE;
    }

    // Reverse because we built it backwards
    final String base62 = sb.reverse().toString();

    // Pad to fixed length
    if (base62.length() >= LENGTH) return base62;
    return "0".repeat(LENGTH - base62.length()) + base62;
  }

  @Override
  public long decode(final String encoded) {
    if (encoded == null || encoded.isEmpty()) {
      throw new IllegalArgumentException("Input cannot be null or empty");
    }

    String input = encoded.trim();
    if (input.length() > LENGTH) {
      throw new IllegalArgumentException("Input too long: " + input.length() + " > " + LENGTH);
    }

    long result = 0;
    for (int i = 0; i < input.length(); i++) {
      char c = input.charAt(i);
      if (c >= 128 || DECODING[c] == -1) {
        throw new IllegalArgumentException("Invalid base62 character: " + c);
      }
      result = result * BASE + DECODING[c];
    }

    return result;
  }
}