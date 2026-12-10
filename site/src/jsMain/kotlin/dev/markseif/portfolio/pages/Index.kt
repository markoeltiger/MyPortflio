package dev.markseif.portfolio.pages

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.core.Page
import dev.markseif.portfolio.components.layouts.PageLayout
import dev.markseif.portfolio.components.sections.About
import dev.markseif.portfolio.components.sections.Experience
import dev.markseif.portfolio.components.sections.Home
import dev.markseif.portfolio.components.sections.Projects
import dev.markseif.portfolio.components.sections.SkillsAndTools
import dev.markseif.portfolio.utils.Res
import com.varabyte.kobweb.compose.foundation.layout.*

@Page
@Composable
fun HomePage() {
    PageLayout("Home") {
        Row(
            Modifier.fillMaxWidth().fontFamily(Res.Fonts.Space_Grotesk).id("home")
        ) {
            Box {

                Column {

                    Home()

                    About()

                    Experience()

                    SkillsAndTools()

                    Projects()
                }
            }
        }
    }
}
