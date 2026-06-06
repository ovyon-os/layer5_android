package io.OvyonOS.companion.android.di

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.provider.Settings
import androidx.media3.datasource.DataSource
import dagger.Binds
import dagger.Lazy
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.Multibinds
import io.OvyonOS.companion.android.common.LocalStorageImpl
import io.OvyonOS.companion.android.common.data.OvyonOSApis
import io.OvyonOS.companion.android.common.data.LocalStorage
import io.OvyonOS.companion.android.common.data.authentication.impl.AuthenticationService
import io.OvyonOS.companion.android.common.data.integration.impl.IntegrationService
import io.OvyonOS.companion.android.common.data.keychain.KeyChainRepository
import io.OvyonOS.companion.android.common.data.keychain.KeyChainRepositoryImpl
import io.OvyonOS.companion.android.common.data.keychain.KeyStoreRepositoryImpl
import io.OvyonOS.companion.android.common.data.keychain.NamedKeyChain
import io.OvyonOS.companion.android.common.data.keychain.NamedKeyStore
import io.OvyonOS.companion.android.common.data.prefs.PrefsRepository
import io.OvyonOS.companion.android.common.data.prefs.PrefsRepositoryImpl
import io.OvyonOS.companion.android.common.data.prefs.WearPrefsRepository
import io.OvyonOS.companion.android.common.data.prefs.WearPrefsRepositoryImpl
import io.OvyonOS.companion.android.common.util.MtlsAwareDataSourceFactory
import io.OvyonOS.companion.android.common.util.SdkVersion
import io.OvyonOS.companion.android.common.util.di.SuspendProvider
import io.OvyonOS.companion.android.common.util.getSharedPreferencesSuspend
import io.OvyonOS.companion.android.common.util.tts.AndroidTextToSpeechEngine
import io.OvyonOS.companion.android.common.util.tts.TextToSpeechClient
import io.OvyonOS.companion.android.di.qualifiers.NamedDeviceId
import io.OvyonOS.companion.android.di.qualifiers.NamedInstallId
import io.OvyonOS.companion.android.di.qualifiers.NamedIntegrationStorage
import io.OvyonOS.companion.android.di.qualifiers.NamedManufacturer
import io.OvyonOS.companion.android.di.qualifiers.NamedModel
import io.OvyonOS.companion.android.di.qualifiers.NamedOsVersion
import io.OvyonOS.companion.android.di.qualifiers.NamedSessionStorage
import io.OvyonOS.companion.android.di.qualifiers.NamedThemesStorage
import io.OvyonOS.companion.android.di.qualifiers.NamedWearStorage
import java.util.UUID
import javax.inject.Singleton
import okhttp3.OkHttpClient

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DataModule {

    companion object {
        @Provides
        @Singleton
        fun provideAuthenticationService(OvyonOSApis: OvyonOSApis): AuthenticationService =
            OvyonOSApis.retrofit.create(AuthenticationService::class.java)

        @Provides
        @Singleton
        fun providesIntegrationService(OvyonOSApis: OvyonOSApis): IntegrationService =
            OvyonOSApis.retrofit.create(IntegrationService::class.java)

        @Provides
        @Singleton
        fun providesOkHttpClient(OvyonOSApis: OvyonOSApis): OkHttpClient = OvyonOSApis.okHttpClient

        @Provides
        @Singleton
        fun providesRealDataSourceFactory(
            @ApplicationContext appContext: Context,
            okHttpClient: Lazy<OkHttpClient>,
            @NamedKeyChain keyChainRepository: KeyChainRepository,
            @NamedKeyStore keyStoreRepository: KeyChainRepository,
        ): DataSource.Factory = MtlsAwareDataSourceFactory(
            context = appContext,
            okHttpClientProvider = okHttpClient,
            usesMtls = {
                val keyChainHasClientCert =
                    keyChainRepository.getPrivateKey() != null &&
                        !keyChainRepository.getCertificateChain().isNullOrEmpty()
                val keyStoreHasClientCert =
                    keyStoreRepository.getPrivateKey() != null &&
                        !keyStoreRepository.getCertificateChain().isNullOrEmpty()
                keyChainHasClientCert || keyStoreHasClientCert
            },
        )

        @Provides
        @NamedSessionStorage
        @Singleton
        fun provideSessionLocalStorage(@ApplicationContext appContext: Context): LocalStorage = LocalStorageImpl {
            appContext.getSharedPreferencesSuspend("session_0")
        }

        @Provides
        @NamedIntegrationStorage
        @Singleton
        fun provideIntegrationLocalStorage(@ApplicationContext appContext: Context): LocalStorage = LocalStorageImpl {
            appContext.getSharedPreferencesSuspend("integration_0")
        }

        @Provides
        @NamedThemesStorage
        @Singleton
        fun providePrefsLocalStorage(@ApplicationContext appContext: Context): LocalStorage = LocalStorageImpl {
            appContext.getSharedPreferencesSuspend("themes_0")
        }

        @Provides
        @NamedWearStorage
        @Singleton
        fun provideWearPrefsLocalStorage(@ApplicationContext appContext: Context): LocalStorage = LocalStorageImpl {
            appContext.getSharedPreferencesSuspend("wear_0")
        }

        @Provides
        @NamedManufacturer
        @Singleton
        fun provideDeviceManufacturer(): String = Build.MANUFACTURER

        @Provides
        @NamedModel
        @Singleton
        fun provideDeviceModel(): String = Build.MODEL

        @Provides
        @NamedOsVersion
        @Singleton
        fun provideDeviceOsVersion() = SdkVersion.toString()

        @SuppressLint("HardwareIds")
        @Provides
        @NamedDeviceId
        @Singleton
        fun provideDeviceId(@ApplicationContext appContext: Context) = Settings.Secure.getString(
            appContext.contentResolver,
            Settings.Secure.ANDROID_ID,
        )

        @Provides
        @NamedInstallId
        @Singleton
        fun provideInstallId(@ApplicationContext appContext: Context) = SuspendProvider {
            val storage = provideSessionLocalStorage(appContext)
            storage.getString("install_id") ?: run {
                val uuid = UUID.randomUUID().toString()
                storage.putString("install_id", uuid)
                uuid
            }
        }

        @Provides
        @Singleton
        fun packageManager(@ApplicationContext appContext: Context) = appContext.packageManager

        @Provides
        @Singleton
        fun providesTextToSpeechClient(@ApplicationContext appContext: Context): TextToSpeechClient =
            TextToSpeechClient(appContext, AndroidTextToSpeechEngine(appContext))
    }

    @Binds
    @Singleton
    internal abstract fun bindPrefsRepository(prefsRepository: PrefsRepositoryImpl): PrefsRepository

    @Binds
    @Singleton
    internal abstract fun bindWearPrefsRepository(wearPrefsRepository: WearPrefsRepositoryImpl): WearPrefsRepository

    @Binds
    @Singleton
    @NamedKeyChain
    internal abstract fun bindKeyChainRepository(keyChainRepository: KeyChainRepositoryImpl): KeyChainRepository

    @Binds
    @Singleton
    @NamedKeyStore
    internal abstract fun bindKeyStore(keyStore: KeyStoreRepositoryImpl): KeyChainRepository

    @Multibinds
    abstract fun bindOkHttpClientConfigurator(): Set<@JvmSuppressWildcards OkHttpConfigurator>
}

interface OkHttpConfigurator : (OkHttpClient.Builder) -> Unit
