# CampusLife — COMPX202/Y05853 Assignment One

Android application that presents the four student service areas of the
University of Waikato (Facilities, Events, Clubs and Support) on a responsive
main screen and shows the detail of the selected area on a second screen.

## Project facts

| Item | Value |
| --- | --- |
| Application name | CampusLife |
| Launcher activity | `AssignmentOne` |
| Package / application id | `nz.ac.waikato.campuslife` |
| Language | Java |
| Minimum API | 24 (Android 7.0 Nougat) |
| Compile / target API | 34 |
| Android Gradle Plugin | 8.5.2 (Gradle 8.7, JDK 17) |

## Structure

```
app/src/main/
├── AndroidManifest.xml              two activities, launcher entry point
├── java/nz/ac/waikato/campuslife/
│   ├── AssignmentOne.java           banner + four tiles, click handling, Intent
│   └── DetailActivity.java          reads the topic index, populates the UI
└── res/
    ├── layout/activity_main.xml     portrait: banner + 2 x 2 tile grid
    ├── layout-land/activity_main.xml landscape: banner + single tile row
    ├── layout/activity_detail.xml   banner header + scrollable content card
    ├── drawable/btn_topic_selector.xml  green / light green pressed states
    ├── drawable/bg_detail_card.xml  white rounded card with outline
    ├── drawable-nodpi/              banner and topic icons (supplied assets)
    ├── mipmap-*/                    launcher icon in five densities
    └── values/                      colors, dimens, strings, themes, arrays
```

## Implementation notes

- Every dimension in the layouts comes from `match_parent`, `wrap_content`,
  `layout_weight` or a value in `dimens.xml`; the only literal size is the
  mandated `40sp` banner title.
- Portrait and landscape layouts share the same view ids, so a single
  `onTopicClick(View)` handler declared with `android:onClick` in both files
  covers the four ImageButtons.
- Each tile is a vertical `LinearLayout` with `addStatesFromChildren="true"`,
  which lets the pressed state of the ImageButton drive the colour of the whole
  tile through `btn_topic_selector`.
- The topic index passed in the Intent is used to index the three arrays in
  `arrays.xml` directly; no `if` statement or `switch` case selects content.
- The topic icon is resolved from the name stored in `string_array_images`
  with `Resources.getIdentifier(..., "drawable", ...)`.
