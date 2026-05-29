# Java Modules

Compile and run from this folder:

```sh
javac -d out --module-source-path . $(find . -name "*.java")
java --module-path out -m com.greetings/com.greetings.Main
```
