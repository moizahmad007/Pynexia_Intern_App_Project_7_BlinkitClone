package com.example.blinkitclone
object CartStore {
    val items= linkedMapOf<Product,Int>()
    fun add(p:Product){items[p]=(items[p]?:0)+1}
    fun remove(p:Product){val n=(items[p]?:0)-1;if(n<=0)items.remove(p) else items[p]=n}
    fun total()=items.entries.sumOf{it.key.price*it.value}
}
