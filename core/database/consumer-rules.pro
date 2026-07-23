# Consumer rules for the database module
# These rules will be added to the ProGuard/R8 configuration of any app that depends on this library.

# Room
-keep class * extends androidx.room.RoomDatabase
-keep class * extends androidx.room.RoomDatabase$Builder
