

// In ASCII characters the lower to upper difference is always 32 like a =97 and A=65 the difference is 32

fun Char.myUppercase():Char{

    if(this>='a' && this<='z'){

        return (this.code-32).toChar()
    }

    return this
}

fun main(){

    
    println('c'.myUppercase())
    println('d'.myUppercase())
}