# Permission component

`component-permission` asks the user for a runtime permission. If Android says the user should read an explanation first, it shows a dialog. The dialog can open the app settings.

## Set up

1. Add the dependency. See the [root README](../../README.md#add-the-dependency).

```kotlin
implementation("com.raxdenstudios:component-permission")
```

2. Register the DI library in your app, next to the platform libraries:

```kotlin
import com.raxdenstudios.component.permission.di.RequestPermissionComponentDILibrary

private val componentLibraries: List<DILibrary>
    get() = listOf(RequestPermissionComponentDILibrary())
```

It adds the `RequestPermissionComponentViewModel`, its mapper and its delegates to Koin. It has no data modules.

3. Your app must also provide the `platform-core`, `platform-ui` and `platform-device` libraries. The ViewModel uses `RequestPermissionUseCase` from `platform-device`.

## Use it

Create the component in a composable and call it. It asks for the permission when its lifecycle reaches `ON_CREATE`.

```kotlin
RequestPermissionComponent(
    screenState = screenState,
    arguments = RequestPermissionComponent.Arguments(Permission.AccessFineLocation),
    onUIEvent = { event ->
        when (event) {
            is RequestPermissionComponentUIEvent.Granted -> onGranted()
            is RequestPermissionComponentUIEvent.Denied -> onDenied()
            RequestPermissionComponentUIEvent.NavigateToSettings -> Unit
        }
    },
    viewModel = koinViewModel(),
).invoke()
```

`Permission` comes from `com.raxdenstudios.commons.permissions.model`. `screenState` comes from `platform-ui`.

## Main classes

| Class | Role |
|---|---|
| `RequestPermissionComponent` | The component. Takes `Arguments(permission)` and an `onUIEvent` callback. |
| `RequestPermissionComponentViewModel` | Requests the permission and decides which event to send. |
| `RequestPermissionComponentUIEvent` | `Granted(permission)`, `Denied(permission)` and `NavigateToSettings`. |
| `RequestPermissionComponentAction` | `OnPermissionRequested`, `OnRationaleAccepted`, `OnRationaleDismissed`. |
| `RequestPermissionComponentMapper` | Chooses the dialog texts for each permission. |

## How it works

- The request runs only on Android 13 (API 33) or newer. On older versions nothing happens.
- Granted or denied: the component sends an event and shows nothing.
- Rationale needed: the component shows a dialog. The accept button sends `NavigateToSettings`. The component then opens the app settings.

## Customise

The mapper picks one of three text sets:

| Permission | Texts |
|---|---|
| `AccessCoarseLocation`, `AccessFineLocation` | `component_permission_location_*` |
| `PostNotifications` | `component_permission_notifications_*` |
| All others | `component_permission_generic_*` |

Each set has `_title`, `_description`, `_accept` and `_denied`. To change a text, define a string with the same name in your app. Your app resources replace the library ones. The library ships these languages: ca, de, en, es, fr, it, pt, ru.

## See also

- [Root README](../../README.md)
- [Rating component](../rating/README.md)
