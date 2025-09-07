package me.kvdpxne.guivid.codec.decoder;

import me.kvdpxne.guivid.codec.Decoder;

/**
 * Highly optimized Base58 decoder using lookup tables.
 * Decodes 11-character strings to 64-bit values.
 * Alphabet: 123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz
 */
public final class Base58Decoder implements Decoder {

  // Reverse lookup table (ASCII size)
  private static final byte[] DECODE_TABLE = new byte[128];
  
  static {
    // Initialize with -1 (invalid)
    for (int i = 0; i < DECODE_TABLE.length; i++) {
      DECODE_TABLE[i] = -1;
    }
    
    // Valid Base58 characters
    String alphabet = "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz";
    for (int i = 0; i < alphabet.length(); i++) {
      DECODE_TABLE[alphabet.charAt(i)] = (byte) i;
    }
  }

  @Override
  public long applyAsLong(final String encoded) {
    if (encoded == null || encoded.length() != 11) {
      throw new IllegalArgumentException("Invalid Base58 string length: " + 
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
        throw new IllegalArgumentException("Invalid Base58 character: " + c);
      }
      
      result = result * 58 + value;
    }
    
    return result;
  }
}