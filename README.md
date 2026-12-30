# SciAps Remote Control API

The SciAps Remote Control API allows clients to query and apply acquisition settings, and initiate calibrations, tests and spectrum acquisitions.

> **NOTE:** In software v4.0+ for all SciAps products, the SciAps Remote Control API is now served over HTTPS. Plaintext HTTP is still available in
> v4.0, but is deprecated. On February 1, 2027, HTTP support ends completely. For more information, contact [api-support@sciaps.com](mailto:api-support@sciaps.com).

| URL                               | METHOD | PARAMS                                                                                             | BODY                                                               | RESPONSE                                                                    | DESCRIPTION                                                               |
|-----------------------------------|--------|----------------------------------------------------------------------------------------------------|--------------------------------------------------------------------|-----------------------------------------------------------------------------|---------------------------------------------------------------------------|
| /api/v2/id                        | GET    | -                                                                                                  | -                                                                  | InstrumentId                                                                | Returns identifying info                                                  |
| /api/v2/photo                     | GET    | cameraId=[cameraId]                                                                                | -                                                                  | Byte array                                                                  | Takes a high resolution image from the specified camera                   |
| /api/v2/screenshot                | GET    | -                                                                                                  | -                                                                  | Byte array                                                                  | Returns the camera image currently displayed on the analyzer screen       |
| /api/v2/abort                     | POST   | -                                                                                                  | -                                                                  | -                                                                           | Aborts the currently running operation                                    |
| /api/v2/shutdown                  | POST   | -                                                                                                  | -                                                                  | -                                                                           | Performs a graceful shutdown of the analyzer                              |
| /api/v2/config                    | GET    | -                                                                                                  | -                                                                  | ZInstrumentConfig<br/>or<br/>XInstrumentConfig<br/>or<br/>NInstrumentConfig | Returns configuration info                                                |
| /api/v2/status                    | GET    | -                                                                                                  | -                                                                  | ZInstrumentStatus<br/>or<br/>XInstrumentStatus<br/>or<br/>NInstrumentStatus | Returns status info                                                       |
| /api/v2/wlcalibration             | GET    | -                                                                                                  | -                                                                  | ZCalibration                                                                | Return calibration coefficients                                           |
| /api/v2/wlcalibration             | POST   | mode=[mode]                                                                                        | -                                                                  | -                                                                           | Run a wavelength calibration                                              |
| /api/v2/energyCal                 | GET    | -                                                                                                  | -                                                                  | XCalibration                                                                | Return calibration coefficients                                           |
| /api/v2/energyCal                 | POST   | -                                                                                                  | -                                                                  | -                                                                           | Run an energy calibration                                                 |
| /api/v2/whiteRefCalibrate         | POST   | autoExposure=[true/false] (reveNIR)                                                                | -                                                                  | -                                                                           |                                                                           |
| /api/v2/optimize                  | POST   | -                                                                                                  | -                                                                  | -                                                                           | Optimizes the acquisition settings (only for FS6/LS6/TS6 devices)         |
| /api/v2/acquisitionParams/user    | GET    | mode=[mode]                                                                                        | -                                                                  | ZAcquisitionSettings<br/>or<br/>XAcquisitionSettings                        | Returns user acquisition settings for the given mode                      |
| /api/v2/acquisitionParams         | GET    | -                                                                                                  | -                                                                  | NAcquisitionSettings<br/>or<br/>AsdAcquisitionSettings                      | Returns acquisition settings                                              |
| /api/v2/acquisitionParams/user    | PUT    | mode=[mode]                                                                                        | ZAcquisitionSettings<br/>or<br/>XAcquisitionSettings               | -                                                                           | Applies user acquisition settings for the given mode                      |
| /api/v2/acquisitionParams         | PUT    | -                                                                                                  | NAcquisitionSettings                                               | -                                                                           |                                                                           |
| /api/v2/acquisitionParams/user    | POST   | mode=[mode]                                                                                        | -                                                                  | -                                                                           | Reset user acquisition settings for the given mode to factory defaults    |
| /api/v2/acquisitionParams         | POST   | -                                                                                                  | -                                                                  | -                                                                           | Reset acquisition settings to factory defaults                            |
| /api/v2/test/{spectra}            | POST   | mode=[mode]<br/>modelName=[modelName]<br/>spectraFormat=[format]<br/>homeStage=[true/false] (LIBS) | ZAcquisitionSettings<br/>or<br/>XAcquisitionSettings               | ZTestResult<br/>or<br/>XTestResult                                          | Runs a test using the given user acquisition settings                     |
| /api/v2/testSettings              | GET    | mode=[mode]                                                                                        | -                                                                  | NTestSettings                                                               | Returns test settings for the given mode                                  |
| /api/v2/testSettings              | PUT    | mode=[mode]                                                                                        | NTestSettings                                                      | -                                                                           | Applies test settings for the given mode                                  |
| /api/v2/testSettings              | POST   | mode=[mode]                                                                                        | -                                                                  | -                                                                           | Reset test settings for the given mode to factory defaults                |
| /api/v2/test/                     | POST   | mode=[mode]                                                                                        | NTestSettings                                                      | NTestResult<br/>or<br/>AsdTestResult                                        | Runs a test using the given user acquisition settings                     |
| /api/v2/acquisitionParams/factory | GET    | mode=[mode]                                                                                        | -                                                                  | ZFactoryAcquisitionSettings<br/>or<br/>XFactoryAcquisitionSettings          | Returns factory acquisition settings for the given mode                   |
| /api/v2/acquisitionParams/factory | PUT    | mode=[mode]                                                                                        | ZFactoryAcquisitionSettings<br/>or<br/>XFactoryAcquisitionSettings | -                                                                           | Applies factory acquisition settings for the given mode                   |
| /api/v2/acquisitionParams/factory | POST   | mode=[mode]                                                                                        | -                                                                  | -                                                                           | Reset factory acquisition settings for the given mode to factory defaults |
| /api/v2/acquire/{spectra}         | POST   | mode=[mode]<br/>spectraFormat=[format]<br/>homeStage=[true/false] (LIBS)                           | ZFactoryAcquisitionSettings<br/>or<br/>XFactoryAcquisitionSettings | ZAcquisitionResult<br/>or<br/>XAcquisitionResult                            | Acquire spectra using the given factory acquisition settings              |
| /api/v2/acquire                   | POST   | -                                                                                                  | NAcquisitionSettings                                               | NAcquisitionResult<br/>or<br/>AsdAcquisitionResult                          | Acquire spectra using the given acquisition settings                      |
| /api/v2/purge/start               | POST   | -                                                                                                  | -                                                                  | -                                                                           | Start Argon purge                                                         |
| /api/v2/purge/stop                | POST   | -                                                                                                  | -                                                                  | -                                                                           | Stop Argon purge                                                          |
| /api/v2/purge/status              | GET    | -                                                                                                  | -                                                                  | ArgonPurgeStatus                                                            | Get Argon purge status                                                    |

