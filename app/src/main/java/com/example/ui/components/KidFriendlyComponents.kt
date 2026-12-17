package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ExplanationLanguage
import com.example.ui.theme.CardSurfaceStyle
import com.example.ui.theme.LocalHindiMitraStyle
import com.example.ui.theme.StarGold
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

/**
 * Sleek segmented language toggle pill (`EN | தமிழ்`) for the Top App Bar.
 * Guarantees only one support language is shown at a time across the entire app.
 */
@Composable
fun LanguageTogglePill(
    language: ExplanationLanguage,
    onSelect: (ExplanationLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    val isTamil = language == ExplanationLanguage.TAMIL
    val primary = MaterialTheme.colorScheme.primary
    val trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.85f)

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag("top_language_toggle"),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = trackColor,
            modifier = Modifier.height(34.dp)
        ) {
            Row(
                modifier = Modifier.padding(3.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                LanguageSegment(
                    label = "EN",
                    selected = !isTamil,
                    activeColor = primary,
                    onClick = { onSelect(ExplanationLanguage.ENGLISH) },
                    modifier = Modifier.testTag("lang_toggle_en")
                )
                LanguageSegment(
                    label = "தமிழ்",
                    selected = isTamil,
                    activeColor = primary,
                    onClick = { onSelect(ExplanationLanguage.TAMIL) },
                    modifier = Modifier.testTag("lang_toggle_ta")
                )
            }
        }
    }
}

@Composable
private fun LanguageSegment(
    label: String,
    selected: Boolean,
    activeColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = if (selected) activeColor else Color.Transparent,
        label = "lang_seg_bg"
    )
    val fgColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
        label = "lang_seg_fg"
    )
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
            color = fgColor,
            maxLines = 1
        )
    }
}

/**
 * Clean, borderless soft-shadow card (in default Google Material UI),
 * translucent frosted glass card (in Liquid Glass), or soft-depth card (in Sunny Kids).
 */
@Composable
fun KidChunkyCard(
    onClick: (() -> Unit)? = null,
    containerColor: Color? = null,
    isTinted: Boolean = false,
    lipColor: Color? = null,
    borderColor: Color? = null,
    cornerRadius: Dp = 20.dp,
    elevation: Dp = 4.dp,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val style = LocalHindiMitraStyle.current
    val resolvedContainer = containerColor ?: if (isTinted) style.cardTinted else style.cardSurface
    val resolvedLip = lipColor ?: style.cardLip
    val resolvedBorderColor = borderColor ?: style.cardBorder

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && onClick != null) 0.985f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "kid_card_scale"
    )
    val lipOffset by animateFloatAsState(
        targetValue = if (isPressed) 1.5f else 3.5f,
        animationSpec = tween(90),
        label = "kid_card_lip"
    )

    val resolvedContentColor = if (style.isDark && containerColor == null) {
        MaterialTheme.colorScheme.onSurface
    } else if (resolvedContainer.alpha < 0.7f && style.isGlass) {
        MaterialTheme.colorScheme.onSurface
    } else if (resolvedContainer.luminance() > 0.48f) {
        Color(0xFF181C26)
    } else {
        Color.White
    }

    val shape = RoundedCornerShape(cornerRadius)
    val clickModifier = if (onClick != null) {
        Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = style.accentPrimary),
                onClick = onClick
            )
    } else {
        Modifier.fillMaxWidth()
    }

    when (style.cardStyle) {
        CardSurfaceStyle.LIQUID_GLASS -> {
            val glassBorderBrush = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.94f),
                    Color.White.copy(alpha = 0.34f),
                    Color.White.copy(alpha = 0.74f)
                )
            )
            Surface(
                shape = shape,
                color = resolvedContainer,
                contentColor = resolvedContentColor,
                border = BorderStroke(1.25.dp, glassBorderBrush),
                shadowElevation = 0.dp,
                modifier = modifier
                    .scale(scale)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = clickModifier
                        .drawWithContent {
                            drawContent()
                            drawRect(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color.White.copy(alpha = 0.36f),
                                        Color.White.copy(alpha = 0.04f),
                                        Color.Transparent
                                    ),
                                    startY = 0f,
                                    endY = size.height * 0.40f
                                )
                            )
                        },
                    content = content
                )
            }
        }

        CardSurfaceStyle.ELEVATED_CLEAN -> {
            val softShadowModifier = if (!style.isDark && elevation > 0.dp) {
                Modifier.shadow(
                    elevation = elevation,
                    shape = shape,
                    ambientColor = Color.Black.copy(alpha = 0.14f),
                    spotColor = Color.Black.copy(alpha = 0.14f)
                )
            } else {
                Modifier
            }
            val cleanBorder = if (resolvedBorderColor != Color.Transparent) {
                BorderStroke(1.dp, resolvedBorderColor)
            } else null

            Surface(
                shape = shape,
                color = resolvedContainer,
                contentColor = resolvedContentColor,
                border = cleanBorder,
                shadowElevation = 0.dp,
                modifier = modifier
                    .scale(scale)
                    .fillMaxWidth()
                    .then(softShadowModifier)
            ) {
                Column(modifier = clickModifier, content = content)
            }
        }

        CardSurfaceStyle.SOFT_TOY -> {
            Box(
                modifier = modifier
                    .scale(scale)
                    .padding(bottom = 3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = lipOffset.dp)
                        .clip(shape)
                        .background(resolvedLip)
                )
                Surface(
                    shape = shape,
                    color = resolvedContainer,
                    contentColor = resolvedContentColor,
                    border = if (resolvedBorderColor != Color.Transparent) BorderStroke(1.dp, resolvedBorderColor) else null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = clickModifier, content = content)
                }
            }
        }
    }
}

