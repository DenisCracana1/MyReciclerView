package com.example.myreciclerview

//Classe que ens servirà per definir tots els objectes SuperHero i que ens retornarà el llistat dins la variable superHeroList
class VideogameProvider {
    companion object{
        val videogameLists = listOf<Videogame>(
            Videogame("Celeste", "Pc, xbox, switch, etc.", "2d platform", "https://interfaceingame.com/wp-content/uploads/celeste/celeste-start-screen.jpg"),
            Videogame("Cs2", "Pc", "FPS", "https://assets-prd.ignimgs.com/2023/03/22/keyart-wide-1-1679503853654-1679505306655.jpeg"),
            Videogame("Terraria", "Pc, switch, etc.", "2d action-adventure, sandbox", "https://sm.ign.com/ign_nordic/cover/t/terraria/terraria_1br4.jpg"),
            Videogame("The Binding of Isaac", "Pc, switch", "Roguelike", "https://mediaproxy.tvtropes.org/width/1200/https://static.tvtropes.org/pmwiki/pub/images/tboirebirth_sqrcover.jpg"),
            Videogame("Minecraft", "Pc", "Sandbox", "https://cdn.mos.cms.futurecdn.net/32aRQrSLcSdksZEyuLUftQ.jpg"))
    }
}