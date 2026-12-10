# Mark Seif - portfolio

My personal site: one page on who I am, where I have worked, what I work with, and the projects I keep public.

Built with Kotlin and [Kobweb](https://github.com/varabyte/kobweb), a Compose HTML framework, and shipped as a static site.

## Run it

```bash
./gradlew kobwebStart     # dev server with live reload
./gradlew kobwebExport    # static site into .kobweb/site
```

## Where things live

| Path | What it is |
| --- | --- |
| `site/src/jsMain/kotlin/dev/markseif/portfolio/pages/Index.kt` | The page: which sections render, in order |
| `site/src/jsMain/kotlin/dev/markseif/portfolio/components/sections/` | One file per section: hero, about, work, skills, projects |
| `site/src/jsMain/kotlin/dev/markseif/portfolio/utils/Helper.kt` | All the content: roles, bullets, skill groups, projects |
| `site/src/jsMain/kotlin/dev/markseif/portfolio/utils/Constants.kt` | Copy strings and links |
| `site/src/jsMain/resources/public/` | Images, favicon and the CV PDF |

To change what the site says, edit `Helper.kt` and `Constants.kt`. Nothing else needs to move.

## Credits

The visual design started from the open-source [Kotfolio](https://github.com/binayshaw7777/Kotfolio) template by
[binayshaw7777](https://github.com/binayshaw7777). I rebuilt it around my own content, sections and copy.
