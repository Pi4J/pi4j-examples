package com.pi4j.devices.bme280;

import com.pi4j.Pi4J;
import com.pi4j.context.Context;
import com.pi4j.drivers.sensor.environment.bmx280.Bmx280Driver;
import com.pi4j.examples.utils.commandhandler.DeviceCommandHandler;
import com.pi4j.examples.utils.commandhandler.IntegerParameter;
import com.pi4j.examples.utils.commandhandler.StringParameter;
import com.pi4j.io.i2c.I2C;

import java.text.DecimalFormat;
import java.text.NumberFormat;

/**
 * Class to test and demonstrate the BME280 device.
 */
public class BME280DeviceI2C {

    private static final int DEFAULT_BUS = 0x1;
    private static final NumberFormat FORMAT = new DecimalFormat("0.###");

    /**
     * Sample application using BME280 sensor chip.
     */
    static void main(String[] args) {
        System.out.println("BME 280 I2C Example");
        System.out.println();

        Context pi4j = Pi4J.newAutoContext();

        DeviceCommandHandler<Bmx280Driver> commandHandler = new DeviceCommandHandler<>(settings ->
            new Bmx280Driver(pi4j.create(I2C.newConfigBuilder()
                .device((Integer) settings.get("address"))
                .bus((Integer) settings.get("bus")))));

        commandHandler.configuration(
            "address",
            "Set the BMx280 I2C Device Address",
            new IntegerParameter(0, 127),
            Bmx280Driver.ADDRESS_BME_280_PRIMARY);

        commandHandler.configuration(
            "bus",
            "Set the BMx280 I2C Bus",
            new IntegerParameter(0, 127),
            DEFAULT_BUS);

        commandHandler.parameterizedAction("mode", "operating Mode", new StringParameter("sleeping", "forced", "continuous"), (device, param) -> {
            if (param.equals("sleeping")) {
                device.setMeasurementMode(Bmx280Driver.MeasurementMode.SLEEPING);
            } else  if (param.equals("forced")) {
                device.setMeasurementMode(Bmx280Driver.MeasurementMode.FORCED);
            }else {
                device.setMeasurementMode(Bmx280Driver.MeasurementMode.CONTINUOUS);
            }
        });

        commandHandler.action("reset", "Reset the sensor", device -> {
            device.reset();
        });

        commandHandler.action("read", "Read measurements (default)", device -> {
            Bmx280Driver.Measurement measurement = device.readMeasurement();

            System.out.println("Temperature °C: " + FORMAT.format(measurement.getTemperature()));
            System.out.println("Temperature °F: " + FORMAT.format(measurement.getTemperature() * 1.8 + 32));
            System.out.println("Pressure Pa: " + FORMAT.format(measurement.getPressure()));
            System.out.println("Pressure mbar: " + FORMAT.format(measurement.getPressure() / 100));
            System.out.println("Pressure InHg: " + FORMAT.format(measurement.getPressure() / 3386));
            System.out.println("Humidity: " + FORMAT.format(measurement.getHumidity()) + " %");
        });

        commandHandler.setDefault("read");
        commandHandler.process(args);

        // Shutdown Pi4J
        pi4j.shutdown();
    }
}
