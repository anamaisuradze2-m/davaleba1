package com.example.myapplication.ui.theme
open class Account(val accountNumber: String, var ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("tanxa charicxulia: $amount  axali balansi: $balance")
        } else {
            println("tanxa unda iyos dadebiti.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("gatana: $amount  darchenili balansi: $balance")
        } else {
            println("operacia ver shesrulda sheamowmet balansi.")
        }
    }

    fun printInfo() {
        println("angarishi: accountNumber  mflobeli: $ownerName  balanshi: $balance")
    }
}

class SavingsAccount(accountNumber: String, ownerName: String)
    : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("gatanis limiti ert tranzaqciaze 500.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    private val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
        } else {
            println("balansi arasakmarisia")
        }
    }
}

fun main() {
    val acc1 = SavingsAccount("S101", "giorgi g.")
    val acc2 = VIPAccount("V202", "ana m.")

    println("\n SavingsAccount")
    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)

    println("\nVIPAccount ")
    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()

    println("\npolimorfizmi")
    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts) {
        account.deposit(50.0)
        account.printInfo()
    }
}
