/*
 * Class: CMSC201
 * Instructor: Grigory Grinberg
 * Description: Program 2. A JUnit test class that tests the isPrime method
 *              in PrimeNumberMethod.java (Listing 6.7).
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

public class PrimeNumberMethodTest {

  @Before
  public void setUp() throws Exception {
  }

  @Test
  public void testSmallPrimes() {
    assertTrue(PrimeNumberMethod.isPrime(2));
    assertTrue(PrimeNumberMethod.isPrime(3));
    assertTrue(PrimeNumberMethod.isPrime(5));
    assertTrue(PrimeNumberMethod.isPrime(7));
    assertTrue(PrimeNumberMethod.isPrime(11));
    assertTrue(PrimeNumberMethod.isPrime(13));
  }

  @Test
  public void testLargerPrimes() {
    assertTrue(PrimeNumberMethod.isPrime(97));
    assertTrue(PrimeNumberMethod.isPrime(101));
    assertTrue(PrimeNumberMethod.isPrime(7919));
  }

  @Test
  public void testEvenNumbersAreNotPrime() {
    assertFalse(PrimeNumberMethod.isPrime(4));
    assertFalse(PrimeNumberMethod.isPrime(6));
    assertFalse(PrimeNumberMethod.isPrime(100));
  }

  @Test
  public void testOddCompositeNumbers() {
    assertFalse(PrimeNumberMethod.isPrime(9));
    assertFalse(PrimeNumberMethod.isPrime(15));
    assertFalse(PrimeNumberMethod.isPrime(25));
    assertFalse(PrimeNumberMethod.isPrime(49));
    assertFalse(PrimeNumberMethod.isPrime(91)); // 7 * 13
  }

  @Test
  public void testSquaresOfPrimes() {
    assertFalse(PrimeNumberMethod.isPrime(4));
    assertFalse(PrimeNumberMethod.isPrime(121));
    assertFalse(PrimeNumberMethod.isPrime(169));
  }

  @Test
  public void testFirstFiftyPrimes() {
    // the 1st prime is 2 and the 50th prime is 229
    int count = 0;
    int lastPrime = 0;
    for (int n = 2; count < 50; n++) {
      if (PrimeNumberMethod.isPrime(n)) {
        count++;
        lastPrime = n;
      }
    }
    assertEquals(50, count);
    assertEquals(229, lastPrime);
  }
}