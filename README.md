# UpdateKit

UpdateKit is a lightweight Android library that simplifies the process of checking for app updates and displaying an update dialog to users. It supports both optional and forced updates.

## Features

- ✅ Easy integration with just a few lines of code.
- ✅ Support for Optional and Forced updates.
- ✅ Customizable API URL.
- ✅ Built-in update dialog with release notes.
- ✅ Version comparison logic included.

## Preview

![Update Dialog](screenshots/update.png)

## Installation

Add the `updatekit` module to your project and include it in your `app/build.gradle.kts`:

```kotlin
dependencies {
    implementation(project(":updatekit"))
}
```

## Usage

### Simple Check
The simplest way to check for an update using default settings:

```kotlin
UpdateKit.check(this)
```

### Advanced Usage with Builder
Use the builder to specify an API URL or force an update manually:

```kotlin
UpdateKit.builder(this)
    .apiUrl("https://your-api.com/update-info")
    .forceUpdate(false)
    .check()
```

## Update Information Model

The library expects (or will expect in future versions) an update info structure similar to this:

| Field | Type | Description |
|---|---|---|
| `latestVersion` | String | The most recent version available (e.g., "2.0.0"). |
| `minimumVersion` | String | The minimum version required to avoid a forced update (e.g., "1.5.0"). |
| `forceUpdate` | Boolean | Manually trigger a forced update. |
| `playStoreUrl` | String | The link to your app on the Play Store. |
| `releaseNotes` | List<String> | A list of changes in the new version. |

## How it Works

1. **Version Detection**: The library automatically detects the current app version.
2. **Comparison**: It compares the current version with `latestVersion` and `minimumVersion`.
3. **Status Determination**:
   - `UP_TO_DATE`: Current version >= latest version.
   - `FORCE_UPDATE`: Current version < minimum version.
   - `OPTIONAL_UPDATE`: Current version < latest version but >= minimum version.
4. **UI**: Displays a dialog if an update is available, preventing the user from dismissing it if it's a forced update.

## License

```text
Copyright 2024 Zulfiqar Ahmad

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
