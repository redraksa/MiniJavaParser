#include <memory>
#include <iostream>
#include <stdexcept>
#include <vector>
#include "parser.tab.hpp"

extern int yyparse();
extern FILE* yyin;
extern std::vector<std::string> errorList;

int main(int argc, char* argv[])
{
    
    //std::cout << "Input expression: \n";
    if (argc != 2) {
        std::cerr << "Usage: " << argv[0] << " <input_file>\n";
        return 1;
    }

    //FILE* inputFile = fopen(argv[1], "r");
    std::unique_ptr<FILE, int(*)(FILE*)> filePtr(fopen(argv[1], "r"), fclose);

    if (!filePtr) {
        std::cerr << "Error: Could not open file: " << argv[1];
		return 1;
    }

    yyin = filePtr.get();

    try
    {
        int parseResult = yyparse();
        
        if (!errorList.empty()) {
            std::cout << "\n--- Parsing finished with errors (" << errorList.size() << ") ---\n";
            for (const auto& error : errorList) {
                std::cout << error << "\n";
            }
        }
        else if (parseResult == 0) {
            std::cout << "Code is correct\n";
        }
        else {
            std::cout << "Parser failed with a fatal syntax error.\n";
        }

    }
    catch (const std::exception& e) {
        std::cerr << "Execution error: " << e.what() << "\n";
        return 1;
    }
    return 0;
}

