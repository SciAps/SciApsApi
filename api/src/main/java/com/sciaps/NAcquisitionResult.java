package com.sciaps;

import java.util.List;

/** An acquisition's result, only for reveNIR devices. */
public class NAcquisitionResult {
    public String status;
    public boolean abortedByUser;
    public int errorCode;
    public List<NSpectrum> spectra;
    public List<NAcquisitionMetadata> metadata;     // One entry per spectrometer
}
