package me.kvdpxne.guivid.codec.encoder;

import me.kvdpxne.guivid.codec.Encoder;
import me.kvdpxne.guivid.codec.dictionary.Base36Dictionary;
import me.kvdpxne.guivid.codec.strategy.AbstractEncodingStrategy;

/**
 * Base36 encoder using optimized byte array operations.
 */
public final class Base36Encoder implements Encoder {

  private final Base36EncodingStrategy strategy;

  public Base36Encoder() {
    this.strategy = DefaultStrategyHolder.INSTANCE;
  }

  public Base36Encoder(final byte[] alphabet) {
    this.strategy = new Base36EncodingStrategy(alphabet);
  }

  @Override
  public String apply(final long value) {
    return strategy.encode(value);
  }

  // Inner strategy class
  private static final class Base36EncodingStrategy extends AbstractEncodingStrategy {
    private static final int LENGTH = 13;

    Base36EncodingStrategy() {
      super(Base36Dictionary.getDefaultAlphabet(), LENGTH);
    }

    Base36EncodingStrategy(final byte[] alphabet) {
      super(alphabet, LENGTH);
    }

    @Override
    protected int getAlphabetSize() {
      return 36;
    }
  }

  private static final class DefaultStrategyHolder {
    static final Base36EncodingStrategy INSTANCE = new Base36EncodingStrategy();
  }
}