package dev.markseif.portfolio.components.sections

import androidx.compose.runtime.Composable
import dev.markseif.portfolio.components.model.SkillGroup
import dev.markseif.portfolio.components.styles.ExperienceStyle
import dev.markseif.portfolio.components.styles.SectionDescriptionStyle
import dev.markseif.portfolio.components.widgets.SectionTitle
import dev.markseif.portfolio.utils.Constants
import dev.markseif.portfolio.utils.Res
import dev.markseif.portfolio.utils.getAllSkillGroups
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.style.toModifier
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Div

@Composable
private fun TechLogo(src: String) {
    Box(
        modifier = Modifier.padding(all = 10.px),
        contentAlignment = Alignment.Center
    ) {
        Image(
            src = src,
            modifier = Modifier.size(38.px)
        )
    }
}

@Composable
private fun SkillGroupCard(group: SkillGroup) {
    val isLight = ColorMode.current == ColorMode.LIGHT
    val dim = if (isLight) Colors.Gray else Colors.DimGray
    val bright = if (isLight) Colors.Black else Colors.White

    Column(
        modifier = Modifier.fillMaxWidth()
            .border(
                width = 1.px,
                style = LineStyle.Solid,
                color = if (isLight) Colors.Gray else Colors.DimGray
            )
            .borderRadius(10.px)
            .padding(all = 18.px)
            .margin(all = 8.px),
        horizontalAlignment = Alignment.Start
    ) {
        SpanText(
            text = group.title,
            modifier = Modifier.fontFamily(Res.Fonts.Space_Grotesk)
                .fontWeight(FontWeight.Bold)
                .fontSize(0.98.cssRem)
                .color(bright)
        )
        Div(
            Modifier.fillMaxWidth().margin(top = 8.px)
                .fontSize(0.86.cssRem)
                .lineHeight(1.4.cssRem)
                .color(dim)
                .fontFamily(Res.Fonts.DM_SANS)
                .toAttrs()
        ) {
            SpanText(text = group.items, modifier = Modifier)
        }
    }
}

@Composable
fun SkillsAndTools() {
    val isLight = ColorMode.current == ColorMode.LIGHT

    Column(
        modifier = ExperienceStyle.toModifier().id("skills_and_tools"),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        SectionTitle(Constants.SKILLS_AND_TOOLS_TITLE)

        SpanText(
            text = Constants.SKILLS_SECTION_TEXT,
            modifier = SectionDescriptionStyle.toModifier()
                .textAlign(TextAlign.Center)
                .color(if (isLight) Colors.Gray else Colors.DimGray)
                .fontFamily(Res.Fonts.DM_SANS)
        )

        SimpleGrid(
            modifier = Modifier.fillMaxWidth().margin(top = 1.5.cssRem),
            numColumns = numColumns(base = 4, sm = 8)
        ) {
            TechLogo(Res.Images.KOTLIN_LOGO)
            TechLogo(Res.Images.JAVA_LOGO)
            TechLogo(Res.Images.ANDROID_LOGO)
            TechLogo(Res.Images.FIREBASE_LOGO)
            TechLogo(Res.Images.MONGODB_LOGO)
            TechLogo(Res.Images.GIT_LOGO)
            TechLogo(Res.Images.INTELLIJ_LOGO)
            TechLogo(Res.Images.POSTMAN_LOGO)
        }

        SimpleGrid(
            modifier = Modifier.fillMaxWidth().margin(top = 2.cssRem),
            numColumns = numColumns(base = 1, md = 2)
        ) {
            val skillGroups = getAllSkillGroups()

            repeat(skillGroups.size) {
                SkillGroupCard(skillGroups[it])
            }
        }
    }
}