## All Analyzers
### Analyzer Information
These commands return identifying information required for further communications with the analyzer as well as
configuration and current status.

#### /api/v2/id
Clients should query the **id** endpoint to determine the device family which identifies the analyzer as XRF or LIBS.
Also, the list of licensed applications id returned, which define the valid values for the mode parameter of the other
endpoints.  Details of the InstrumentId object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/InstrumentId.java)

Example usage LIBS:
```
$ curl http://192.168.42.129:8080/api/v2/id
{"apps":["Alloy","Geochem"],
"family":"LIBS","homeVersion":"ngl-v2.0.6-0-g0c6f38b","id":"Z901-00000","model":"Z-901 Dual-Burn",
"models":[{"mode":"Geochem","modelName":"Lithium-Clay"},{"mode":"Geochem","modelName":"Lithium-Mica-Schist"},{"mode":"Geochem","modelName":"Lithium-Pegmatite"}],
"osVersion":"3.10.49-gebcaa3c","partNumber":"910-500088","picVersion":"5.0.1.0","serviceVersion":"ngl-v2.0.6-0-g8f20647","swVersion":"ngl-v2.0.6-7-g9c5d66a3"}
```

Example usage XRF:
```
$ curl http://192.168.42.129:8080/api/v2/id
{"apps":["Alloy","Aluminum","Soil","PreciousMetals","Mining","SulfidicCorrosion","X505Alloy","Residuals","Empirical","Ree","Rohs","LeadPaint","CarCats","Turnings","Coatings","DetectOre"],
"family":"XRF","homeVersion":"ngl-v2.0.3-0-gfbcfdd2","id":"X550-00121","model":"X505_Rh","models":[{"mode":"Mining","modelName":"Mining"},{"mode":"Mining","modelName":"MiningAuOriginal"},
{"mode":"CarCats","modelName":"CarCats"},{"mode":"RohsPolymer","modelName":"RohsPolymer"},{"mode":"LeadPaint","modelName":"LeadPaint"},{"mode":"Empirical","modelName":"Coatings"},
{"mode":"Empirical","modelName":"EmpiricalAppTest"},{"mode":"Empirical","modelName":"Coatings-Ag"},{"mode":"Empirical","modelName":"Coatings-Au"},{"mode":"Soil","modelName":"Soil"},
{"mode":"Mining","modelName":"MiningDeriv"},{"mode":"Mining","modelName":"Mining2Deriv"},{"mode":"Mining","modelName":"MiningAuDeriv"}],"osVersion":"3.10.49-g1be460e",
"partNumber":"","picVersion":"2.6.0.0","serviceVersion":"ngx-v2.1-1-0-gc29a29f","swVersion":"ngx-v2.2.1-2-131-g59406f679"}
```

