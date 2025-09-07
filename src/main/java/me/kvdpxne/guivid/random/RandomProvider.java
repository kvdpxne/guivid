package me.kvdpxne.guivid.random;

import java.util.function.LongSupplier;

/**
 * Strategy for generating random long values.
 * Allows plugging in different random sources (e.g. ThreadLocalRandom, SecureRandom).
 */
@FunctionalInterface
public interface RandomProvider extends LongSupplier {
}