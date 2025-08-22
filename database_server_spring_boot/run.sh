#!/bin/sh
if ! command -v java &> /dev/null
then
    echo "Java not found. Please install JDK and add it to your PATH."
    exit 1
fi

if ! command -v mvn &> /dev/null
then
    echo "Maven not found. Please install Maven and add it to your PATH."
    exit 1
fi

mvn spring-boot:run