Example usage NIR:
```
$ curl http://192.168.42.129:8080/api/v2/id
{"apps":["Minerals","Soil","Agriculture","MiningMl","Mining","SpectrumCollector"],"family":"NIR","homeVersion":"ngl-v3.2-5-g045f557","id":"N350-00010",
"libraries":[{"mode":"Mining","name":"FactoryLibrary"},{"mode":"Mining","name":"FactoryLibrary Clone"},{"mode":"Minerals","name":"FactoryLibrary"},
{"mode":"Minerals","name":"testlib"}],"model":"","models":[],"osVersion":"os-firmware-v1.0.3","partNumber":"","picVersion":"1.0.5.5",
"serviceVersion":"","swVersion":"nir-v1.0-107-gf9048a8"}
```

### Image Capture
These commands are not available on FS6/LS6/TS6 devices, which have no camera.

#### /api/v2/photo
This endpoint is used to get a high resolution camera image. The endpoint requires a camera type, either
**sample** or **fullview**.  The image is returned in JPEG format.

Example usage:
```
$ curl -v --output image.jpg http://192.168.42.129:8080/api/v2/photo?cameraId=fullview
$ curl -v --output image.jpg http://192.168.42.129:8080/api/v2/photo?cameraId=sample
```

#### /api/v2/screenshot
This endpoint is used to get a copy of the camera image currently displayed on the analyzer screen.
The image is returned in JPEG format.

Example usage:
```
$ curl -v --output screenshot.jpg http://192.168.42.129:8080/api/v2/screenshot
```

### Device Control

#### /api/v2/abort
This endpoint aborts the currently running command.

Example usage:
```
$ curl -X POST http://192.168.42.129:8080/api/v2/abort
```

#### /api/v2/shutdown
This endpoint is used to perform a graceful shutdown of the analyzer.

Example usage:
```
$ curl -X POST http://192.168.42.129:8080/api/v2/shutdown
```


## LIBS Analyzers

#### /api/v2/config
Details of the ZInstrumentConfig object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/ZInstrumentConfig.java)

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/config
{"isAirPumpCapable":false,"isArgonCapable":true,"spectrometers":["K","L","P"]}
```

#### /api/v2/status
Details of the ZInstrumentStatus object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/ZInstrumentStatus.java)

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/status
{"argonPSI":12.997406,"batteryLevel":100.0,"isCharging":false,"isWlCalibrationNeeded":true,"laserTemp":20.375,"latitute":0.0,"longitude":0.0,"processorTemp":20.0,"user":"","wifiLevel":0,"wifiSSID":""}
```

### Wavelength Calibration
These commands return the current calibration coefficients and recalculates them.

