package me.kvdpxne.guivid.validator;

/**
 * Utility class for validating alphabets used in encoding schemes.
 */
public final class AlphabetValidator {

  private AlphabetValidator() {
    throw new UnsupportedOperationException("Utility class");
  }

  /**
   * Validates that alphabet has expected length and contains only printable ASCII
   * characters (33-126) excluding space.
   */
  public static void validateAlphabet(final byte[] alphabet, final int expectedLength) {
    if (alphabet == null) {
      throw new IllegalArgumentException("Alphabet cannot be null");
    }
    
    if (alphabet.length != expectedLength) {
      throw new IllegalArgumentException(
          "Alphabet must contain exactly " + expectedLength + " characters, got " + alphabet.length
      );
    }
    
    for (int i = 0; i < alphabet.length; i++) {
      byte c = alphabet[i];
      // Printable ASCII: 33-126 (excluding space 32)
      if (c < 33 || c > 126) {
        throw new IllegalArgumentException(
            "Character at index " + i + " is not printable ASCII: " + c + " (0x" + 
            String.format("%02X", c) + ")"
        );
      }
    }
  }

  /**
   * Validates that alphabet has no duplicate characters.
   */
  public static void validateNoDuplicates(final byte[] alphabet) {
    boolean[] seen = new boolean[128];
    for (byte c : alphabet) {
      if (seen[c & 0x7F]) {
        throw new IllegalArgumentException("Duplicate character in alphabet: " + (char) c);
      }
      seen[c & 0x7F] = true;
    }
  }
}