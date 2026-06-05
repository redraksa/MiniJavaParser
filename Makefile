TARGET = minijava

CXX = g++
CXXFLAGS = -Wall -Wextra -std=c++17 -O2

FLEX = flex
BISON = bison

LEX_GEN_SRC = lex.yy.c
BISON_GEN_SRC = parser.tab.cpp
BISON_GEN_HDR = parser.tab.hpp

SRCS = SimpleParser.cpp $(LEX_GEN_SRC) $(BISON_GEN_SRC)
OBJS = $(SRCS:.cpp=.o)

OBJS := $(OBJS:.c=.o)

all: $(TARGET)


$(TARGET): $(OBJS)
	$(CXX) $(CXXFLAGS) $(OBJS) -o $(TARGET)


%.o: %.cpp $(BISON_GEN_HDR)
	$(CXX) $(CXXFLAGS) -c $< -o $@

$(LEX_GEN_SRC:.c=.o): $(LEX_GEN_SRC) $(BISON_GEN_HDR)
	$(CXX) $(CXXFLAGS) -c $< -o $@

$(BISON_GEN_SRC) $(BISON_GEN_HDR): parser.y
	$(BISON) -d -o parser.tab.cpp parser.y

$(LEX_GEN_SRC): lexer.l $(BISON_GEN_HDR)
	$(FLEX) lexer.l

clean:
	rm -f $(OBJS) $(TARGET) $(LEX_GEN_SRC) $(BISON_GEN_SRC) $(BISON_GEN_HDR) parser.tab.c parser.tab.h

.PHONY: all clean
