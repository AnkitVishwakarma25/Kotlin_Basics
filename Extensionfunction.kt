/* 
fun String.formatName():String{

    return this.trim().replaceFirstChar { it.uppercase()}
}

fun Int.isPassed():Boolean{
    return this >=40
}

fun Int.toPercentage(totalMarks: Int): Double{
    return (this.toDouble()/ totalMarks) *100
}

fun String?.safeEmail():String{
    return this?.trim() ?: "No email provided"
}





fun main(){

//println("Lets start ")

val name="  ankit "
val marks=230
val totalMarks=600
val email:String?=null

println("Student Name: ${name.formatName()}")

println("Pass Stuatus: ${marks.isPassed()}")

println("Percentage: ${marks.toPercentage(totalMarks)}%")

println("Email: ${email.safeEmail()}")

    
}

*/

fun 