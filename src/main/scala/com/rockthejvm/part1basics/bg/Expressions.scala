object Expression {

  val meaningOfLife = 42 + 2
  // mathematical expressions: +, -, *, /, bitwise | , &,  <<,  >>,  >>>,
  val mathexpressions = 2 + 3  * 4 
  // comparison expressions: <, <=, >, >=, ==, !=
  val equalityTest = 1 == 2
  val nonEqualityTest = !equalityTest

  // Instructions vs expressions
  // exparessions are evaluated
  // instructions are executed
  
  // ifs are expressions
  val aCondition = true
  val anIfExpression = if (aCondition) 45 else 99

  val aCodeBlock = {
    // local values
    val localValue = 78
    // last expression is the value of the block
    localValue + 54
  }

  val someValue = {
    2 < 3
  }

  val someOtherValue = {
    if (someValue) 239 else 986
    42
  }

  val yetAnotherValue  = println("scala")
  val theUnit: Unit = ()


  def main(args: Array[String]): Unit = {
    println(meaningOfLife)
    println(anIfExpression)
    println(if (aCondition) 45 else 99)
    println(someValue)
    println(someOtherValue)
    println(yetAnotherValue)
  }
}
