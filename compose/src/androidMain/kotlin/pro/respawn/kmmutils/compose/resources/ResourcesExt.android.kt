package pro.respawn.kmmutils.compose.resources

import androidx.compose.animation.graphics.ExperimentalAnimationGraphicsApi
import androidx.compose.animation.graphics.res.animatedVectorResource
import androidx.compose.animation.graphics.vector.AnimatedImageVector
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.booleanResource
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.integerArrayResource
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.Dp
import pro.respawn.kmmutils.system.android.isSystem24Hour

/** Delegates to [pluralStringResource], using [quantity] to select the plural form. */
@Composable
public fun Int.plural(
    quantity: Int,
    vararg args: Any,
): String = pluralStringResource(this, quantity, formatArgs = args)

/** Returns `null` for a null resource ID; otherwise delegates to [pluralStringResource]. */
@Composable
public fun Int?.plural(quantity: Int, vararg args: Any): String? = this?.plural(quantity, args)

/** Delegates to [ImageVector.vectorResource]. */
@Composable
public fun Int.vector(): ImageVector = ImageVector.vectorResource(this)

/** Returns `null` for a null resource ID; otherwise delegates to [ImageVector.vectorResource]. */
@Composable
public fun Int?.vector(): ImageVector? = this?.vector()

/** Delegates to [AnimatedImageVector.animatedVectorResource]. */
@ExperimentalAnimationGraphicsApi
@Composable
public fun Int.animatedVector(): AnimatedImageVector = AnimatedImageVector.animatedVectorResource(id = this)

/** Returns `null` for a null resource ID; otherwise delegates to [AnimatedImageVector.animatedVectorResource]. */
@ExperimentalAnimationGraphicsApi
@Composable
public fun Int?.animatedVector(): AnimatedImageVector? = this?.animatedVector()

/** Delegates to [stringResource], passing [args] for formatting. */
@Composable
public fun Int.string(vararg args: Any): String = stringResource(id = this, formatArgs = args)

/** Returns `null` for a null resource ID; otherwise delegates to [stringResource] with [args]. */
@Composable
public fun Int?.string(vararg args: Any): String? = this?.string(args)

/** Delegates to [painterResource]. */
@Composable
public fun Int.painter(): Painter = painterResource(this)

/** Returns `null` for a null resource ID; otherwise delegates to [painterResource]. */
@Composable
public fun Int?.painter(): Painter? = this?.painter()

/** Delegates to [integerResource]. */
@Composable
public fun Int.integerRes(): Int = integerResource(this)

/** Returns `null` for a null resource ID; otherwise delegates to [integerResource]. */
@Composable
public fun Int?.integerRes(): Int? = this?.integerRes()

/** Delegates to [integerArrayResource]. */
@Composable
public fun Int.integerArrayRes(): IntArray = integerArrayResource(this)

/** Returns `null` for a null resource ID; otherwise delegates to [integerArrayResource]. */
@Composable
public fun Int?.integerArrayRes(): IntArray? = this?.integerArrayRes()

/** Delegates to [booleanResource]. */
@Composable
public fun Int.booleanRes(): Boolean = booleanResource(this)

/** Returns `null` for a null resource ID; otherwise delegates to [booleanResource]. */
@Composable
public fun Int?.booleanRes(): Boolean? = this?.booleanRes()

/** Delegates to [colorResource]. */
@Composable
public fun Int.color(): Color = colorResource(this)

/** Returns `null` for a null resource ID; otherwise delegates to [colorResource]. */
@Composable
public fun Int?.color(): Color? = this?.color()

/** Delegates to [dimensionResource]. */
@Composable
public fun Int.dimen(): Dp = dimensionResource(this)

/** Returns `null` for a null resource ID; otherwise delegates to [dimensionResource]. */
@Composable
public fun Int?.dimen(): Dp? = this?.dimen()

/** Whether the current Android system time format uses a 24-hour clock. */
public val isSystem24Hour: Boolean @Composable get() = LocalContext.current.isSystem24Hour

/** The current Android display density in dots per inch. */
public val displayDensity: Int @Composable get() = LocalConfiguration.current.densityDpi
