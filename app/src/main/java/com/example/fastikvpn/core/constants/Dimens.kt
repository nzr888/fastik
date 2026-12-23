package com.example.fastikvpn.core.constants

import androidx.compose.ui.unit.dp

object Dimens {

    private const val DESIGN_WIDTH_PX = 1440f
    private const val TARGET_WIDTH_DP = 390f
    private const val FIGMA_SCALE = TARGET_WIDTH_DP / DESIGN_WIDTH_PX

    private fun fromDesign(px: Int) = (px * FIGMA_SCALE).dp

    val FirstCircle = fromDesign(742)
    val SecondCircle = fromDesign(928)
    val ThirdCircle = fromDesign(1100)

    val WifiIconWidth = fromDesign(437)
    val WifiIconHeight = fromDesign(350)

    val BottomBarWidth = fromDesign(1240)
    val BottomBarHeight = fromDesign(242)
    val BottomBarRadius = fromDesign(26)
    val NavIconSize = fromDesign(100)

    val EnterButtonWidth = fromDesign(835)
    val EnterButtonHeight = fromDesign(130)
    val EnterButtonRadius = fromDesign(40)

    val IpCardHeight = fromDesign(243)
    val IpCardRadius = fromDesign(26)
    val IpIconWidth = fromDesign(178)
    val IpIconHeight = fromDesign(113)

    val SpacingXs = 4.dp
    val SpacingS = 8.dp
    val SpacingM = 16.dp
    val SpacingL = 24.dp
    val SpacingXl = 32.dp
    val ScreenPadding = 20.dp

    val IpPingGap = SpacingS

    val IpCardWidth = (BottomBarWidth - IpPingGap) * 0.56f

    val PingBadgeWidth = BottomBarWidth - IpPingGap - IpCardWidth

    val ActionIconSize = 20.dp

    val ErrorMessageHeight = 40.dp

    val StatusDetailsHeight = 72.dp
}