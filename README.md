\# Smart Campus Room Booking System



Individual project for \*\*Agile Software Design 3\*\* – Li Shijin (A00334832)



A console-based Java application that lets students log in, search for free rooms, book a room without double booking, view their booking history and cancel bookings.



\- \*\*Jira project:\*\* LSJABC – Develop a smart campus room booking system

\- \*\*Exercises repository (Week 6 JUnit, Week 7 TDD):\*\* https://github.com/Lishijin-1006/AgileSD3-Exercises



\## 1. Problem and users

Students find it hard to know which campus rooms are free. Without a booking system, two people can book the same room at the same time.

The main users are \*\*students\*\*. Admin features are planned as future work.



\## 2. Implemented features (MVP)

| Jira | User story | Status |

|---|---|---|

| LSJABC-8 | User login | Done |

| LSJABC-9 | Search rooms by date and time | Done |

| LSJABC-10 | Create a booking | Done |

| LSJABC-11 | Prevent double booking | Done |

| LSJABC-12 | Cancel a booking | Done |

| LSJABC-13 | View booking history | Done |

| LSJABC-52 | Bug: invalid time reported as "room already booked" | Fixed |



\## 3. How to run

1\. Import the project into Eclipse (Java 17 or newer, JUnit 5).

2\. Run `src/ie/tus/roombooking/Main.java` as a Java Application.

3\. Log in with a sample user: `student1` / `pass123` or `student2` / `hello456`.

4\. Sample rooms: J1007 (capacity 30), J1010 (capacity 12), Library Study Room 1 (capacity 6).

&#x20;  Some sample bookings exist on 2026-10-23 so that search results can be tested.



\## 4. Design

| Class | Responsibility |

|---|---|

| `User`, `Room`, `TimeSlot`, `Booking` | Data classes |

| `UserService` | Login check |

| `RoomService` | Sample rooms and room search |

| `BookingService` | Create, cancel and list bookings; booking rules |

| `Main` | Console menu and input validation |



Data and business rules are kept separate from the console menu, so the rules can be unit tested without user input.



\## 5. Testing

\- \*\*34 JUnit 5 tests\*\*, all passing (`test` folder: right-click → Run As → JUnit Test).

\- Each acceptance criterion has at least one test, for example:

&#x20; - `sameRoomSameTimeIsRejected`, `sameRoomOverlappingTimeIsRejected`, `sameRoomBackToBackSucceeds`, `differentRoomSameTimeSucceeds` (LSJABC-11)

&#x20; - `cancelledRoomIsAvailableAgain` (LSJABC-12), `bookingHistoryIsSortedByDateAndTime` (LSJABC-13)

\- Boundary cases are tested, e.g. back-to-back bookings (9–11 and 11–13 do not overlap) and zero-length bookings.

\- Acceptance criteria were also checked manually; results are recorded as comments on each Jira story.



\### TDD (Red – Green – Refactor)

LSJABC-11, 12 and 13 were developed test-first: the tests were written and failed (red), then the code was written to make them pass (green).



\### Defect fix and refactoring (LSJABC-52)

\- \*\*Red:\*\* `invalidTimeIsReportedEvenWhenRoomIsBooked` failed – an invalid time was rejected with the wrong reason.

\- \*\*Green:\*\* `createBooking` now checks that the time is valid before checking availability.

\- \*\*Refactor:\*\* extracted `belongsTo()` to remove duplicated code in `BookingService`.

\- \*\*Regression:\*\* all 34 tests were run after every change.



\### Definition of Done

A story is Done when the code is implemented, the acceptance criteria are met, the related JUnit tests and the full test suite pass, the code is committed and pushed to GitHub, and Jira is updated.



\## 6. Agile process

| Sprint | Dates | Completed |

|---|---|---|

| Sprint 1 | 28 Sep – 12 Oct | LSJABC-8, LSJABC-9 (3 planned stories moved to Sprint 2) |

| Sprint 2 | 5 Nov – 12 Nov | LSJABC-10, LSJABC-11 |

| Sprint 3 | 12 Nov – 19 Nov | LSJABC-12, LSJABC-13 |



\- Sprint 1 was over-planned. In later sprints I planned fewer stories and completed all of them.

\- Sprint 2 burndown: the sprint was started before planning was finished, so the chart shows scope changes on the first day, and the line stays flat because a story was marked Done late. Lesson: finish planning before starting a sprint, split stories smaller and update Jira as soon as work is done.



\## 7. Known limitations

\- Data is stored in memory only; bookings are lost when the program closes.

\- Bookings use whole hours only (e.g. 9–11).

\- Users and rooms are hard-coded sample data; passwords are stored as plain text.

\- Console interface only; there is only one user role.



\## 8. Deferred work (still in the Jira backlog)

| Jira | Story | Reason |

|---|---|---|

| LSJABC-14 | Booking confirmation | Should have; the core booking flow works without it |

| LSJABC-15 | Admin role | Could have; students are the main users |

| LSJABC-16 | Manage rooms | Could have; depends on LSJABC-15 |

| LSJABC-17 | Filter by capacity and facilities | Could have; basic time search already meets the need |



\## 9. Reflection

\- Small steps with a test and a commit for each step made problems easy to find and fix.

\- Writing tests first helped me find a real defect (LSJABC-52) and refactor safely.

\- Code that compiles is not necessarily correct; JUnit tests and acceptance criteria checks are needed to verify behaviour.

\- With more time I would add the deferred stories, save data to a file or database, and add a continuous integration pipeline to run the tests automatically.

