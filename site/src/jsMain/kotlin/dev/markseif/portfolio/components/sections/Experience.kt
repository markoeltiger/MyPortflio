package dev.markseif.portfolio.components.sections

import androidx.compose.runtime.Composable
import dev.markseif.portfolio.components.styles.ExperienceStyle
import dev.markseif.portfolio.components.styles.SectionDescriptionStyle
import dev.markseif.portfolio.components.widgets.SectionTitle
import dev.markseif.portfolio.components.widgets.WorkExperienceBlock
import dev.markseif.portfolio.utils.Constants
import dev.markseif.portfolio.utils.Res
import dev.markseif.portfolio.utils.getAllWorkExperience
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.style.toModifier
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.Span

@Composable
fun Experience() {
    val isLight = ColorMode.current == ColorMode.LIGHT

    Column(
        modifier = ExperienceStyle.toModifier().id("experience"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        SectionTitle(Constants.EXPERIENCE_TITLE)

        Span(
            SectionDescriptionStyle.toModifier()
                .textAlign(TextAlign.Center)
                .fontFamily(Res.Fonts.DM_SANS)
                .color(if (isLight) Colors.Gray else Colors.DimGray)
                .toAttrs()
        ) {
            SpanText(text = Constants.EXPERIENCE_SECTION_TEXT)
            SpanText(
                text = Constants.FIVE_YEARS,
                modifier = Modifier.color(if (isLight) Colors.Black else Colors.White)
            )
            SpanText(text = Constants.OF_SHIPPING)
        }

        SimpleGrid(
            numColumns = numColumns(base = 1, md = 2),
            modifier = Modifier.fillMaxWidth().margin(topBottom = 2.cssRem)
        ) {
            val workExperiences = getAllWorkExperience()

            repeat(workExperiences.size) {
                WorkExperienceBlock(workExperience = workExperiences[it])
            }
        }
    }
}
