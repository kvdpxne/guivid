package me.kvdpxne.guivid.random;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Fast random provider using ThreadLocalRandom.
 * Best for high-throughput, non-security-critical use.
 */
public enum ThreadLocalRandomProvider implements RandomProvider {
  INSTANCE;

  @Override
  public long getAsLong() {
    return ThreadLocalRandom.current().nextLong();
  }
}