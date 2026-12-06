package endfield.util

/** (Used in Java) to throw a checked exception. */
fun sneakyThrow(t: Throwable): RuntimeException {
	throw t
}

@Suppress("UNCHECKED_CAST")
fun <T> Class<*>.self(): Class<T> = this as Class<T>
