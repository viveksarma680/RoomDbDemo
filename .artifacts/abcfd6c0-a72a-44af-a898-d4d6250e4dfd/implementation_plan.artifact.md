# Connect Room Database to UI (without ViewModel)

This plan connects the existing Room database directly to the `StudentScreen` composable. While using a `ViewModel` is the recommended best practice, this approach demonstrates how to interact with the database using `rememberCoroutineScope` and `collectAsState`.

## Proposed Changes

### [app]

#### [MODIFY] [StudentScreen.kt](file:///Users/vivek/AndroidStudioProjects/RoomDbDemo2/app/src/main/java/com/example/roomdbdemo/StudentScreen.kt)
- Update `StudentScreen` to accept `StudentDao` as a parameter.
- Use `rememberCoroutineScope` to handle asynchronous database insertions.
- Observe the student list from the database using `dao.getAllStudents().collectAsState(initial = emptyList())`.
- Add a `LazyColumn` to display the list of students retrieved from the database.

#### [MODIFY] [MainActivity.kt](file:///Users/vivek/AndroidStudioProjects/RoomDbDemo2/app/src/main/java/com/example/roomdbdemo/MainActivity.kt)
- Initialize the `AppDatabase` and retrieve the `StudentDao`.
- Pass the `StudentDao` instance to the `StudentScreen` composable.

## Verification Plan

### Automated Tests
- Build and run the app to ensure no compilation errors.

### Manual Verification
1. Open the app on a device or emulator.
2. Enter a name in the text field and click "SUBMIT".
3. Verify that the name appears in the list below the input field.
4. Restart the app and verify that the data persists.
