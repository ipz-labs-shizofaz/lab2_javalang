#!/bin/bash

# ensure bin directory exists
mkdir -p bin

# compile java file into bin
javac -d bin Lab2.java

# run the program
java -cp bin Lab2
