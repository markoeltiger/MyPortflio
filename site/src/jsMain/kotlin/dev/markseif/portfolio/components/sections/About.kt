package dev.markseif.portfolio.components.sections

import androidx.compose.runtime.Composable
import dev.markseif.portfolio.components.styles.AboutStyle
import dev.markseif.portfolio.components.widgets.SectionTitle
import dev.markseif.portfolio.utils.Constants
import dev.markseif.portfolio.utils.Res
import dev.markseif.portfolio.utils.getAboutParagraphs
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.style.toModifier
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.dom.Div

@Composable
fun About() {
    val isLight = ColorMode.current == ColorMode.LIGHT

    Column(
        modifier = AboutStyle.toModifier().id("about"),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        SectionTitle(Constants.ABOUT_ME_TITLE)

        Column(Modifier.fillMaxWidth().margin(top = 1.cssRem)) {
            getAboutParagraphs().forEach { paragraph ->
                Div(
                    Modifier.fillMaxWidth().margin(bottom = 1.1.cssRem).toAttrs()
                ) {
                    SpanText(
                        text = paragraph,
                        modifier = Modifier.fontSize(1.02.cssRem)
                            .lineHeight(1.75.cssRem)
                            .color(if (isLight) Colors.Gray else Colors.DimGray)
                            .fontFamily(Res.Fonts.DM_SANS)
                    )
                }
            }
        }
    }
}
