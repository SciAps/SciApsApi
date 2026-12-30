package com.sciaps;

import java.util.List;

/** An acquisition's result, only for FS6/LS6/TS6 devices. */
public class AsdAcquisitionResult {
    public String status;
    public boolean abortedByUser;
    public int errorCode;
    public String errorMsg;                          // Reason for a failure, null on success
    public boolean isWhiteRefOutdated;               // The saved White Reference does not match the settings, so no Refl
    public List<NSpectrum> spectra;
    public List<AsdAcquisitionMetadata> metadata;    // One entry per spectrometer
}
