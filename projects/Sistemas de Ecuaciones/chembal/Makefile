
ifeq ($(OS),Windows_NT)
CPSEP := ;
else
CPSEP := :
endif

ANTLR := lib/antlr-3.3-complete.jar
TEST_CP := build$(CPSEP)lib/junit-4.8.2.jar$(CPSEP)$(ANTLR)

.PHONY: all classes jars testclasses test
all: jars

build tests/build:
	mkdir "$@"

classes: | build
	javac -encoding UTF-8 -cp "$(ANTLR)" -sourcepath sources -d build $(wildcard sources/*.java)

jars: classes
	jar cfm chembal.jar sources/Manifest -C build . 
	jar cfm chemlet.jar sources/Manifest -C build . 

testclasses: classes | tests/build
	javac -encoding UTF-8 -cp "$(TEST_CP)" -sourcepath tests -d tests/build $(wildcard tests/*.java)

test: testclasses
	java -cp "tests/build$(CPSEP)$(TEST_CP)" org.junit.runner.JUnitCore MainTest ChemicalParserTest
