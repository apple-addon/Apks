package com.apple.android.music.playback.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import androidx.annotation.Keep;
import com.apple.android.music.playback.configuration.PlaybackAudioConfigurationImpl;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl;
import com.apple.android.music.playback.configurations.PlaybackAudioConfiguration;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.connectivity.ConnectivityChecker;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.google.android.exoplayer2.util.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import p163Hd.C1960w;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlaybackPreferences implements SharedPreferences.OnSharedPreferenceChangeListener {
    private static final String CERTIFICATE_URL = "certificate_url";
    private static final int CURRENT_VERSION = 2;
    private static final long DEFAULT_ASSET_CACHE_SIZE = 200000000;
    public static final int DEFAULT_CROSSFADE_DURATION = 6;
    public static final boolean DEFAULT_VOLUME_NORMALIZATION_SETTING = true;
    public static final String KEY_AGE_VERIFICATION_EXPIRATION_DATE = "age_verification_expiration_date";
    private static final String KEY_ALWAYS_STREAM_HLS = "key_always_stream_hls";
    private static final String KEY_ASSET_CACHE_SIZE = "asset_cache_size";
    private static final String KEY_CELLULAR_AUDIO_QUALITY = "key_cellular_audio_quality";
    private static final String KEY_CELLULAR_DATA_ENABLED = "cellular_data_enabled";
    private static final String KEY_CELLULAR_DATA_SAVER_ENABLED = "cellular_data_saver_enabled";
    private static final String KEY_CROSSFADE_DURATION = "crossfade_duration";
    private static final String KEY_CROSSFADE_STATE = "key_crossfade_state";
    private static final String KEY_DEBUG_ADAPTIVE_VARIANT_SELECTION = "key_debug_adaptive_variant_selection";
    private static final String KEY_DEBUG_ALWAYS_PLAY_CACHED = "key_debug_always_play_cached";
    private static final String KEY_DEBUG_DISPLAY_AUDIO_VARIANT = "key_debug_display_audio_variant";
    private static final String KEY_DEBUG_REQUIRES_DELAY_ON_AUDIO_TRACK_RECONFIGURATION = "key_debug_requires_delay_on_audio_track_reconfiguration";
    private static final String KEY_DOLBY_ATMOS_STATE = "key_dolby_atmos_state";
    private static final String KEY_ENHANCED_AUDIO_ENABLED = "key_enhanced_audio_enabled";
    private static final String KEY_EQUALIZER_SUPPORT_CHECKED = "key_eq_support_checked";
    private static final String KEY_EQ_BASS_BOOST = "key_eq_bass_boost";
    private static final String KEY_EQ_CURRENT_PRESET_IDX = "key_eq_current_preset_idx";
    private static final String KEY_EQ_ENABLED = "key_eq_enabled";
    private static final String KEY_EQ_SURROUND_SOUND = "key_eq_surround_sound";
    private static final String KEY_EXPERIMENTAL_ADAPTIVE_TRACK_SELECTION = "experimental_adaptive_track_selection";
    private static final String KEY_EXPLICIT_CONTENT_ALLOWED = "explicit_content_allowed";
    private static final String KEY_FLAVOR_LAST = "key_audio_flavor_last_selection";
    private static final String KEY_FLAVOR_MODE_SELECTION = "key_audio_flavor_mode_selection";
    private static final String KEY_FORCED_BITRATE_ESTIMATE = "key_forced_bitrate_estimate";
    private static final String KEY_FORCED_TRACK_SELECTION_VARIANTS = "key_forced_track_selection_variants";
    private static final String KEY_FORCE_DATA_SAVER_ENABLED = "key_debug_data_saver_enabled";
    private static final String KEY_FORCE_TRACK_SELECTION_ENABLED = "key_force_track_selection_enabled";
    private static final String KEY_HIGH_BITRATE_ATMOS_ENABLED = "high_bitrate_atmos_enabled";
    private static final String KEY_HIGH_QUALITY_ON_CELLULAR_ENABLED = "high_quality_on_cellular_enabled";
    private static final String KEY_IS_BIT_STREAM_SWITCHING_ENABLED = "key_is_bit_stream_switching_enabled";
    private static final String KEY_IS_DEBUG_BUILD = "key_debug_is_debug_build";
    private static final String KEY_IS_PLAYBACK_CACHE_WRITABLE = "key_is_playback_cache_writable";
    private static final String KEY_LOCATION = "location";
    private static final String KEY_LOSSLESS_ENABLED = "key_lossless_enabled";
    private static final String KEY_MOVIE_MAX_RATING_ALLOWED = "max_movie_rating_allowed";
    private static final String KEY_PAF_FILE = "key_paf_file";
    private static final String KEY_PLAY_SUMMARY_FILE = "key_play_summary_file";
    private static final String KEY_PRIVATE_LISTENING_ENABLED = "private_listening_enabled";
    private static final String KEY_RENDERV2_ENABLED = "key_renderv2_enabled";
    private static final String KEY_SUBSCRIPTION_STATUS = "subscription_status";
    private static final String KEY_TV_SHOW_MAX_RATING_ALLOWED = "max_tv_show_rating_allowed";
    private static final String KEY_USE_CELLULAR_DATA = "key_use_cellular_data";
    private static final String KEY_USE_DEFAULT_BANDWIDTH_METER = "key_use_default_bandwidth_meter";
    private static final String KEY_VERSION = "version";
    private static final String KEY_VOLUME_NORMALIZATION_ENABLED = "key_volume_normalization_enabled";
    private static final String KEY_WIFI_AUDIO_QUALITY = "key_wifi_audio_quality";
    private static final String LICENSE_URL = "license_url";
    private static final int MAX_RATING_VALUE = 1000;
    public static final String PREFERENCES_FILE_NAME = "com.apple.android.music.playback_preferences";
    private static final String PREFERENCE_RESTRICT_MUSIC_VIDEO_CONTENT = "restrictMusicVideoContent";
    private static final String TAG = "MediaPlaybackPreferences";
    private static volatile MediaPlaybackPreferences instance;
    private ConnectivityChecker connectivityChecker;
    private final Set<Listener> listeners;
    PlaybackAudioConfiguration playbackAudioConfiguration;
    PlaybackStoreConfiguration playbackStoreConfiguration;
    private final SharedPreferences preferences;

    /* JADX INFO: compiled from: MusicApp */
    public enum FlavorSelection {
        DISABLED,
        LOWHIGH,
        RANDOM
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onAssetCacheSizeChanged();

        void onAudioQualityChanged();

        void onContentRestrictionPreferencesChanged();

        void onVolumeNormalizationChanged();
    }

    private MediaPlaybackPreferences() {
        SharedPreferences sharedPreferences = ((Context) C4446c.m6770h().m26776a().f2300a).getSharedPreferences(PREFERENCES_FILE_NAME, 0);
        this.preferences = sharedPreferences;
        sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.listeners = new CopyOnWriteArraySet();
        int i10 = sharedPreferences.getInt(KEY_VERSION, 0);
        if (i10 != 2) {
            onUpgrade(i10, 2);
            sharedPreferences.edit().putInt(KEY_VERSION, 2).apply();
        }
        this.playbackAudioConfiguration = new PlaybackAudioConfigurationImpl();
        this.playbackStoreConfiguration = PlaybackStoreConfigurationImpl.with(this);
    }

    @Keep
    public static MediaPlaybackPreferences getInstance() {
        if (instance == null) {
            synchronized (MediaPlaybackPreferences.class) {
                try {
                    if (instance == null) {
                        instance = new MediaPlaybackPreferences();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008e A[Catch: ClassCastException | IllegalArgumentException -> 0x0096, TryCatch #0 {ClassCastException | IllegalArgumentException -> 0x0096, blocks: (B:15:0x004a, B:17:0x008e, B:21:0x009a, B:23:0x00a3, B:24:0x00aa), top: B:29:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x009a A[Catch: ClassCastException | IllegalArgumentException -> 0x0096, TryCatch #0 {ClassCastException | IllegalArgumentException -> 0x0096, blocks: (B:15:0x004a, B:17:0x008e, B:21:0x009a, B:23:0x00a3, B:24:0x00aa), top: B:29:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a3 A[Catch: ClassCastException | IllegalArgumentException -> 0x0096, TryCatch #0 {ClassCastException | IllegalArgumentException -> 0x0096, blocks: (B:15:0x004a, B:17:0x008e, B:21:0x009a, B:23:0x00a3, B:24:0x00aa), top: B:29:0x004a }] */
    private void onUpgrade(int i10, int i11) {
        AudioQuality audioQuality;
        AudioQuality audioQuality2;
        DolbyAtmosState dolbyAtmosState;
        AudioQuality audioQualityValueOf;
        AudioQuality audioQualityValueOf2;
        DolbyAtmosState dolbyAtmosStateValueOf;
        SharedPreferences.Editor editorRemove;
        String str = TAG;
        Log.m20250d(str, "onUpgrade() oldVersion: " + i10 + ", newVersion: " + i11);
        debugLogPreferences();
        if (i10 != 0) {
            if (i10 == 1) {
                try {
                    audioQuality = AudioQuality.HIGH_EFFICIENCY;
                    audioQuality2 = AudioQuality.HIGH_QUALITY;
                    dolbyAtmosState = DolbyAtmosState.OFF;
                    String string = this.preferences.getString(KEY_CELLULAR_AUDIO_QUALITY, audioQuality.name());
                    String string2 = this.preferences.getString(KEY_WIFI_AUDIO_QUALITY, audioQuality2.name());
                    String string3 = this.preferences.getString(KEY_DOLBY_ATMOS_STATE, dolbyAtmosState.name());
                    audioQualityValueOf = AudioQuality.valueOf(string);
                    audioQualityValueOf2 = AudioQuality.valueOf(string2);
                    dolbyAtmosStateValueOf = DolbyAtmosState.valueOf(string3);
                    editorRemove = this.preferences.edit().remove(KEY_CELLULAR_AUDIO_QUALITY).remove(KEY_WIFI_AUDIO_QUALITY).remove(KEY_DOLBY_ATMOS_STATE);
                    if (audioQualityValueOf != audioQuality) {
                        editorRemove.putInt(KEY_CELLULAR_AUDIO_QUALITY, audioQualityValueOf.getValue());
                    }
                    if (audioQualityValueOf2 != audioQuality2) {
                        editorRemove.putInt(KEY_WIFI_AUDIO_QUALITY, audioQualityValueOf2.getValue());
                    }
                    if (dolbyAtmosStateValueOf != dolbyAtmosState) {
                        editorRemove.putInt(KEY_DOLBY_ATMOS_STATE, dolbyAtmosStateValueOf.getValue());
                    }
                    editorRemove.apply();
                    Log.m20250d(str, "onUpgrade() Successful upgrade from version 1");
                } catch (ClassCastException | IllegalArgumentException e10) {
                    Log.m20253e(TAG, "onUpgrade() Migration failed, clearing AudioQuality and SpatialAudio settings", e10);
                    this.preferences.edit().remove(KEY_CELLULAR_AUDIO_QUALITY).remove(KEY_WIFI_AUDIO_QUALITY).remove(KEY_DOLBY_ATMOS_STATE).apply();
                }
            }
        } else if (this.preferences.contains(KEY_CELLULAR_AUDIO_QUALITY) || this.preferences.contains(KEY_WIFI_AUDIO_QUALITY) || this.preferences.contains(KEY_DOLBY_ATMOS_STATE)) {
            Log.m20256w(str, "onUpgrade() found corrupted preferences, version is missing");
            audioQuality = AudioQuality.HIGH_EFFICIENCY;
            audioQuality2 = AudioQuality.HIGH_QUALITY;
            dolbyAtmosState = DolbyAtmosState.OFF;
            String string4 = this.preferences.getString(KEY_CELLULAR_AUDIO_QUALITY, audioQuality.name());
            String string5 = this.preferences.getString(KEY_WIFI_AUDIO_QUALITY, audioQuality2.name());
            String string6 = this.preferences.getString(KEY_DOLBY_ATMOS_STATE, dolbyAtmosState.name());
            audioQualityValueOf = AudioQuality.valueOf(string4);
            audioQualityValueOf2 = AudioQuality.valueOf(string5);
            dolbyAtmosStateValueOf = DolbyAtmosState.valueOf(string6);
            editorRemove = this.preferences.edit().remove(KEY_CELLULAR_AUDIO_QUALITY).remove(KEY_WIFI_AUDIO_QUALITY).remove(KEY_DOLBY_ATMOS_STATE);
            if (audioQualityValueOf != audioQuality) {
                editorRemove.putInt(KEY_CELLULAR_AUDIO_QUALITY, audioQualityValueOf.getValue());
            }
            if (audioQualityValueOf2 != audioQuality2) {
                editorRemove.putInt(KEY_WIFI_AUDIO_QUALITY, audioQualityValueOf2.getValue());
            }
            if (dolbyAtmosStateValueOf != dolbyAtmosState) {
                editorRemove.putInt(KEY_DOLBY_ATMOS_STATE, dolbyAtmosStateValueOf.getValue());
            }
            editorRemove.apply();
            Log.m20250d(str, "onUpgrade() Successful upgrade from version 1");
        }
        debugLogPreferences();
    }

    public static MediaPlaybackPreferences with(Context context) {
        return getInstance();
    }

    public void addListener(Listener listener) {
        this.listeners.add(listener);
    }

    public boolean areMusicVideosAllowed() {
        return this.preferences.getBoolean(PREFERENCE_RESTRICT_MUSIC_VIDEO_CONTENT, true);
    }

    public void clear() {
        this.preferences.edit().clear().putInt(KEY_VERSION, 2).apply();
    }

    public void clearDebugPreferences() {
        settFlavorModeSelected(FlavorSelection.DISABLED);
        setBitStreamSwitching(true);
        setUseDefaultBandwidthMeter(false);
        setExperimentalAdaptiveTrackSelectorEnabled(false);
        setPAFWriteToFile(false);
        setForceCellularDataSaverEnabled(false);
        setDebugDisplayAudioVariant(false);
        setAdaptiveVariantSelection(false);
        setDebugAlwaysPlayCached(false);
        this.preferences.edit().remove(KEY_DEBUG_REQUIRES_DELAY_ON_AUDIO_TRACK_RECONFIGURATION).apply();
    }

    public long getAgeVerificationExpirationDate() {
        return this.preferences.getLong(KEY_AGE_VERIFICATION_EXPIRATION_DATE, -1L);
    }

    public long getAssetCacheSize() {
        return this.preferences.getLong(KEY_ASSET_CACHE_SIZE, DEFAULT_ASSET_CACHE_SIZE);
    }

    @Keep
    public AudioQuality getCellularAudioQuality() {
        SharedPreferences sharedPreferences = this.preferences;
        AudioQuality audioQuality = AudioQuality.HIGH_EFFICIENCY;
        int i10 = sharedPreferences.getInt(KEY_CELLULAR_AUDIO_QUALITY, audioQuality.getValue());
        return isLosslessEnabled() ? (AudioQuality) Objects.requireNonNullElse(AudioQuality.fromValue(i10), audioQuality) : (AudioQuality) Objects.requireNonNullElse(AudioQuality.fromValue(Math.min(i10, AudioQuality.HIGH_QUALITY.getValue())), audioQuality);
    }

    public String getCertificateUrl() {
        return this.preferences.getString(CERTIFICATE_URL, "");
    }

    public int getCrossFadeDuration() {
        return this.preferences.getInt(KEY_CROSSFADE_DURATION, 6);
    }

    public int getCrossFadeState() {
        return this.preferences.getInt(KEY_CROSSFADE_STATE, this.playbackAudioConfiguration.isCrossfadeSupported() ? 0 : 2);
    }

    public int getCurrentEQPresetIdx() {
        return this.preferences.getInt(KEY_EQ_CURRENT_PRESET_IDX, 0);
    }

    @Keep
    public DolbyAtmosState getDolbyAtmosState() {
        SharedPreferences sharedPreferences = this.preferences;
        DolbyAtmosState dolbyAtmosState = DolbyAtmosState.OFF;
        return (DolbyAtmosState) Objects.requireNonNullElse(DolbyAtmosState.fromValue(sharedPreferences.getInt(KEY_DOLBY_ATMOS_STATE, dolbyAtmosState.getValue())), dolbyAtmosState);
    }

    public int getEQBassBoost() {
        return this.preferences.getInt(KEY_EQ_BASS_BOOST, 0);
    }

    public int getEQSurroundSound() {
        return this.preferences.getInt(KEY_EQ_SURROUND_SOUND, 0);
    }

    public FlavorSelection getFlavorModeSelected() {
        return FlavorSelection.values()[this.preferences.getInt(KEY_FLAVOR_MODE_SELECTION, FlavorSelection.DISABLED.ordinal())];
    }

    public long getForcedBitrateEstimate() {
        return this.preferences.getLong(KEY_FORCED_BITRATE_ESTIMATE, -1L);
    }

    public Set<String> getForcedTrackSelectionVariants() {
        return this.preferences.getStringSet(KEY_FORCED_TRACK_SELECTION_VARIANTS, Collections.EMPTY_SET);
    }

    public int getLastFlavorSelected() {
        return this.preferences.getInt(KEY_FLAVOR_LAST, FlavorSelection.DISABLED.ordinal());
    }

    public Pair<Double, Double> getLastKnownLocation() {
        String string = this.preferences.getString(KEY_LOCATION, null);
        if (string == null) {
            return null;
        }
        String[] strArrSplit = string.split(":");
        return new Pair<>(Double.valueOf(strArrSplit[0]), Double.valueOf(strArrSplit[1]));
    }

    public String getLicenseServerUrl() {
        return this.preferences.getString(LICENSE_URL, "");
    }

    public int getMovieMaxRatingAllowed() {
        return this.preferences.getInt(KEY_MOVIE_MAX_RATING_ALLOWED, 1000);
    }

    public int getSubscriptionStatus() {
        return this.preferences.getInt(KEY_SUBSCRIPTION_STATUS, 0);
    }

    public int getTvShowMaxRatingAllowed() {
        return this.preferences.getInt(KEY_TV_SHOW_MAX_RATING_ALLOWED, 1000);
    }

    public boolean getUseCellularData(Context context) {
        ConnectivityChecker connectivityChecker = this.connectivityChecker;
        if (connectivityChecker == null || connectivityChecker.isCellularAvailable()) {
            return this.preferences.getBoolean(KEY_USE_CELLULAR_DATA, true);
        }
        return false;
    }

    @Keep
    public AudioQuality getWifiAudioQuality() {
        if (isLosslessEnabled()) {
            SharedPreferences sharedPreferences = this.preferences;
            AudioQuality audioQuality = AudioQuality.LOSSLESS;
            return (AudioQuality) Objects.requireNonNullElse(AudioQuality.fromValue(sharedPreferences.getInt(KEY_WIFI_AUDIO_QUALITY, audioQuality.getValue())), audioQuality);
        }
        SharedPreferences sharedPreferences2 = this.preferences;
        AudioQuality audioQuality2 = AudioQuality.HIGH_QUALITY;
        return (AudioQuality) Objects.requireNonNullElse(AudioQuality.fromValue(Math.min(sharedPreferences2.getInt(KEY_WIFI_AUDIO_QUALITY, audioQuality2.getValue()), audioQuality2.getValue())), audioQuality2);
    }

    public boolean isAdaptiveVariantSelectionEnabled() {
        return this.preferences.getBoolean(KEY_DEBUG_ADAPTIVE_VARIANT_SELECTION, false);
    }

    @Keep
    public boolean isBitStreamSwitchingEnabled() {
        return this.preferences.getBoolean(KEY_IS_BIT_STREAM_SWITCHING_ENABLED, true);
    }

    @Keep
    public boolean isCellularDataEnabled() {
        return this.preferences.getBoolean(KEY_CELLULAR_DATA_ENABLED, true);
    }

    @Keep
    public boolean isCellularDataSaverEnabled() {
        return this.preferences.getBoolean(KEY_CELLULAR_DATA_SAVER_ENABLED, false);
    }

    public boolean isDebugAlwaysPlayCachedEnabled() {
        return this.preferences.getBoolean(KEY_DEBUG_ALWAYS_PLAY_CACHED, false);
    }

    public boolean isDebugBuild() {
        return this.preferences.getBoolean(KEY_IS_DEBUG_BUILD, false);
    }

    public boolean isDebugDisplayAudioVariantEnabled() {
        return this.preferences.getBoolean(KEY_DEBUG_DISPLAY_AUDIO_VARIANT, false);
    }

    public boolean isDebugRequiresDelayOnAudioTrackReconfigurationEnabled(boolean z10) {
        return this.preferences.getBoolean(KEY_DEBUG_REQUIRES_DELAY_ON_AUDIO_TRACK_RECONFIGURATION, z10);
    }

    public boolean isEQEnabled() {
        return this.preferences.getBoolean(KEY_EQ_ENABLED, false);
    }

    public boolean isEnhancedAudioEnabled() {
        return this.preferences.getBoolean(KEY_ENHANCED_AUDIO_ENABLED, false);
    }

    public boolean isEqualizerSupportChecked() {
        return this.preferences.getBoolean(KEY_EQUALIZER_SUPPORT_CHECKED, false);
    }

    public boolean isExperimentalAdaptiveTrackSelectorEnabled() {
        return this.preferences.getBoolean(KEY_EXPERIMENTAL_ADAPTIVE_TRACK_SELECTION, false);
    }

    public boolean isExplicitContentAllowed() {
        return this.preferences.getBoolean(KEY_EXPLICIT_CONTENT_ALLOWED, true);
    }

    public boolean isForceCellularDataSaverEnabled() {
        return this.preferences.getBoolean(KEY_FORCE_DATA_SAVER_ENABLED, false);
    }

    public boolean isForceTrackSelectionEnabled() {
        return this.preferences.getBoolean(KEY_FORCE_TRACK_SELECTION_ENABLED, false);
    }

    public boolean isHighBitrateAtmosEnabled() {
        return this.preferences.getBoolean(KEY_HIGH_BITRATE_ATMOS_ENABLED, false);
    }

    @Keep
    public boolean isHighQualityOnCellularEnabled() {
        return isCellularDataEnabled() && this.preferences.getBoolean(KEY_HIGH_QUALITY_ON_CELLULAR_ENABLED, false);
    }

    @Keep
    public boolean isLosslessEnabled() {
        return this.preferences.getBoolean(KEY_LOSSLESS_ENABLED, false);
    }

    public boolean isPAFWriteToFileEnabled() {
        return this.preferences.getBoolean(KEY_PAF_FILE, false);
    }

    public boolean isPlaySummaryWriteToFileEnabled() {
        return this.preferences.getBoolean(KEY_PLAY_SUMMARY_FILE, false);
    }

    public boolean isPlaybackCacheWritable() {
        return this.preferences.getBoolean(KEY_IS_PLAYBACK_CACHE_WRITABLE, true);
    }

    public boolean isPrivateListeningEnabled() {
        return this.preferences.getBoolean(KEY_PRIVATE_LISTENING_ENABLED, false);
    }

    public boolean isRenderV2Enabled() {
        return this.preferences.getBoolean(KEY_RENDERV2_ENABLED, true);
    }

    public boolean isVolumeNormalizationEnabled() {
        return this.preferences.getBoolean(KEY_VOLUME_NORMALIZATION_ENABLED, true);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (KEY_EXPLICIT_CONTENT_ALLOWED.equals(str) || KEY_MOVIE_MAX_RATING_ALLOWED.equals(str) || KEY_TV_SHOW_MAX_RATING_ALLOWED.equals(str)) {
            Iterator<Listener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onContentRestrictionPreferencesChanged();
            }
            return;
        }
        if (KEY_ASSET_CACHE_SIZE.equals(str)) {
            Iterator<Listener> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                it2.next().onAssetCacheSizeChanged();
            }
        } else if (KEY_LOSSLESS_ENABLED.equals(str) || KEY_WIFI_AUDIO_QUALITY.equals(str) || KEY_CELLULAR_AUDIO_QUALITY.equals(str) || KEY_FORCE_TRACK_SELECTION_ENABLED.equals(str) || KEY_FORCED_TRACK_SELECTION_VARIANTS.equals(str)) {
            Iterator<Listener> it3 = this.listeners.iterator();
            while (it3.hasNext()) {
                it3.next().onAudioQualityChanged();
            }
        } else if (KEY_VOLUME_NORMALIZATION_ENABLED.equals(str)) {
            Iterator<Listener> it4 = this.listeners.iterator();
            while (it4.hasNext()) {
                it4.next().onVolumeNormalizationChanged();
            }
        }
    }

    public void removeListener(Listener listener) {
        this.listeners.remove(listener);
    }

    public void setAdaptiveVariantSelection(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_DEBUG_ADAPTIVE_VARIANT_SELECTION, z10);
    }

    @Keep
    public void setAgeVerificationExpirationDate(long j10) {
        this.preferences.edit().putLong(KEY_AGE_VERIFICATION_EXPIRATION_DATE, j10).apply();
    }

    public void setAlwaysPlayHLS(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_ALWAYS_STREAM_HLS, z10);
    }

    public void setAssetCacheSize(long j10) {
        this.preferences.edit().putLong(KEY_ASSET_CACHE_SIZE, Math.max(0L, j10)).apply();
    }

    @Keep
    public void setBitStreamSwitching(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_IS_BIT_STREAM_SWITCHING_ENABLED, z10);
    }

    @Keep
    public void setCellularAudioQuality(AudioQuality audioQuality) {
        this.preferences.edit().putInt(KEY_CELLULAR_AUDIO_QUALITY, audioQuality.getValue()).apply();
        Log.m20250d(TAG, "Cellular audio quality - " + audioQuality);
    }

    @Keep
    public void setCellularDataEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_CELLULAR_DATA_ENABLED, z10);
        this.playbackStoreConfiguration.setCellularDataEnabled(z10);
    }

    @Keep
    public void setCellularDataSaverEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_CELLULAR_DATA_SAVER_ENABLED, z10);
    }

    public void setCertificateUrl(String str) {
        this.preferences.edit().putString(CERTIFICATE_URL, str).apply();
    }

    public void setConnectivityChecker(ConnectivityChecker connectivityChecker) {
        this.connectivityChecker = connectivityChecker;
    }

    public void setCrossFadeDuration(int i10) {
        if (i10 != getCrossFadeDuration()) {
            this.preferences.edit().putInt(KEY_CROSSFADE_DURATION, i10).apply();
        }
        Log.m20254i(TAG, "setCrossFadeDuration() duration: " + i10);
    }

    public void setCrossFadeState(int i10) {
        if (i10 != getCrossFadeState()) {
            this.preferences.edit().putInt(KEY_CROSSFADE_STATE, i10).apply();
        }
        Log.m20250d(TAG, "CrossFade State - " + i10);
    }

    public void setDebugAlwaysPlayCached(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_DEBUG_ALWAYS_PLAY_CACHED, z10);
    }

    public void setDebugDisplayAudioVariant(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_DEBUG_DISPLAY_AUDIO_VARIANT, z10);
    }

    public void setDebugIsBuild(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_IS_DEBUG_BUILD, z10);
    }

    public void setDebugRequiresDelayOnAudioTrackReconfiguration(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_DEBUG_REQUIRES_DELAY_ON_AUDIO_TRACK_RECONFIGURATION, z10);
    }

    @Keep
    public void setDolbyAtmosState(DolbyAtmosState dolbyAtmosState) {
        this.preferences.edit().putInt(KEY_DOLBY_ATMOS_STATE, dolbyAtmosState.getValue()).apply();
        Log.m20250d(TAG, "setDolbyAtmosState() dolbyAtmosState: " + dolbyAtmosState);
        Iterator<Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onAudioQualityChanged();
        }
    }

    public void setEQBassBoost(int i10) {
        this.preferences.edit().putInt(KEY_EQ_BASS_BOOST, i10).apply();
    }

    public void setEQCurrentPresetIdx(int i10) {
        this.preferences.edit().putInt(KEY_EQ_CURRENT_PRESET_IDX, i10).apply();
    }

    public void setEQEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_EQ_ENABLED, z10);
    }

    public void setEQSurroundSound(int i10) {
        this.preferences.edit().putInt(KEY_EQ_SURROUND_SOUND, i10).apply();
    }

    public void setEnhancedAudioEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_ENHANCED_AUDIO_ENABLED, z10);
    }

    public void setEqualizerSupportChecked(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_EQUALIZER_SUPPORT_CHECKED, z10);
    }

    public void setExperimentalAdaptiveTrackSelectorEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_EXPERIMENTAL_ADAPTIVE_TRACK_SELECTION, z10);
    }

    public void setExplicitContentAllowed(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_EXPLICIT_CONTENT_ALLOWED, z10);
    }

    public void setForceCellularDataSaverEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_FORCE_DATA_SAVER_ENABLED, z10);
    }

    public void setForceTrackSelectionEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_FORCE_TRACK_SELECTION_ENABLED, z10);
    }

    public void setForcedBitrateEstimate(long j10) {
        this.preferences.edit().putLong(KEY_FORCED_BITRATE_ESTIMATE, j10).apply();
    }

    public void setForcedTrackSelectionVariants(Set<String> set) {
        this.preferences.edit().putStringSet(KEY_FORCED_TRACK_SELECTION_VARIANTS, set).apply();
    }

    public void setHighBitrateAtmosEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_HIGH_BITRATE_ATMOS_ENABLED, z10);
    }

    @Keep
    public void setHighQualityOnCellularEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_HIGH_QUALITY_ON_CELLULAR_ENABLED, z10);
    }

    public void setLastFlavorSelected(int i10) {
        this.preferences.edit().putInt(KEY_FLAVOR_LAST, i10).apply();
    }

    public void setLicenseServerUrl(String str) {
        this.preferences.edit().putString(LICENSE_URL, str).apply();
    }

    @Keep
    public void setLosslessEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_LOSSLESS_ENABLED, z10);
    }

    public void setMovieMaxRatingAllowed(int i10) {
        this.preferences.edit().putInt(KEY_MOVIE_MAX_RATING_ALLOWED, i10).apply();
    }

    public void setMusicVideosAllowed(boolean z10) {
        C1960w.m3267c(this.preferences, PREFERENCE_RESTRICT_MUSIC_VIDEO_CONTENT, z10);
    }

    public void setPAFWriteToFile(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_PAF_FILE, z10);
        this.preferences.edit().commit();
    }

    public void setPlaySummaryWriteToFile(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_PLAY_SUMMARY_FILE, z10);
    }

    public void setPlaybackCacheWritable(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_IS_PLAYBACK_CACHE_WRITABLE, z10);
    }

    public void setPlaybackUseCellular(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_USE_CELLULAR_DATA, z10);
    }

    public void setPrivateListeningEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_PRIVATE_LISTENING_ENABLED, z10);
    }

    public void setRenderV2Enabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_RENDERV2_ENABLED, z10);
        this.preferences.edit().apply();
    }

    public void setSubscriptionStatus(int i10) {
        this.preferences.edit().putInt(KEY_SUBSCRIPTION_STATUS, i10).apply();
    }

    public void setTvShowMaxRatingAllowed(int i10) {
        this.preferences.edit().putInt(KEY_TV_SHOW_MAX_RATING_ALLOWED, i10).apply();
    }

    public void setUseDefaultBandwidthMeter(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_USE_DEFAULT_BANDWIDTH_METER, z10);
    }

    public void setVolumeNormalizationEnabled(boolean z10) {
        C1960w.m3267c(this.preferences, KEY_VOLUME_NORMALIZATION_ENABLED, z10);
    }

    @Keep
    public void setWifiAudioQuality(AudioQuality audioQuality) {
        this.preferences.edit().putInt(KEY_WIFI_AUDIO_QUALITY, audioQuality.getValue()).apply();
        Log.m20250d(TAG, "Wifi audio quality - " + audioQuality);
    }

    public void settFlavorModeSelected(FlavorSelection flavorSelection) {
        this.preferences.edit().putInt(KEY_FLAVOR_MODE_SELECTION, flavorSelection.ordinal()).apply();
    }

    public boolean shouldAlwaysPlayHLS() {
        return this.preferences.getBoolean(KEY_ALWAYS_STREAM_HLS, false);
    }

    public boolean useDefaultBandwidthMeter() {
        return this.preferences.getBoolean(KEY_USE_DEFAULT_BANDWIDTH_METER, false);
    }

    private void debugLogPreferences() {
    }
}
