package com.example.fastikvpn.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import com.example.fastikvpn.core.constants.Dimens

val AppShapes = Shapes(
    small = RoundedCornerShape(Dimens.IpCardRadius),
    medium = RoundedCornerShape(Dimens.EnterButtonRadius),
    large = RoundedCornerShape(Dimens.BottomBarRadius)
)