import java.lang.reflect.Method;
import java.util.Arrays;

/**
 * Main entry point for the Java DSA practice project.
 * It can run any class that exposes a zero-argument solve() method.
 */
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Main <fully.qualified.ClassName>");
            System.out.println("Example: java Main arrays.TwoSumProblem");
            return;
        }

        String className = args[0];
        try {
            Class<?> clazz = Class.forName(className);
            Object instance = clazz.getDeclaredConstructor().newInstance();

            Method solveMethod = Arrays.stream(clazz.getDeclaredMethods())
                    .filter(method -> method.getName().equals("solve") && method.getParameterCount() == 0)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("No zero-argument solve() method found in " + className));

            solveMethod.setAccessible(true);
            solveMethod.invoke(instance);
        } catch (Exception exception) {
            System.err.println("Failed to run problem: " + className);
            exception.printStackTrace();
        }
    }
}
