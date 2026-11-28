#!/bin/bash
# Compile and run the integrated CityPulse project
cd "$(dirname "$0")/src" || exit 1
javac CityPulse.java
java CityPulse
