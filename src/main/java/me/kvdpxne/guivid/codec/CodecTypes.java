package me.kvdpxne.guivid.codec;

/**
 * Registry of standard codec type identifiers.
 * Use these constants when encoding/decoding Guivid values.
 * 
 * <p>Custom codec types can be defined by other modules using values
 * outside the reserved range (0-127).</p>
 * 
 * <p>Example usage:</p>
 * <pre>
 * String encoded = id.encode(CodecTypes.BASE62);
 * Guivid decoded = GuividFactory.from(encoded, CodecTypes.BASE62);
 * </pre>
 */
public final class CodecTypes {

  private CodecTypes() {
    throw new UnsupportedOperationException("Constants class");
  }

  // === Standard codec types ===
  
  /** Base36 codec: 0-9, a-z (13 characters) */
  public static final byte BASE36 = 1;
  
  /** Base62 codec: 0-9, A-Z, a-z (11 characters) */
  public static final byte BASE62 = 2;
  
  /** Base64 URL-safe: A-Z, a-z, 0-9, -, _ (12 characters) */
  public static final byte BASE58 = 3;

  // === Reserved range ===
  
  /** 
   * Reserved range for standard codecs: 1-127
   * Custom codecs should use values >= 128
   */
  public static final byte RESERVED_MAX = 127;
}