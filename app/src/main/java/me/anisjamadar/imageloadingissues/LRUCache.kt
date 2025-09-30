package me.anisjamadar.imageloadingissues

fun main() {
    val cache = LRUCache(3)
    cache.put(1, 10)
    cache.printCache()
    cache.put(2, 20)
    cache.printCache()
    cache.put(3, 30)
    cache.printCache()
    println("*******************************************")
    println("GET value for the key = 2 : ${cache.get(2)}")
    println("*******************************************")
    cache.printCache()
    cache.put(4, 40)
    cache.printCache()
    cache.put(5, 50)
    cache.printCache()
}

class LRUCache(private val capacity: Int) {
    private var head: Node? = null
    private var tail: Node? = null
    private var size = 0

    fun get(key: Int): Int {
        var current = head
        while (current != null) {
            if (current.key == key) {
                removeNode(current)
                insertAtEnd(current)
                return current.value
            }
            current = current.next
        }
        return -1
    }

    fun put(key: Int, value: Int) {
        var current = head
        while (current != null) {
            if (current.key == key) {
                removeNode(current)
                insertAtEnd(current.copy(value = value))
                return
            }
            current = current.next
        }
        if (size == capacity) {
            val newHead = head?.next
            head = newHead
            head?.prev = null
            size--
        }
        insertAtEnd(Node(key, value))
        size++
    }

    private fun removeNode(node: Node) {
        node.prev?.next = node.next
        node.next?.prev = node.prev
    }

    private fun insertAtEnd(node: Node) {
        if (head == null) {
            head = node
            tail = node
        } else {
            tail?.next = node
            node.prev = tail
            node.next = null
            tail = node
        }
    }

    fun printCache() {
        println("-------------------------------------------")
        println("Current Status of Cache")
        var current = head
        while (current != null) {
            println("key = ${current.key} and value = ${current.value}")
            current = current.next
        }
        println("-------------------------------------------")
    }
}

private data class Node(
    val key: Int,
    var value: Int,
    var prev: Node? = null,
    var next: Node? = null
)