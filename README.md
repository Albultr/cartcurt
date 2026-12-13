# CartCurt

CartCurt is an Android family-safety app prototype with two separate apps:
- Parent: parent dashboard and device-pairing interface.
- Child: child-device companion and visible sharing controls.

## Current status
This is the first UI/build scaffold. Pairing, cloud sync, live media, location history and parental controls are not implemented yet. Do not use this prototype for real-world monitoring.

Camera and microphone features must remain user-visible, consent-based and compliant with Android foreground-service and privacy-indicator requirements. This project will not implement covert camera or microphone access.

## Build
GitHub Actions builds both debug APKs on every push to main. Open Actions, select Build Android APKs, open the latest successful run, then download the Artifacts section.

## Modules
- app-parent
- app-child
