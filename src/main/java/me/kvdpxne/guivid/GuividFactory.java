package me.kvdpxne.guivid;

import me.kvdpxne.guivid.random.RandomProvider;
import me.kvdpxne.guivid.random.SecureRandomProvider;
import me.kvdpxne.guivid.random.ThreadLocalRandomProvider;

/**
 * Factory for creating Guivid instances.
 * Allows injection of custom {@link RandomProvider}.
 * Provides two default factories:
 * <ul>
 *   <li>{@link #fast()} - high-performance</li>
 *   <li>{@link #secure()} - cryptographically strong</li>
 * </ul>
 */
public final class GuividFactory {

  // === Domyślne fabryki (leniwe, singletony) ===

  private static volatile GuividFactory FAST_INSTANCE;
  private static volatile GuividFactory SECURE_INSTANCE;

  /**
   * Returns a factory using {@link ThreadLocalRandomProvider}.
   * Fast, suitable for high-throughput systems.
   */
  public static GuividFactory fast() {
    GuividFactory instance = FAST_INSTANCE;
    if (instance == null) {
      synchronized (GuividFactory.class) {
        instance = FAST_INSTANCE;
        if (instance == null) {
          FAST_INSTANCE = instance = new GuividFactory(ThreadLocalRandomProvider.INSTANCE);
        }
      }
    }
    return instance;
  }

  /**
   * Returns a factory using {@link SecureRandomProvider}.
   * Cryptographically secure, suitable for tokens, IDs in security contexts.
   */
  public static GuividFactory secure() {
    GuividFactory instance = SECURE_INSTANCE;
    if (instance == null) {
      synchronized (GuividFactory.class) {
        instance = SECURE_INSTANCE;
        if (instance == null) {
          SECURE_INSTANCE = instance = new GuividFactory(SecureRandomProvider.INSTANCE);
        }
      }
    }
    return instance;
  }

  // === Instancja niestatyczna ===

  private final RandomProvider randomProvider;

  /**
   * Creates a new factory with custom random provider.
   */
  public GuividFactory(final RandomProvider randomProvider) {
    this.randomProvider = randomProvider;
  }

  /**
   * Generates a new random Guivid, skipping reserved values (0, 1, 2).
   */
  public Guivid random() {
    long value;
    do {
      value = randomProvider.nextLong();
    } while (isReserved(value));
    return new Guivid(value);
  }

  /**
   * Creates a Guivid from its base36 string representation.
   * Case-insensitive.
   */
  public Guivid from(final String encoded) {
    final long value = GuividCodec.decode(encoded);
    if (isReserved(value)) {
      throw new IllegalArgumentException("Cannot use reserved value: " + encoded);
    }
    return new Guivid(value);
  }

  /**
   * Creates a Guivid from raw long value.
   * Throws if value is reserved.
   */
  public Guivid of(final long value) {
    if (isReserved(value)) {
      throw new IllegalArgumentException("Reserved values 0, 1, 2 are not allowed for user IDs");
    }
    return new Guivid(value);
  }

  // === Prywatne pomocniki ===

  private static boolean isReserved(final long value) {
    return value == 0 || value == 1 || value == 2;
  }
}