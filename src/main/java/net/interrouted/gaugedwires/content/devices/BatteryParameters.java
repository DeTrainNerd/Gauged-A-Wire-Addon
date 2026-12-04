package net.interrouted.gaugedwires.content.devices;

import org.patryk3211.powergrid.electricity.battery.SimpleBatterySpec;

public class BatteryParameters {
    public static final SimpleBatterySpec LITHIUM_BATTERY_12V = new SimpleBatterySpec(
            1320 * 3600, // Max Charge (joules)
            330 * 3600, // Initial Charge (joules) (multiply joules by 3600 to get watt-hours)
            e -> (float) (13.20 - 2.70 / (1 + Math.exp((e - 0.08) / 0.025)) + 0.30 / (1 + Math.exp(-(e - 0.90) / 0.04))), // Voltage Function
            e -> (float) (0.012 + 0.07 * Math.exp(e / -0.035) + Math.pow(0.003 * e, 8)) // Resistance function
    );

    public static final SimpleBatterySpec LITHIUM_BATTERY_24V = new SimpleBatterySpec(
            1320 * 3600, // Max Charge (joules)
            330 * 3600, // Initial Charge (joules) (multiply joules by 3600 to get watt-hours)
            e -> (float) (13.20 - 2.70 / (1 + Math.exp((e - 0.08) / 0.025)) + 0.30 / (1 + Math.exp(-(e - 0.90) / 0.04))) * 2, // Voltage Function
            e -> (float) (0.012 + 0.07 * Math.exp(e / -0.035) + Math.pow(0.003 * e, 8)) // Resistance function
    );

    public static final SimpleBatterySpec LITHIUM_BATTERY_48V = new SimpleBatterySpec(
            1320 * 3600, // Max Charge (joules)
            330 * 3600, // Initial Charge (joules) (multiply joules by 3600 to get watt-hours)
            e -> (float) (13.20 - 2.70 / (1 + Math.exp((e - 0.08) / 0.025)) + 0.30 / (1 + Math.exp(-(e - 0.90) / 0.04))) * 4, // Voltage Function
            e -> (float) (0.012 + 0.07 * Math.exp(e / -0.035) + Math.pow(0.003 * e, 8)) // Resistance function
    );

    public static final SimpleBatterySpec LITHIUM_BATTERY_120V = new SimpleBatterySpec(
            1320 * 3600, // Max Charge (joules)
            330 * 3600, // Initial Charge (joules) (multiply joules by 3600 to get watt-hours)
            e -> (float) (13.20 - 2.70 / (1 + Math.exp((e - 0.08) / 0.025)) + 0.30 / (1 + Math.exp(-(e - 0.90) / 0.04))) * 10, // Voltage Function
            e -> (float) (0.012 + 0.07 * Math.exp(e / -0.035) + Math.pow(0.003 * e, 8)) // Resistance function
    );

    public static final SimpleBatterySpec LITHIUM_BATTERY_240V = new SimpleBatterySpec(
            1320 * 3600, // Max Charge (joules)
            330 * 3600, // Initial Charge (joules) (multiply joules by 3600 to get watt-hours)
            e -> (float) (13.20 - 2.70 / (1 + Math.exp((e - 0.08) / 0.025)) + 0.30 / (1 + Math.exp(-(e - 0.90) / 0.04))) * 20, // Voltage Function
            e -> (float) (0.012 + 0.07 * Math.exp(e / -0.035) + Math.pow(0.003 * e, 8)) // Resistance function
    );
}
