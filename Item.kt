enum class ItemType{
    WEAPON,
    CONSUMABLE
}
data class Item(
    val id: Int,
    val name: String,
    val type: ItemType,
    val damageBonus: Int =  0,
    val healAmount: Int = 0
)

val sword = Item(
    id = 1,
    name = "Меч рыцаря",
    type = ItemType.WEAPON,
    damageBonus = 20
)
val potion = Item(
    id = 2,
    name = "Зелье здоровья",
    type = ItemType.CONSUMABLE,
    healAmount = 40
)