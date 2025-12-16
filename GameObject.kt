
open class GameObject(
    var x: Double,
    var speed: Double,
) {
    open fun update(deltaTimeMillis: Double) {
        x += speed * deltaTimeMillis
    }
}

class Player(
    var isAlive: Boolean = true,
    var health: Int,
    var baseAttack: Int,
    x: Double,
    speed: Double,
    val name: String,
    val inventory: Inventory = Inventory()
) : GameObject(x, speed) {

    var equippedWeapon: Item? = null  // Оружие, которое экипировано

    fun printPosition() {
        println("Игрок $name находится по x = $x ")
    }

    fun calculateAttackDamage(): Int {
        return baseAttack + (equippedWeapon?.damageBonus ?: 0)
    }

    fun takeDamage(damage: Int) {
        health -= damage
        println("$name получает $damage урона! Осталось здоровья: $health")
        if (health <= 0) {
            isAlive = false
            println("$name погиб!")
        }
    }

    fun heal(amount: Int) {
        health += amount
        println("$name восстанавливает $amount здоровья. Теперь здоровья: $health")
    }

    fun findRandomItem() {
        println("\n--- Поиск предмета ---")

        when ((1..100).random()) {
            in 1..30 -> { // 30% шанс найти предмет
                val foundItem = if ((1..2).random() == 1) sword else potion

                when (foundItem.type) {
                    ItemType.WEAPON -> {
                        println("Игрок находит ${foundItem.name} (+${foundItem.damageBonus} к урону)!")
                        equippedWeapon = foundItem
                        inventory.addItem(foundItem)
                        println("${foundItem.name} экипировано!")
                    }
                    ItemType.CONSUMABLE -> {
                        println("Игрок находит ${foundItem.name} (+${foundItem.healAmount} здоровья)!")
                        inventory.addItem(foundItem)
                        heal(foundItem.healAmount)
                        println("${foundItem.name} выпито сразу!")
                    }
                }
            }
            else -> {
                println("Игрок ничего не нашёл")
            }
        }
    }
}

class Enemy(
    var isAlive: Boolean = true,
    var health: Int,
    var baseAttack: Int,
    x: Double,
    speed: Double,
    val id: Int
) : GameObject(x, speed) {

    fun printPosition() {
        println("Враг $id находится по x = $x")
    }

    fun attack(player: Player) {
        // 20% шанс промаха
        if ((1..100).random() <= 20) {
            println("Враг $id промахивается!")
            return
        }

        val damage = baseAttack
        println("Враг $id атакует ${player.name} и наносит $damage урона!")
        player.takeDamage(damage)
    }

    fun takeDamage(damage: Int) {
        health -= damage
        println("Враг $id получает $damage урона! Осталось здоровья: $health")
        if (health <= 0) {
            isAlive = false
            println("Враг $id повержен!")
        }
    }
}
