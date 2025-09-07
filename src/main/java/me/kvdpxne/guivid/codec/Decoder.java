package me.kvdpxne.guivid.codec;

import java.util.function.ToLongFunction;

/**
 * Decodes string representations into 64-bit values.
 * Part of ISP - separates decoding from encoding.
 */
@FunctionalInterface
public interface Decoder extends ToLongFunction<String> {
}