# Rating component

`component-rating` shows a bottom sheet that asks the user to rate the app. It decides by itself when to show the sheet, and it stores the result on the device.

## Set up

1. Add the dependency. See the [root README](../../README.md#add-the-dependency).

```kotlin
implementation("com.raxdenstudios:component-rating")
```

2. Register the DI library in your app:

```kotlin
import com.raxdenstudios.component.rating.di.RatingComponentDILibrary

private val componentLibraries: List<DILibrary>
    get() = listOf(RatingComponentDILibrary())
```

It adds a data module (data source, repository, use cases) and a UI module (ViewModel and delegates).

3. Your app must also provide the `platform-core` and `platform-ui` libraries. The component reads `Json`, `SharedPreferences` and `IntentFactory` from Koin.

## Use it

Create the component in a composable and call it. The ViewModel checks the rules when it starts. If they match, the sheet appears.

```kotlin
RatingComponent(
    screenState = screenState,
    viewModel = koinViewModel(),
).invoke()
```

`screenState` comes from `platform-ui`. A five-star rating opens the Play Store page of the app.

## When does the sheet show?

`ShouldShowRatingDialogUseCase` shows it only if all of these are true:

- The user has not rated yet.
- At least 3 days passed since the first install.
- The user dismissed it fewer than 3 times.
- At least 7 days passed since the last dismiss (if there was one).

## Main classes

| Class | Role |
|---|---|
| `RatingComponent` | The bottom sheet with five stars. |
| `RatingComponentViewModel` | Checks the rules, saves rate or dismiss, sends events. |
| `RatingComponentAction` | `RateApp(value)` and `DismissRating`. |
| `RatingComponentUIEvent` | `OpenPlayStore`. |
| `RatingData` | Saved state: first install time, `hasRated`, `dismissCount`, `lastDismissTimeMs`. |
| `UpdateRatingStateUseCase` | `markAsRated()` and `markAsDismissed()`. |

`RatingLocalDataSource` stores `RatingData` as JSON in `SharedPreferences` under the key `ratingState`.

## Customise

- The texts are `rating_dialog_title`, `rating_dialog_message` and `rating_dialog_later`. Define a string with the same name in your app to replace one.
- The library ships these languages: ca, de, en, es, fr, it, pt, ru.
- The limits (3 days, 7 days, 3 dismisses) are constants in `ShouldShowRatingDialogUseCaseImpl`. They are not configurable.
- The string `rating_dialog_rate` exists, but the sheet does not use it.

## See also

- [Root README](../../README.md)
- [Permission component](../permission/README.md)
