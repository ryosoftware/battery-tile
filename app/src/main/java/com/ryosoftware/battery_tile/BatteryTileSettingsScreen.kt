package com.ryosoftware.battery_tile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import com.ryosoftware.battery_tile.ui.theme.Spacing
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ryosoftware.battery_tile.BatteryTileUIBuilder.BatteryTileField.Companion.getComments
import com.ryosoftware.battery_tile.BatteryTileUIBuilder.BatteryTileField.Companion.getLabel
import com.ryosoftware.battery_tile.ui.components.GlassCard
import com.ryosoftware.battery_tile.ui.components.GlassGradientBackground
import com.ryosoftware.battery_tile.ui.components.SectionHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TileSettingsScreen(
    prefs: BatteryTilePreferences,
    onBack: () -> Unit,
) {
    val fields = remember {
        BatteryTileUIBuilder.BatteryTileField.entries.sortedWith(compareBy<BatteryTileUIBuilder.BatteryTileField> { !prefs.isFieldVisible(it) }.thenBy { prefs.getFieldPosition(it) }).toMutableStateList()
    }

    val fieldVisibility = remember {
        mutableStateMapOf<BatteryTileUIBuilder.BatteryTileField, Boolean>().apply {
            BatteryTileUIBuilder.BatteryTileField.entries.forEach { put(it, prefs.isFieldVisible(it)) }
        }
    }

    val fieldLine = remember {
        mutableStateMapOf<BatteryTileUIBuilder.BatteryTileField, Int>().apply {
            BatteryTileUIBuilder.BatteryTileField.entries.forEach { put(it, prefs.getFieldLine(it)) }
        }
    }

    fun updateOrder() {
        fields.sortWith(compareBy<BatteryTileUIBuilder.BatteryTileField> { !prefs.isFieldVisible(it) }.thenBy { prefs.getFieldPosition(it) })
    }

    var iconField by remember { mutableStateOf(prefs.iconField) }
    var iconDropdownExpanded by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.tile_settings_title),
                        fontWeight = FontWeight.Bold,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back),
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
            )
        },
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            GlassGradientBackground(
                colors = listOf(
                    MaterialTheme.colorScheme.background,
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.12f),
                ),
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = Spacing.xl)
                    .verticalScroll(rememberScrollState()),
            ) {
                Spacer(Modifier.height(Spacing.sm))

                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(R.string.tile_general),
                        style = MaterialTheme.typography.titleSmall,
                        modifier = Modifier.padding(Spacing.lg),
                    )
                }

                Spacer(Modifier.height(Spacing.lg))

                SectionHeader(
                    title = stringResource(R.string.tile_icon_title),
                )

                Spacer(Modifier.height(Spacing.lg))

                ExposedDropdownMenuBox(
                    expanded = iconDropdownExpanded,
                    onExpandedChange = { iconDropdownExpanded = !iconDropdownExpanded },
                ) {
                    OutlinedTextField(
                        value = " ",
                        onValueChange = {},
                        readOnly = true,
                        singleLine = false,
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = iconDropdownExpanded)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.Transparent,
                            unfocusedTextColor = Color.Transparent,
                            disabledTextColor = Color.Transparent,
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                        ),
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 48.dp, top = 12.dp, bottom = 12.dp),
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Text(
                            text = iconField.getLabel(context),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium,
                        )

                        val comments = iconField.getComments(context)
                        if (comments != null) {
                            Text(
                                text = comments,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }

                    ExposedDropdownMenu(
                        expanded = iconDropdownExpanded,
                        onDismissRequest = { iconDropdownExpanded = false },
                    ) {
                        val iconizableFields = BatteryTileUIBuilder.BatteryTileField.entries.filter { it.iconizable && it.isSupported }

                        iconizableFields.forEach { field ->
                            DropdownMenuItem(
                                text = {
                                    Column {
                                        Text(
                                            text = field.getLabel(context),
                                            style = MaterialTheme.typography.bodyMedium,
                                        )
                                        val comments = field.getComments(context)
                                        if (comments != null) {
                                            Text(
                                                text = comments,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                    }
                                },
                                onClick = {
                                    iconField = field
                                    prefs.iconField = field
                                    iconDropdownExpanded = false
                                },
                            )
                        }
                    }
                }

                Spacer(Modifier.height(Spacing.lg))

                SectionHeader(
                    title = stringResource(R.string.tile_lines_title),
                )

                Spacer(Modifier.height(Spacing.sm))

                val textualizableFields = BatteryTileUIBuilder.BatteryTileField.entries.filter { it.textualizable && it.isSupported }

                textualizableFields.sortedBy { prefs.getFieldPosition(it) }.forEach { field ->
                    val visible = fieldVisibility[field] ?: false
                    val line = fieldLine[field] ?: 1

                    FieldRow(
                        label = field.getLabel(context),
                        comments = field.getComments(context),
                        checked = visible,
                        line = line,
                        onCheckedChange = { newVisible ->
                            fieldVisibility[field] = newVisible
                            prefs.setFieldVisible(field, newVisible)
                            if (newVisible) {
                                fields.filter { it != field }.forEach {
                                    prefs.setFieldPosition(it, prefs.getFieldPosition(it) + 1)
                                }
                                prefs.setFieldPosition(field, 1)
                            } else {
                                val maxPos = fields.maxOf { prefs.getFieldPosition(it) }
                                prefs.setFieldPosition(field, maxPos + 1)
                            }
                            updateOrder()
                        },
                        onLineChange = { newLine ->
                            fieldLine[field] = newLine
                            prefs.setFieldLine(field, newLine)
                        },
                    )
                }

                Spacer(Modifier.height(Spacing.xxxl))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FieldRow(
    label: String,
    comments: String?,
    checked: Boolean,
    line: Int,
    onCheckedChange: (Boolean) -> Unit,
    onLineChange: (Int) -> Unit,
) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (checked) 1f else 0.85f),
        vibrant = true,
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(Spacing.lg)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onCheckedChange(!checked) },
                verticalAlignment = if (comments == null) Alignment.CenterVertically else Alignment.Top,
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = null,
                    modifier = Modifier.padding(top = 2.dp),
                )

                Spacer(Modifier.width(Spacing.sm))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.bodyMedium,
                    )

                    if (comments != null) {
                        Text(
                            text = comments,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            if (checked) {
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier.padding(start = 56.dp),
                ) {
                    SegmentedButton(
                        selected = line == 1,
                        onClick = { onLineChange(1) },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                    ) {
                        Text(stringResource(R.string.line_1))
                    }

                    SegmentedButton(
                        selected = line == 2,
                        onClick = { onLineChange(2) },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                    ) {
                        Text(stringResource(R.string.line_2))
                    }
                }
            }
        }
    }

    Spacer(Modifier.height(Spacing.sm))
}
