// A. Sum integers from 1 up to a specified maximum
fun sumUpTo(max: Int): Int {
    var sum = 0
    for (i in 1..max) {
        sum += i
    }
    return sum
}

// B. Iterative factorial function
fun factorialIterative(n: Int): Long {
    var result = 1L
    for (i in 1..n) {
        result *= i
    }
    return result
}

// C. Lambda expression version of factorial
val factorialLambda: (Int) -> Long = { n ->
    var result = 1L
    for (i in 1..n) {
        result *= i
    }
    result
}

// D. Recursive factorial function
fun factorialRecursive(n: Int): Long {
    return if (n <= 1) 1L
    else n * factorialRecursive(n - 1)
}

// Main function to test everything
fun main() {
    println("Sum up to 10: ${sumUpTo(10)}")
    println("Iterative factorial of 5: ${factorialIterative(5)}")
    println("Lambda factorial of 5: ${factorialLambda(5)}")
    println("Recursive factorial of 5: ${factorialRecursive(5)}")
}
