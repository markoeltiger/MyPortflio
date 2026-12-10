package dev.markseif.portfolio.components.widgets

import androidx.compose.runtime.Composable
import dev.markseif.portfolio.components.model.WorkExperience
import dev.markseif.portfolio.components.styles.WorkExperienceItemOrgStyle
import dev.markseif.portfolio.components.styles.WorkExperienceItemRoleAndDurationStyle
import dev.markseif.portfolio.utils.Res
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.silk.components.style.toModifier
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px

@Composable
fun WorkExperienceBlock(
    modifier: Modifier = Modifier,
    workExperience: WorkExperience
) {
    val isLight = ColorMode.current == ColorMode.LIGHT
    val dim = if (isLight) Colors.Gray else Colors.DimGray
    val bright = if (isLight) Colors.Black else Colors.White

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxWidth().padding(leftRight = 0.5.cssRem)
            .fontFamily(Res.Fonts.DM_SANS).margin(leftRight = 0.5.cssRem).then(modifier)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.px,
                    style = LineStyle.Solid,
                    color = if (isLight) Colors.Gray else Colors.DimGray
                )
                .borderRadius(10.px)
                .margin(top = 1.5.cssRem)
                .padding(top = 26.px, bottom = 24.px, leftRight = 22.px),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        ) {
            SpanText(
                text = workExperience.role,
                modifier = WorkExperienceItemRoleAndDurationStyle.toModifier()
                    .fillMaxWidth()
                    .color(dim)
                    .fontWeight(FontWeight.Bold)
            )
            SpanText(
                text = workExperience.organization,
                modifier = WorkExperienceItemOrgStyle.toModifier()
                    .fillMaxWidth()
                    .color(bright)
                    .fontFamily(Res.Fonts.Space_Grotesk)
                    .fontWeight(FontWeight.Bold)
            )
            SpanText(
                text = if (workExperience.location.isBlank()) {
                    workExperience.duration
                } else {
                    workExperience.duration + " - " + workExperience.location
                },
                modifier = WorkExperienceItemRoleAndDurationStyle.toModifier()
                    .fillMaxWidth()
                    .color(dim)
                    .fontWeight(FontWeight.Bold)
            )

            if (workExperience.highlights.isNotEmpty()) {
                Column(Modifier.fillMaxWidth().margin(top = 14.px)) {
                    workExperience.highlights.forEach { highlight ->
                        Row(Modifier.fillMaxWidth().margin(top = 7.px)) {
                            SpanText(
                                text = "-",
                                modifier = Modifier.color(dim)
                                    .margin(right = 9.px)
                                    .fontWeight(FontWeight.Bold)
                            )
                            SpanText(
                                text = highlight,
                                modifier = Modifier.fontSize(0.88.cssRem)
                                    .lineHeight(1.35.cssRem)
                                    .color(dim)
                                    .fontFamily(Res.Fonts.DM_SANS)
                            )
                        }
                    }
                }
            }
        }

        SpanText(
            text = workExperience.sequenceNumber,
            modifier = Modifier.fontSize(2.4.cssRem)
                .color(bright)
                .margin(left = 1.cssRem)
                .align(Alignment.TopStart)
                .fontWeight(FontWeight.Bold)
                .fontFamily(Res.Fonts.Space_Grotesk)
        )
    }
}
