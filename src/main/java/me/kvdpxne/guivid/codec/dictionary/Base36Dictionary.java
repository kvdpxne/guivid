package me.kvdpxne.guivid.codec.dictionary;

/**
 * Base36 alphabet definitions.
 * Contains only printable ASCII characters excluding space.
 */
public final class Base36Dictionary {

  private Base36Dictionary() {
    throw new UnsupportedOperationException("Utility class");
  }

  // Default Base36 alphabet: 0-9, a-z
  private static final byte[] DEFAULT_ALPHABET = createDefaultAlphabet();
  
  private static byte[] createDefaultAlphabet() {
    byte[] alphabet = new byte[36];
    int index = 0;
    
    // 0-9
    for (byte i = '0'; i <= '9'; i++) {
      alphabet[index++] = i;
    }
    
    // a-z
    for (byte i = 'a'; i <= 'z'; i++) {
      alphabet[index++] = i;
    }
    
    return alphabet;
  }

  /**
   * Gets the default Base36 alphabet.
   * Contains 36 printable ASCII characters: 0-9, a-z
   */
  public static byte[] getDefaultAlphabet() {
    return DEFAULT_ALPHABET.clone(); // Defensive copy
  }

  /**
   * Validates that all characters in the alphabet are printable ASCII (33-126)
   * excluding space (32).
   */
  public static void validateAlphabet(final byte[] alphabet) {
    if (alphabet == null) {
      throw new IllegalArgumentException("Alphabet cannot be null");
    }
    
    if (alphabet.length != 36) {
      throw new IllegalArgumentException("Alphabet must contain exactly 36 characters");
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
}