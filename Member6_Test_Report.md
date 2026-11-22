 Member 6 – Testing & Bug Report

 1. Introduction
This report documents the testing carried out on the Settings module of the Tenant Management System. The testing focused on bill categories, category validation, reminder settings, data persistence, and unit testing.

 2. Testing Objectives
- Verify that users can add new bill categories.
- Ensure blank categories are rejected.
- Ensure duplicate categories are rejected.
- Verify duplicate checking is case-insensitive.
- Confirm settings and categories persist after restarting the application.
- Verify the CategoryValidator class using unit tests.

 3. Manual Testing

| Test Case | Expected Result | Status |
|---|---|---|
| Add a valid category | Category added successfully | PASS |
| Add a blank category | Error message displayed | PASS |
| Add a duplicate category | Duplicate rejected | PASS |
| Add duplicate with different capitalization | Duplicate rejected | PASS |
| Save reminder settings | Settings saved successfully | PASS |
| Restart application | Categories remain saved | PASS |
| Reopen Settings | Reminder selection remains saved | PASS |

 4. Unit Testing

Unit tests were implemented for the `CategoryValidator` class.

The following tests were conducted:

1. `validCategoryIsAccepted`
2. `blankCategoryIsRejected`
3. `duplicateCategoryIsRejected`
4. `duplicateCategoryIsCaseInsensitive`
5. `whitespaceCategoryIsRejected`

The unit tests were executed using Android Studio Gradle testing tools.

Result: BUILD SUCCESSFUL**

 5. Bugs and Validation Issues Addressed

| Issue | Solution |
|---|---|
| Empty category input | Validation added |
| Duplicate category names | Duplicate checking implemented |
| Duplicate categories with different capitalization | Case-insensitive comparison implemented |
| Categories disappearing after restart | SharedPreferences persistence implemented |
| Reminder settings not retained | Selected reminder stored in SharedPreferences |

 6. Conclusion

The Settings module was implemented and tested successfully. Manual testing confirmed that category management and reminder settings function as expected. Automated unit tests for category validation were executed successfully.

The module meets the intended requirements for Member 6's contribution to the group project.
