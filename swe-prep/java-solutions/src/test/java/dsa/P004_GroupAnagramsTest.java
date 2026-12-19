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
}
