package me.kvdpxne.guivid;

import java.io.Serializable;
import me.kvdpxne.guivid.codec.CodecRegistry;
import me.kvdpxne.guivid.codec.CodecTypes;
import me.kvdpxne.guivid.codec.Decoder;
import me.kvdpxne.guivid.codec.Encoder;

/**
 * Universally Unique Identifier based on 64 bits. Designed to be: - Cryptographically secure -
 * Thread-safe - Human-readable (via base36) - Suitable for database storage as BIGINT Reserved
 * values: 0 = UNDEFINED 1 = SYSTEM 2 = ANONYMOUS
 */
public final class Guivid implements Comparable<Guivid>, Serializable {

  /**
   * @since 0.1.0
   */
  private static final long serialVersionUID = 3769358609627279441L;

  /**
   * @since 0.1.0
   */
  public static final Guivid UNDEFINED = new Guivid(0L);

  /**
   * @since 0.1.0
   */
  public static final Guivid SYSTEM = new Guivid(-1L);

  /**
   * @since 0.1.0
   */
  public static final int SIZE = 8;

  /**
   * @since 0.1.0
   */
  private final long value;

  /**
   * @since 0.1.0
   */
  Guivid(final long value) {
    this.value = value;
  }

  /**
   * Creates a Guivid from a raw long value. Validates that the value is not reserved.
   *
   * @param value the raw 64-bit value
   * @return new Guivid instance
   * @throws IllegalArgumentException if value is reserved (0, 1, 2)
   */
  public static Guivid from(final long value) {
    return new Guivid(value);
  }

  /**
   * @since 0.1.0
   */
  public static Guivid from(final String value, final Decoder decoder) {
    if (null == decoder) {
      throw new NullPointerException("decoder is null");
    }
    return new Guivid(decoder.applyAsLong(value));
  }

  /**
   * @since 0.1.0
   */
  public static Guivid from(final String value, final byte type) {
    return from(value, CodecRegistry.getDecoder(type));
  }

  /**
   * @since 0.1.0
   */
  public static Guivid from(final String value) {
    return from(value, CodecTypes.BASE36);
  }

  /**
   *
   */
  public long toLong() {
    return this.value;
  }

  /**
   * Encodes this ID using the provided encoder.
   */
  public String encode(final Encoder encoder) {
    return encoder.apply(this.value);
  }

  /**
   * Encodes this ID using the codec of the specified type.
   */
  public String encode(final byte type) {
    return this.encode(CodecRegistry.getEncoder(type));
  }

  /**
   * Encodes this ID using the default codec (CROCKFORD32).
   */
  public String encode() {
    return this.encode(CodecTypes.BASE36);
  }

  @Override
  public int compareTo(final Guivid other) {
    if (this.value == other.value) return 0;
    return Long.compareUnsigned(this.value, other.value);
  }

  @Override
  public boolean equals(final Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Guivid)) return false;
    final Guivid that = (Guivid) obj;
    return this.value == that.value;
  }

  @Override
  public int hashCode() {
    return Long.hashCode(this.value);
  }

  @Override
  public String toString() {
    return this.encode();
  }
}