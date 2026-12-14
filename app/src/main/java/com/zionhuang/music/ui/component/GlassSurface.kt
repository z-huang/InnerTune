package com.zionhuang.music.ui.component

import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.matchParentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.zionhuang.music.ui.theme.LocalVisualTheme
import com.zionhuang.music.ui.theme.VisualTheme

@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    shape: Shape? = null,
    color: Color = MaterialTheme.colorScheme.surface,
    content: @Composable BoxScope.() -> Unit,
) {
    val blurSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val isBubbleTheme = LocalVisualTheme.current == VisualTheme.IOS_BUBBLE
    val surfaceShape = shape ?: if (isBubbleTheme) {
        MaterialTheme.shapes.large
    } else {
        RoundedCornerShape(24.dp)
    }

    Box(
        modifier = modifier
            .shadow(if (isBubbleTheme) 6.dp else 0.dp, surfaceShape)
            .clip(surfaceShape)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(color.copy(alpha = 0.65f), surfaceShape)
                .then(if (blurSupported) Modifier.blur(16.dp) else Modifier)
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(color.copy(alpha = 0.12f), surfaceShape)
                .border(BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)), surfaceShape)
        )
        content()
    }
}
