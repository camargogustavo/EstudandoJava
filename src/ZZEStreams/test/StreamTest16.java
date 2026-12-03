package ZZEStreams.test;

import java.util.stream.LongStream;
import java.util.stream.Stream;

public class StreamTest16 {
    public static void main(String[] args) {
       System.out.println(Runtime.getRuntime().availableProcessors());
       long nu = 1_000_000;
       sumFor(nu);
       sumStreamIterate(nu);
       sumParallelStreamIterate(nu);
       sumLongStreamIterate(nu);
       sumParallelLongStreamIterate(nu);

    }
    public static void sumFor(long num){
        System.out.println("Sum for");
        long result =0;
        long init = System.currentTimeMillis();
        for (long i =0; i <= num; i++){
            result += i;
        }
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + "ms");
    }

    public static void sumStreamIterate(long num){
        System.out.println("Sum  StreamIterate");
        long init = System.currentTimeMillis();
        long result = Stream.iterate(1l, i -> i + 1).limit(num).reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + "ms");
    }

    public static void sumParallelStreamIterate(long num){
        System.out.println("Sum ParallelStreamIterate");
        long init = System.currentTimeMillis();
        long result = Stream.iterate(1l, i -> i + 1).limit(num).parallel().reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + "ms");
    }

    public static void sumLongStreamIterate(long num){
        System.out.println("Sum LongStream");
        long init = System.currentTimeMillis();
        long result = LongStream.rangeClosed(1L, num).reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + "ms");
    }

    public static void sumParallelLongStreamIterate(long num){
        System.out.println("Sum sumParallelLongStreamIterate");
        long init = System.currentTimeMillis();
        long result = LongStream.rangeClosed(1L, num).parallel().reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end-init) + "ms");
    }

}
