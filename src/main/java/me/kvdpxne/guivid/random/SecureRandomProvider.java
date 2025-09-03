package me.kvdpxne.guivid.random;

import java.security.SecureRandom;

/**
 * Cryptographically secure random provider.
 * Slower, but safe for security-sensitive contexts.
 */
public enum SecureRandomProvider implements RandomProvider {
  INSTANCE;

  private final SecureRandom secureRandom = new SecureRandom();

  @Override
  public long nextLong() {
    return secureRandom.nextLong();
  }
}