/**
 * Vibrant primary call-to-action button (defaults to Warm Saffron Orange #F57C00).
 */
@Composable
fun KidBigButton(
    text: String,
    onClick: () -> Unit,
    containerColor: Color = LocalHindiMitraStyle.current.ctaAccent,
    contentColor: Color = LocalHindiMitraStyle.current.ctaOnAccent,
    icon: ImageVector? = null,
    modifier: Modifier = Modifier
) {
    val style = LocalHindiMitraStyle.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "kid_btn_scale"
    )
    val shape = RoundedCornerShape(16.dp)

    when (style.cardStyle) {
        CardSurfaceStyle.LIQUID_GLASS -> {
            Surface(
                shape = shape,
                color = containerColor.copy(alpha = 0.92f),
                contentColor = contentColor,
                border = BorderStroke(
                    1.2.dp,
                    Brush.linearGradient(
                        listOf(Color.White.copy(alpha = 0.85f), Color.White.copy(alpha = 0.25f))
                    )
                ),
                modifier = modifier
                    .scale(scale)
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable(
                            interactionSource = interactionSource,
                            indication = ripple(color = Color.White),
                            onClick = onClick
                        )
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    if (icon != null) {
                        Icon(icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(22.dp))
                        Spacer(Modifier.width(8.dp))
                    }
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = contentColor
                    )
                }
            }
        }

        CardSurfaceStyle.ELEVATED_CLEAN -> {
            Surface(
                shape = shape,
                color = containerColor,
                contentColor = contentColor,
                modifier = modifier
                    .scale(scale)
                    .fillMaxWidth()
                    .height(52.dp)
                    .shadow(
                        elevation = 4.dp,
                        shape = shape,
                        ambientColor = containerColor.copy(alpha = 0.35f),
                        spotColor = containerColor.copy(alpha = 0.35f)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable(
                            interactionSource = interactionSource,
                            indication = ripple(color = contentColor),
                            onClick = onClick
                        )
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    if (icon != null) {
                        Icon(icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(22.dp))
                        Spacer(Modifier.width(8.dp))
                    }
                    Text(
                        text = text,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = contentColor
                    )
                }
            }
        }

        CardSurfaceStyle.SOFT_TOY -> {
            val lipColor = containerColor.darkenForLip(0.24f)
            Box(
                modifier = modifier
                    .scale(scale)
                    .padding(bottom = 3.5.dp)
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .offset(y = if (isPressed) 1.5.dp else 3.5.dp)
                        .clip(shape)
                        .background(lipColor)
                )
                Surface(
                    shape = shape,
                    color = containerColor,
                    contentColor = contentColor,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .clickable(
                                interactionSource = interactionSource,
                                indication = ripple(color = contentColor),
                                onClick = onClick
                            )
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        if (icon != null) {
                            Icon(icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(22.dp))
                            Spacer(Modifier.width(8.dp))
                        }
                        Text(
                            text = text,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = contentColor
                        )
                    }
                }
            }
        }
    }
}

/**
 * Lively animated mascot character portrait with subtle inviting pulse + gentle bounce micro-animation
 * and joyful spring hop when tapped.
 */
@Composable
fun AnimatedMascotAvatar(
    @DrawableRes drawableRes: Int,
    contentDescription: String,
    size: Dp = 84.dp,
    ringColor: Color = MaterialTheme.colorScheme.primary,
    onTap: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "mascot_idle")
    val bobOffset by infiniteTransition.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(1350, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mascot_bob"
    )
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.045f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mascot_pulse"
    )
    val ringAlpha by infiniteTransition.animateFloat(
        initialValue = 0.14f,
        targetValue = 0.30f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mascot_ring_pulse"
    )
    val tiltAngle by infiniteTransition.animateFloat(
        initialValue = -1.8f,
        targetValue = 1.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(2100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mascot_tilt"
    )

    var jumpTrigger by remember { mutableIntStateOf(0) }
    var isJumping by remember { mutableStateOf(false) }

    LaunchedEffect(jumpTrigger) {
        if (jumpTrigger > 0) {
            isJumping = true
            delay(280)
            isJumping = false
        }
    }

    val jumpScale by animateFloatAsState(
        targetValue = if (isJumping) 1.14f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium),
        label = "mascot_jump_scale"
    )
    val jumpY by animateFloatAsState(
        targetValue = if (isJumping) -10f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium),
        label = "mascot_jump_y"
    )

    Box(
        modifier = modifier
            .size(size)
            .offset(y = (bobOffset + jumpY).dp)
            .scale(pulseScale * jumpScale)
            .rotate(tiltAngle)
            .clip(CircleShape)
            .background(ringColor.copy(alpha = ringAlpha))
            .padding(4.dp)
            .clip(CircleShape)
            .then(
                if (onTap != null) {
                    Modifier.clickable {
                        jumpTrigger++
                        onTap()
                    }
                } else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = drawableRes),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().clip(CircleShape)
        )
    }
}

