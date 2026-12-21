package au.com.shiftyjelly.pocketcasts.player.view.nowplaying

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Slider
import androidx.compose.material.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import au.com.shiftyjelly.pocketcasts.compose.PlayerColors
import au.com.shiftyjelly.pocketcasts.compose.components.TextP50
import au.com.shiftyjelly.pocketcasts.preferences.FINE_VOLUME_MAX_PERCENT
import au.com.shiftyjelly.pocketcasts.preferences.FINE_VOLUME_MIN_PERCENT
import au.com.shiftyjelly.pocketcasts.preferences.FINE_VOLUME_STEP_PERCENT
import au.com.shiftyjelly.pocketcasts.preferences.fineVolumeSnap
import au.com.shiftyjelly.pocketcasts.images.R as IR
import au.com.shiftyjelly.pocketcasts.localization.R as LR

/**
 * A compact fine volume slider for the full screen player, with - / + buttons for 1% steps.
 */
@Composable
fun PlayerFineVolume(
    percent: Int,
    playerColors: PlayerColors,
    onPercentChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val title = stringResource(LR.string.player_effects_fine_volume)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier,
    ) {
        IconButton(onClick = { onPercentChange(fineVolumeSnap((percent - FINE_VOLUME_STEP_PERCENT).toFloat())) }) {
            Icon(
                painter = painterResource(IR.drawable.ic_minus),
                contentDescription = stringResource(LR.string.player_effects_fine_volume_down),
                tint = playerColors.contrast02,
            )
        }
        Icon(
            painter = painterResource(IR.drawable.ic_filters_volume),
            contentDescription = null,
            tint = playerColors.contrast02,
            modifier = Modifier.size(20.dp),
        )
        Slider(
            value = percent.toFloat(),
            onValueChange = { onPercentChange(fineVolumeSnap(it)) },
            valueRange = FINE_VOLUME_MIN_PERCENT.toFloat()..FINE_VOLUME_MAX_PERCENT.toFloat(),
            colors = SliderDefaults.colors(
                thumbColor = playerColors.contrast01,
                activeTrackColor = playerColors.contrast01,
                inactiveTrackColor = playerColors.contrast05,
            ),
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp)
                .semantics { contentDescription = title },
        )
        TextP50(
            text = stringResource(LR.string.player_effects_fine_volume_value, percent),
            color = playerColors.contrast01,
            textAlign = TextAlign.End,
            modifier = Modifier.widthIn(min = 40.dp),
        )
        IconButton(onClick = { onPercentChange(fineVolumeSnap((percent + FINE_VOLUME_STEP_PERCENT).toFloat())) }) {
            Icon(
                painter = painterResource(IR.drawable.ic_effects_plus),
                contentDescription = stringResource(LR.string.player_effects_fine_volume_up),
                tint = playerColors.contrast02,
            )
        }
    }
}
