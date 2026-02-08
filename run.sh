#!/bin/bash

# Check if a file is provided
if [ -z "$1" ]; then
  echo "Usage: ./run.sh <path/to/File.java>"
  exit 1
fi

FILE_PATH="$1"

# Auto-append .java if missing and file not found
if [ ! -f "$FILE_PATH" ] && [ -f "${FILE_PATH}.java" ]; then
    FILE_PATH="${FILE_PATH}.java"
fi

if [ ! -f "$FILE_PATH" ]; then
    echo "Error: File '$FILE_PATH' not found."
    exit 1
fi

OUTPUT_DIR="output"
if [ ! -d "$OUTPUT_DIR" ]; then
    mkdir -p "$OUTPUT_DIR"
fi

# Compile
echo "Compiling $FILE_PATH..."
javac -d "$OUTPUT_DIR" "$FILE_PATH"

# Check if compilation was successful
if [ $? -eq 0 ]; then
    echo "Running..."
    echo "---------------------------------"
    
    # Prepare class name for 'java' command
    # 1. Remove .java extension
    CLASS_NO_EXT="${FILE_PATH%.java}"
    # 2. Replace directory separators (/ or \) with dots (.)
    #    This assumes the directory structure matches the package structure.
    CLASS_NAME=$(echo "$CLASS_NO_EXT" | sed 's/[\\\/]/./g')
    
    java -cp "$OUTPUT_DIR" "$CLASS_NAME"
else
    echo "Compilation failed."
    exit 1
fi
