package dev.markseif.portfolio.components.sections

import androidx.compose.runtime.Composable
import dev.markseif.portfolio.components.model.Project
import dev.markseif.portfolio.components.styles.ProjectStyle
import dev.markseif.portfolio.components.styles.SectionDescriptionStyle
import dev.markseif.portfolio.components.widgets.AppearanceAwareImage
import dev.markseif.portfolio.components.widgets.SectionTitle
import dev.markseif.portfolio.utils.Constants
import dev.markseif.portfolio.utils.Res
import dev.markseif.portfolio.utils.getAllProjects
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.components.style.toModifier
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Div

@Composable
private fun ProjectCard(project: Project) {
    val ctx = rememberPageContext()
    val isLight = ColorMode.current == ColorMode.LIGHT
    val dim = if (isLight) Colors.Gray else Colors.DimGray
    val bright = if (isLight) Colors.Black else Colors.White

    Column(
        modifier = Modifier.fillMaxWidth()
            .padding(all = 6.px)
            .border(
                width = 1.px,
                style = LineStyle.Solid,
                color = if (isLight) Colors.Gray else Colors.DimGray
            )
            .borderRadius(10.px)
            .padding(all = 20.px)
            .cursor(Cursor.Pointer)
            .onClick { ctx.router.navigateTo(project.url) },
        horizontalAlignment = Alignment.Start
    ) {
        SpanText(
            text = project.title,
            modifier = Modifier.fontFamily(Res.Fonts.Space_Grotesk)
                .fontWeight(FontWeight.Bold)
                .fontSize(1.05.cssRem)
                .color(bright)
        )
        Div(
            Modifier.fillMaxWidth().margin(top = 10.px)
                .fontSize(0.86.cssRem)
                .lineHeight(1.4.cssRem)
                .color(dim)
                .fontFamily(Res.Fonts.DM_SANS)
                .toAttrs()
        ) {
            SpanText(text = project.blurb, modifier = Modifier)
        }
        Div(
            Modifier.fillMaxWidth().margin(top = 14.px)
                .fontSize(0.74.cssRem)
                .fontWeight(FontWeight.Bold)
                .color(dim)
                .fontFamily(Res.Fonts.DM_SANS)
                .toAttrs()
        ) {
            SpanText(text = project.stack, modifier = Modifier)
        }
    }
}

@Composable
fun Projects() {
    val isLight = ColorMode.current == ColorMode.LIGHT

    Column(
        modifier = ProjectStyle.toModifier().id("projects"),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        SectionTitle(Constants.PROJECT_TITLE)

        SpanText(
            text = Constants.PROJECT_SECTION_TEXT,
            modifier = SectionDescriptionStyle.toModifier()
                .textAlign(TextAlign.Center)
                .color(if (isLight) Colors.Gray else Colors.DimGray)
                .fontFamily(Res.Fonts.DM_SANS)
        )

        SimpleGrid(
            numColumns = numColumns(base = 1, sm = 2, md = 3),
            modifier = Modifier.fillMaxWidth().margin(top = 1.5.cssRem)
        ) {
            val allProjects = getAllProjects()

            repeat(allProjects.size) {
                ProjectCard(allProjects[it])
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().margin(top = 3.cssRem, bottom = 4.cssRem),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Link(
                path = Constants.PROJECT_REPOSITORIES_URL,
                text = Constants.MORE_ON_GITHUB,
                modifier = Modifier
                    .fontFamily(Res.Fonts.DM_SANS)
                    .color(if (isLight) Colors.Black else Colors.White)
                    .margin(right = 6.px)
            )
            AppearanceAwareImage(
                src = Res.Images.NAVIGATION_ARROW
            )
        }
    }
}
