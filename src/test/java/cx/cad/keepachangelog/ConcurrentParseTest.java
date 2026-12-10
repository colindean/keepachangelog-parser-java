/**
 * Copyright 2026 Colin Dean
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package cx.cad.keepachangelog;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentParseTest {

    private static final int THREADS = 8;
    private static final int PARSES_PER_THREAD = 50;
    private static final int ENTRIES = 50;

    @Test
    public void test_parsers_on_many_threads_get_the_same_dates() throws Exception {
        SyntheticChangelog changelog = SyntheticChangelog.withEntries(ENTRIES);
        Map<String, Date> expectedDates = changelog.getExpectedDates();
        String text = changelog.getMarkdown();

        CountDownLatch start = new CountDownLatch(1);
        Callable<List<String>> parseRepeatedly = () -> {
            List<String> problems = new ArrayList<>();
            start.await();
            for (int i = 0; i < PARSES_PER_THREAD; i++) {
                try {
                    for (ChangelogEntry entry : new ChangelogParser().parse(text).getEntries()) {
                        Date expected = expectedDates.get(entry.getVersion());
                        if (!expected.equals(entry.getDate())) {
                            problems.add(String.format("%s: expected %s but got %s",
                                    entry.getVersion(), expected, entry.getDate()));
                        }
                    }
                } catch (RuntimeException e) {
                    problems.add(e.toString());
                }
            }
            return problems;
        };

        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        List<String> problems = new ArrayList<>();
        try {
            List<Future<List<String>>> results = new ArrayList<>();
            for (int i = 0; i < THREADS; i++) {
                results.add(executor.submit(parseRepeatedly));
            }
            start.countDown();
            for (Future<List<String>> result : results) {
                problems.addAll(result.get());
            }
        } finally {
            executor.shutdownNow();
        }

        assertTrue(problems.isEmpty(), () -> String.format("%d problems, the first being: %s",
                problems.size(), problems.subList(0, Math.min(5, problems.size()))));
    }
}
