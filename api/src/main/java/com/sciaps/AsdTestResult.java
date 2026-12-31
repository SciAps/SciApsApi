package com.sciaps;

import java.util.List;

/** A test's result, only for FS6/LS6/TS6 devices. */
public class AsdTestResult {
    public String status;
    public boolean abortedByUser;
    public int errorCode;
    public String errorMsg;                          // Reason for a failure, null on success
    public List<NSpectrum> spectra;
    public List<AsdAcquisitionMetadata> metadata;    // One entry per spectrometer
    public List<NMineralMatch> mineralMatches;
    public List<NScalar> scalars;
    public AnalysisResult testData;
}
