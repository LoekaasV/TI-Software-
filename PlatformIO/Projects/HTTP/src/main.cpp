#include <Arduino.h>
#include <WiFi.h>
#include <WiFiClientSecure.h>
#include <HTTPClient.h>
#include <SPI.h>
const char* serverUrl = "http://145.137.62.132:8000/post_data";
const char* ssid = "iotroam";
const char* password = "tCwutV3@iKZm#72K";

#define anPin 34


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
  //Begin of the wifi library
  WiFi.begin(ssid, password);
  //If wifi is not yet connected, print . to show waiting for connection, every 0.5 seconds
  while(WiFi.status() != WL_CONNECTED){
    delay(500);
    Serial.print(".");
  }
  Serial.println("");
  Serial.println(WiFi.localIP());
  SPI.begin();
  pinMode(SPI_SS_PIN, OUTPUT);
  digitalWrite(SPI_SS_PIN, HIGH);
}

void loop() {
  if (WiFi.status() == WL_CONNECTED) {
    //Client for HTTPS
    //WiFiClientSecure client;
    WiFiClient client;
    //Only needed for connecting with HTTPS servers, like PulsarIoT 
    //client.useBuiltinCACertBundle();

    HTTPClient http;
    if (http.begin(client, serverUrl)) {
      http.addHeader("Content-Type", "application/json");

      //Reads the Millivolts from the connector analog pin
      uint32_t mv = analogReadMilliVolts(anPin);
      

      

      digitalWrite(SPI_SS_PIN, LOW);
      SPI.beginTransaction(spiSETTINGS);
      delay(1); // Delay needed for it to work
      //'Stitches' the received 4 seperate bytes into one byte array of 4 bytes
      for(int i = 0; i< 4; i++){
        uint8_t recData = SPI.transfer(0x55);
        bArr[i] = recData;
      }
      float value = *reinterpret_cast<float*>(bArr);
      String payload = "{\"millivolts\":" + String(mv) + ", \"Voltage from LDR\":" + String(value) + "}";
      int httpCode = http.POST(payload);
      SPI.endTransaction();
      digitalWrite(SPI_SS_PIN, HIGH);
      delay(deelay-1);
      //Prints the HTTPS error code or succes code if it works or doesnt work
      if (httpCode >= 200 && httpCode < 300) {
        Serial.println("Success: data sent");
      } else if (httpCode > 0) {
        Serial.printf("HTTP error: %d\n", httpCode);
        Serial.println("Server: " + http.getString());
      } else {
        Serial.println("Request failed: " + http.errorToString(httpCode));
      }

      http.end();
    } else {
      Serial.println("Couldnt initilaize the HTTP-client");
    }
  } else {
    Serial.println("No Wifi connection");
  }

  delay(5000);
}
