

# Task 2: Program Analysis using Joern

## Files

- `program_analysis.sc`: Script that parses the Python test file and runs two Joern queries.
- `test.py`: Python test file containing standalone functions and a class for arithmetic calculations.
- `output.png`: Program analysis output.

## Execution

Run the following command from the repository directory:

```bash
<path_to_joern_cli>/joern --script program_analysis.sc
```

## Joern Queries

### 1. List of functions defined in the program

```scala
cpg.method.isExternal(false).nameNot(".*<.*").foreach(m => {
    println(m.fullName.stripPrefix(":<module>."))
})
```

### 2. Locations of call sites for each defined function

```scala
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
```
