@file:Suppress("TooManyFunctions")

package pro.respawn.kmmutils.compose.resources

import androidx.compose.runtime.Composable
import androidx.compose.runtime.NonSkippableComposable
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.FontResource
import org.jetbrains.compose.resources.PluralStringResource
import org.jetbrains.compose.resources.StringArrayResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringArrayResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource

/** Delegates to [vectorResource]. */
@Composable
@NonSkippableComposable
public fun DrawableResource.vector(): ImageVector = vectorResource(this)

/** Delegates to [painterResource]. */
@Composable
@NonSkippableComposable
public fun DrawableResource.painter(): Painter = painterResource(this)

/** Delegates to [imageResource]. */
@Composable
@NonSkippableComposable
public fun DrawableResource.image(): ImageBitmap = imageResource(this)

/** Delegates to [stringArrayResource]. */
@Composable
@NonSkippableComposable
public fun StringArrayResource.strings(): List<String> = stringArrayResource(this)

/**
 * Resolves this string resource with [args]; by default, trims whitespace from both ends of the result.
 *
 * Set [trim] to `false` to preserve leading and trailing whitespace.
 */
@Composable
@NonSkippableComposable
public fun StringResource.string(
    vararg args: Any,
    trim: Boolean = true
): String = stringResource(this, formatArgs = args).let { if (trim) it.trim() else it }

/**
 * Resolves the plural form selected by [quantity], passing [args] as format arguments.
 *
 * [quantity] selects the form and is not included in [args].
 */
@Composable
@NonSkippableComposable
public fun PluralStringResource.plural(
    quantity: Int,
    vararg args: Any
): String = pluralStringResource(this, quantity, formatArgs = args)

/** Returns the literal text or resolves the resource-backed text. */
@Composable
public fun Text.string(): String = when (this) {
    is Text.Dynamic -> value
    is Text.Resource -> stringResource(id, formatArgs = args)
}

/** Wraps this literal string in [Text.Dynamic]. */
public fun String.text(): Text.Dynamic = Text.Dynamic(this)

/** Wraps this resource and its formatting [args] in [Text.Resource]. */
public fun StringResource.text(vararg args: Any): Text.Resource = Text.Resource(this, args = args)

/** Creates a [Font] from this resource with the given [weight] and [style]. */
@Composable
@NonSkippableComposable
public fun FontResource.font(
    weight: FontWeight = FontWeight.Normal,
    style: FontStyle = FontStyle.Normal
): Font = Font(this, weight, style)

/**
 * Resolves this string resource with [args] outside composition; by default, trims whitespace from both ends.
 *
 * Set [trim] to `false` to preserve leading and trailing whitespace.
 */
public suspend fun StringResource.getString(
    vararg args: Any,
    trim: Boolean = true
): String = org.jetbrains.compose.resources.getString(this, formatArgs = args).let { if (trim) it.trim() else it }
