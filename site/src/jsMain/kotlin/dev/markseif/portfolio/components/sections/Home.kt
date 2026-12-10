package dev.markseif.portfolio.components.sections

import androidx.compose.runtime.Composable
import dev.markseif.portfolio.SubheadlineTextStyle
import dev.markseif.portfolio.components.styles.ButtonStyle
import dev.markseif.portfolio.components.styles.HelloImStyle
import dev.markseif.portfolio.components.styles.HeroContainerKeyFrames
import dev.markseif.portfolio.components.styles.HeroSectionStyle
import dev.markseif.portfolio.components.styles.UserNameStyle
import dev.markseif.portfolio.components.styles.UsersMessageStyle
import dev.markseif.portfolio.utils.Constants
import dev.markseif.portfolio.utils.CustomColorSchemes
import dev.markseif.portfolio.utils.Res
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.core.rememberPageContext
import com.varabyte.kobweb.silk.components.animation.toAnimation
import com.varabyte.kobweb.silk.components.forms.Button
import com.varabyte.kobweb.silk.components.forms.ButtonSize
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.style.toAttrs
import com.varabyte.kobweb.silk.components.style.toModifier
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import org.jetbrains.compose.web.css.AnimationTimingFunction
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.s
import org.jetbrains.compose.web.dom.Div

@Composable
private fun ProofPoint(value: String, label: String) {
    val isLight = ColorMode.current == ColorMode.LIGHT
    Column(Modifier.padding(topBottom = 6.px).padding(right = 12.px)) {
        SpanText(
            text = value,
            modifier = Modifier.fontFamily(Res.Fonts.Space_Grotesk)
                .fontWeight(FontWeight.Bold)
                .fontSize(1.35.cssRem)
                .color(if (isLight) Colors.Black else Colors.White)
        )
        SpanText(
            text = label,
            modifier = Modifier.fontFamily(Res.Fonts.DM_SANS)
                .fontSize(0.78.cssRem)
                .color(if (isLight) Colors.Gray else Colors.DimGray)
        )
    }
}

@Composable
fun Home() {
    val ctx = rememberPageContext()
    val isLight = ColorMode.current == ColorMode.LIGHT

    Box(
        modifier = HeroSectionStyle.toModifier().animation(
            HeroContainerKeyFrames.toAnimation(
                duration = 1.s,
                timingFunction = AnimationTimingFunction.EaseInOut
            )
        ),
        contentAlignment = Alignment.CenterStart
    ) {
        Column(
            horizontalAlignment = Alignment.Start
        ) {
            SpanText(
                text = Constants.HELLO_IM,
                modifier = HelloImStyle.toModifier()
                    .color(if (isLight) Colors.Gray else Colors.DimGray)
                    .fontWeight(FontWeight.Bold)
            )
            SpanText(
                text = Constants.MARK_SAIF,
                modifier = UserNameStyle.toModifier()
                    .color(if (isLight) Colors.Black else Colors.White)
                    .fontWeight(FontWeight.Bold)
            )

            Div(
                SubheadlineTextStyle.toModifier().margin(top = 20.px).toAttrs()
            ) {
                SpanText(
                    text = Constants.AND_NICE_TO_MEET_YOU,
                    modifier = UsersMessageStyle.toModifier()
                        .color(if (isLight) Colors.Gray else Colors.DimGray)
                        .fontFamily(Res.Fonts.DM_SANS)
                )
            }

            Row(
                modifier = Modifier.margin(top = 40.px),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { ctx.router.navigateTo(Constants.RESUME_URL) },
                    colorScheme = CustomColorSchemes.BlackAndWhite,
                    size = ButtonSize.MD,
                    modifier = ButtonStyle.toModifier().margin(right = 14.px)
                ) {
                    SpanText(
                        text = Constants.RESUME,
                        modifier = Modifier.fontFamily(Res.Fonts.Tauri)
                    )
                }
                Button(
                    onClick = { ctx.router.navigateTo(Constants.MAIL_TO) },
                    colorScheme = CustomColorSchemes.BlackAndWhite,
                    size = ButtonSize.MD,
                    modifier = ButtonStyle.toModifier()
                ) {
                    SpanText(
                        text = Constants.EMAIL_ME,
                        modifier = Modifier.fontFamily(Res.Fonts.DM_SANS)
                    )
                }
            }

            SimpleGrid(
                numColumns = numColumns(base = 2, sm = 4),
                modifier = Modifier.fillMaxWidth().margin(top = 48.px)
            ) {
                ProofPoint("10M+", "installs on Orange Cash")
                ProofPoint("30%", "faster after re-architecture")
                ProofPoint("GSoC 2026", "Kotlin Foundation")
                ProofPoint("5+ years", "shipping production Android")
            }
        }
    }
}
