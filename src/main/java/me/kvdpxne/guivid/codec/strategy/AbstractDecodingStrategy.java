package me.kvdpxne.guivid.codec.strategy;

import me.kvdpxne.guivid.validator.AlphabetValidator;

/**
 * Abstract base class for decoding strategies.
 */
public abstract class AbstractDecodingStrategy {

  protected final int encodedLength;
  protected final byte[] decodeTable = new byte[128];

  protected AbstractDecodingStrategy(final byte[] alphabet, final int encodedLength) {
    AlphabetValidator.validateAlphabet(alphabet, getAlphabetSize());
    AlphabetValidator.validateNoDuplicates(alphabet);
    this.encodedLength = encodedLength;
    
    // Initialize decode table with -1 (invalid)
    for (int i = 0; i < decodeTable.length; i++) {
      decodeTable[i] = -1;
    }
    
    // Build lookup table
    for (int i = 0; i < alphabet.length; i++) {
      byte c = alphabet[i];
      decodeTable[c] = (byte) i;
    }
  }

  /**
   * Returns the size of the alphabet (e.g., 36 for Base36, 62 for Base62).
   */
  protected abstract int getAlphabetSize();

  /**
   * Decodes string to 64-bit value.
   */
  public long decode(final String encoded) {
    if (encoded == null) {
      throw new NumberFormatException("Cannot parse null string");
    }

    int len = encoded.length();
    if (len == 0) {
      throw new NumberFormatException("Empty string");
    }

    // Sprawdź znak minus
    if (encoded.charAt(0) == '-') {
      throw new NumberFormatException("Illegal leading minus sign on unsigned string " + encoded);
    }

    // Obsługa znaku plus
    int startIndex = 0;
    if (encoded.charAt(0) == '+') {
      if (len == 1) {
        throw new NumberFormatException("String contains only plus sign");
      }
      startIndex = 1;
    }

    // Walidacja radixu
    if (36 < Character.MIN_RADIX || 36 > Character.MAX_RADIX) {
      throw new NumberFormatException("Radix out of range: " + 36);
    }

    // Optymalizacja dla małych liczb
    if (len - startIndex <= 12 || (36 == 10 && len - startIndex <= 18)) {
      return Long.parseLong(encoded.substring(startIndex), 36);
    }

    // Użyjemy podejścia z akumulacją wartości z kontrolą przepełnienia
    long result = 0;
    boolean lock = false;
    for (int i = startIndex; i < len; i++) {
      char x = encoded.charAt(i);
      if ('0' == x && !lock) {
        continue;
      }
      lock = true;
      int digit = Character.digit(x, 36);
      if (digit < 0) {
        throw new NumberFormatException("Invalid digit at position " + i + ": " + encoded.charAt(i));
      }

      // Sprawdź przepełnienie przed mnożeniem
      if (willOverflow(result, digit)) {
        throw new NumberFormatException("String value " + encoded + " exceeds range of unsigned long.");
      }

      result = result * 36 + digit;
    }

    return result;
  }

  /**
   * Sprawdza czy operacja (result * radix + digit) spowoduje przepełnienie unsigned long.
   */
  private static boolean willOverflow(long result, int digit) {
    // Dla unsigned long maksymalna wartość to 2^64 - 1

    // Sprawdź czy result * radix przepełni się
    if (result > 0) {
      // Oblicz maksymalną wartość, którą możemy pomnożyć
      long maxDivRadix = Long.divideUnsigned(-1L, 36);
      if (Long.compareUnsigned(result, maxDivRadix) > 0) {
        return true;
      }

      // Sprawdź czy po dodaniu digit będzie przepełnienie
      long maxBeforeAdd = Long.remainderUnsigned(-1L, 36);
      if (Long.compareUnsigned(result, maxDivRadix) == 0 && digit > maxBeforeAdd) {
        return true;
      }
    }

    return false;
  }

  /**
   * Gets the encoded length for this strategy.
   */
  public int getEncodedLength() {
    return encodedLength;
  }
}