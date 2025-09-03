package me.kvdpxne.guivid;

import java.io.Serializable;

/**
 * Universally Unique Identifier based on 64 bits.
 * Designed to be:
 * - Cryptographically secure
 * - Thread-safe
 * - Human-readable (via base36)
 * - Suitable for database storage as BIGINT
 *
 * Reserved values:
 *   0 = UNDEFINED
 *   1 = SYSTEM
 *   2 = ANONYMOUS
 */
public final class Guivid
  implements Comparable<Guivid>, Serializable {

  private static final long serialVersionUID = 1L;

  public static final Guivid UNDEFINED   = new Guivid(0L);
  public static final Guivid SYSTEM      = new Guivid(1L);
  public static final Guivid ANONYMOUS   = new Guivid(2L);

  private final long value;

  Guivid(final long value) {
    this.value = value;
  }

  public long value() {
    return this.value;
  }

  public static void main(String[] args) {
    for (int i = 0; i < 1_000; i++) {
      Guivid uid = GuividFactory.fast().random();
      System.out.println(uid.value());
      System.out.println(uid.encode());
      // 30xwkdh1zve7m
    }
    System.out.println(GuividCodec.encode(0));
  }

  /**
   * Encodes this ID into a case-insensitive base36 string.
   * Uses unsigned interpretation to avoid '-' sign.
   */
  public String encode() {
    return GuividCodec.encode(this.value);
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
    return "Guivid{" + encode() + "}";
  }
}