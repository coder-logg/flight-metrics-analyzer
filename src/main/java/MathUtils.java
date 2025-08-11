import java.util.List;

public class MathUtils {
    public static int calculateMedian(List<Integer> list) {
        return list.size() % 2 == 0 ?
                list.stream()
                        .sorted()
                        .skip(list.size() / 2 - 1)
                        .limit(2)
                        .reduce((a, b) -> (a + b) / 2).get()
                : list.stream().sorted().toList().get(list.size() / 2);
    }
}