#### /api/v2/wlcalibration
Details of the ZCalibration object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/ZCalibration.java)

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/wlcalibration
{"coefficients":[[369.19634957579086,-0.0785188815993957,-5.796697950455971E-6,4.533061070459962E-10],[625.6182269991748,-0.11134386477793423,-9.534416965576989E-6,6.856738216864445E-10],[949.2019021133968,-0.15742079497045272,-1.3855774884084319E-5,9.016855223288858E-10]]}
$ curl -X POST http://192.168.42.129:8080/api/v2/wlcalibration?mode=Alloy
{"status":"CODE_SUCCESS","abortedByUser":"false","errorCode":0}
```

### Tests
These commands relate to running tests which return chemistry information for the sample along with spectra.

#### /api/v2/acquisitionParams/user
This endpoint is used to retrieve, apply or reset user acquisition settings.  User acquisition settings are a subset
of the factory acquisition settings.  This endpoint requires a mode to be passed which can be obtained from the **apps**
field of the InstrumentId object.  Details of the ZAcquisitionSettings object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/ZAcquisitionSettings.java)

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/acquisitionParams/user?mode=Alloy
{"numPreBurnPulses":20,"preBurnType":0}
$ curl -X PUT -H "Content-Type: application/json" -d '{"numPreBurnPulses":10,"preBurnType":2}' http://192.168.42.129:8080/api/v2/acquisitionParams/user?mode=Alloy
$ curl -X POST http://192.168.42.129:8080/api/v2/acquisitionParams/user?mode=Alloy
```

#### /api/v2/test
This endpoint is used to initiate a test and return spectra and chemistry results.  Individual spectra will be returned
if **all** is passed as the last segment of the URL.  Only the final, averaged spectra will be returned if **final** is
passed as the last segment of the URL.  This endpoint requires a mode to be passed which can be obtained from the **apps**
field of the InstrumentId object. Passing a model name works similar to force base on the analyzer and is optional for most application types.
Optionally, the spectraFormat parameter can be passed to specify how the spectra data is returned.  Passing **interpolated** will populate
the `spectraInterpolated` field of the ZTestResult object whereas passing **raw** will populate the `spectra` field instead (this is the
default behavior).
Optionally, the homeStage parameter can be passed to control whether the stage is homed when the test finishes.
Passing **false** moves the stage straight to its park position without homing; passing **true** or omitting the
parameter homes the stage first (the default behavior). Homing re-references the stage position, so a client that
passes **false** should periodically run a test with homing (for example at the start of a session or after a batch
of tests) to avoid accumulated positioning error. This parameter is ignored for Carbon modes, which always home the stage.
Details of the ZTestResult object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/ZTestResult.java)

Example usage:
```
$ curl -X POST -H "Content-Type: application/json" -d '{}' --output output.json http://192.168.42.129:8080/api/v2/test/all?mode=Alloy
$ curl -X POST -H "Content-Type: application/json" -d '{}' --output output.json http://192.168.42.129:8080/api/v2/test/all?mode=Geochem&modelName=Lithium-Clay
$ curl -X POST -H "Content-Type: application/json" -d '{}' --output output.json http://192.168.42.129:8080/api/v2/test/final?mode=Alloy\&homeStage=false
```

### Raw Spectra Acquisition
These commands relate to acquiring spectra only.

#### /api/v2/acquisitionParams/factory
This endpoint is used to retrieve, apply or reset factory acquisition settings.  This endpoint requires a mode to be
passed which can be obtained from the **apps** field of the InstrumentId object.  Details of the
ZFactoryAcquisitionSettings object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/ZFactoryAcquisitionSettings.java)

Example usage:
```
$ curl --output settings.json http://192.168.42.129:8080/api/v2/acquisitionParams/factory?mode=Alloy
$ curl -X PUT -H "Content-Type: application/json" -d @settings.json http://192.168.42.129:8080/api/v2/acquisitionParams/factory?mode=Alloy
$ curl -X POST http://192.168.42.129:8080/api/v2/acquisitionParams/factory?mode=Alloy
```

#### /api/v2/acquire
This endpoint is used to initiate raw spectra acquisition.  Individual spectra will be returned if **all** is passed
as the last segment of the URL.  Only the final, averaged spectra will be returned if **final** is passed as the last
segment of the URL.  This endpoint requires a mode to be passed which can be obtained from the **apps** field of the
InstrumentId object.
Optionally, the spectraFormat parameter can be passed to specify how the spectra data is returned.  Passing **interpolated** will populate
the `spectraInterpolated` field of the ZTestResult object whereas passing **raw** will populate the `spectra` field instead (this is the
default behavior).
Optionally, the homeStage parameter can be passed to control whether the stage is homed when the acquisition finishes.
Passing **false** moves the stage straight to its park position without homing; passing **true** or omitting the
parameter homes the stage first (the default behavior). Homing re-references the stage position, so a client that
passes **false** should periodically run an acquisition with homing (for example at the start of a session or after a
batch of acquisitions) to avoid accumulated positioning error. This parameter is ignored for Carbon modes, which always
home the stage.
ZAcquisitionResult object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/ZAcquisitionResult.java)

