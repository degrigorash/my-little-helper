# ResultCallAdapterFactory reads the generic return type of Retrofit service methods
# (suspend fun ...(): Result<T>), so R8 full mode must keep kotlin.Result's generic signature.
-keep,allowobfuscation,allowshrinking class kotlin.Result
