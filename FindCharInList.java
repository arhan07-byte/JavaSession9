import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindCharInList{
    public static void main(String[] args) {
        String[] words={"leet","code"};char x='e';
        List<Integer> collected=IntStream.range(0,words.length)
        .filter(index->words[index].indexOf(x)!=1).boxed().collect(Collectors.toList());
        System.out.println(collected);
    }
}