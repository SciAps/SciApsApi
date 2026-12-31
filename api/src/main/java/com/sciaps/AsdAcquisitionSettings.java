package com.sciaps;

import java.util.List;

/** The acquisition settings saved on the analyzer, only for FS6/LS6/TS6 devices. */
public class AsdAcquisitionSettings {
    public Double vnirIntegrationTime;    // in ms, null without a VNIR spectrometer
    public int samplesToAcquire;
    public List<AsdSwirSettings> swir;    // One entry per SWIR spectrometer
}
