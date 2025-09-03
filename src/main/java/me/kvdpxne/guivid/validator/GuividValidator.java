package me.kvdpxne.guivid.validator;

public final class GuividValidator {

  // Maksymalna dozwolona długość wejścia (zabezpieczenie przed OOM)
  private static final int MAX_INPUT_LENGTH = 64;

  // Znaki niedozwolone we wszystkich kontekstach
//  private static final Predicate<Character> IS_DANGEROUS_CHAR = c ->
//    c < 0x20 || // kontrolne ASCII (nowline, tab itd.)
//      c == 0x7F || // DEL
//      c == '\'' || // SQL injection
//      c == '"' ||  // JSON/XML
//      c == '<' || '>' || // HTML
//      c == '&' ||  // HTML entities
//      c == ';' ||  // command injection
//      c == '\\' || // path traversal
//      c == '%' ||  // SQL LIKE, format injection
//      c == '*' || '?' || // wildcard abuse
//      c == '(' || ')' || // potencjalne abuse w logach
//      false;

  // Stałe długości
  private static final int EXPECTED_LENGTH_BASE36 = 13;
  private static final int EXPECTED_LENGTH_CROCKFORD32 = 13;
  private static final int EXPECTED_LENGTH_BASE64 = 12;
  private GuividValidator() {
    throw new UnsupportedOperationException("Utility class");
  }

  /**
   * Validates a string input intended for Guivid decoding. Checks: - Not null/empty - Max length -
   * Only safe characters
   *
   * @throws IllegalArgumentException if invalid
   */
  public static void validateInput(final String input) {
    if (input == null) {
      throw new IllegalArgumentException("Input cannot be null");
    }

    if (input.isEmpty()) {
      throw new IllegalArgumentException("Input cannot be empty");
    }

    if (input.length() > MAX_INPUT_LENGTH) {
      throw new IllegalArgumentException(
        "Input too long: " + input.length() + " > " + MAX_INPUT_LENGTH + " chars"
      );
    }

    for (int i = 0; i < input.length(); i++) {
      char c = input.charAt(i);
//      if (IS_DANGEROUS_CHAR.test(c)) {
        throw new IllegalArgumentException(
          "Potentially dangerous character at position " + i + ": '" + c + "' (U+" +
            String.format("%04X", (int) c) + ")"
        );
//      }
    }
  }

  /**
   * Validates input length for Base36 and Crockford's Base32 (must be 13 after cleaning). Strips
   * '-' and ' ' before checking.
   */
  public static void validateLength13(final String input) {
    if (input == null) {
      throw new IllegalArgumentException("Input cannot be null");
    }

    String cleaned = stripNoise(input);
    if (cleaned.length() != EXPECTED_LENGTH_BASE36) {
      throw new IllegalArgumentException(
        "Expected 13 characters (after cleaning), got " + cleaned.length() + ": '" + input + "'"
      );
    }
  }

  /**
   * Validates input length for Base64 URL-safe (must be 12 after cleaning). Strips '-' and ' '
   * before checking.
   */
  public static void validateLength12(final String input) {
    if (input == null) {
      throw new IllegalArgumentException("Input cannot be null");
    }

    String cleaned = stripNoise(input);
    if (cleaned.length() != EXPECTED_LENGTH_BASE64) {
      throw new IllegalArgumentException(
        "Expected 12 characters (after cleaning), got " + cleaned.length() + ": '" + input + "'"
      );
    }
  }

  /**
   * Removes hyphens and spaces (common in human-readable IDs). Does NOT modify original string.
   */
  public static String stripNoise(final String input) {
    if (input == null) return null;
    return input.replace("-", "").replace(" ", "");
  }

  /**
   * Checks if the cleaned string has exactly 13 chars and contains only safe chars. For Base36 and
   * Crockford Base32.
   */
  public static String requireValid13(final String input) {
    validateInput(input);
    validateLength13(input);
    return stripNoise(input);
  }

  /**
   * Checks if the cleaned string has exactly 12 chars and contains only safe chars. For Base64
   * URL-safe.
   */
  public static String requireValid12(final String input) {
    validateInput(input);
    validateLength12(input);
    return stripNoise(input);
  }
}