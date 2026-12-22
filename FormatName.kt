
fun Char.myUppercase():Char{

    if(this>='a' && this<='z'){

        return (this.code-32).toChar()
    }

    return this
}

fun String.myTrim():String{
    var start=0
    var end=this.length-1



    while(start<=end && this[start].isMyWhitespace()){
        start++
    }

    while(end>=start&& this[end].isMyWhitespace()){
        end--
    }

    val size=end-start+1
    if(size<=0){
        return ""
    }


    val result=CharArray(size)
    var index=0

    while(start<=end){
        result[index]=this[start]

        start++
        index++
    }

    return String(result)
    
}

fun Char.isMyWhitespace():Boolean{
    return this==' '||this=='\t'||this=='\n'||this=='\r'
}

fun String.myFormatName():String{

    val cleaned=this.myTrim()

    if(cleaned.length==0)
    {
        return ""
    }

    val result=CharArray(cleaned.length)

    var index=0
    while(index<cleaned.length){

        if(index==0){
            result[index]=cleaned[index].myUppercase()
        }else{
            result[index]=cleaned[index]
        }

        index++
    }

    return String(result)
}


fun main(){

    println("anKit   ".myFormatName())
}