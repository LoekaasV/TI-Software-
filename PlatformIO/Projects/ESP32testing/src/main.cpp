#include <Arduino.h>
#include <SPI.h>

//Gives names to the pins
#define SPI_SCK_PIN 18
#define SPI_MISO_PIN 19
#define SPI_MOSI_PIN 23
#define SPI_SS_PIN 5

int deelay = 1000;

uint8_t bArr[4] = {0,0,0,0};

SPISettings spiSETTINGS(10000, MSBFIRST, SPI_MODE0);

void setup() {
  Serial.begin(115200);
  SPI.begin();
  pinMode(SPI_SS_PIN, OUTPUT);
  digitalWrite(SPI_SS_PIN, HIGH);
}

//Recieves 4 bytes from the ATtiny, and converts them back into a float
void loop() {
  digitalWrite(SPI_SS_PIN, LOW);
  SPI.beginTransaction(spiSETTINGS);
  delay(1); // Delay needed for it to work
  //'Stitches' the received 4 seperate bytes into one byte array of 4 bytes
  for(int i = 0; i< 4; i++){
    uint8_t recData = SPI.transfer(0x55);
    bArr[i] = recData;
  }
  float value = *reinterpret_cast<float*>(bArr);
  Serial.println(value);
  SPI.endTransaction();
  digitalWrite(SPI_SS_PIN, HIGH);
  delay(deelay-1);
}