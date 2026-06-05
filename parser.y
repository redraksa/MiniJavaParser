%{
#include <iostream>
#include <string>
#include <vector>

void yyerror(const char*);
void addError(const std::string msg);
extern int yylex();
extern int line;

std::vector<std::string> errorList;
%}

%union {
	long long value;
	std::string* s_value;
}

%token <value> NUM
%token <s_value> ID
%token CLASS EXTENDS PUBLIC STATIC VOID MAIN STRING INT BOOLEAN
%token WHILE IF ELSE RETURN
%token LOGICALOR LOGICALAND EQUAL NOTEQUAL LOGICALNOT
%token GREATER SMALLER NOTGREATER NOTSMALLER
%token PLUS MINUS MUL DIV MOD ASSIGN
%token OPENBRACKET CLOSEBRACKET OPENSQUAREBRACKET CLOSESQUAREBRACKET OPENCURLYBRACE CLOSECURLYBRACE
%token COMMA DOT NULLTOKEN FALSE TRUE THIS NEW SEMICOLON END 

%nonassoc LOWER_THEN_ELSE
%nonassoc ELSE

%%
Program:
	ClassDeclarations
	;

ClassDeclarations:
	ClassDeclaration ClassDeclarations |
	;

ClassDeclaration:
	CLASS ID ExtendField OPENCURLYBRACE ClassMembers CLOSECURLYBRACE |
	CLASS error CLOSECURLYBRACE {
		addError("Critical syntax error inside class body, skipping to end of class");
		yyerrok;
	}
	;

ExtendField:
	EXTENDS ID |
	;

ClassMembers:
	ClassMember ClassMembers |
	;

ClassMember:
	Field |
	Method |
	MainMethod
	;

Field:
	PUBLIC Type ID SEMICOLON
	;

MainMethod:
	PUBLIC STATIC VOID ID OPENBRACKET ID OPENSQUAREBRACKET CLOSESQUAREBRACKET ID CLOSEBRACKET Block {
		if (*$4 != "main") {
			addError("Method name must be 'main', found '" + *$4 + "'");
		}
		if (*$6 != "String") {
			addError("Main argument type must be 'String', found '" + *$6 + "'");
		}

		delete $4;
		delete $6;
		delete $9;
	}
	;

Method:
	PUBLIC Type ID OPENBRACKET CLOSEBRACKET Block |
	PUBLIC Type ID OPENBRACKET Parameters CLOSEBRACKET Block
	;

Parameters:
	Parameter |
	Parameter COMMA Parameters 
	;

Parameter:
	Type ID
	;

Type:
	INT |
	BOOLEAN |
	VOID |
	ID
	;

Statement:
	Block |
	EmptyStatement |
	IfStatement |
	/*
	PrintStatement |
	*/
	WhileStatement |
	ReturnStatement |
	ExpressionStatement |
	error SEMICOLON {
		addError("Syntax error in statement, skipped to ';'");
		yyerrok;
	}
	;

Block:
	OPENCURLYBRACE BlockStatements CLOSECURLYBRACE |
	OPENCURLYBRACE error CLOSECURLYBRACE {
		addError("Syntax error inside block, skipped to '}'");
		yyerrok;
	}
	
	;

BlockStatements:
	BlockStatement BlockStatements |
	;

BlockStatement:
	Statement |
	LocalVariableDeclarationStatement
	;
	
LocalVariableDeclarationStatement:
	Type ID SEMICOLON |
	Type ID ASSIGN Expression SEMICOLON
	;

EmptyStatement:
	SEMICOLON
	;

WhileStatement:
	WHILE OPENBRACKET Expression CLOSEBRACKET Statement
	;

IfStatement:
	IF OPENBRACKET Expression CLOSEBRACKET Statement %prec LOWER_THEN_ELSE |
	IF OPENBRACKET Expression CLOSEBRACKET Statement ELSE Statement
	;
/*
PrintStatement:
	PrintStatementHead DOT ID OPENBRACKET Expression CLOSEBRACKET SEMICOLON {
		if (*$3 != "println") {
			addError("Method for print value with endline must be 'println', but there are '" + std::string(*$3) + "'");
		}
	}
	;

PrintStatementHead:
	OPENBRACKET PrintStatementHead CLOSEBRACKET |
	ID DOT ID {
		if (*$1 != "System") {
			addError("Class for using input, otput and errors must be 'System', but there are '" + std::string(*$1) + "'");
		}
		if (*$3 != "out") {
			addError("Static object for print must be 'out', but there are '" + std::string(*$3) + "'");
		}

		delete $1;
		delete $3;
	}
	;
*/
ExpressionStatement:
	Expression SEMICOLON
	;

ReturnStatement:
	RETURN SEMICOLON |
	RETURN Expression SEMICOLON
	;

Expression:
	LogicalOrExpression ASSIGN LogicalOrExpression |
	LogicalOrExpression
	;

LogicalOrExpression:
	LogicalOrExpression LOGICALOR LogicalAndExpression |
	LogicalAndExpression
	;

LogicalAndExpression:
	LogicalAndExpression LOGICALAND EqualityExpression |
	EqualityExpression
	;

EqualityExpression:
	EqualityExpression EQUAL RelationalExpression |
	EqualityExpression NOTEQUAL RelationalExpression |
	RelationalExpression
	;

RelationalExpression:
	RelationalExpression SMALLER AdditiveExpression |
	RelationalExpression NOTSMALLER AdditiveExpression |
	RelationalExpression GREATER AdditiveExpression |
	RelationalExpression NOTGREATER AdditiveExpression |
	AdditiveExpression
	;

AdditiveExpression:
	AdditiveExpression PLUS MultiplicativeExpression |
	AdditiveExpression MINUS MultiplicativeExpression |
	MultiplicativeExpression
	;

MultiplicativeExpression:
	MultiplicativeExpression MUL UnaryExpression |
	MultiplicativeExpression DIV UnaryExpression |
	MultiplicativeExpression MOD UnaryExpression |
	UnaryExpression
	;

UnaryExpression:
	PrimaryExpression |
	LOGICALNOT UnaryExpression |
	MINUS UnaryExpression
	;

PrimaryExpression:
	NULLTOKEN |
	FALSE |
	TRUE |
	NUM |
	MethodInvocationExpression |
	FieldAccessExpression |
	LocalVariableRefercenceExpression |
	THIS |
	OPENBRACKET Expression CLOSEBRACKET |
	NewObjectExpression
	;

MethodInvocationExpression:
	PrimaryExpression DOT ID OPENBRACKET CLOSEBRACKET |
	PrimaryExpression DOT ID OPENBRACKET ExpressionList CLOSEBRACKET |
	ID OPENBRACKET CLOSEBRACKET |
	ID OPENBRACKET ExpressionList CLOSEBRACKET
	;

ExpressionList:
	Expression COMMA ExpressionList |
	Expression
	;

FieldAccessExpression:
	PrimaryExpression DOT ID
	;

LocalVariableRefercenceExpression:
	ID
	;

NewObjectExpression:
	NEW ID OPENBRACKET CLOSEBRACKET
	;

	 
%%
void yyerror(const char*) {}

void addError(const std::string msg) {
	errorList.push_back("Error at line " + std::to_string(line) + ": " + msg);
}