Example usage:
```
$ curl -X POST -H "Content-Type: application/json" -d @settings.json --output output.json http://192.168.42.129:8080/api/v2/acquire/all?mode=Alloy
$ curl -X POST -H "Content-Type: application/json" -d @settings.json --output output.json http://192.168.42.129:8080/api/v2/acquire/final?mode=Alloy\&homeStage=false
```

### Argon Purge

#### /api/v2/purge/start

This endpoint is used to start argon purge, which can be used to flush the argon line
or to empty a cartridge for safe removal.
Example usage:

```
$ curl -X POST http://192.168.42.129:8080/api/v2/purge/start
```

#### /api/v2/purge/stop

This endpoint is used to stop argon purge.
Example usage:

```
$ curl -X POST http://192.168.42.129:8080/api/v2/purge/stop
```

#### /api/v2/purge/status

This endpoint is used to get the current status of argon purge.
ArgonPurgeStatus object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/ArgonPurgeStatus.java)
Example usage:

```
$ curl http://192.168.42.129:8080/api/v2/purge/status
{"inProgress": false, "elapsedTimeSec": 0, "lastPressurePsi": 12.606042}
```

## XRF Analyzers

#### /api/v2/config
Details of the XInstrumentConfig object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XInstrumentConfig.java)

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/config
{"detectorType":"Ketek","dppVersion":"DXP PIC v32.4.14, DSP v12.5.133","isFilterWheelInstalled":true,"isShutterInstalled":false,"tubeType":"Rh"}
```

#### /api/v2/status
Details of the XInstrumentStatus object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XInstrumentStatus.java)

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/status
{"batteryLevel":80.0,"detectorTemp":-25.055584,"isCharging":true,"isECalNeeded":false,"latitude":0.0,"longitude":0.0,"tubeTemp":38.280247,"user":"","wifiLevel":0,"wifiSSID":""}
```

### Energy Calibration
These commands return the current calibration coefficients and recalculates them.

