import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`) //reads data

    println("Ingrese un numero")
    val num1 = scanner.nextInt()
    println("Ingrese otro numero")
    val num2 = scanner.nextInt()


    println(num2)
    println(num1)

    /*lentura de varios enteros con delimitador*/
    val entrada = Scanner("123_567")
    entrada.useDelimiter("_")

    println(entrada.nextInt())
    println(entrada.nextInt())
    scanner.close()
}