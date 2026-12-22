package de.ble1st.telefon.ui.calllog

import android.text.format.DateUtils
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import de.ble1st.telefon.calllog.CallLogEntry

/**
 * Verlaufszeilen im aufgeklappten Eintrag („Verlauf“): Art, Datum + Uhrzeit (abgekürzt),
 * Dauer und – bei mehr als einer SIM – die SIM-Bezeichnung.
 *
 * Bewusst eigene Datei: die Verlaufs-Präsentation gehört nicht zu den Verantwortungen
 * des Screens, und CallLogScreen.kt liegt damit unter der detekt-Schwelle TooManyFunctions
 * (Codacy-Review).
 */
@Composable
internal fun HistoryRows(entries: List<CallLogEntry>, vm: CallLogViewModel) {
    val context = LocalContext.current
    entries.forEach { entry ->
        Row(Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
            TypeIcon(entry.type)
            val duration = if (entry.durationSec > 0) " · " + DateUtils.formatElapsedTime(entry.durationSec) else ""
            val sim = vm.accountLabel(entry)?.let { " · $it" } ?: ""
            val whenText = DateUtils.formatDateTime(
                context,
                entry.date,
                DateUtils.FORMAT_SHOW_DATE or DateUtils.FORMAT_SHOW_TIME or DateUtils.FORMAT_ABBREV_ALL,
            )
            Text(
                " ${typeLabel(entry.type)} · $whenText$duration$sim",
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}
