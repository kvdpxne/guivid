package me.kvdpxne.guivid.random;

import java.security.SecureRandom;
import me.kvdpxne.guivid.Guivid;

/**
 * Cryptographically secure random provider. Slower, but safe for security-sensitive contexts.
 */
public enum SecureRandomProvider implements RandomProvider {

  INSTANCE;

  private final SecureRandom secureRandom = new SecureRandom();

  @Override
  public long getAsLong() {
    final byte[] bytes = new byte[Guivid.SIZE];
    this.secureRandom.nextBytes(bytes);

    // Szybkie bit shifting zamiast ByteBuffer
    return ((long) (bytes[0] & 0xFF) << 56) |
      ((long) (bytes[1] & 0xFF) << 48) |
      ((long) (bytes[2] & 0xFF) << 40) |
      ((long) (bytes[3] & 0xFF) << 32) |
      ((long) (bytes[4] & 0xFF) << 24) |
      ((long) (bytes[5] & 0xFF) << 16) |
      ((long) (bytes[6] & 0xFF) << 8) |
      ((long) (bytes[7] & 0xFF));
  }
}