#include <Arduino.h>
#include "SPIslave.h"

#define PB4 A2

void atSlave(){
  //Calculates the voltage going though the potentiometer and puts the bytes in a byte array
  float maxV = 3.3;
  float value = (analogRead(PB4) / 1023.0f) * maxV;
  float *pointerToValue = &value;
  uint8_t *biteArray = (uint8_t *)pointerToValue;
    
  //Sends the bytes in the byte array to the esp, one at a time
  for (int i = 0; i < 4; i ++){
      SPIslave.transfer(biteArray[i]);
  }
  //uint8_t data = SPIslave.transfer(0x66);

}


void setup() {
  SPIslave.begin(atSlave);
}

void loop() {
  SPIslave.sleep();
}


