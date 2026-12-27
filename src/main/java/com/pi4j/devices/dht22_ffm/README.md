Pi4J :: Java I/O Library for Raspberry Pi :: Device ::  DHT22

==========================================================================

### This repository contains device specific support for various devices.

### This is an example implementation and will need to be adjusted to fit your needs.

Project by Tom Aarts
==========================================================================




https://www.sparkfun.com/datasheets/Sensors/Temperature/DHT22.pdf

Simple usage of the DHT22 Humidity and Temperature sensor.

Pi      DHT22   
3.3  1. VDD    
GPIO 2. Data   
Gnd  3. Ground

1. ./mvnw clean package
2. cd target/distribution
3. sudo ./runDHT22FFM.sh parms........

sudo ./runDHT22FFM.sh   
Args    
-gpio   GPIO BCM number     Example application defaults to BCM 21
**-**  when starting this program, it will continue to run and the following commands are possible

## NOTE  These programs can operate waiting for user input. This form of operation requires you include the parameter -   .

if started with the parm **-** 

| Command | options                    | Note                          |
|---------|----------------------------|-------------------------------|
| read    |                            | read sensor and print results |
| help    |                            | display help text             |
| exit    |                            | program exit                  |

