package me.kvdpxne.guivid;

import me.kvdpxne.guivid.codec.CodecRegistry;
import me.kvdpxne.guivid.codec.CodecTypes;
import me.kvdpxne.guivid.random.SecureRandomProvider;
import me.kvdpxne.guivid.random.ThreadLocalRandomProvider;

public final class GuividCreator {

  /**
   * Generates a new random Guivid using fast strategy.
   */
  public static Guivid fast() {
    return FastHolder.INSTANCE.create();
  }

  /**
   * Generates a new random Guivid using fast strategy and returns its raw long value.
   */
  public static long fastAsLong() {
    return ThreadLocalRandomProvider.INSTANCE.getAsLong();
  }

  /**
   * Generates a new random Guivid using fast strategy and encodes it with the given codec type.
   * Uses default codec (CROCKFORD32) if no type specified.
   */
  public static String fastAsString() {
    return fastAsString(CodecTypes.BASE36);
  }

  /**
   * @since 0.1.0
   */
  public static String fastAsString(final byte type) {
    return CodecRegistry.getEncoder(type).apply(fastAsLong());
  }

  /**
   * Generates a new random Guivid using secure strategy.
   */
  public static Guivid secure() {
    return SecureHolder.INSTANCE.create();
  }

  /**
   * Generates a new random Guivid using secure strategy and returns its raw long value.
   */
  public static long secureAsLong() {
    return SecureRandomProvider.INSTANCE.getAsLong();
  }

  /**
   * Generates a new random Guivid using secure strategy and encodes it with the given codec type.
   * Uses default codec (CROCKFORD32) if no type specified.
   */
  public static String secureAsString() {
    return secureAsString(CodecTypes.BASE36);
  }

  /**
   * @since 0.1.0
   */
  public static String secureAsString(final byte type) {
    return CodecRegistry.getEncoder(type).apply(secureAsLong());
  }

  private static final class FastHolder {
    static final GuividFactory INSTANCE = new GuividFactory(ThreadLocalRandomProvider.INSTANCE);
  }

  private static final class SecureHolder {
    static final GuividFactory INSTANCE = new GuividFactory(SecureRandomProvider.INSTANCE);
  }
}
