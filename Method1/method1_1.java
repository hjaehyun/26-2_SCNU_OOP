#include <iostream>
using namespace std;

// '@' 문자를 10개 출력하는 함수
void printAt()
{
    for (int i = 0; i < 10; i++)
    {
        cout << '@';
    }
    cout << endl;
}

int main()
{
    cout << "first" << endl;
    printAt();

    cout << "second" << endl;
    printAt();

    cout << "third" << endl;
    printAt();

    return 0;
}