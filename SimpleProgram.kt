data class User(

    val name: String,

    val email: String?,

    val phone: String?,

    val profilePicture: String?
)

fun displayUser(user: User) {

    println("Name: ${user.name}")

    println("Email: ${user.email ?: "Not provided"}")

    println("Phone: ${user.phone ?: "Not provided"}")

    val image = user.profilePicture ?: "default.png"

    println("Profile image: $image")

    user.email?.let {

        println("Sending welcome email to $it")

    }
}

fun main() {

    val user = User(

        name = "Ankit",

        email = "ankit@gmail.com",

        phone = null,

        profilePicture = null
    )

    displayUser(user)
}