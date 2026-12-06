enum class TransportType(
    val speed: Double,       // км/ч
    val pricePerKm: Double   // стоимость за км
) {
    LAND(80.0, 5.0),
    WATER(40.0, 3.0),
    AIR(800.0, 15.0)
}
data class Point(
    val name: String
)
val a = Point("Москва")
val b = Point("Санкт-Петербург")
val c = Point("Калининград")
val d = Point("Сочи")
data class Route(
    val from: Point,
    val to: Point,
    val distance: Double,
    val transport: TransportType
) {
    fun calculateCost(): Double {
        return distance * transport.pricePerKm
    }

    fun calculateTime(): Double {
        return distance / transport.speed
    }
}
class TransportGraph {

    private val routes = mutableListOf<Route>()

    fun addRoute(route: Route) {
        routes.add(route)
    }

    fun getRoutesFrom(point: Point): List<Route> {
        return routes.filter { it.from == point }
    }
}
data class TripResult(
    val totalCost: Double,
    val totalTime: Double
)

fun calculateTrip(routes: List<Route>): TripResult {

    val totalCost = routes.sumOf {
        it.calculateCost()
    }

    val totalTime = routes.sumOf {
        it.calculateTime()
    }

    return TripResult(totalCost, totalTime)
}
fun main() {

    val a = Point("Москва")
    val b = Point("Санкт-Петербург")
    val c = Point("Калининград")
    val d = Point("Сочи")

    val graph = TransportGraph()

    graph.addRoute(
        Route(a, b, 700.0, TransportType.LAND)
    )

    graph.addRoute(
        Route(b, c, 800.0, TransportType.AIR)
    )

    graph.addRoute(
        Route(c, d, 1500.0, TransportType.AIR)
    )

    // Выбранный путь с пересадками
    val trip = listOf(
        Route(a, b, 700.0, TransportType.LAND),
        Route(b, c, 800.0, TransportType.AIR),
        Route(c, d, 1500.0, TransportType.AIR)
    )

    val result = calculateTrip(trip)

    println("Стоимость: ${result.totalCost}")
    println("Время: ${result.totalTime} часов")
}