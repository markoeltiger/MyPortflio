package dev.markseif.portfolio.components.styles

import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.minHeight
import com.varabyte.kobweb.compose.ui.modifiers.padding
import com.varabyte.kobweb.compose.ui.modifiers.width
import com.varabyte.kobweb.silk.components.style.ComponentStyle
import com.varabyte.kobweb.silk.components.style.breakpoint.Breakpoint
import org.jetbrains.compose.web.css.cssRem
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.vh

val AboutStyle by ComponentStyle {
    base {
        Modifier
            .width(100.percent)
            .padding(topBottom = 6.cssRem)
    }
    Breakpoint.ZERO {
        Modifier
            .width(100.percent)
            .padding(topBottom = 5.cssRem)
    }
    Breakpoint.MD {
        Modifier
            .width(100.percent)
            .padding(topBottom = 6.cssRem)
    }
}
