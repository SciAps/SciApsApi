package com.sciaps;

/** Acquisition metadata of one spectrometer, only for FS6/LS6/TS6 devices. */
public class AsdAcquisitionMetadata {
    public String name;                 // VNIR, SWIR1 or SWIR2
    public Double integrationTime;      // in ms, VNIR only, otherwise null
    public int averaging;
    public double minWavelength;        // in nm
    public double maxWavelength;        // in nm
    public Integer gain;                // SWIR only, otherwise null
    public Integer offset;              // SWIR only, otherwise null
    public boolean isSaturated;
}
