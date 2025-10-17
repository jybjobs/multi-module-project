# shellcheck disable=SC1113
#/bin/bash

#mvn clean package jlink:jlink

# copy modules to modules/

cp -r api/target/api-*.jar ./modules
cp -r common/target/common-*.jar ./modules
cp -r service/target/service-*.jar ./modules
cp -r web/target/web-*.jar ./modules

