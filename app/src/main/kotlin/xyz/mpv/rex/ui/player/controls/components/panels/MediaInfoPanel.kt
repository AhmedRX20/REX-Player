package xyz.mpv.rex.ui.player.controls.components.panels

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import xyz.mpv.rex.R
import xyz.mpv.rex.presentation.components.PlayerSheet
import xyz.mpv.rex.ui.browser.sheets.MediaInfoActions
import xyz.mpv.rex.ui.browser.sheets.MediaInfoBody
import xyz.mpv.rex.ui.browser.sheets.rememberMediaInfoState
import xyz.mpv.rex.ui.player.PlayerActivity
import xyz.mpv.rex.ui.theme.spacing

/** Media info of the file being played, docked like the audio and subtitle delay panels. */
@Composable
fun MediaInfoPanel(
  onDismissRequest: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val activity = LocalActivity.current as PlayerActivity
  val viewModel = activity.viewModel
  val mediaTitle by viewModel.mediaTitle.collectAsState()
  // Re-resolved when playback moves to another file while the panel is open.
  val uri = remember(mediaTitle) {
    viewModel.playlistManager.getCurrentUri() ?: activity.extractUriFromIntent(activity.intent)
  } ?: return

  PlayerSheet(
    onDismissRequest = onDismissRequest,
    modifier = modifier,
    headerTitle = stringResource(R.string.media_info_title),
  ) {
    val state = rememberMediaInfoState(uri)

    Column {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = MaterialTheme.spacing.medium),
        horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.small),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = state.fileName,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.weight(1f),
        )
        MediaInfoActions(state)
      }

      MediaInfoBody(state, MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.5f))
    }
  }
}
