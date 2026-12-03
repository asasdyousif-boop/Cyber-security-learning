
// one time pad in c++
#include <iostream> 
#include <string> 
#include <cstdlib> 
#include <ctime> 
using namespace std;

// Generate a random binary key 
string generateKey(int length) { 
string key = ""; 
for (int i = 0; i < length; i++) { 
char randomBit = '0' + rand() % 2; 
key += randomBit;
}
return key;
}
//Encryption
string encrypt(string plaintext, string key) { 
string ciphertext = "";
for (int i = 0; i < plaintext.length(); i++) { 
char p = plaintext[i] - '0'; 
char k = key[i] - '0'; 
char c = (p ^ k) + '0'; 
ciphertext += c;
} 
return ciphertext;
}

//Decryption
string decrypt(string ciphertext, string key) { 
string plaintext = ""; 
for (int i = 0; i < ciphertext.length(); i++) { 
char c = ciphertext[i] - '0'; 
char k = key[i] - '0';
char p = (c ^ k) + '0'; 
plaintext += p;
}
return plaintext;
}

int main() {
    string plaintext; 
    cout << "Enter the PlainText (0-1): "; 
cin >> plaintext;
string key = generateKey(plaintext.length()); 
string ciphertext = encrypt(plaintext, key); 
string decrypted = decrypt(ciphertext, key);

cout << "\nPlainText: " << plaintext; 
cout << "\nKey: " << key; 
cout << "\nCipherText: " << ciphertext;
cout << "\nDecrypted Text: " << decrypted << endl;

return 0;
}