package com.example;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;

import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Thread)
public class RegexBenchmark {

    // 入力文字列の「a」の長さを 5, 10, 15, 20 と変化させて、実行時間の変化を計測する。
    @Param({"5", "10", "15", "20"})
    private int aCount;
    private String targetString;
    private Matcher matcher;

    // 文字列の生成や正規表現のコンパイルなど、測定対象外の処理はここで行う。
    @Setup
    public void setup() {
        // バックトラックの回数が入力文字aの数Nに対して 3^N で増えていく正規表現
        matcher = Pattern.compile("((a+)+)+b").matcher("");

        // 正規表現のマッチングを失敗するようにして、
        // 正規表現エンジンがすべての組み合わせ（バックトラック）を試し尽くすことを強制し、
        // 最悪ケースの時間を計測する。
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < aCount; i++) {
            sb.append('a');
        }
        sb.append('c');
        targetString = sb.toString();
    }

    // JMHで測定する部分。matcher.reset()で中身を入れ替えて実行。
    @Benchmark
    public boolean testRegexMatch() {
        return matcher.reset(targetString).matches();
    }
}
