package com.rockthejvm.part1basics.bg

object Functions {

  def aFunction(a: String, b: Int): String = {
    a + " " + b
  }
  val aFunctionInvocation = aFunction("Scala", 999999)

  def main(args: Array[String]): Unit = {
    println("Hello, world!")
    println(aFunctionInvocationNoParameter)
    println(aFunctionInvocationNoParameter2)
    println(stringConcatinationInvocation)
    println(greeting("Bora", 10))
  }

  def noArgFunction() = 42
  def noArgFunction2 = 43

  val aFunctionInvocationNoParameter = noArgFunction()
  val aFunctionInvocationNoParameter2 = noArgFunction2

  // recursive functions
  /*
    sc("scala", 3) = scala + sc("scala", 2) = "scala" + "scalascala" = "scalascalascala"
    sc("scala", 2) = scala + sc("scala", 1) = "scala" + "scala" ="scalascala"
    sc("scala", 1) = scala
   *
   *
   * */
  def stringConcatination(str: String, n: Int): String =
    if (n == 0) ""
    else if (n == 1) str
    else str + stringConcatination(str, n - 1)

  // must line up with `def` (2 spaces): indented like the `if`, Scala 3 reads it
  // as part of stringConcatination's body, and the body then returns Unit
  val stringConcatinationInvocation = stringConcatination("hello", 3)

  def aVoidFunction(aString: String): Unit = println(aString)

  def computeDoubleStringWithSideEfect(aString: String): String = {
    aVoidFunction(aString) // unit (side effect)
    aString + aString // meaningfull value
  } // dicourage side effect

  def aBigFunction(n: Int): Int = {
    def aSmallerFunction(a: Int, b: Int): Int = a + b

    aSmallerFunction(n, n + 1)
  }

  def greeting(name: String, age: Int): String =
    s"My name is $name and I am $age years old" // s"..." fills in $name / $age
}
