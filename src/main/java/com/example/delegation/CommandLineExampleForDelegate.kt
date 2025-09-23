package com.example.delegation

import kotlin.properties.Delegates

// Base interface for commands
interface Command {
    fun execute()
}

// A simple Hello command
class HelloCommand : Command {
    override fun execute() {
        println("👋 Hello, welcome to the Kotlin CLI app!")
    }
}

// A simple Sum command
class SumCommand : Command {
    override fun execute() {
        val numbers = listOf(5, 10, 15)
        val sum = numbers.sum()
        println("➕ Sum of $numbers = $sum")
    }
}

// Command runner using class delegation
class CommandRunner(private val command: Command) : Command by command

// CLI Application
class CLIApp(private val args: Array<String>) {

    // Lazy delegate → first argument or "help"
    private val commandName: String by lazy {
        args.firstOrNull() ?: "help"
    }

    // Observable delegate → track execution state
    private var executed: Boolean by Delegates.observable(false) { _, old, new ->
        if (!old && new) println("✅ Command executed successfully.")
    }

    // Command registry
    private val commands = mapOf(
        "hello" to HelloCommand(),
        "sum" to SumCommand(),
        "help" to object : Command {
            override fun execute() {
                println("📖 Available commands: hello, sum, help")
            }
        }
    )

    fun run() {
        val command = commands[commandName]
        if (command != null) {
            val runner = CommandRunner(command)
            runner.execute()
            executed = true
        } else {
            println("❌ Unknown command: $commandName")
            commands["help"]?.execute()
        }
    }
}

// Main function
fun main(args: Array<String>) {
    val app = CLIApp(args)
    app.run()
}
