package me.kvdpxne.guivid.codec;

public final class Base36Codec implements Codec {

  private static final int LENGTH = 13;
  private static final char PAD = '0';

  @Override
  public String encode(final long value) {
    String base36 = Long.toUnsignedString(value, 36);
    if (base36.length() >= LENGTH) return base36;
    return "0".repeat(LENGTH - base36.length()) + base36;
  }

  @Override
  public long decode(final String encoded) {
    if (encoded == null || encoded.isEmpty()) {
      throw new IllegalArgumentException("Input cannot be null or empty");
    }
    try {
      return Long.parseUnsignedLong(encoded.toLowerCase(), 36);
    } catch (final NumberFormatException e) {
      throw new IllegalArgumentException("Invalid base36: " + encoded, e);
    }
  }
}