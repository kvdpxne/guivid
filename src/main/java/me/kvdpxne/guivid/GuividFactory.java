package me.kvdpxne.guivid;

import me.kvdpxne.guivid.random.RandomProvider;

public final class GuividFactory {

  private final RandomProvider randomProvider;

  public GuividFactory(final RandomProvider randomProvider) {
    if (null == randomProvider) {
      throw new NullPointerException("Random provider cannot be null");
    }
    this.randomProvider = randomProvider;
  }

  public Guivid create() {
    return new Guivid(this.randomProvider.getAsLong());
  }
}