#!/bin/bash
# Simple script to create a zip suitable to send to candidates

PROJECT_POM_VERSION=$(mvn help:evaluate -Dexpression=project.version -q -DforceStdout)
zip -r be-hiring-equities-${PROJECT_POM_VERSION}.zip \
 sample_report.txt \
 pom.xml \
 jms-client/src \
 jms-client/pom.xml \
 messages/src \
 messages/pom.xml \
 service/src \
 service/pom.xml
