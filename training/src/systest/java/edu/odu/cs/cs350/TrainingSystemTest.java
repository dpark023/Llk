package edu.odu.cs.cs350;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/*
 Runs the trainer main in a separate JVM.
*/
public class TrainingSystemTest {

    private static final String TRAINER_MAIN = "edu.odu.cs.cs350.ACMTrainingSetBuilder";

    @Test
    public void trainerRunsAndExitsZero() throws Exception {
        File input = new File("training/src/systest/data/sample-input.txt");
        String arg = input.exists() ? input.getAbsolutePath() : input.getPath();

        ProcessResult res = runMainProcess(TRAINER_MAIN, List.of(arg));
        if (res.exitCode != 0) {
            File jar = findFirstJar(new File("training/build/libs"));
            if (jar != null) res = runJarProcess(jar, List.of(arg));
        }

        assertEquals(0, res.exitCode, "Trainer did not exit 0. Output:\n" + res.output);
    }

    private ProcessResult runMainProcess(String mainClass, List<String> args) throws IOException, InterruptedException {
        String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
        String classpath = System.getProperty("java.class.path");

        List<String> cmd = new ArrayList<>();
        cmd.add(javaBin);
        cmd.add("-cp");
        cmd.add(classpath);
        cmd.add(mainClass);
        cmd.addAll(args);

        return runProcess(cmd);
    }

    private ProcessResult runJarProcess(File jar, List<String> args) throws IOException, InterruptedException {
        String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";

        List<String> cmd = new ArrayList<>();
        cmd.add(javaBin);
        cmd.add("-jar");
        cmd.add(jar.getAbsolutePath());
        cmd.addAll(args);

        return runProcess(cmd);
    }

    private ProcessResult runProcess(List<String> command) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.redirectErrorStream(true);
        Process p = pb.start();

        String output;
        try (InputStream in = p.getInputStream(); ByteArrayOutputStream bout = new ByteArrayOutputStream()) {
            byte[] buf = new byte[4096];
            int r;
            while ((r = in.read(buf)) != -1) bout.write(buf, 0, r);
            output = new String(bout.toByteArray(), StandardCharsets.UTF_8);
        } catch (IOException ioe) {
            output = "Failed to capture output: " + ioe.getMessage();
        }

        int exit = p.waitFor();
        return new ProcessResult(exit, output);
    }

    private File findFirstJar(File dir) {
        if (dir == null || !dir.exists() || !dir.isDirectory()) return null;
        File[] jars = dir.listFiles((d, name) -> name.endsWith(".jar"));
        if (jars == null || jars.length == 0) return null;
        return jars[0];
    }

    private static class ProcessResult {
        final int exitCode;
        final String output;
        ProcessResult(int exitCode, String output) { this.exitCode = exitCode; this.output = output; }
    }
}
