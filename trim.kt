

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

fun main(){

    val name="   ankit   "

    println("Name is : ${name.myTrim()}")
}