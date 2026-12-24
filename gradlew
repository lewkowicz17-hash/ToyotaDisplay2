#!/bin/sh
dir=$(dirname "$0")
exec java -classpath "$dir/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"
 
