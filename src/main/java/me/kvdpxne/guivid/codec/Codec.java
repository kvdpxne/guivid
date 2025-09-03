package me.kvdpxne.guivid.codec;

/**
 * Strategy for encoding and decoding Guivid values to/from string representation.
 */
public interface Codec {

  /**
   * Encodes a 64-bit unsigned value into a string.
   */
  String encode(long value);

  /**
   * Decodes a string into a 64-bit unsigned value.
   *
   * @throws IllegalArgumentException if invalid format
   */
  long decode(String encoded);
}