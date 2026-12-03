
// Rail Fence in c++
#include <iostream>
#include <vector>
#include <string>
using namespace std;
string encryptRailFence(string text, int key) {

     vector<string> rail(key);
       int row = 0;
   bool down = true;
   for (char c : text) {
       rail[row] += c;
       if (row == 0)
           down = true;
       else if (row == key - 1)
           down = false;
       row += (down ? 1 : -1);
   }

     string result;
   for (int i = 0; i < key; ++i)
       result += rail[i];
   return result;
   }
   int main() {
   string text;
   int key;
   cout << " Enter plaintext (CAPITAL LETTERS ONLY): ";
   
   cin >> text;
   cout << "enter key > 1: ";
   cin >> key;

     string encrypted = encryptRailFence(text, key);
   cout << "encryption text: " << encrypted << endl;

   return 0;
}