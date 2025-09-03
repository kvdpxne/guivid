package me.kvdpxne.guivid.codec;

/**
 * Crockford's Base32 encoding for human-friendly IDs.
 * - Excludes easily confused chars: I, L, O, U
 * - Case-insensitive
 * - Allows hyphens (ignored during decode)
 * - URL-safe and user-safe
 * - Max length: 13 characters for 64-bit value
 *
 * @see <a href="https://www.crockford.com/base32.html">Crockford's Base32</a>
 */
public final class Crockford32Codec implements Codec {

  private static final int LENGTH = 13; // max chars needed for 2^64 in base32
  private static final char PAD = '0';

  // Crockford's Base32 alphabet: 32 znaki
  private static final String ALPHABET = "0123456789ABCDEFGHJKMNPQRSTVWXYZ";
  private static final char[] ENCODING = ALPHABET.toCharArray();
  private static final int BASE = 32;

  // Reverse map for decoding (ASCII only)
  private static final int[] DECODING = new int[128];

  static {
    // Inicjalizacja tablicy dekodującej
    for (int i = 0; i < DECODING.length; i++) {
      DECODING[i] = -1;
    }
    for (int i = 0; i < BASE; i++) {
      DECODING[ENCODING[i]] = i;
    }

    // Dodaj małe litery (a-z) jako równoważne dużym
    for (int i = 0; i < BASE; i++) {
      char lower = Character.toLowerCase(ENCODING[i]);
      DECODING[lower] = i;
    }

    // Opcjonalnie: `-` i ` ` są ignorowane (można dzielić ID)
    DECODING['-'] = -2; // marker: skip
    DECODING[' '] = -2;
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

    final String encoded = sb.reverse().toString();
    return encoded.length() >= LENGTH
        ? encoded
        : "0".repeat(LENGTH - encoded.length()) + encoded;
  }

  @Override
  public long decode(final String encoded) {
    if (encoded == null || encoded.isEmpty()) {
      throw new IllegalArgumentException("Input cannot be null or empty");
    }

    long result = 0;
    boolean foundValidChar = false;

    for (int i = 0; i < encoded.length(); i++) {
      char c = encoded.charAt(i);

      if (c >= 128) {
        throw new IllegalArgumentException("Invalid character (non-ASCII): " + c);
      }

      int decoded = DECODING[c];
      if (decoded == -2) {
        continue; // skip '-', ' '
      }
      if (decoded == -1) {
        throw new IllegalArgumentException("Invalid Crockford32 character: " + c);
      }

      result = result * BASE + decoded;
      foundValidChar = true;
    }

    if (!foundValidChar) {
      throw new IllegalArgumentException("No valid characters found: " + encoded);
    }

    return result;
  }
}