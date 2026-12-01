package com.droiddeck.launcher.stores

enum class Store(val id: String, val label: String, val shortLabel: String) {
    EPIC("epic", "Epic Games", "Epic"),
    EA("ea", "EA", "EA"),
    XBOX("xbox", "Xbox", "Xbox"),
    GOG("gog", "GOG", "GOG"),
    ROCKSTAR("rockstar", "Rockstar Games", "Rockstar"),
    ITCH("itch", "Itch.io", "Itch.io"),
    UBISOFT("ubisoft", "Ubisoft Connect", "Ubisoft"),
    AMAZON("amazon", "Amazon Games", "Amazon"),
    BATTLENET("battlenet", "Battle.net", "Battle.net"),
    WOWINFINITE("wowinfinite", "魔兽无限服", "魔兽无限"),
// DD-WOW store-enum
    GAMEJOLT("gamejolt", "Game Jolt", "Game Jolt");

// DD-WOW store-folder
    val folder: String get() = when (this) {
        ITCH -> "itch"
        WOWINFINITE -> "WoWForever"
        else -> shortLabel
    }

    companion object {
        fun byId(id: String?): Store? = entries.firstOrNull { it.id == id }
    }
}
