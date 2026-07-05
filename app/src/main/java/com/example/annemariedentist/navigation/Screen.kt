sealed class Screen(val route: String) {
    object Login        : Screen("login")
    object Home         : Screen("main")
    object Appointments : Screen("appointments")
    object Chat         : Screen("chat")
    object Profile      : Screen("profile")
}