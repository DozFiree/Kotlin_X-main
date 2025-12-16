
class Inventory {
    private val items: MutableList<Item> = mutableListOf()
    private val quickSlots: MutableMap<Int, Item?> = mutableMapOf(
        1 to null, 2 to null
    )
    fun addItem(item: Item) {
        items.add(item)
        println("${item.name} добавлен в инвентарь")
    }
}