#### /api/v2/energyCal
Details of the XCalibration object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XCalibration.java)

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/energyCal
{"offset":-17.460930552816535,"slope":20.038459361730006}
$ curl -X POST http://192.168.42.129:8080/api/v2/energyCal
{"status":"CODE_SUCCESS","abortedByUser":"false","errorCode":0}
```

### Tests
These commands relate to running tests which return chemistry information for the sample along with spectra.

#### /api/v2/acquisitionParams/user
This endpoint is used to retrieve or apply user acquisition settings.  User acquisition settings are a subset
of the factory acquisition settings.  This endpoint requires a mode to be passed which can be obtained from the **apps**
field of the InstrumentId object.  Details of the XAcquisitionSettings object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XAcquisitionSettings.java)

Example usage:
```
$ curl --output alloy-user-settings.json http://192.168.42.129:8080/api/v2/acquisitionParams/user?mode=Alloy
$ curl -X PUT -H "Content-Type: application/json" -d @alloy-user-settings.json http://192.168.42.129:8080/api/v2/acquisitionParams/user?mode=Alloy
$ curl -X PUT -H "Content-Type: application/json" -d '{"testType":4}' http://192.168.42.129:8080/api/v2/acquisitionParams/user?mode=Alloy
```

#### /api/v2/test
This endpoint is used to initiate a test and return spectra and chemistry results.  Individual spectra will be returned
if **all** is passed as the last segment of the URL.  Only the final spectra will be returned if **final**
is passed as the last segment of the URL.  This endpoint requires a mode to be passed which can be obtained from the **apps**
field of the InstrumentId object.  
Optionally, the spectraFormat parameter can be passed to specify how the spectra data is returned.  Passing **csv** will populate
the `x` and `y` fields of the [XSpectrum object](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XSpectrum.java)
whereas passing **mca** will populate the `data` field instead (this is the default behavior).
Details of the XTestResult object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XTestResult.java)

Example usage:
```
# Perform an Alloy test with default settings
$ curl -X POST -H "Content-Type: application/json" -d '{}' --output output.json http://192.168.42.129:8080/api/v2/test/all?mode=Alloy
# Perform an Alloy test with specified settings
$ curl -X POST -H "Content-Type: application/json" -d @alloy-user-settings.json --output output.json http://192.168.42.129:8080/api/v2/test/final?mode=Alloy
# Perform an Empirical test with specified model and settings - notice that & must be escaped for the shell
$ curl -X POST --output empirical-test.json -H "Content-Type: application/json" -d @empirical-user-settings.json http://192.168.42.129:8080/api/v2/test?mode=Empirical\&modelName=AgCoatingOnCu
```

### Raw Spectra Acquisition
These commands relate to acquiring spectra only.

#### /api/v2/acquisitionParams/factory
This endpoint is used to retrieve or apply factory acquisition settings.  This endpoint requires a mode to be
passed which can be obtained from the **apps** field of the InstrumentId object.  Details of the
XFactoryAcquisitionSettings object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XFactoryAcquisitionSettings.java)

Example usage:
```
$ curl --output settings.json http://192.168.42.129:8080/api/v2/acquisitionParams/factory?mode=Alloy
$ curl -X PUT -H "Content-Type: application/json" -d @settings.json http://192.168.42.129:8080/api/v2/acquisitionParams/factory?mode=Alloy
```

#### /api/v2/acquire
This endpoint is used to initiate raw spectra acquisition.  Individual spectra will be returned if **all** is passed
as the last segment of the URL.  Only the final spectra will be returned if **final** is passed as the last
segment of the URL.  This endpoint requires a mode to be passed which can be obtained from the **apps**
field of the InstrumentId object.
Optionally, the spectraFormat parameter can be passed to specify how the spectra data is returned.  Passing **csv** will populate
the `x` and `y` fields of the [XSpectrum object](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XSpectrum.java)
whereas passing **mca** will populate the `data` field instead (this is the default behavior).
Details of the XAcquisitionResult object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/XAcquisitionResult.java)

Example usage:
```
$ curl -X POST -H "Content-Type: application/json" -d @settings.json --output output.json http://192.168.42.129:8080/api/v2/acquire/all?mode=Alloy
```

## NIR Analyzers

#### /api/v2/config
Details of the NInstrumentConfig object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/NInstrumentConfig.java)
This endpoint is not available on FS6/LS6/TS6 devices.

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/config
{"specHwVersions":["v2.3.1","v3.1.3","v2.3.1"],"specSwVersions":["v2.1.1","v1.2.1","v2.1.1"],"specTypes":["UVVIS","NIR1","NIR2"]}
```

#### /api/v2/status
Details of the NInstrumentStatus object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/NInstrumentStatus.java)

Example usage:
```
$ curl http://192.168.42.129:8080/api/v2/status
{"batteryLevel":100.0,"isCharging":true,"isWhiteRefCalNeeded":false,"latitude":0.0,"longitude":0.0,"user":"sciaps","wifiLevel":0,"wifiSSID":""}
```

### White Reference Calibration

#### /api/v2/whiteRefCalibrate

This endpoint causes a White Reference calibration to be performed.  `autoExposure` (reveNIR only, default true) also
recalculates and saves the exposure times.  On FS6/LS6/TS6 devices, use **/api/v2/optimize** to update the acquisition
settings.

Example usage:
```
# reveNIR
$ curl -X POST http://192.168.42.129:8080/api/v2/whiteRefCalibrate?autoExposure=true
{"status":"CODE_SUCCESS","abortedByUser":"false","errorCode":0}
# FS6/LS6/TS6
$ curl -X POST http://192.168.42.129:8080/api/v2/whiteRefCalibrate
{"status":"CODE_SUCCESS","errorMsg":null,"abortedByUser":false,"errorCode":0}
```

### Optimize

#### /api/v2/optimize

This endpoint is only for FS6/LS6/TS6 devices.  It finds the best VNIR integration time and SWIR gain and offset, and
saves them as acquisition settings on the analyzer.  Run **/api/v2/whiteRefCalibrate** afterward, as the White Reference has to match the new
settings.

Example usage:
```
$ curl -X POST http://192.168.42.129:8080/api/v2/optimize
{"status":"CODE_SUCCESS","errorMsg":null,"abortedByUser":false,"errorCode":0}
```

### Tests
These commands relate to running tests which return mode-specific data, including mineral matches and scalar values for the sample, along with spectra.

