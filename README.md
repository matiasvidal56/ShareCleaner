# ShareCleaner

ShareCleaner is an Android utility designed to intercept outgoing share intents, sanitize URLs by removing tracking parameters using the UrlCleanerEngine library, and re-launch the system share sheet.

The application operates without a persistent user interface by utilizing `Theme.NoDisplay`, ensuring a seamless transition between the source application and the sanitized share output.

## Features

- **Intent Interception**: Captures `ACTION_SEND` intents containing plain text.
- **Automated Sanitization**: Integrates UrlCleanerEngine to strip metadata and trackers from URLs.
- **URLs Inside Text**: Finds one or more URLs inside a shared message, cleans each URL and preserves the surrounding text.
- **Redundancy Prevention**: Implements `EXTRA_EXCLUDE_COMPONENTS` to prevent the application from appearing in its own generated share menu, avoiding infinite processing loops.

## Technical Implementation

The application serves as a bridge between the system share intent and the final destination.

### Sanitization Flow

1. Receive `ACTION_SEND` intent.
2. Initialize `UrlCleaner` with application context.
3. Extract URLs from the shared text.
4. Clean each URL with UrlCleanerEngine.
5. Rebuild the message with cleaned URLs and the original surrounding text.
6. Generate a new `ACTION_SEND` intent with sanitized data.
7. Launch system chooser excluding the `ShareActivity` component.

## Manual test checklist

- Share a bare Instagram/Facebook/Threads link.
- Share a message containing a link plus text.
- Share text containing two links.
- Share text with no link.
- Confirm ShareCleaner does not appear in its own chooser.

## Dependencies

- **UrlCleanerEngine**: temporary PR #1 commit `b096978c7998a33a2f3dca08df17634b28c220b1` via JitPack for pre-release testing. Change to `v1.2.0` after the engine release is tagged.

## License

This project is licensed under the MIT License.
