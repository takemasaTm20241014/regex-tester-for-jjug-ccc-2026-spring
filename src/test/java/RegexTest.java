
import org.junit.jupiter.api.Test;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class RegexTest {

    @Test
    void regexTestSample() {
        // テストする正規表現を定義。
        // 計測ループの中でMatcherオブジェクトの生成コストを省くため、事前に生成して使いまわす。
        Matcher regex1 = Pattern.compile("^(a|b|c|d|e|f|g)+$").matcher("");
        // 正規表現の評価を何回繰り返すかの定義。
        // （処理時間が短すぎると計測時間が小さすぎて比較出来ないため、充分な時間になるように調整。）
        long timesToDo = 500000;

        // 検査対象の文字列を作成。
        StringBuffer temp = new StringBuffer();
        for (int i = 100; i > 0; i--)
            temp.append("abababdedfg");
        String testString = temp.toString();

        // 正規表現のマッチに掛かる時間を計測。
        // スレッド、GC、BLTNコンパイラの影響を分散させるため、外側で複数回ループする。
        for (int i = 4; i > 0; i--) {
            long count = timesToDo;
            // 計測開始
            long startTime = System.currentTimeMillis();
            while (--count > 0)
                // ループ毎に、文字列の先頭から検査したいので、reset()を呼び出して検査位置を初期化する。
                regex1.reset(testString).find();
            // 計測終了
            double seconds = (System.currentTimeMillis() - startTime) / 1000.0;
            System.out.println("Alternation takes " + seconds + " seconds");
        }
    }
}