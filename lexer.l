%{
#include <iostream>
#include <string>
#include <stdexcept>
#include "parser.tab.hpp"

extern FILE* yyin;
extern void addError(const std::string msg);
int column = 1;
int line = 1;

#define YY_USER_ACTION column += yyleng;
%}

%option noyywrap

%%
[ \t\r] ; 
"\n" 	{
		column = 1;
		++line;
	}
"class" 	{return CLASS;} 
"extends" 	{return EXTENDS;}
"public"	{return PUBLIC;} 
"static" 	{return STATIC;}
"void" 		{return VOID;}
"int" 		{return INT;}
"boolean" 	{return BOOLEAN;}
"while" 	{return WHILE;}
"if" 		{return IF;}
"else" 		{return ELSE;}
"return" 	{return RETURN;}
"||" 		{return LOGICALOR;}
"&&" 		{return LOGICALAND;}
"==" 		{return EQUAL;}
"!=" 		{return NOTEQUAL;}
"!" 		{return LOGICALNOT;}
">" 		{return GREATER;}
"<" 		{return SMALLER;}
"<=" 		{return NOTGREATER;}
">=" 		{return NOTSMALLER;}
"//"[^\n]* ;	
"/*" 	{
		int ch;
		while ((ch = yyinput()) != 0) {
			if (ch == '\n') {
				++line;
				column = 1;
			}
			else if (ch == '*') {
				if ((ch = yyinput()) == '/') {
					break;
				}
				else {
					unput(ch);
				}
			}

		}
	}
"null" 		{return NULLTOKEN;}
"false" 	{return FALSE;}
"true" 		{return TRUE;}
"this" 		{return THIS;}
"new" 		{return NEW;}
"," 		{return COMMA;}
"." 		{return DOT;}
"[" 		{return OPENSQUAREBRACKET;}
"]" 		{return CLOSESQUAREBRACKET;}
"{" 		{return OPENCURLYBRACE;}
"}" 		{return CLOSECURLYBRACE;}
[1-9][0-9]*|0	{
			try {
				yylval.value = std::stoi(yytext);
				return NUM;
			}
			catch (const std::out_of_range& e) {
				addError("Number is too large: " + std::string(yytext));
				yylval.value = 0;
				return NUM;
			}
		}
[_a-zA-Z][a-zA-Z0-9_]*	{
				yylval.s_value = new std::string(yytext);
				return ID;
			} 
"+"			{return PLUS;}
"-" 		{return MINUS;}
"*"			{return MUL;}
"/"			{return DIV;}
"%"			{return MOD;}
"("			{return OPENBRACKET;}
")"			{return CLOSEBRACKET;}
";"			{return SEMICOLON;}
"="			{return ASSIGN;}

.			{
				addError("Lexical error: Unknown character '" + std::string(yytext) + "'");
			}

%%
