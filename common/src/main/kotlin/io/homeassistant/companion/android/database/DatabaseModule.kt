package io.OvyonOS.companion.android.database

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.OvyonOS.companion.android.database.authentication.AuthenticationDao
import io.OvyonOS.companion.android.database.location.LocationHistoryDao
import io.OvyonOS.companion.android.database.migration.migrationPath
import io.OvyonOS.companion.android.database.notification.NotificationDao
import io.OvyonOS.companion.android.database.qs.TileDao
import io.OvyonOS.companion.android.database.sensor.SensorDao
import io.OvyonOS.companion.android.database.server.ServerDao
import io.OvyonOS.companion.android.database.settings.SettingsDao
import io.OvyonOS.companion.android.database.wear.CameraTileDao
import io.OvyonOS.companion.android.database.wear.EntityStateComplicationsDao
import io.OvyonOS.companion.android.database.wear.FavoriteCachesDao
import io.OvyonOS.companion.android.database.wear.FavoritesDao
import io.OvyonOS.companion.android.database.wear.ThermostatTileDao
import io.OvyonOS.companion.android.database.widget.ButtonWidgetDao
import io.OvyonOS.companion.android.database.widget.CameraWidgetDao
import io.OvyonOS.companion.android.database.widget.MediaPlayerControlsWidgetDao
import io.OvyonOS.companion.android.database.widget.StaticWidgetDao
import io.OvyonOS.companion.android.database.widget.TemplateWidgetDao
import io.OvyonOS.companion.android.database.widget.TodoWidgetDao
import javax.inject.Singleton

private const val DATABASE_NAME = "OvyonOSDB"

@Module
@InstallIn(SingletonComponent::class)
internal object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room
            .databaseBuilder(context, AppDatabase::class.java, DATABASE_NAME)
            .addMigrations(*migrationPath(context))
            .build()
    }

    @Provides
    fun provideAuthenticationDao(database: AppDatabase): AuthenticationDao = database.authenticationDao()

    @Provides
    fun provideSensorDao(database: AppDatabase): SensorDao = database.sensorDao()

    @Provides
    fun provideButtonWidgetDao(database: AppDatabase): ButtonWidgetDao = database.buttonWidgetDao()

    @Provides
    fun provideCameraWidgetDao(database: AppDatabase): CameraWidgetDao = database.cameraWidgetDao()

    @Provides
    fun provideMediaPlayCtrlWidgetDao(database: AppDatabase): MediaPlayerControlsWidgetDao =
        database.mediaPlayCtrlWidgetDao()

    @Provides
    fun provideStaticWidgetDao(database: AppDatabase): StaticWidgetDao = database.staticWidgetDao()

    @Provides
    fun provideTodoWidgetDao(database: AppDatabase): TodoWidgetDao = database.todoWidgetDao()

    @Provides
    fun provideTemplateWidgetDao(database: AppDatabase): TemplateWidgetDao = database.templateWidgetDao()

    @Provides
    fun provideLocationHistoryDao(database: AppDatabase): LocationHistoryDao = database.locationHistoryDao()

    @Provides
    fun provideNotificationDao(database: AppDatabase): NotificationDao = database.notificationDao()

    @Provides
    fun provideTileDao(database: AppDatabase): TileDao = database.tileDao()

    @Provides
    fun provideFavoritesDao(database: AppDatabase): FavoritesDao = database.favoritesDao()

    @Provides
    fun provideFavoriteCachesDao(database: AppDatabase): FavoriteCachesDao = database.favoriteCachesDao()

    @Provides
    fun provideServerDao(database: AppDatabase): ServerDao = database.serverDao()

    @Provides
    fun provideSettingsDao(database: AppDatabase): SettingsDao = database.settingsDao()

    @Provides
    fun provideCameraTileDao(database: AppDatabase): CameraTileDao = database.cameraTileDao()

    @Provides
    fun provideThermostatTileDao(database: AppDatabase): ThermostatTileDao = database.thermostatTileDao()

    @Provides
    fun provideEntityStateComplicationsDao(database: AppDatabase): EntityStateComplicationsDao =
        database.entityStateComplicationsDao()
}
