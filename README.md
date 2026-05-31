# ShareCleaner

ShareCleaner is an Android utility designed to intercept outgoing share intents, sanitize URLs by removing tracking parameters using the UrlCleanerEngine library, and re-launch the system share sheet.

The application operates without a persistent user interface by utilizing `Theme.NoDisplay`, ensuring a seamless transition between the source application and the sanitized share output.

## Features

- **Intent Interception**: Captures `ACTION_SEND` intents containing plain text.
- **Automated Sanitization**: Integrates UrlCleanerEngine to strip metadata and trackers from URLs.
- **Redundancy Prevention**: Implements `EXTRA_EXCLUDE_COMPONENTS` to prevent the application from appearing in its own generated share menu, avoiding infinite processing loops.

## Technical Implementation

The application serves as a bridge between the system share intent and the final destination.

### Sanitization Flow
1. Receive `ACTION_SEND` intent.
2. Initialize `UrlCleaner` with application context.
3. Process extracted text through the cleaning engine.
4. Extract sanitized URL from the `CleanResult` object.
5. Generate a new `ACTION_SEND` intent with sanitized data.
6. Launch system chooser excluding the `ShareActivity` component.

## Dependencies
- **UrlCleanerEngine**: v1.1.0 via JitPack.

## License
This project is licensed under the MIT License.