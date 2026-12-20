package dsa;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class P004_GroupAnagramsTest {

    private final P004_GroupAnagrams solver = new P004_GroupAnagrams();

    @Test
    void standardCase() {
        var result = solver.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        assertEquals(3, result.size());
    }

    @Test
    void emptyAndSingleString() {
        assertEquals(List.of(List.of("")), solver.groupAnagrams(new String[]{""}));
        assertEquals(List.of(List.of("a")), solver.groupAnagrams(new String[]{"a"}));
    }

    @Test
    void nullAndEmptyArray() {
        assertTrue(solver.groupAnagrams(null).isEmpty());
        assertTrue(solver.groupAnagrams(new String[0]).isEmpty());
    }

    @Test
    void duplicateStrings() {
        var result = solver.groupAnagrams(new String[]{"abc", "abc", "bca"});
        assertEquals(1, result.size());
        assertEquals(3, result.get(0).size());
    }
}
