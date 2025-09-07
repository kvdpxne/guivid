package me.kvdpxne.guivid.codec;

import java.util.function.LongFunction;

/**
 * Encodes 64-bit values into string representations.
 * Part of ISP - separates encoding from decoding.
 */
@FunctionalInterface
public interface Encoder extends LongFunction<String> {
}