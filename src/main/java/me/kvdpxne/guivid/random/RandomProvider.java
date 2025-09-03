package me.kvdpxne.guivid.random;

/**
 * Strategy for generating random long values.
 * Allows plugging in different random sources (e.g. ThreadLocalRandom, SecureRandom).
 */
@FunctionalInterface
public interface RandomProvider {

  /**
   * Generates a cryptographically strong or pseudorandom long value.
   */
  long nextLong();
}