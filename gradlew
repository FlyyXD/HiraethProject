#!/bin/sh
set -e
if [ -z "$JAVA_HOME" ]; then
  echo "JAVA_HOME is not set"
  exit 1
fi
GRADLE_VERSION=8.0
DIST="$HOME/.gradle/wrapper/dists/gradle-${GRADLE_VERSION}-bin"
ZIP="$HOME/.gradle/wrapper/gradle-${GRADLE_VERSION}-bin.zip"
if [ ! -x "$HOME/.gradle/gradle-${GRADLE_VERSION}/bin/gradle" ]; then
  mkdir -p "$DIST"
  if [ ! -f "$ZIP" ]; then
    curl -fsSL "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip" -o "$ZIP"
  fi
  rm -rf "$HOME/.gradle/gradle-${GRADLE_VERSION}"
  mkdir -p "$HOME/.gradle/gradle-${GRADLE_VERSION}"
  unzip -q "$ZIP" -d "$HOME/.gradle"
  # Gradle archive extracts to gradle-8.0
fi
exec "$HOME/.gradle/gradle-${GRADLE_VERSION}/bin/gradle" "$@"
