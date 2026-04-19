# CSV Parser Kata (Java 17)

This kata implements a **minimal CSV parser** that converts a CSV string into a list of rows and fields.

It answers a simple question:

> Given a CSV text input, how can we reliably parse rows and columns while supporting quoted fields, escaped quotes, and multiline values?

---

## Core Idea

The parser processes the input **character by character** using a small **state machine**:

- When **not** inside quotes, commas and newlines act as separators.
- When **inside** quotes, commas and newlines are treated as **literal characters**.

This approach supports real-world CSV features without relying on regex or naive `split()` calls.

---

## Implementation Details (based on this code)

### Function
`List<List<String>> parseCsv(String csv)`

- Input must be non-null (`null` → `IllegalArgumentException`)
- Separator: comma `,`
- Fields:
    - Unquoted fields are parsed until a comma or newline
    - Quoted fields start/end with `"` and may contain commas and newlines

### Quoted Field Rules
- A quoted field is opened by `"` and closed by a matching `"` (when not escaped)
- Escaped quotes inside quoted fields are represented by `""` and parsed as a single `"` character
    - Example: `"I like ""quotes"""` → `I like "quotes"`

### Line Endings
- Supports both:
    - `\n` (LF)
    - `\r\n` (CRLF)

### Empty Fields
- Supports empty fields:
    - `1,,3` → `["1", "", "3"]`
    - `4,5,` → `["4", "5", ""]`

### Empty Lines
- Completely empty lines are **ignored** (not included as empty rows)

### Invalid CSV
- If the input ends while still inside a quoted field → throws `IllegalArgumentException`
    - Example: `1,"oops` (missing closing quote)

---

## Function Signature

`List<List<String>> parseCsv(String csv)`

---

## Examples

### Quoted fields with commas
Input:
`Josh,"Hello, world"`

Output row:
`["Josh", "Hello, world"]`

### Escaped quotes
Input:
`"I like ""quotes"""`

Output field:
`I like "quotes"`

### Multiline quoted fields
Input:
```text
1,"line 1
lin "
```
Output field:
`line 1\nline 2`
## Test Coverage (included)
### The test suite validates
- Basic parsing (headers + rows)
- Quoted fields with commas
- Escaped quotes ("" -> ")
- Empty fields and trailing commas
- Multiline quoted fields (newlines inside quotes)
- Ignoring empty lines
- CRLF handling
- Invalid CSV detection (unclosed quotes)
- Null input validation