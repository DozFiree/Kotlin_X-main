import kotlin.random.Random
import kotlin.random.Random.Default.nextDouble

var round = 1

fun main() {
    val gameTime = GameTime()
    val player = Player(
        x = 0.0,
        speed = 2.0,
        health = 100,
        baseAttack = 35,
        name = "Oleg"
    )

    val numberEnemies = (2..4).random()
    println("Создано врагов: $numberEnemies")

    val enemies = mutableListOf<Enemy>()
    for (i in 1..numberEnemies) {
        val enemy = Enemy(
            health = 100,
            baseAttack = 35,
            x = nextDouble(25.0, 110.0),
            speed = 0.0,
            id = i
        )
        enemies.add(enemy)
        println("Враг $i создан на позиции x = ${"%.1f".format(enemy.x)}")
    }

    player.printPosition()


    var battleStarted = false
    var currentEnemyIndex = 0

    while (true) {
        gameTime.update()
        val dt = gameTime.deltaTimeSeconds

        if (!battleStarted) {
            player.update(dt)
            player.findRandomItem()
        }

        println("Прошло времени: ${"%.3f".format(gameTime.totalTimeSeconds)} сек")
        player.printPosition()


        if (player.x >= 110.0) {
            println("\n=== ПОБЕДА ===")
            println("Вы победили всех и дошли до финиша!")
            break
        }


        if (!battleStarted && currentEnemyIndex < enemies.size) {
            val currentEnemy = enemies[currentEnemyIndex]
            val distance = currentEnemy.x - player.x

            println("расстояние между игроком и врагом: ${"%.3f".format(distance)}")

            if (distance <= 0.0) {
                battleStarted = true
            }
        }


        if (battleStarted && currentEnemyIndex < enemies.size) {
            val currentEnemy = enemies[currentEnemyIndex]

            println("\n=== БОЙ НАЧИНАЕТСЯ! ===")

            while (player.isAlive && currentEnemy.isAlive) {
                println("\n--- ХОД $round ---")
                player.findRandomItem() // Поиск предмета перед атакой
                val damage = player.calculateAttackDamage()
                println("${player.name} атакует врага ${currentEnemy.id} и наносит $damage урона!")
                currentEnemy.takeDamage(damage)

                if (currentEnemy.isAlive) {
                    println("\nХод врага:")
                    currentEnemy.attack(player)
                }

                round++
            }


            if (player.isAlive) {
                println("\n=== Враг ${currentEnemy.id} повержен! ===")
                currentEnemyIndex++

                if (currentEnemyIndex >= enemies.size) {
                    println("Продолжаем идти..")
                    battleStarted = false
                } else {
                    println("Переходим к следующему врагу...")
                    println("Следующий враг: ${enemies[currentEnemyIndex].id}")
                }
            } else {
                println("\n=== ПОРАЖЕНИЕ ===")
                println("Вы погибли в бою с врагом ${currentEnemy.id}!")
                break
            }
        }


        if (gameTime.totalTimeSeconds >= 2.0 && player.speed == 2.0) {
            player.speed *= 2.0
            println("\nИгрок ускорился в 2 раза!")
        }


    }

    println("Конец")

}