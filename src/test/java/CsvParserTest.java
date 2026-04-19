import static org.junit.jupiter.api.Assertions.*;

import org.example.CsvParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

class CsvParserTest {

    @Test
    @DisplayName("Parses basic CSV with header and simple rows")
    void parsesBasicCsv() {
        String csv = "name,age\nJosh,23\nAna,21\n";

        List<List<String>> rows = CsvParser.parseCsv(csv);

        assertEquals(List.of(
                List.of("name", "age"),
                List.of("Josh", "23"),
                List.of("Ana", "21")
        ), rows);
    }

    @Test
    @DisplayName("Parses quoted fields containing commas")
    void parsesQuotedFieldsWithCommas() {
        String csv = "name,comment\nJosh,\"Hello, world\"\n";

        List<List<String>> rows = CsvParser.parseCsv(csv);

        assertEquals(List.of(
                List.of("name", "comment"),
                List.of("Josh", "Hello, world")
        ), rows);
    }

    @Test
    @DisplayName("Parses escaped quotes inside quoted fields (\"\" -> \")")
    void parsesEscapedQuotes() {
        String csv = "name,comment\nAna,\"I like \"\"quotes\"\"\"\n";

        List<List<String>> rows = CsvParser.parseCsv(csv);

        assertEquals(List.of(
                List.of("name", "comment"),
                List.of("Ana", "I like \"quotes\"")
        ), rows);
    }

    @Test
    @DisplayName("Parses empty fields and trailing commas")
    void parsesEmptyFieldsAndTrailingCommas() {
        String csv = "a,b,c\n1,,3\n,2,\n4,5,\n";

        List<List<String>> rows = CsvParser.parseCsv(csv);

        assertEquals(List.of(
                List.of("a", "b", "c"),
                List.of("1", "", "3"),
                List.of("", "2", ""),
                List.of("4", "5", "")
        ), rows);
    }

    @Test
    @DisplayName("Parses multiline quoted fields (newlines inside quotes)")
    void parsesMultilineQuotedFields() {
        String csv = "id,notes\n1,\"line 1\nline 2\"\n2,\"ok\"\n";

        List<List<String>> rows = CsvParser.parseCsv(csv);

        assertEquals(List.of(
                List.of("id", "notes"),
                List.of("1", "line 1\nline 2"),
                List.of("2", "ok")
        ), rows);
    }

    @Test
    @DisplayName("Ignores completely empty lines")
    void ignoresEmptyLines() {
        String csv = "\nname,age\nJosh,23\n\nAna,21\n";

        List<List<String>> rows = CsvParser.parseCsv(csv);

        assertEquals(List.of(
                List.of("name", "age"),
                List.of("Josh", "23"),
                List.of("Ana", "21")
        ), rows);
    }

    @Test
    @DisplayName("Handles CRLF (\\r\\n) line endings")
    void handlesCrLf() {
        String csv = "a,b\r\n1,2\r\n3,4\r\n";

        List<List<String>> rows = CsvParser.parseCsv(csv);

        assertEquals(List.of(
                List.of("a", "b"),
                List.of("1", "2"),
                List.of("3", "4")
        ), rows);
    }

    @Test
    @DisplayName("Throws for unclosed quoted field")
    void throwsForUnclosedQuotes() {
        String csv = "a,b\n1,\"oops\n2,ok\n";

        assertThrows(IllegalArgumentException.class, () -> CsvParser.parseCsv(csv));
    }

    @Test
    @DisplayName("Throws for null input")
    void throwsForNullInput() {
        assertThrows(IllegalArgumentException.class, () -> CsvParser.parseCsv(null));
    }
}