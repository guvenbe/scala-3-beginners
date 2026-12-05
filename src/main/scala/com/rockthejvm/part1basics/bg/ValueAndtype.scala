package com.rockthejvm.part1basics.bg

object ValueAndTypes {

  val maeaningofLife = 42
  var aVariable = 2
  val aBoolean = false
  val aChar: Char = 'A'
  val aString: String = "scala"

// Literal suffixes you'll use in the course:
  /*
┌─────────┬───────┬──────┬──────────────────────────────────────────────┐
│  Type   │ Bytes │ Bits │                    Range                     │
├─────────┼───────┼──────┼──────────────────────────────────────────────┤
│ Byte    │ 1     │ 8    │ −2^7 … 2^7−1 → −128 … 127                    │
├─────────┼───────┼──────┼──────────────────────────────────────────────┤
│ Short   │ 2     │ 16   │ −2^15 … 2^15−1 → −32,768 … 32,767            │
├─────────┼───────┼──────┼──────────────────────────────────────────────┤
│ Char    │ 2     │ 16   │ 0 … 2^16−1 → 0 … 65,535 (unsigned, a UTF-16  │
│         │       │      │ code unit)                                   │
├─────────┼───────┼──────┼──────────────────────────────────────────────┤
│ Int     │ 4     │ 32   │ −2^31 … 2^31−1 → about ±2.1 billion          │
├─────────┼───────┼──────┼──────────────────────────────────────────────┤
│ Long    │ 8     │ 64   │ −2^63 … 2^63−1 → about ±9.2 × 10^18          │
├─────────┼───────┼──────┼──────────────────────────────────────────────┤
│ Float   │ 4     │ 32   │ about ±3.4 × 10^38, ~7 significant digits    │
├─────────┼───────┼──────┼──────────────────────────────────────────────┤
│ Double  │ 8     │ 64   │ about ±1.8 × 10^308, ~15–16 significant      │
│         │       │      │ digits                                       │
├─────────┼───────┼──────┼──────────────────────────────────────────────┤
│ Boolean │ —     │ —    │ true / false (the JVM doesn't fix its size)  │
└─────────┴───────┴──────┴──────────────────────────────────────────────┘

The rule: bits = bytes × 8. A signed type with n bits ranges from −2^(n−1) to 2^(n−1) − 1, because one bit holds the sign.
   */
  val b: Byte = 127
  val s: Short = 4613
  val i = 42 // Int is the default for whole numbers
  val l = 42L // L makes it a Long
  val f = 2.0f // f makes it a Float
  val d = 3.14 // Double is the default for decimals
  def main(args: Array[String]): Unit = {
    println(Short.MinValue) // -32768
    println(Short.MaxValue) // 32767
    println(Int.MaxValue) // 2147483647
    println(Long.MaxValue) // 9223372036854775807:w
    println("Hello, world!")

  }
}
