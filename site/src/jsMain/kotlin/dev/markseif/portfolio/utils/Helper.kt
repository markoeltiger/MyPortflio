package dev.markseif.portfolio.utils

import dev.markseif.portfolio.components.model.Project
import dev.markseif.portfolio.components.model.SkillGroup
import dev.markseif.portfolio.components.model.WorkExperience

fun getAboutParagraphs() = listOf(
    "I'm a software engineer in Gyor, Hungary. Most of what I've built lives on Android, and a lot of it handles other people's money.",
    "At Orange I worked on Orange Cash, a regulated wallet with more than ten million installs, and My Orange, a telecom app used by millions. That work set the standard I hold myself to now: money software has no room for guesses. So I lean on automated tests, CI, and production data, and I decide what to fix from evidence rather than opinion.",
    "Outside work I contribute to open source. I was a Google Summer of Code 2026 contributor with the Kotlin Foundation, building a data pipeline and dashboard that maps where Kotlin is actually taught, and I've contributed to Detekt. Right now I'm building Pagewise, a Kotlin Multiplatform reading workspace.",
    "I'm finishing an MSc in Computer Science Engineering at Szechenyi Istvan University on a Stipendium Hungaricum scholarship. I'm open to Android and fintech roles across Europe."
)

fun getAllWorkExperience() = listOf(
    WorkExperience(
        sequenceNumber = "01",
        role = "Senior Android Developer",
        organization = "Orange Egypt",
        duration = "Dec 2023 - Oct 2026",
        location = "Cairo, Egypt",
        highlights = listOf(
            "Owned Orange Cash features end to end, from requirements and architecture to release, inside an Agile squad.",
            "Migrated legacy code to Kotlin, MVI and Clean Architecture, improving app performance by 30%.",
            "Integrated 6+ third-party systems, including payment providers and eKYC, and built secure transaction and authentication flows.",
            "Built automated test suites in GitHub Actions and used BigQuery with Crashlytics to decide what to fix next.",
            "Led code reviews and mentored junior developers on shared patterns."
        )
    ),
    WorkExperience(
        sequenceNumber = "02",
        role = "Android Engineer",
        organization = "TryCar",
        duration = "May 2023 - Dec 2023",
        location = "Cairo, Egypt",
        highlights = listOf(
            "Debugged and stabilized a production app, diagnosing defects and verifying every fix.",
            "Integrated REST APIs with the backend team, validating request and response contracts.",
            "Reviewed code to protect quality, scalability and maintainability."
        )
    ),
    WorkExperience(
        sequenceNumber = "03",
        role = "Android Developer",
        organization = "HMASERV",
        duration = "Sep 2022 - May 2023",
        location = "Alexandria, Egypt",
        highlights = listOf(
            "Built apps across TV and mobile, including ExoPlayer playback with adaptive streaming and DRM.",
            "Documented API contracts with the backend team so integrations landed right the first time.",
            "Refactored for maintainability and cleaner architecture."
        )
    ),
    WorkExperience(
        sequenceNumber = "04",
        role = "Mobile Engineer",
        organization = "Task",
        duration = "Nov 2020 - Apr 2022",
        location = "Cairo, Egypt",
        highlights = listOf(
            "Owned the full lifecycle for Android apps and games: prototype, build, store release and post-launch iteration.",
            "Let user feedback and analytics, not assumptions, set the next release."
        )
    ),
    WorkExperience(
        sequenceNumber = "05",
        role = "Mobile Engineer, freelance",
        organization = "International clients",
        duration = "Feb 2018 - Sep 2020",
        location = "Remote",
        highlights = listOf(
            "Delivered custom apps for clients across several countries, gathering requirements directly.",
            "Owned delivery from concept through deployment, and fixed production bugs on live apps."
        )
    )
)

fun getAllSkillGroups() = listOf(
    SkillGroup("Languages", "Kotlin, Java, Python, JavaScript, SQL"),
    SkillGroup("Android", "Jetpack Compose, Coroutines and Flow, MVVM, MVI, Hilt, Retrofit, Room, RxJava2, ExoPlayer, Android TV"),
    SkillGroup("Money and security", "Payment and wallet flows, eKYC, secure storage, encrypted transport, OWASP-aware development"),
    SkillGroup("Data", "BigQuery, SQL, MySQL, MongoDB, Firebase (Crashlytics, Performance, Analytics)"),
    SkillGroup("Testing and delivery", "JUnit, Mockito, Espresso, UIAutomator, Detekt, GitHub Actions, CI/CD, Gradle, Docker"),
    SkillGroup("Also", "Kotlin Multiplatform, Compose Multiplatform, React, localization")
)

fun getAllProjects() = listOf(
    Project(
        title = "Pagewise",
        blurb = "A cross-platform reading and knowledge workspace in Kotlin Multiplatform: Android, desktop and web from one codebase. Early development, with the design docs, ADRs and test plan written before the code.",
        stack = "Kotlin Multiplatform - Compose Multiplatform - Clean Architecture",
        url = "https://github.com/markoeltiger/pagewise"
    ),
    Project(
        title = "Kotlin Education Landscape",
        blurb = "Google Summer of Code 2026 with the Kotlin Foundation. An automated pipeline that finds where Kotlin is taught across university sites, MOOCs and GitHub, then unifies it into one queryable dataset with a dashboard.",
        stack = "Python - JavaScript - data pipeline",
        url = "https://github.com/markoeltiger/kotlin-education-landscape"
    ),
    Project(
        title = "Mahlola",
        blurb = "An Android app for open buy-now-pay-later, built to make credit terms legible before someone commits to them.",
        stack = "Kotlin - Android",
        url = "https://github.com/markoeltiger/mahlola-android"
    ),
    Project(
        title = "Nabta Smart Farm",
        blurb = "My graduation project, graded A+. An IoT system for remote irrigation and sensor control, with crop disease detection running on the device instead of the cloud.",
        stack = "RxJava2 - Dagger2 - Room - Retrofit - TensorFlow Lite",
        url = "https://github.com/markoeltiger/nabtawheatobjectdetection"
    ),
    Project(
        title = "Stoks",
        blurb = "Live market data for stocks, gold and currency prices, scraped and kept current without blocking the UI.",
        stack = "Kotlin - Coroutines - Jsoup",
        url = "https://github.com/markoeltiger/Stoks."
    ),
    Project(
        title = "Waqud",
        blurb = "Fuel management for car fleets: drivers log a fill-up by scanning a QR code, and the OCR reads the pump receipt so nobody types numbers in by hand.",
        stack = "Java - Kotlin - CameraX - Retrofit",
        url = "https://github.com/markoeltiger/Waqud"
    )
)