#### /api/v2/testSettings
This endpoint is used to retrieve or apply test settings.  This endpoint requires a mode to be passed which can
be obtained from the **apps** field of the InstrumentId object.  Details of the NTestSettings object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/NTestSettings.java)
This endpoint is not available on FS6/LS6/TS6 devices.

Example usage:
```
$ curl --output mining-settings.json http://192.168.42.129:8080/api/v2/testSettings?mode=Mining
$ curl -X PUT -H "Content-Type: application/json" -d @mining-settings.json http://192.168.42.129:8080/api/v2/testSettings?mode=Mining
$ curl -X PUT -H "Content-Type: application/json" -d '{"mineralLibrary":"custom"}' http://192.168.42.129:8080/api/v2/testSettings?mode=Mining
```

#### /api/v2/test
This endpoint is used to initiate a test and return spectra and match results.  This endpoint requires a mode to be
passed which can be obtained from the **apps** field of the InstrumentId object.  Details of the NTestResult object
can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/NTestResult.java)

FS6/LS6/TS6 devices return an AsdTestResult object instead, which differs in its metadata and adds an `errorMsg` field.
Details can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/AsdTestResult.java)
They take no NTestSettings body, and run the test with the settings saved on the analyzer.

`errorMsg` is the reason for a failure in the analyzer's language, and null on success.  It is meant to be displayed, so
use `status` or `errorCode` in program logic.

On FS6/LS6/TS6 devices, the `Refl` spectrum is only returned when a White Reference is saved on the analyzer.  Without
one, a Minerals test fails with `CODE_INVALID_EXT_WHITE_REF`; run **/api/v2/whiteRefCalibrate** first.

Example usage:
```
# Perform a Minerals test on an FS6/LS6/TS6 device
$ curl -X POST --output output.json http://192.168.42.129:8080/api/v2/test?mode=Minerals
# Perform an Mining test with default settings
$ curl -X POST -H "Content-Type: application/json" -d '{}' --output output.json http://192.168.42.129:8080/api/v2/test?mode=Mining
# Perform an Mining test with specified settings
$ curl -X POST -H "Content-Type: application/json" -d @mining-settings.json --output output.json http://192.168.42.129:8080/api/v2/test?mode=Mining
```

### Raw Spectra Acquisition
These commands relate to acquiring spectra only.

#### /api/v2/acquisitionParams
This endpoint is used to retrieve or apply acquisition settings, which apply to all modes.  Details of the
NAcquisitionSettings object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/NAcquisitionSettings.java)

On FS6/LS6/TS6 devices only GET is available.  It returns an AsdAcquisitionSettings object instead.  Details can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/AsdAcquisitionSettings.java)

Example usage:
```
# reveNIR
$ curl --output settings.json http://192.168.42.129:8080/api/v2/acquisitionParams
$ curl -X PUT -H "Content-Type: application/json" -d @settings.json http://192.168.42.129:8080/api/v2/acquisitionParams
# FS6/LS6/TS6
$ curl http://192.168.42.129:8080/api/v2/acquisitionParams
{"vnirIntegrationTime":136.0,"samplesToAcquire":10,"swir":[{"name":"SWIR1","gain":500,"offset":2048},{"name":"SWIR2","gain":500,"offset":2048}]}
```

#### /api/v2/acquire
This endpoint is used to initiate raw spectra acquisition.  Details of the NAcquisitionResult object can be found
[here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/NAcquisitionResult.java)

FS6/LS6/TS6 devices return an AsdAcquisitionResult object instead, which differs in its metadata and adds an `errorMsg`
field, the same as in **/api/v2/test**.  Details can be found
[here,](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/AsdAcquisitionResult.java) and details of
the metadata [here.](https://github.com/SciAps/SciApsApi/tree/master/api/src/main/java/com/sciaps/AsdAcquisitionMetadata.java)
They take no NAcquisitionSettings body, and acquire with the settings saved on the analyzer.

On FS6/LS6/TS6 devices, the `Refl` spectrum is only returned when the White Reference saved on the analyzer matches the
acquisition settings; otherwise only `S` (sample DNs) is.  `isWhiteRefOutdated` is true when one is saved but does not
match.

Example usage:
```
# reveNIR
$ curl -X POST -H "Content-Type: application/json" -d @settings.json --output output.json http://192.168.42.129:8080/api/v2/acquire
# FS6/LS6/TS6
$ curl -X POST --output output.json http://192.168.42.129:8080/api/v2/acquire
```
