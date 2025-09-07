package me.kvdpxne.guivid.jmh;

import java.util.concurrent.TimeUnit;
import me.kvdpxne.guivid.Guivid;
import me.kvdpxne.guivid.GuividCreator;
import me.kvdpxne.guivid.GuividFactory;
import me.kvdpxne.guivid.codec.CodecTypes;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;
import org.openjdk.jmh.annotations.Warmup;

@Fork(1)
@Threads(1)
@State(Scope.Benchmark)
@BenchmarkMode(Mode.Throughput)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 3)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
public class SingleThreadBenchmarks {

  @Benchmark
  public Guivid guivid_fast() {
    return GuividCreator.fast();
  }

  @Benchmark
  public long guivid_fast_as_long() {
    return GuividCreator.fastAsLong();
  }

  @Benchmark
  public String guivid_fast_as_base36() {
    return GuividCreator.fastAsString(CodecTypes.BASE36);
  }

  @Benchmark
  public Guivid guivid_secure() {
    return GuividCreator.secure();
  }

  @Benchmark
  public long guivid_secure_as_long() {
    return GuividCreator.secureAsLong();
  }

  @Benchmark
  public String guivid_secure_as_base36() {
    return GuividCreator.secureAsString(CodecTypes.BASE36);
  }
}
