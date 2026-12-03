package pro.respawn.kmmutils.compose.resources

import androidx.compose.runtime.Immutable
import org.jetbrains.compose.resources.StringResource
import kotlin.jvm.JvmInline

/** Text represented either by a literal string or by a localized string resource. */
@Immutable
public sealed interface Text {

    /** Text whose value is already available as a literal string. */
    @JvmInline
    public value class Dynamic(
        /** The literal string value. */
        public val value: String
    ) : Text

    /** Text resolved from a string resource when converted to a string in a composable. */
    public class Resource(
        internal val id: StringResource,
        internal vararg val args: Any
    ) : Text {

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is Resource) return false

            if (id != other.id) return false
            if (!args.contentEquals(other.args)) return false

            return true
        }

        override fun hashCode(): Int {
            var result = id.hashCode()
            result = 31 * result + args.contentHashCode()
            return result
        }
    }

    @Suppress("UndocumentedPublicClass")
    public companion object {

        /** Creates dynamic text from a literal [value]. */
        public operator fun invoke(value: String): Dynamic = Dynamic(value)

        /** Creates resource-backed text, retaining [args] for string formatting. */
        public operator fun invoke(id: StringResource, vararg args: Any): Resource = Resource(id, args = args)
    }
}
