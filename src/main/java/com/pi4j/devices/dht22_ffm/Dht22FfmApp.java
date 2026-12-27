/*
 *  /*
 *  *
 *
 */

package com.pi4j.devices.dht22_ffm;

import com.pi4j.Pi4J;
import com.pi4j.context.Context;
import com.pi4j.drivers.sensor.environment.dht22.Dht22GpioParrallelDriver;
import com.pi4j.examples.utils.commandhandler.DeviceCommandHandler;
import com.pi4j.examples.utils.commandhandler.IntegerParameter;
import com.pi4j.io.gpio.parallel.ParallelPort;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class Dht22FfmApp {

    private static final NumberFormat FORMAT = new DecimalFormat("0.###");
    private static final int DEFAULT_PIN_NUMBER = 21;

    public Dht22FfmApp() {

    }

    static void main(String[] args) {
        System.out.println("DHT22 FFM Parallel Gpio Example");
        System.out.println();

        Context pi4j = Pi4J.newAutoContext();

        DeviceCommandHandler<Dht22GpioParrallelDriver> commandHandler = new DeviceCommandHandler<>(settings ->
            new Dht22GpioParrallelDriver(pi4j.create(ParallelPort.newConfigBuilder()
            .id("parallel-out")
            .initialDirection(ParallelPort.Direction.OUTPUT)
            .initialValue(2)
            .shutdownValue(1)   // shutdown value should be exclusive of the initial value
            .bcm((Integer) settings.get("gpio"))            // output port used by DigitalOutputTestCase
            .build())));

        commandHandler.configuration(
            "gpio",
            "Set the GPIO pin number",
            new IntegerParameter(2, 27),  // is there a util to provide this detail based on SBC
            DEFAULT_PIN_NUMBER);

        commandHandler.action("read", "Read measurements (default)", device -> {Dht22GpioParrallelDriver.Measurement measurement = device.readMeasurement();
            System.out.println("Temperature °C: " + FORMAT.format(measurement.getTemperature()));
            System.out.println("Temperature °F: " + FORMAT.format(measurement.getTemperature() * 1.8 + 32));
            System.out.println("Humidity: " + FORMAT.format(measurement.getHumidity()) + " %");
        });

        commandHandler.setDefault("read");
        commandHandler.process(args);

        // Shutdown Pi4J
        pi4j.shutdown();
    }

}
