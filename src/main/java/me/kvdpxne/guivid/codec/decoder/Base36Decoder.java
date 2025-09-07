package me.kvdpxne.guivid.codec.decoder;

import me.kvdpxne.guivid.codec.Decoder;
import me.kvdpxne.guivid.codec.dictionary.Base36Dictionary;
import me.kvdpxne.guivid.codec.strategy.AbstractDecodingStrategy;

public final class Base36Decoder implements Decoder {

  private final Base36DecodingStrategy strategy;

  /**
   * Creates a new decoder with default Base36 alphabet.
   */
  public Base36Decoder() {
    this.strategy = DefaultStrategyHolder.INSTANCE;
  }

  /**
   * Creates a new decoder with custom alphabet.
   */
  public Base36Decoder(final byte[] alphabet) {
    this.strategy = new Base36DecodingStrategy(alphabet);
  }

  @Override
  public long applyAsLong(final String encoded) {
    return strategy.decode(encoded);
  }

  private static final class Base36DecodingStrategy extends AbstractDecodingStrategy {
    private static final int LENGTH = 13;

    Base36DecodingStrategy() {
      super(Base36Dictionary.getDefaultAlphabet(), LENGTH);
    }

    Base36DecodingStrategy(final byte[] alphabet) {
      super(alphabet, LENGTH);
    }

    @Override
    protected int getAlphabetSize() {
      return 36;
    }
  }

  private static final class DefaultStrategyHolder {
    static final Base36DecodingStrategy INSTANCE = new Base36DecodingStrategy();
  }
}
