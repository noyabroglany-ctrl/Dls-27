package com.example.model

enum class Position { FW, MF, DF, GK }

data class Player(
    val id: String,
    val name: String,
    val position: Position,
    val rating: Int,
    val speed: Int,
    val shooting: Int,
    val passing: Int,
    val defending: Int,
    val price: Int,
    val isOwned: Boolean = false,
    val isStarter: Boolean = false
)

data class LeagueStanding(
    val teamName: String,
    var played: Int = 0,
    var won: Int = 0,
    var drawn: Int = 0,
    var lost: Int = 0,
    var gf: Int = 0,
    var ga: Int = 0,
    var pts: Int = 0
) {
    val gd: Int get() = gf - ga
}

data class MatchRecord(
    val week: Int,
    val opponent: String,
    val playerScore: Int,
    val opponentScore: Int,
    val won: Boolean
)

data class CareerState(
    val managerName: String = "Gaffer",
    val teamName: String = "Dream FC 27",
    val coins: Int = 1500,
    val gems: Int = 50,
    val stadiumLevel: Int = 1,
    val trainingLevel: Int = 1,
    val matchWeek: Int = 1,
    val leagueTable: List<LeagueStanding> = listOf(
        LeagueStanding("Dream FC 27"),
        LeagueStanding("Real Galaxy"),
        LeagueStanding("Metro United"),
        LeagueStanding("Titan City"),
        LeagueStanding("Royal Athletic"),
        LeagueStanding("Apex Wanderers"),
        LeagueStanding("Storm FC"),
        LeagueStanding("Vortex Rovers")
    ),
    val squad: List<Player> = defaultSquad(),
    val transferMarket: List<Player> = defaultTransferMarket(),
    val matchHistory: List<MatchRecord> = emptyList(),
    val lastMatchReport: String = "Welcome to DLS 2027! Build your dream team, conquer the global league, and lead your club to legendary glory."
)

fun defaultSquad(): List<Player> = listOf(
    Player("1", "L. Messi 27", Position.FW, 92, 90, 94, 91, 45, 0, true, true),
    Player("2", "K. Mbappe 27", Position.FW, 91, 96, 92, 85, 38, 0, true, true),
    Player("3", "K. De Bruyne", Position.MF, 90, 82, 88, 96, 62, 0, true, true),
    Player("4", "J. Bellingham", Position.MF, 89, 87, 85, 89, 78, 0, true, true),
    Player("5", "V. Van Dijk", Position.DF, 89, 78, 60, 75, 92, 0, true, true),
    Player("6", "R. Dias", Position.DF, 88, 75, 50, 72, 91, 0, true, true),
    Player("7", "T. Courtois", Position.GK, 90, 50, 40, 55, 88, 0, true, true),
    Player("8", "Rodri", Position.MF, 89, 76, 80, 89, 88, 0, true, false),
    Player("9", "Vinicius Jr", Position.FW, 90, 95, 87, 84, 35, 0, true, false),
    Player("10", "A. Rudiger", Position.DF, 87, 82, 55, 68, 88, 0, true, false),
    Player("11", "M. Maignan", Position.GK, 87, 52, 38, 52, 86, 0, true, false)
)

fun defaultTransferMarket(): List<Player> = listOf(
    Player("t1", "E. Haaland 27", Position.FW, 93, 93, 95, 78, 40, 2400),
    Player("t2", "H. Kane", Position.FW, 90, 78, 93, 86, 48, 1800),
    Player("t3", "Pedri", Position.MF, 88, 84, 79, 91, 72, 1500),
    Player("t4", "W. Saliba", Position.DF, 88, 85, 52, 74, 90, 1600),
    Player("t5", "Alisson", Position.GK, 89, 53, 42, 58, 89, 1700),
    Player("t6", "B. Saka", Position.FW, 88, 90, 85, 86, 65, 1650),
    Player("t7", "F. Valverde", Position.MF, 88, 89, 84, 87, 82, 1750)
)

sealed class Screen {
    object Home : Screen()
    object Squad : Screen()
    object Transfer : Screen()
    object Stadium : Screen()
    object League : Screen()
    object Match : Screen()
    object PostMatch : Screen()
}
