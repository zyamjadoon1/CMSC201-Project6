/*
 * Class: CMSC201
 * Instructor: Grigory Grinberg
 * Description: Program 1. A JUnit test class that tests the length, charAt,
 *              substring, and indexOf methods in the java.lang.String class.
 * Due: 12/14/26
 * Platform/compiler: Eclipse IDE, Java, JUnit 4
 * I pledge that I have completed the programming assignment independently.
 *    I have not copied the code from a student or any source.
 *    I have not given my code to any student.
 *    Print your Name here: Zyam Khawaja
 */
package chapter6;

import org.junit.*;
import static org.junit.Assert.*;

public class StringTest {
  private String s;

  @Before
  public void setUp() throws Exception {
    s = "Welcome to Java";
  }

  // ----- length -----
  @Test
  public void testLength() {
    assertEquals(15, s.length());
    assertEquals(0, "".length());
    assertEquals(1, "a".length());
    assertEquals(5, "Hello".length());
  }

  // ----- charAt -----
  @Test
  public void testCharAt() {
    assertEquals('W', s.charAt(0));
    assertEquals('c', s.charAt(3));
    assertEquals('a', s.charAt(s.length() - 1));
    assertEquals(' ', s.charAt(7));
  }

  @Test(expected = StringIndexOutOfBoundsException.class)
  public void testCharAtIndexTooLarge() {
    s.charAt(s.length());
  }

  @Test(expected = StringIndexOutOfBoundsException.class)
  public void testCharAtNegativeIndex() {
    s.charAt(-1);
  }

  // ----- substring -----
  @Test
  public void testSubstringBeginIndex() {
    assertEquals("Welcome to Java", s.substring(0));
    assertEquals("Java", s.substring(11));
    assertEquals("", s.substring(s.length()));
  }

  @Test
  public void testSubstringBeginAndEndIndex() {
    assertEquals("Welcome", s.substring(0, 7));
    assertEquals("to", s.substring(8, 10));
    assertEquals("", s.substring(4, 4));
    assertEquals("W", s.substring(0, 1));
  }

  @Test(expected = StringIndexOutOfBoundsException.class)
  public void testSubstringEndBeforeBegin() {
    s.substring(5, 2);
  }

  @Test(expected = StringIndexOutOfBoundsException.class)
  public void testSubstringEndTooLarge() {
    s.substring(0, s.length() + 1);
  }

  // ----- indexOf -----
  @Test
  public void testIndexOfChar() {
    assertEquals(0, s.indexOf('W'));
    assertEquals(4, s.indexOf('o'));   // first 'o' only
    assertEquals(14, s.indexOf('a', 13)); // search starts at index 13
    assertEquals(-1, s.indexOf('z'));
  }

  @Test
  public void testIndexOfString() {
    assertEquals(0, s.indexOf("Welcome"));
    assertEquals(8, s.indexOf("to"));
    assertEquals(11, s.indexOf("Java"));
    assertEquals(-1, s.indexOf("Python"));
    assertEquals(0, s.indexOf(""));
  }

  @Test
  public void testIndexOfFromIndex() {
    assertEquals(4, s.indexOf("o", 0));
    assertEquals(9, s.indexOf("o", 5));  // skips the 'o' in "Welcome"
    assertEquals(-1, s.indexOf("o", 10));
    assertEquals(-1, s.indexOf("W", 1));
  }

  @Test
  public void testIndexOfIsCaseSensitive() {
    assertEquals(-1, s.indexOf("java"));
    assertEquals(-1, s.indexOf('w'));
  }
}
