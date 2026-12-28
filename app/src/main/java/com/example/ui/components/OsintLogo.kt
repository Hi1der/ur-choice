package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R

@Composable
fun OsintLogo(
  modifier: Modifier = Modifier,
  size: Dp = 44.dp,
) {
  val primaryAccent = MaterialTheme.colorScheme.primary
  val secondaryAccent = MaterialTheme.colorScheme.secondary
  val containerBg = MaterialTheme.colorScheme.surfaceVariant
  val borderColor = MaterialTheme.colorScheme.outline
  val description = stringResource(R.string.cd_app_logo)

  Box(
    modifier =
      modifier
        .size(size)
        .clip(RoundedCornerShape(12.dp))
        .background(containerBg)
        .border(width = 1.dp, color = borderColor, shape = RoundedCornerShape(12.dp))
        .semantics { contentDescription = description },
    contentAlignment = Alignment.Center,
  ) {
    Canvas(modifier = Modifier.size(size * 0.68f)) {
      val w = this.size.width
      val h = this.size.height
      val cx = w / 2f
      val cy = h / 2f

      val shieldPath =
        Path().apply {
          moveTo(cx, h * 0.06f)
          lineTo(w * 0.90f, h * 0.27f)
          lineTo(w * 0.90f, h * 0.56f)
          lineTo(cx, h * 0.94f)
          lineTo(w * 0.10f, h * 0.56f)
          lineTo(w * 0.10f, h * 0.27f)
          close()
        }

      drawPath(
        path = shieldPath,
        color = primaryAccent,
        style = Stroke(width = w * 0.09f, cap = StrokeCap.Round, join = StrokeJoin.Round),
      )

      drawCircle(
        color = secondaryAccent,
        radius = w * 0.22f,
        center = Offset(cx, cy),
        style = Stroke(width = w * 0.055f),
      )

      drawCircle(
        color = secondaryAccent,
        radius = w * 0.075f,
        center = Offset(cx, cy),
      )

      drawLine(
        color = secondaryAccent.copy(alpha = 0.7f),
        start = Offset(cx, h * 0.22f),
        end = Offset(cx, cy - w * 0.22f),
        strokeWidth = w * 0.045f,
        cap = StrokeCap.Round,
      )
      drawLine(
        color = secondaryAccent.copy(alpha = 0.7f),
        start = Offset(cx, cy + w * 0.22f),
        end = Offset(cx, h * 0.78f),
        strokeWidth = w * 0.045f,
        cap = StrokeCap.Round,
      )
    }
  }
}
