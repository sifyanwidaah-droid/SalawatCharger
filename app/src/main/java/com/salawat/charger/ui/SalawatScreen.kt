package com.salawat.charger.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.salawat.charger.data.SalawatPhrase
import com.salawat.charger.data.SalawatPhrases
import com.salawat.charger.data.SalawatSettings
import com.salawat.charger.ui.theme.CreamText
import com.salawat.charger.ui.theme.EmeraldCard
import com.salawat.charger.ui.theme.EmeraldDeep
import com.salawat.charger.ui.theme.EmeraldLight
import com.salawat.charger.ui.theme.EmeraldSurface
import com.salawat.charger.ui.theme.GoldAccent
import com.salawat.charger.ui.theme.GoldSoft
import com.salawat.charger.ui.theme.MutedMint

@Composable
fun SalawatScreen(
    settings: SalawatSettings,
    isChargingNow: Boolean,
    onToggleService: (Boolean) -> Unit,
    onSelectPhrase: (String) -> Unit,
    onToggleSound: (Boolean) -> Unit,
    onToggleVibration: (Boolean) -> Unit,
    onToggleNotification: (Boolean) -> Unit,
    onTestTrigger: () -> Unit,
    onResetCounters: () -> Unit
) {
    val activePhrase = SalawatPhrases.byId(settings.selectedPhraseId)
    val badgeBg by animateColorAsState(
        targetValue = if (settings.serviceEnabled) EmeraldLight.copy(alpha = 0.2f) else Color(0xFF475569).copy(alpha = 0.35f),
        animationSpec = tween(300),
        label = "badgeBg"
    )

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(EmeraldSurface, EmeraldDeep, Color(0xFF021E1D))
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "صلِّ على النبي ﷺ",
                            color = GoldSoft,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "تذكير تلقائي عند توصيل الشاحن",
                            color = MutedMint.copy(alpha = 0.85f),
                            fontSize = 13.sp
                        )
                    }
                    Surface(
                        color = badgeBg,
                        shape = RoundedCornerShape(50),
                        border = BorderStroke(
                            1.dp,
                            if (settings.serviceEnabled) EmeraldLight.copy(alpha = 0.6f) else Color.Gray.copy(alpha = 0.4f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(if (settings.serviceEnabled) EmeraldLight else Color.LightGray)
                            )
                            Text(
                                text = if (settings.serviceEnabled) "مفعّل" else "متوقف",
                                color = if (settings.serviceEnabled) MutedMint else Color.LightGray,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // Hero Salawat Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = EmeraldCard),
                    border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(CircleShape)
                                .background(GoldAccent.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.BatteryChargingFull,
                                contentDescription = null,
                                tint = if (isChargingNow) EmeraldLight else GoldAccent,
                                modifier = Modifier.size(34.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = activePhrase.arabicText,
                            color = CreamText,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 32.sp,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = if (isChargingNow) "الجهاز متصل بالشاحن الآن" else "بانتظار توصيل الشاحن لتشغيل الذكر",
                            color = if (isChargingNow) EmeraldLight else MutedMint.copy(alpha = 0.78f),
                            fontSize = 12.sp
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        Button(
                            onClick = onTestTrigger,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GoldAccent,
                                contentColor = EmeraldDeep
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "جرّب الصلاة الآن",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Counters Card
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "اليوم",
                        count = settings.todayCount,
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        title = "الإجمالي",
                        count = settings.totalCount,
                        modifier = Modifier.weight(1f),
                        trailingAction = {
                            IconButton(
                                onClick = onResetCounters,
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = "تصفير العداد",
                                    tint = MutedMint.copy(alpha = 0.7f),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    )
                }

                // Main service switch
                SettingToggleRow(
                    title = "تشغيل التذكير التلقائي عند الشحن",
                    subtitle = "يعمل في الخلفية فور توصيل كابل الشاحن",
                    icon = Icons.Rounded.CheckCircle,
                    checked = settings.serviceEnabled,
                    onCheckedChange = onToggleService
                )

                // Phrase Selector
                Text(
                    text = "اختر صيغة الصلاة على النبي ﷺ",
                    color = GoldSoft,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SalawatPhrases.all.forEach { phrase ->
                        PhraseOptionCard(
                            phrase = phrase,
                            selected = phrase.id == settings.selectedPhraseId,
                            onSelect = { onSelectPhrase(phrase.id) }
                        )
                    }
                }

                // Alert Settings
                Text(
                    text = "إعدادات التنبيه",
                    color = GoldSoft,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SettingToggleRow(
                        title = "قراءة صوتية (TTS)",
                        subtitle = "نطق الصلاة على النبي بصوت عربي هادئ",
                        icon = Icons.Rounded.VolumeUp,
                        checked = settings.soundEnabled,
                        onCheckedChange = onToggleSound
                    )
                    SettingToggleRow(
                        title = "اهتزاز لطيف",
                        subtitle = "نبضة خفيفة عند توصيل الشاحن",
                        icon = Icons.Rounded.Vibration,
                        checked = settings.vibrationEnabled,
                        onCheckedChange = onToggleVibration
                    )
                    SettingToggleRow(
                        title = "إشعار على الشاشة",
                        subtitle = "عرض بطاقة الصلاة في شريط الإشعارات",
                        icon = Icons.Rounded.NotificationsActive,
                        checked = settings.notificationEnabled,
                        onCheckedChange = onToggleNotification
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "مَن صلَّى عليَّ صلاةً صلَّى اللهُ عليه بها عَشرًا",
                    color = MutedMint.copy(alpha = 0.65f),
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    count: Int,
    modifier: Modifier = Modifier,
    trailingAction: (@Composable () -> Unit)? = null
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = EmeraldCard),
        border = BorderStroke(1.dp, EmeraldLight.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    color = MutedMint.copy(alpha = 0.8f),
                    fontSize = 13.sp
                )
                trailingAction?.invoke()
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = count.toString(),
                color = GoldAccent,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun PhraseOptionCard(
    phrase: SalawatPhrase,
    selected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onSelect),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) EmeraldSurface else EmeraldCard
        ),
        border = BorderStroke(
            width = if (selected) 1.5.dp else 1.dp,
            color = if (selected) GoldAccent else EmeraldLight.copy(alpha = 0.16f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selected,
                onClick = onSelect,
                colors = RadioButtonDefaults.colors(
                    selectedColor = GoldAccent,
                    unselectedColor = MutedMint.copy(alpha = 0.6f)
                )
            )
            Spacer(modifier = Modifier.width(6.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = phrase.title,
                    color = if (selected) GoldSoft else CreamText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = phrase.arabicText,
                    color = MutedMint.copy(alpha = 0.82f),
                    fontSize = 12.sp,
                    lineHeight = 19.sp
                )
            }
        }
    }
}

@Composable
private fun SettingToggleRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = EmeraldCard),
        border = BorderStroke(1.dp, EmeraldLight.copy(alpha = 0.16f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(EmeraldSurface),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (checked) GoldAccent else MutedMint.copy(alpha = 0.5f),
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = CreamText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = subtitle,
                    color = MutedMint.copy(alpha = 0.72f),
                    fontSize = 12.sp
                )
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = EmeraldDeep,
                    checkedTrackColor = GoldAccent,
                    uncheckedThumbColor = MutedMint,
                    uncheckedTrackColor = EmeraldSurface
                )
            )
        }
    }
}
