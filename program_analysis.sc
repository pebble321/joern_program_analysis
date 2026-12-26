@main def exec() = {

    importCode("./test.py")

    println("\nThe complete list of functions defined in the program:")

    cpg.method.isExternal(false).nameNot(".*<.*").foreach(m => {
        println(m.fullName.stripPrefix(":<module>."))
    })

    println("\nThe list of locations where each function is called:")

    cpg.method.isExternal(false).nameNot(".*<.*").foreach(m => {

        val function_name = m.fullName.stripPrefix(":<module>.")

        m.callIn.filterNot(c => {
            c.method.name.contains("<metaClassAdapter>")
        }).foreach(c => {

            val class_name = c.method.typeDecl.name.headOption.getOrElse("None")
            val caller_name = c.method.name
            var statement = ""

            if (c.astParent.label == "BLOCK") {
                statement = c.code
            } else {
                statement = c.astParent.code
            }

            println(s"$function_name: <$class_name, $caller_name, $statement>")
        })
    })
}
