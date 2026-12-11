#!/bin/zsh
set -e
setopt NULL_GLOB
cd /Users/nisarga/Desktop/decider-hub
export JAVA_HOME="/Users/nisarga/.vscode/extensions/redhat.java-1.59.0-darwin-arm64/jre/25.0.5.1-macosx-aarch64"
export PATH="$JAVA_HOME/bin:$PATH"

pkill -f com.deciderhub.DeciderHubApplication 2>/dev/null || true
sleep 1
rm -f /Users/nisarga/Desktop/decider-hub/data/*.lock.db

./mvnw spring-boot:run
