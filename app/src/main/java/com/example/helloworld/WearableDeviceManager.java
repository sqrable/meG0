package com.example.helloworld;

import android.content.Context;
import android.util.Log;

import com.meta.wearables.deviceaccess.DeviceAccessManager;
import com.meta.wearables.devicediscovery.DeviceDiscoveryManager;
import com.meta.wearables.wearabledevice.WearableDevice;

import java.util.List;

/**
 * Manager class for Meta Wearables Device Access Toolkit.
 * Handles device discovery, pairing, and communication with Meta wearable devices.
 */
public class WearableDeviceManager {
    private static final String TAG = "WearableDeviceManager";

    private Context context;
    private DeviceAccessManager deviceAccessManager;
    private DeviceDiscoveryManager discoveryManager;

    public WearableDeviceManager(Context context) {
        this.context = context.getApplicationContext();
    }

    /**
     * Initialize the Meta Wearables Device Access components
     */
    public void initialize() {
        try {
            deviceAccessManager = DeviceAccessManager.getInstance(context);
            discoveryManager = DeviceDiscoveryManager.getInstance(context);
            Log.d(TAG, "Wearable Device Access Manager initialized successfully");
        } catch (Exception e) {
            Log.e(TAG, "Failed to initialize Wearable Device Access Manager", e);
        }
    }

    /**
     * Start device discovery to find nearby Meta wearable devices
     */
    public void startDiscovery() {
        try {
            if (discoveryManager != null) {
                discoveryManager.startDiscovery();
                Log.d(TAG, "Device discovery started");
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to start device discovery", e);
        }
    }

    /**
     * Stop device discovery
     */
    public void stopDiscovery() {
        try {
            if (discoveryManager != null) {
                discoveryManager.stopDiscovery();
                Log.d(TAG, "Device discovery stopped");
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to stop device discovery", e);
        }
    }

    /**
     * Get list of discovered devices
     */
    public List<WearableDevice> getDiscoveredDevices() {
        try {
            if (discoveryManager != null) {
                return discoveryManager.getDiscoveredDevices();
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to retrieve discovered devices", e);
        }
        return null;
    }

    /**
     * Connect to a specific wearable device
     */
    public void connectToDevice(WearableDevice device) {
        try {
            if (deviceAccessManager != null && device != null) {
                deviceAccessManager.connectDevice(device);
                Log.d(TAG, "Connected to device: " + device.getName());
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to connect to device", e);
        }
    }

    /**
     * Disconnect from a specific wearable device
     */
    public void disconnectFromDevice(WearableDevice device) {
        try {
            if (deviceAccessManager != null && device != null) {
                deviceAccessManager.disconnectDevice(device);
                Log.d(TAG, "Disconnected from device: " + device.getName());
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to disconnect from device", e);
        }
    }

    /**
     * Get list of connected devices
     */
    public List<WearableDevice> getConnectedDevices() {
        try {
            if (deviceAccessManager != null) {
                return deviceAccessManager.getConnectedDevices();
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to retrieve connected devices", e);
        }
        return null;
    }

    /**
     * Cleanup resources
     */
    public void cleanup() {
        try {
            stopDiscovery();
            if (deviceAccessManager != null) {
                deviceAccessManager.cleanup();
            }
            Log.d(TAG, "Wearable Device Manager cleaned up");
        } catch (Exception e) {
            Log.e(TAG, "Failed to cleanup", e);
        }
    }
}
