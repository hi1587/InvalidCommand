# InvalidCommand

random minecraft paper 1.21 - 26.4 plugin that i made

## Features
- Red text in Action bar that says: "This command does not exist" when a command that doesn't exist or was sent wrong
- Red text in Chat that also says: "This command does not exist" when a command that doesn't exist or was sent wrong like in DonutSMP
- Red text that says in Chat/Action bar: "This command requires 1 or more arguments"

# How to build from source
to compile, you need [maven](https://maven.apache.org/download.cgi)
download the project source with the pom.xml in a new folder
once you have that, open up a terminal inside your new folder with maven. after that, run
```
mvn package
```
it should build the JAR file, in your folder, check for a target folder. there should be InvalidCommand.jar
