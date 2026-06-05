#!/bin/bash

if [ ! -f "./minijava.exe" ]; then
	echo "File ./minijava.exe is not found"
	exit 1
fi

echo "========================================"
echo "Launch automitic tests MiniJava"
echo "========================================"

TOTAL_TESTS=0

for test_file in tests/*.java; do
	
	if [ ! -f "$test_file" ]; then
		echo "Files with .java extention are not found in current directory"
		exit 0
	fi

	((TOTAL_TESTS++))

	echo ""
	echo "______________________________________________"
	echo "TEST №$TOTAL_TESTS: Checking file [$test_file]"
	echo "______________________________________________"

	./minijava.exe "$test_file"

done
echo ""
echo "========================================"
echo "Test has comleted. Checked files: $TOTAL_TESTS"
echo "========================================"


