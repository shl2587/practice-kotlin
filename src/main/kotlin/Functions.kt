package main.kotlin

class Functions {

}

fun hello() {
    return println("Hello, world!")
}

fun sum(x: Int, y: Int): Int {
    return x + y
}

fun sum2(x: Int, y: Int) = x + y

fun printMessageWithPrefix(message: String, prefix: String) {
    println("[$prefix] $message")
}

fun printMessageWithPrefixInfo(message: String, prefix: String = "Info") {
    println("[$prefix] $message")
}

fun printMessage(message: String) {
    println(message)
}

val registeredUsernames = mutableListOf("john_doe", "jane_smith")
val registeredEmails = mutableListOf("john@example.com", "jane@example.com")

fun registerUser(username: String, email: String): String {
    if (username in registeredUsernames) {
        return "Username already taken. Please choose a different username"
    }

    if (email in registeredEmails) {
        return "Email already registered. Please use a different email"
    }

    registeredUsernames.add(username)
    registeredEmails.add(email)

    return "User registered successfully: $username"
}

fun uppercaseString(text: String): String {
    return text.uppercase()
}

fun toSeconds(time: String): (Int) -> Int = when (time) {
    "hour" -> { value -> value * 60 * 60 }
    "minute" -> { value -> value * 60 }
    "second" -> { value -> value }
    else -> { value -> value }
}

fun main() {
    hello()
    println(sum(1, 2))
    println(sum2(1, 2))
    printMessageWithPrefix(prefix = "Log", message = "Hello")
    printMessageWithPrefixInfo("Hello", "Log")
    printMessageWithPrefixInfo("Hello")
    printMessageWithPrefixInfo(prefix = "Log", message = "Hello")
    printMessage("Hello")
    println(registerUser("john_doe", "newjohn@example.com"))
    println(registerUser("new_user", "newuser@example.com"))
    println(uppercaseString("hello"))

    val upperCaseString = { text: String -> text.uppercase()}
    println(upperCaseString("hello"))

    val numbers = listOf(1, -2, 3, -4, 5, -6)

    val positives = numbers.filter ({x -> x > 0})

    val isNegative = { x: Int -> x < 0 }
    val negatives = numbers.filter  (isNegative)

    println(positives)
    println(negatives)

    val doubled = numbers.map { x -> x * 2}

    val isTripled = { x: Int -> x * 3}
    val tripled = numbers.map(isTripled)

    println(doubled)
    println(tripled)


    val timesInMinutes = listOf(2, 10, 15, 1)
    val min2sec = toSeconds("minute")
    val totalTimeInSeconds = timesInMinutes.sumOf(min2sec)
    println("Total time is $totalTimeInSeconds secs")

    println(listOf(1, 2, 3).fold(0, { x, item -> x + item }))
    println(listOf(1, 2, 3).fold(0) { x, item -> x + item })
}