/**
 * Clean interactive mascot card displaying ONLY:
 * - Animated pulsing/bouncing mascot avatar
 * - Mascot badge + speaker button
 * - Bold Hindi greeting
 * - Single active support language translation (no helper text, no dual-language clutter).
 */
@Composable
fun InteractiveMascotBanner(
    @DrawableRes mascotRes: Int,
    mascotName: String,
    cheers: List<Triple<String, String, String>>, // (Hindi, Tamil, English)
    language: ExplanationLanguage,
    onSpeakHindi: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var cheerIdx by remember { mutableIntStateOf(0) }
    val current = cheers[cheerIdx % cheers.size]
    val accent = MaterialTheme.colorScheme.primary
    val supportText = if (language == ExplanationLanguage.TAMIL) current.second else current.third

    KidChunkyCard(
        onClick = {
            cheerIdx = (cheerIdx + 1) % cheers.size
            onSpeakHindi(cheers[cheerIdx].first)
        },
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AnimatedMascotAvatar(
                drawableRes = mascotRes,
                contentDescription = mascotName,
                size = 76.dp,
                ringColor = accent,
                onTap = {
                    cheerIdx = (cheerIdx + 1) % cheers.size
                    onSpeakHindi(cheers[cheerIdx].first)
                }
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = accent
                    ) {
                        Text(
                            text = mascotName,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = accent.copy(alpha = 0.12f)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Hear $mascotName",
                            tint = accent,
                            modifier = Modifier.padding(5.dp).size(15.dp)
                        )
                    }
                }
                Text(
                    text = current.first,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = supportText,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Simple visual 3-star progress row.
 */
@Composable
fun KidStarProgress(
    earnedStars: Int,
    totalStars: Int = 3,
    starSize: Dp = 19.dp
) {
    Row(horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.CenterVertically) {
        for (i in 1..totalStars) {
            val filled = i <= earnedStars
            Icon(
                imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.StarOutline,
                contentDescription = null,
                tint = if (filled) StarGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.6f),
                modifier = Modifier.size(starSize)
            )
        }
    }
}

/**
 * Joyful animated Canvas confetti celebration burst for correct answers & completed lessons.
 */
@Composable
fun ConfettiCelebrationOverlay(
    triggerKey: Int,
    modifier: Modifier = Modifier
) {
    if (triggerKey <= 0) return
    var active by remember(triggerKey) { mutableStateOf(true) }
    LaunchedEffect(triggerKey) {
        active = true
        delay(1600)
        active = false
    }
    if (!active) return

    val primary = MaterialTheme.colorScheme.primary
    val cta = LocalHindiMitraStyle.current.ctaAccent
    val infiniteTransition = rememberInfiniteTransition(label = "confetti")
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_progress"
    )

    val confettiColors = remember(primary, cta) {
        listOf(
            primary,
            cta,
            StarGold,
            Color(0xFF1E8E3E),
            Color(0xFF38BDF8),
            Color(0xFFF472B6)
        )
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val count = 30
        for (i in 0 until count) {
            val angle = (i * 360f / count) * (Math.PI / 180.0)
            val spread = (0.18f + (i % 5) * 0.14f) * size.minDimension * progress
            val cx = size.width * ((i % 7 + 1) / 8f) + (cos(angle) * spread * 0.35f).toFloat()
            val cy = size.height * 0.12f + (progress * size.height * (0.55f + (i % 4) * 0.12f)) + (sin(angle) * 26f).toFloat()
            val radius = (6f + (i % 4) * 3.2f) * (1f - progress * 0.45f)
            drawCircle(
                color = confettiColors[i % confettiColors.size].copy(alpha = (1f - progress * 0.75f).coerceIn(0f, 1f)),
                radius = radius.coerceAtLeast(2f),
                center = Offset(cx.coerceIn(0f, size.width), cy.coerceIn(0f, size.height))
            )
        }
    }
}

private fun Color.darkenForLip(factor: Float = 0.14f): Color = Color(
    red = (red * (1f - factor)).coerceIn(0f, 1f),
    green = (green * (1f - factor)).coerceIn(0f, 1f),
    blue = (blue * (1f - factor)).coerceIn(0f, 1f),
    alpha = alpha
)
