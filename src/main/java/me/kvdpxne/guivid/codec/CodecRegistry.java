package me.kvdpxne.guivid.codec;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import me.kvdpxne.guivid.codec.decoder.Base58Decoder;
import me.kvdpxne.guivid.codec.encoder.Base36Encoder;
import me.kvdpxne.guivid.codec.decoder.Base36Decoder;
import me.kvdpxne.guivid.codec.encoder.Base58Encoder;
import me.kvdpxne.guivid.codec.encoder.Base62Encoder;
import me.kvdpxne.guivid.codec.decoder.Base62Decoder;

public final class CodecRegistry {

  private CodecRegistry() {
    throw new UnsupportedOperationException("Utility class");
  }

  /**
   * @since 0.1.0
   */
  private static final Encoder DEFAULT_ENCODER = new Base36Encoder();

  /**
   * @since 0.1.0
   */
  private static final Decoder DEFAULT_DECODER = new Base36Decoder();

  /**
   * @since 0.1.0
   */
  private static final ConcurrentMap<Byte, Encoder> ENCODERS = new ConcurrentHashMap<>();

  /**
   * @since 0.1.0
   */
  private static final ConcurrentMap<Byte, Decoder> DECODERS = new ConcurrentHashMap<>();

  static {
    //
    registerStandardCodec(CodecTypes.BASE62, new Base62Encoder(), new Base62Decoder());
    registerStandardCodec(CodecTypes.BASE58, new Base58Encoder(), new Base58Decoder());
  }

  /**
   * Registers a codec for the given type. Standard types (1-127) cannot be overridden.
   */
  public static void registerCodec(
    final byte type,
    final Encoder encoder,
    final Decoder decoder) {

    if (type <= CodecTypes.RESERVED_MAX && type > 0) {
      throw new IllegalArgumentException(
        "Cannot override standard codec type: " + type);
    }

    // ConcurrentHashMap jest thread-safe
    if (ENCODERS.putIfAbsent(type, encoder) != null) {
      throw new IllegalArgumentException("Encoder already registered for type: " + type);
    }

    if (DECODERS.putIfAbsent(type, decoder) != null) {
      // Cofnij rejestrację encodera jeśli decoder już istnieje
      ENCODERS.remove(type);
      throw new IllegalArgumentException("Decoder already registered for type: " + type);
    }
  }

  /**
   * Gets the encoder for the given type. Optimized for default CROCKFORD32 encoder.
   */
  public static Encoder getEncoder(final byte type) {
    if (type == CodecTypes.BASE36) {
      return DEFAULT_ENCODER;
    }

    final Encoder encoder = ENCODERS.get(type);
    if (encoder == null) {
      throw new IllegalArgumentException("No encoder registered for type: " + type);
    }
    return encoder;
  }

  /**
   * Gets the decoder for the given type. Optimized for default CROCKFORD32 decoder.
   */
  public static Decoder getDecoder(final byte type) {
    if (type == CodecTypes.BASE36) {
      return DEFAULT_DECODER;
    }

    final Decoder decoder = DECODERS.get(type);
    if (decoder == null) {
      throw new IllegalArgumentException("No decoder registered for type: " + type);
    }
    return decoder;
  }

  // === Private helpers ===

  private static void registerStandardCodec(
    final byte type,
    final Encoder encoder,
    final Decoder decoder) {

    ENCODERS.put(type, encoder);
    DECODERS.put(type, decoder);
  }
}