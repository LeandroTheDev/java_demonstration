#!/bin/sh
javac Main.java
java --enable-native-access=ALL-UNNAMED -cp ".:sqlite-jdbc-3.42.0.0.jar" Main