package me.kvdpxne.guivid;

public final class GuividCodec {

  private static final int ENCODED_LENGTH = 13;
  private static final char PAD_CHAR = '0';

  private GuividCodec() {
    throw new UnsupportedOperationException("Utility class");
  }

  /**
   * Encodes a 64-bit value into a 13-character base36 string.
   * Pads with leading zeros if necessary.
   * Example: 1 → "0000000000001"
   */
  public static String encode(final long value) {
    String base36 = Long.toUnsignedString(value, 36);
    if (base36.length() >= ENCODED_LENGTH) {
      return base36; // already long enough (max is 13)
    }
    // Pad with leading zeros
    return "0".repeat(ENCODED_LENGTH - base36.length()) + base36;
  }

  /**
   * Decodes a 13-character base36 string (with optional leading zeros).
   * Case-insensitive. Ignores leading zeros automatically.
   *
   * @throws IllegalArgumentException if invalid format
   */
  public static long decode(final String encoded) {
    if (encoded == null) {
      throw new IllegalArgumentException("Encoded string cannot be null");
    }

    // Normalize: trim and lowercase
    String trimmed = encoded.trim().toLowerCase();

    if (trimmed.isEmpty()) {
      throw new IllegalArgumentException("Encoded string cannot be empty");
    }

    // Optional: allow both 13-char and minimal form
    // But if you want strict 13-char only, uncomment:
    /*
    if (trimmed.length() != ENCODED_LENGTH) {
      throw new IllegalArgumentException("Encoded string must be exactly " +
          ENCODED_LENGTH + " characters long, got " + trimmed.length() + ": " + encoded);
    }
    */

    try {
      return Long.parseUnsignedLong(trimmed, 36);
    } catch (final NumberFormatException e) {
      throw new IllegalArgumentException("Invalid base36 string: " + encoded, e);
    }
  }
}