@echo off
title JPA Audit Logging Demo
mvn clean compile exec:java
if errorlevel 1 pause
