package com.apple.android.music.playback.preferences;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPlaybackPreferences implements android.content.SharedPreferences.OnSharedPreferenceChangeListener {
    private static final java.lang.String CERTIFICATE_URL = "certificate_url";
    private static final int CURRENT_VERSION = 2;
    private static final long DEFAULT_ASSET_CACHE_SIZE = 200000000;
    public static final int DEFAULT_CROSSFADE_DURATION = 6;
    public static final boolean DEFAULT_VOLUME_NORMALIZATION_SETTING = true;
    public static final java.lang.String KEY_AGE_VERIFICATION_EXPIRATION_DATE = "age_verification_expiration_date";
    private static final java.lang.String KEY_ALWAYS_STREAM_HLS = "key_always_stream_hls";
    private static final java.lang.String KEY_ASSET_CACHE_SIZE = "asset_cache_size";
    private static final java.lang.String KEY_CELLULAR_AUDIO_QUALITY = "key_cellular_audio_quality";
    private static final java.lang.String KEY_CELLULAR_DATA_ENABLED = "cellular_data_enabled";
    private static final java.lang.String KEY_CELLULAR_DATA_SAVER_ENABLED = "cellular_data_saver_enabled";
    private static final java.lang.String KEY_CROSSFADE_DURATION = "crossfade_duration";
    private static final java.lang.String KEY_CROSSFADE_STATE = "key_crossfade_state";
    private static final java.lang.String KEY_DEBUG_ADAPTIVE_VARIANT_SELECTION = "key_debug_adaptive_variant_selection";
    private static final java.lang.String KEY_DEBUG_ALWAYS_PLAY_CACHED = "key_debug_always_play_cached";
    private static final java.lang.String KEY_DEBUG_DISPLAY_AUDIO_VARIANT = "key_debug_display_audio_variant";
    private static final java.lang.String KEY_DEBUG_REQUIRES_DELAY_ON_AUDIO_TRACK_RECONFIGURATION = "key_debug_requires_delay_on_audio_track_reconfiguration";
    private static final java.lang.String KEY_DOLBY_ATMOS_STATE = "key_dolby_atmos_state";
    private static final java.lang.String KEY_ENHANCED_AUDIO_ENABLED = "key_enhanced_audio_enabled";
    private static final java.lang.String KEY_EQUALIZER_SUPPORT_CHECKED = "key_eq_support_checked";
    private static final java.lang.String KEY_EQ_BASS_BOOST = "key_eq_bass_boost";
    private static final java.lang.String KEY_EQ_CURRENT_PRESET_IDX = "key_eq_current_preset_idx";
    private static final java.lang.String KEY_EQ_ENABLED = "key_eq_enabled";
    private static final java.lang.String KEY_EQ_SURROUND_SOUND = "key_eq_surround_sound";
    private static final java.lang.String KEY_EXPERIMENTAL_ADAPTIVE_TRACK_SELECTION = "experimental_adaptive_track_selection";
    private static final java.lang.String KEY_EXPLICIT_CONTENT_ALLOWED = "explicit_content_allowed";
    private static final java.lang.String KEY_FLAVOR_LAST = "key_audio_flavor_last_selection";
    private static final java.lang.String KEY_FLAVOR_MODE_SELECTION = "key_audio_flavor_mode_selection";
    private static final java.lang.String KEY_FORCED_BITRATE_ESTIMATE = "key_forced_bitrate_estimate";
    private static final java.lang.String KEY_FORCED_TRACK_SELECTION_VARIANTS = "key_forced_track_selection_variants";
    private static final java.lang.String KEY_FORCE_DATA_SAVER_ENABLED = "key_debug_data_saver_enabled";
    private static final java.lang.String KEY_FORCE_TRACK_SELECTION_ENABLED = "key_force_track_selection_enabled";
    private static final java.lang.String KEY_HIGH_BITRATE_ATMOS_ENABLED = "high_bitrate_atmos_enabled";
    private static final java.lang.String KEY_HIGH_QUALITY_ON_CELLULAR_ENABLED = "high_quality_on_cellular_enabled";
    private static final java.lang.String KEY_IS_BIT_STREAM_SWITCHING_ENABLED = "key_is_bit_stream_switching_enabled";
    private static final java.lang.String KEY_IS_DEBUG_BUILD = "key_debug_is_debug_build";
    private static final java.lang.String KEY_IS_PLAYBACK_CACHE_WRITABLE = "key_is_playback_cache_writable";
    private static final java.lang.String KEY_LOCATION = "location";
    private static final java.lang.String KEY_LOSSLESS_ENABLED = "key_lossless_enabled";
    private static final java.lang.String KEY_MOVIE_MAX_RATING_ALLOWED = "max_movie_rating_allowed";
    private static final java.lang.String KEY_PAF_FILE = "key_paf_file";
    private static final java.lang.String KEY_PLAY_SUMMARY_FILE = "key_play_summary_file";
    private static final java.lang.String KEY_PRIVATE_LISTENING_ENABLED = "private_listening_enabled";
    private static final java.lang.String KEY_RENDERV2_ENABLED = "key_renderv2_enabled";
    private static final java.lang.String KEY_SUBSCRIPTION_STATUS = "subscription_status";
    private static final java.lang.String KEY_TV_SHOW_MAX_RATING_ALLOWED = "max_tv_show_rating_allowed";
    private static final java.lang.String KEY_USE_CELLULAR_DATA = "key_use_cellular_data";
    private static final java.lang.String KEY_USE_DEFAULT_BANDWIDTH_METER = "key_use_default_bandwidth_meter";
    private static final java.lang.String KEY_VERSION = "version";
    private static final java.lang.String KEY_VOLUME_NORMALIZATION_ENABLED = "key_volume_normalization_enabled";
    private static final java.lang.String KEY_WIFI_AUDIO_QUALITY = "key_wifi_audio_quality";
    private static final java.lang.String LICENSE_URL = "license_url";
    private static final int MAX_RATING_VALUE = 1000;
    public static final java.lang.String PREFERENCES_FILE_NAME = "com.apple.android.music.playback_preferences";
    private static final java.lang.String PREFERENCE_RESTRICT_MUSIC_VIDEO_CONTENT = "restrictMusicVideoContent";
    private static final java.lang.String TAG = "MediaPlaybackPreferences";
    private static volatile com.apple.android.music.playback.preferences.MediaPlaybackPreferences instance;
    private com.apple.android.music.playback.connectivity.ConnectivityChecker connectivityChecker;
    private final java.util.Set<com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener> listeners;
    com.apple.android.music.playback.configurations.PlaybackAudioConfiguration playbackAudioConfiguration;
    com.apple.android.music.playback.configurations.PlaybackStoreConfiguration playbackStoreConfiguration;
    private final android.content.SharedPreferences preferences;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum FlavorSelection extends java.lang.Enum<com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection> {
        private static final /* synthetic */ com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection[] $VALUES = null;
        public static final com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection DISABLED = null;
        public static final com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection LOWHIGH = null;
        public static final com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection RANDOM = null;

        private static /* synthetic */ com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection[] $values() {
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.DISABLED
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.LOWHIGH
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.RANDOM
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection[] r0 = new com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r0 = new com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection
                java.lang.String r1 = "DISABLED"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.DISABLED = r0
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r0 = new com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection
                java.lang.String r1 = "LOWHIGH"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.LOWHIGH = r0
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r0 = new com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection
                java.lang.String r1 = "RANDOM"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.RANDOM = r0
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection[] r0 = $values()
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.$VALUES = r0
                return
        }

        private FlavorSelection(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection> r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r1 = (com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection) r1
                return r1
        }

        public static com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection[] values() {
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection[] r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection[] r0 = (com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onAssetCacheSizeChanged();

        void onAudioQualityChanged();

        void onContentRestrictionPreferencesChanged();

        void onVolumeNormalizationChanged();
    }

    private MediaPlaybackPreferences() {
            r4 = this;
            r4.<init>()
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            java.lang.String r1 = "com.apple.android.music.playback_preferences"
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            r4.preferences = r0
            r0.registerOnSharedPreferenceChangeListener(r4)
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>()
            r4.listeners = r1
            java.lang.String r1 = "version"
            int r2 = r0.getInt(r1, r2)
            r3 = 2
            if (r2 == r3) goto L39
            r4.onUpgrade(r2, r3)
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.putInt(r1, r3)
            r0.apply()
        L39:
            com.apple.android.music.playback.configuration.PlaybackAudioConfigurationImpl r0 = new com.apple.android.music.playback.configuration.PlaybackAudioConfigurationImpl
            r0.<init>()
            r4.playbackAudioConfiguration = r0
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r0 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.with(r4)
            r4.playbackStoreConfiguration = r0
            return
    }

    private void debugLogPreferences() {
            r0 = this;
            return
    }

    @androidx.annotation.Keep
    public static com.apple.android.music.playback.preferences.MediaPlaybackPreferences getInstance() {
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.instance
            if (r0 != 0) goto L19
            java.lang.Class<com.apple.android.music.playback.preferences.MediaPlaybackPreferences> r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.class
            monitor-enter(r0)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.instance     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = new com.apple.android.music.playback.preferences.MediaPlaybackPreferences     // Catch: java.lang.Throwable -> L13
            r1.<init>()     // Catch: java.lang.Throwable -> L13
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences.instance = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r1 = move-exception
            goto L17
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            goto L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
        L19:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.instance
            return r0
    }

    private void onUpgrade(int r10, int r11) {
            r9 = this;
            java.lang.String r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "onUpgrade() oldVersion: "
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r2 = ", newVersion: "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            com.google.android.exoplayer2.util.Log.d(r0, r11)
            r9.debugLogPreferences()
            java.lang.String r11 = "key_dolby_atmos_state"
            java.lang.String r1 = "key_wifi_audio_quality"
            java.lang.String r2 = "key_cellular_audio_quality"
            if (r10 == 0) goto L2b
            r3 = 1
            if (r10 == r3) goto L4a
            goto Lcf
        L2b:
            android.content.SharedPreferences r10 = r9.preferences
            boolean r10 = r10.contains(r2)
            if (r10 != 0) goto L45
            android.content.SharedPreferences r10 = r9.preferences
            boolean r10 = r10.contains(r1)
            if (r10 != 0) goto L45
            android.content.SharedPreferences r10 = r9.preferences
            boolean r10 = r10.contains(r11)
            if (r10 != 0) goto L45
            goto Lcf
        L45:
            java.lang.String r10 = "onUpgrade() found corrupted preferences, version is missing"
            com.google.android.exoplayer2.util.Log.w(r0, r10)
        L4a:
            com.apple.android.music.playback.model.AudioQuality r10 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY     // Catch: java.lang.Throwable -> L96
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY     // Catch: java.lang.Throwable -> L96
            com.apple.android.music.playback.model.DolbyAtmosState r4 = com.apple.android.music.playback.model.DolbyAtmosState.OFF     // Catch: java.lang.Throwable -> L96
            android.content.SharedPreferences r5 = r9.preferences     // Catch: java.lang.Throwable -> L96
            java.lang.String r6 = r10.name()     // Catch: java.lang.Throwable -> L96
            java.lang.String r5 = r5.getString(r2, r6)     // Catch: java.lang.Throwable -> L96
            android.content.SharedPreferences r6 = r9.preferences     // Catch: java.lang.Throwable -> L96
            java.lang.String r7 = r3.name()     // Catch: java.lang.Throwable -> L96
            java.lang.String r6 = r6.getString(r1, r7)     // Catch: java.lang.Throwable -> L96
            android.content.SharedPreferences r7 = r9.preferences     // Catch: java.lang.Throwable -> L96
            java.lang.String r8 = r4.name()     // Catch: java.lang.Throwable -> L96
            java.lang.String r7 = r7.getString(r11, r8)     // Catch: java.lang.Throwable -> L96
            com.apple.android.music.playback.model.AudioQuality r5 = com.apple.android.music.playback.model.AudioQuality.valueOf(r5)     // Catch: java.lang.Throwable -> L96
            com.apple.android.music.playback.model.AudioQuality r6 = com.apple.android.music.playback.model.AudioQuality.valueOf(r6)     // Catch: java.lang.Throwable -> L96
            com.apple.android.music.playback.model.DolbyAtmosState r7 = com.apple.android.music.playback.model.DolbyAtmosState.valueOf(r7)     // Catch: java.lang.Throwable -> L96
            android.content.SharedPreferences r8 = r9.preferences     // Catch: java.lang.Throwable -> L96
            android.content.SharedPreferences$Editor r8 = r8.edit()     // Catch: java.lang.Throwable -> L96
            android.content.SharedPreferences$Editor r8 = r8.remove(r2)     // Catch: java.lang.Throwable -> L96
            android.content.SharedPreferences$Editor r8 = r8.remove(r1)     // Catch: java.lang.Throwable -> L96
            android.content.SharedPreferences$Editor r8 = r8.remove(r11)     // Catch: java.lang.Throwable -> L96
            if (r5 == r10) goto L98
            int r10 = r5.getValue()     // Catch: java.lang.Throwable -> L96
            r8.putInt(r2, r10)     // Catch: java.lang.Throwable -> L96
            goto L98
        L96:
            r10 = move-exception
            goto Lb3
        L98:
            if (r6 == r3) goto La1
            int r10 = r6.getValue()     // Catch: java.lang.Throwable -> L96
            r8.putInt(r1, r10)     // Catch: java.lang.Throwable -> L96
        La1:
            if (r7 == r4) goto Laa
            int r10 = r7.getValue()     // Catch: java.lang.Throwable -> L96
            r8.putInt(r11, r10)     // Catch: java.lang.Throwable -> L96
        Laa:
            r8.apply()     // Catch: java.lang.Throwable -> L96
            java.lang.String r10 = "onUpgrade() Successful upgrade from version 1"
            com.google.android.exoplayer2.util.Log.d(r0, r10)     // Catch: java.lang.Throwable -> L96
            goto Lcf
        Lb3:
            java.lang.String r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.TAG
            java.lang.String r3 = "onUpgrade() Migration failed, clearing AudioQuality and SpatialAudio settings"
            com.google.android.exoplayer2.util.Log.e(r0, r3, r10)
            android.content.SharedPreferences r10 = r9.preferences
            android.content.SharedPreferences$Editor r10 = r10.edit()
            android.content.SharedPreferences$Editor r10 = r10.remove(r2)
            android.content.SharedPreferences$Editor r10 = r10.remove(r1)
            android.content.SharedPreferences$Editor r10 = r10.remove(r11)
            r10.apply()
        Lcf:
            r9.debugLogPreferences()
            return
    }

    public static com.apple.android.music.playback.preferences.MediaPlaybackPreferences with(android.content.Context r0) {
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = getInstance()
            return r0
    }

    public void addListener(com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    public boolean areMusicVideosAllowed() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "restrictMusicVideoContent"
            r1 = 1
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public void clear() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            android.content.SharedPreferences$Editor r2 = r2.edit()
            android.content.SharedPreferences$Editor r2 = r2.clear()
            java.lang.String r0 = "version"
            r1 = 2
            android.content.SharedPreferences$Editor r2 = r2.putInt(r0, r1)
            r2.apply()
            return
    }

    public void clearDebugPreferences() {
            r1 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.DISABLED
            r1.settFlavorModeSelected(r0)
            r0 = 1
            r1.setBitStreamSwitching(r0)
            r0 = 0
            r1.setUseDefaultBandwidthMeter(r0)
            r1.setExperimentalAdaptiveTrackSelectorEnabled(r0)
            r1.setPAFWriteToFile(r0)
            r1.setForceCellularDataSaverEnabled(r0)
            r1.setDebugDisplayAudioVariant(r0)
            r1.setAdaptiveVariantSelection(r0)
            r1.setDebugAlwaysPlayCached(r0)
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "key_debug_requires_delay_on_audio_track_reconfiguration"
            android.content.SharedPreferences$Editor r1 = r1.remove(r0)
            r1.apply()
            return
    }

    public long getAgeVerificationExpirationDate() {
            r3 = this;
            android.content.SharedPreferences r3 = r3.preferences
            java.lang.String r0 = "age_verification_expiration_date"
            r1 = -1
            long r0 = r3.getLong(r0, r1)
            return r0
    }

    public long getAssetCacheSize() {
            r3 = this;
            android.content.SharedPreferences r3 = r3.preferences
            java.lang.String r0 = "asset_cache_size"
            r1 = 200000000(0xbebc200, double:9.8813129E-316)
            long r0 = r3.getLong(r0, r1)
            return r0
    }

    @androidx.annotation.Keep
    public com.apple.android.music.playback.model.AudioQuality getCellularAudioQuality() {
            r4 = this;
            android.content.SharedPreferences r0 = r4.preferences
            com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY
            int r2 = r1.getValue()
            java.lang.String r3 = "key_cellular_audio_quality"
            int r0 = r0.getInt(r3, r2)
            boolean r4 = r4.isLosslessEnabled()
            if (r4 == 0) goto L1f
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.fromValue(r0)
            java.lang.Object r4 = java.util.Objects.requireNonNullElse(r4, r1)
            com.apple.android.music.playback.model.AudioQuality r4 = (com.apple.android.music.playback.model.AudioQuality) r4
            return r4
        L1f:
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            int r4 = r4.getValue()
            int r4 = java.lang.Math.min(r0, r4)
            com.apple.android.music.playback.model.AudioQuality r4 = com.apple.android.music.playback.model.AudioQuality.fromValue(r4)
            java.lang.Object r4 = java.util.Objects.requireNonNullElse(r4, r1)
            com.apple.android.music.playback.model.AudioQuality r4 = (com.apple.android.music.playback.model.AudioQuality) r4
            return r4
    }

    public java.lang.String getCertificateUrl() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "certificate_url"
            java.lang.String r1 = ""
            java.lang.String r2 = r2.getString(r0, r1)
            return r2
    }

    public int getCrossFadeDuration() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "crossfade_duration"
            r1 = 6
            int r2 = r2.getInt(r0, r1)
            return r2
    }

    public int getCrossFadeState() {
            r2 = this;
            android.content.SharedPreferences r0 = r2.preferences
            com.apple.android.music.playback.configurations.PlaybackAudioConfiguration r2 = r2.playbackAudioConfiguration
            boolean r2 = r2.isCrossfadeSupported()
            if (r2 == 0) goto Lc
            r2 = 0
            goto Ld
        Lc:
            r2 = 2
        Ld:
            java.lang.String r1 = "key_crossfade_state"
            int r2 = r0.getInt(r1, r2)
            return r2
    }

    public int getCurrentEQPresetIdx() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_eq_current_preset_idx"
            r1 = 0
            int r2 = r2.getInt(r0, r1)
            return r2
    }

    @androidx.annotation.Keep
    public com.apple.android.music.playback.model.DolbyAtmosState getDolbyAtmosState() {
            r3 = this;
            android.content.SharedPreferences r3 = r3.preferences
            com.apple.android.music.playback.model.DolbyAtmosState r0 = com.apple.android.music.playback.model.DolbyAtmosState.OFF
            int r1 = r0.getValue()
            java.lang.String r2 = "key_dolby_atmos_state"
            int r3 = r3.getInt(r2, r1)
            com.apple.android.music.playback.model.DolbyAtmosState r3 = com.apple.android.music.playback.model.DolbyAtmosState.fromValue(r3)
            java.lang.Object r3 = java.util.Objects.requireNonNullElse(r3, r0)
            com.apple.android.music.playback.model.DolbyAtmosState r3 = (com.apple.android.music.playback.model.DolbyAtmosState) r3
            return r3
    }

    public int getEQBassBoost() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_eq_bass_boost"
            r1 = 0
            int r2 = r2.getInt(r0, r1)
            return r2
    }

    public int getEQSurroundSound() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_eq_surround_sound"
            r1 = 0
            int r2 = r2.getInt(r0, r1)
            return r2
    }

    public com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection getFlavorModeSelected() {
            r3 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection[] r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.values()
            android.content.SharedPreferences r3 = r3.preferences
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.DISABLED
            int r1 = r1.ordinal()
            java.lang.String r2 = "key_audio_flavor_mode_selection"
            int r3 = r3.getInt(r2, r1)
            r3 = r0[r3]
            return r3
    }

    public long getForcedBitrateEstimate() {
            r3 = this;
            android.content.SharedPreferences r3 = r3.preferences
            java.lang.String r0 = "key_forced_bitrate_estimate"
            r1 = -1
            long r0 = r3.getLong(r0, r1)
            return r0
    }

    public java.util.Set<java.lang.String> getForcedTrackSelectionVariants() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_forced_track_selection_variants"
            java.util.Set r1 = java.util.Collections.EMPTY_SET
            java.util.Set r2 = r2.getStringSet(r0, r1)
            return r2
    }

    public int getLastFlavorSelected() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.DISABLED
            int r0 = r0.ordinal()
            java.lang.String r1 = "key_audio_flavor_last_selection"
            int r2 = r2.getInt(r1, r0)
            return r2
    }

    public android.util.Pair<java.lang.Double, java.lang.Double> getLastKnownLocation() {
            r3 = this;
            android.content.SharedPreferences r3 = r3.preferences
            java.lang.String r0 = "location"
            r1 = 0
            java.lang.String r3 = r3.getString(r0, r1)
            if (r3 == 0) goto L25
            java.lang.String r0 = ":"
            java.lang.String[] r3 = r3.split(r0)
            android.util.Pair r0 = new android.util.Pair
            r1 = 0
            r1 = r3[r1]
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r2 = 1
            r3 = r3[r2]
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r0.<init>(r1, r3)
            return r0
        L25:
            return r1
    }

    public java.lang.String getLicenseServerUrl() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "license_url"
            java.lang.String r1 = ""
            java.lang.String r2 = r2.getString(r0, r1)
            return r2
    }

    public int getMovieMaxRatingAllowed() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "max_movie_rating_allowed"
            r1 = 1000(0x3e8, float:1.401E-42)
            int r2 = r2.getInt(r0, r1)
            return r2
    }

    public int getSubscriptionStatus() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "subscription_status"
            r1 = 0
            int r2 = r2.getInt(r0, r1)
            return r2
    }

    public int getTvShowMaxRatingAllowed() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "max_tv_show_rating_allowed"
            r1 = 1000(0x3e8, float:1.401E-42)
            int r2 = r2.getInt(r0, r1)
            return r2
    }

    public boolean getUseCellularData(android.content.Context r2) {
            r1 = this;
            com.apple.android.music.playback.connectivity.ConnectivityChecker r2 = r1.connectivityChecker
            if (r2 == 0) goto Lc
            boolean r2 = r2.isCellularAvailable()
            if (r2 != 0) goto Lc
            r1 = 0
            return r1
        Lc:
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r2 = "key_use_cellular_data"
            r0 = 1
            boolean r1 = r1.getBoolean(r2, r0)
            return r1
    }

    @androidx.annotation.Keep
    public com.apple.android.music.playback.model.AudioQuality getWifiAudioQuality() {
            r3 = this;
            boolean r0 = r3.isLosslessEnabled()
            java.lang.String r1 = "key_wifi_audio_quality"
            if (r0 == 0) goto L1f
            android.content.SharedPreferences r3 = r3.preferences
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            int r2 = r0.getValue()
            int r3 = r3.getInt(r1, r2)
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.fromValue(r3)
            java.lang.Object r3 = java.util.Objects.requireNonNullElse(r3, r0)
            com.apple.android.music.playback.model.AudioQuality r3 = (com.apple.android.music.playback.model.AudioQuality) r3
            return r3
        L1f:
            android.content.SharedPreferences r3 = r3.preferences
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            int r2 = r0.getValue()
            int r3 = r3.getInt(r1, r2)
            int r1 = r0.getValue()
            int r3 = java.lang.Math.min(r3, r1)
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.fromValue(r3)
            java.lang.Object r3 = java.util.Objects.requireNonNullElse(r3, r0)
            com.apple.android.music.playback.model.AudioQuality r3 = (com.apple.android.music.playback.model.AudioQuality) r3
            return r3
    }

    public boolean isAdaptiveVariantSelectionEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_debug_adaptive_variant_selection"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    @androidx.annotation.Keep
    public boolean isBitStreamSwitchingEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_is_bit_stream_switching_enabled"
            r1 = 1
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    @androidx.annotation.Keep
    public boolean isCellularDataEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "cellular_data_enabled"
            r1 = 1
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    @androidx.annotation.Keep
    public boolean isCellularDataSaverEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "cellular_data_saver_enabled"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isDebugAlwaysPlayCachedEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_debug_always_play_cached"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isDebugBuild() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_debug_is_debug_build"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isDebugDisplayAudioVariantEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_debug_display_audio_variant"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isDebugRequiresDelayOnAudioTrackReconfigurationEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_debug_requires_delay_on_audio_track_reconfiguration"
            boolean r1 = r1.getBoolean(r0, r2)
            return r1
    }

    public boolean isEQEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_eq_enabled"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isEnhancedAudioEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_enhanced_audio_enabled"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isEqualizerSupportChecked() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_eq_support_checked"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isExperimentalAdaptiveTrackSelectorEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "experimental_adaptive_track_selection"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isExplicitContentAllowed() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "explicit_content_allowed"
            r1 = 1
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isForceCellularDataSaverEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_debug_data_saver_enabled"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isForceTrackSelectionEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_force_track_selection_enabled"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isHighBitrateAtmosEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "high_bitrate_atmos_enabled"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    @androidx.annotation.Keep
    public boolean isHighQualityOnCellularEnabled() {
            r2 = this;
            boolean r0 = r2.isCellularDataEnabled()
            r1 = 0
            if (r0 == 0) goto L13
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "high_quality_on_cellular_enabled"
            boolean r2 = r2.getBoolean(r0, r1)
            if (r2 == 0) goto L13
            r2 = 1
            return r2
        L13:
            return r1
    }

    @androidx.annotation.Keep
    public boolean isLosslessEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_lossless_enabled"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isPAFWriteToFileEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_paf_file"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isPlaySummaryWriteToFileEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_play_summary_file"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isPlaybackCacheWritable() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_is_playback_cache_writable"
            r1 = 1
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isPrivateListeningEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "private_listening_enabled"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isRenderV2Enabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_renderv2_enabled"
            r1 = 1
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean isVolumeNormalizationEnabled() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_volume_normalization_enabled"
            r1 = 1
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(android.content.SharedPreferences r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r1 = "explicit_content_allowed"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L95
            java.lang.String r1 = "max_movie_rating_allowed"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L95
            java.lang.String r1 = "max_tv_show_rating_allowed"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L1a
            goto L95
        L1a:
            java.lang.String r1 = "asset_cache_size"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L38
            java.util.Set<com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lab
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener r1 = (com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener) r1
            r1.onAssetCacheSizeChanged()
            goto L28
        L38:
            java.lang.String r1 = "key_lossless_enabled"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7f
            java.lang.String r1 = "key_wifi_audio_quality"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7f
            java.lang.String r1 = "key_cellular_audio_quality"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7f
            java.lang.String r1 = "key_force_track_selection_enabled"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7f
            java.lang.String r1 = "key_forced_track_selection_variants"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L61
            goto L7f
        L61:
            java.lang.String r1 = "key_volume_normalization_enabled"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lab
            java.util.Set<com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        L6f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lab
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener r1 = (com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener) r1
            r1.onVolumeNormalizationChanged()
            goto L6f
        L7f:
            java.util.Set<com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        L85:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lab
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener r1 = (com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener) r1
            r1.onAudioQualityChanged()
            goto L85
        L95:
            java.util.Set<com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener> r0 = r0.listeners
            java.util.Iterator r0 = r0.iterator()
        L9b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lab
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener r1 = (com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener) r1
            r1.onContentRestrictionPreferencesChanged()
            goto L9b
        Lab:
            return
    }

    public void removeListener(com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    public void setAdaptiveVariantSelection(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_debug_adaptive_variant_selection"
            Hd.w.c(r1, r0, r2)
            return
    }

    @androidx.annotation.Keep
    public void setAgeVerificationExpirationDate(long r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "age_verification_expiration_date"
            android.content.SharedPreferences$Editor r1 = r1.putLong(r0, r2)
            r1.apply()
            return
    }

    public void setAlwaysPlayHLS(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_always_stream_hls"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setAssetCacheSize(long r3) {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r0 = 0
            long r3 = java.lang.Math.max(r0, r3)
            java.lang.String r0 = "asset_cache_size"
            android.content.SharedPreferences$Editor r2 = r2.putLong(r0, r3)
            r2.apply()
            return
    }

    @androidx.annotation.Keep
    public void setBitStreamSwitching(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_is_bit_stream_switching_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    @androidx.annotation.Keep
    public void setCellularAudioQuality(com.apple.android.music.playback.model.AudioQuality r3) {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            android.content.SharedPreferences$Editor r2 = r2.edit()
            int r0 = r3.getValue()
            java.lang.String r1 = "key_cellular_audio_quality"
            android.content.SharedPreferences$Editor r2 = r2.putInt(r1, r0)
            r2.apply()
            java.lang.String r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cellular audio quality - "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r3)
            return
    }

    @androidx.annotation.Keep
    public void setCellularDataEnabled(boolean r3) {
            r2 = this;
            android.content.SharedPreferences r0 = r2.preferences
            java.lang.String r1 = "cellular_data_enabled"
            Hd.w.c(r0, r1, r3)
            com.apple.android.music.playback.configurations.PlaybackStoreConfiguration r2 = r2.playbackStoreConfiguration
            r2.setCellularDataEnabled(r3)
            return
    }

    @androidx.annotation.Keep
    public void setCellularDataSaverEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "cellular_data_saver_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setCertificateUrl(java.lang.String r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "certificate_url"
            android.content.SharedPreferences$Editor r1 = r1.putString(r0, r2)
            r1.apply()
            return
    }

    public void setConnectivityChecker(com.apple.android.music.playback.connectivity.ConnectivityChecker r1) {
            r0 = this;
            r0.connectivityChecker = r1
            return
    }

    public void setCrossFadeDuration(int r3) {
            r2 = this;
            int r0 = r2.getCrossFadeDuration()
            if (r3 == r0) goto L15
            android.content.SharedPreferences r2 = r2.preferences
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r0 = "crossfade_duration"
            android.content.SharedPreferences$Editor r2 = r2.putInt(r0, r3)
            r2.apply()
        L15:
            java.lang.String r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setCrossFadeDuration() duration: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            com.google.android.exoplayer2.util.Log.i(r2, r3)
            return
    }

    public void setCrossFadeState(int r3) {
            r2 = this;
            int r0 = r2.getCrossFadeState()
            if (r3 == r0) goto L15
            android.content.SharedPreferences r2 = r2.preferences
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r0 = "key_crossfade_state"
            android.content.SharedPreferences$Editor r2 = r2.putInt(r0, r3)
            r2.apply()
        L15:
            java.lang.String r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CrossFade State - "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r3)
            return
    }

    public void setDebugAlwaysPlayCached(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_debug_always_play_cached"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setDebugDisplayAudioVariant(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_debug_display_audio_variant"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setDebugIsBuild(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_debug_is_debug_build"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setDebugRequiresDelayOnAudioTrackReconfiguration(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_debug_requires_delay_on_audio_track_reconfiguration"
            Hd.w.c(r1, r0, r2)
            return
    }

    @androidx.annotation.Keep
    public void setDolbyAtmosState(com.apple.android.music.playback.model.DolbyAtmosState r4) {
            r3 = this;
            android.content.SharedPreferences r0 = r3.preferences
            android.content.SharedPreferences$Editor r0 = r0.edit()
            int r1 = r4.getValue()
            java.lang.String r2 = "key_dolby_atmos_state"
            android.content.SharedPreferences$Editor r0 = r0.putInt(r2, r1)
            r0.apply()
            java.lang.String r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "setDolbyAtmosState() dolbyAtmosState: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            com.google.android.exoplayer2.util.Log.d(r0, r4)
            java.util.Set<com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener> r3 = r3.listeners
            java.util.Iterator r3 = r3.iterator()
        L2c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r3.next()
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$Listener r4 = (com.apple.android.music.playback.preferences.MediaPlaybackPreferences.Listener) r4
            r4.onAudioQualityChanged()
            goto L2c
        L3c:
            return
    }

    public void setEQBassBoost(int r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "key_eq_bass_boost"
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r2)
            r1.apply()
            return
    }

    public void setEQCurrentPresetIdx(int r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "key_eq_current_preset_idx"
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r2)
            r1.apply()
            return
    }

    public void setEQEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_eq_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setEQSurroundSound(int r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "key_eq_surround_sound"
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r2)
            r1.apply()
            return
    }

    public void setEnhancedAudioEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_enhanced_audio_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setEqualizerSupportChecked(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_eq_support_checked"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setExperimentalAdaptiveTrackSelectorEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "experimental_adaptive_track_selection"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setExplicitContentAllowed(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "explicit_content_allowed"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setForceCellularDataSaverEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_debug_data_saver_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setForceTrackSelectionEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_force_track_selection_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setForcedBitrateEstimate(long r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "key_forced_bitrate_estimate"
            android.content.SharedPreferences$Editor r1 = r1.putLong(r0, r2)
            r1.apply()
            return
    }

    public void setForcedTrackSelectionVariants(java.util.Set<java.lang.String> r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "key_forced_track_selection_variants"
            android.content.SharedPreferences$Editor r1 = r1.putStringSet(r0, r2)
            r1.apply()
            return
    }

    public void setHighBitrateAtmosEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "high_bitrate_atmos_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    @androidx.annotation.Keep
    public void setHighQualityOnCellularEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "high_quality_on_cellular_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setLastFlavorSelected(int r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "key_audio_flavor_last_selection"
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r2)
            r1.apply()
            return
    }

    public void setLicenseServerUrl(java.lang.String r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "license_url"
            android.content.SharedPreferences$Editor r1 = r1.putString(r0, r2)
            r1.apply()
            return
    }

    @androidx.annotation.Keep
    public void setLosslessEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_lossless_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setMovieMaxRatingAllowed(int r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "max_movie_rating_allowed"
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r2)
            r1.apply()
            return
    }

    public void setMusicVideosAllowed(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "restrictMusicVideoContent"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setPAFWriteToFile(boolean r3) {
            r2 = this;
            android.content.SharedPreferences r0 = r2.preferences
            java.lang.String r1 = "key_paf_file"
            Hd.w.c(r0, r1, r3)
            android.content.SharedPreferences r2 = r2.preferences
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r2.commit()
            return
    }

    public void setPlaySummaryWriteToFile(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_play_summary_file"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setPlaybackCacheWritable(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_is_playback_cache_writable"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setPlaybackUseCellular(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_use_cellular_data"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setPrivateListeningEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "private_listening_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setRenderV2Enabled(boolean r3) {
            r2 = this;
            android.content.SharedPreferences r0 = r2.preferences
            java.lang.String r1 = "key_renderv2_enabled"
            Hd.w.c(r0, r1, r3)
            android.content.SharedPreferences r2 = r2.preferences
            android.content.SharedPreferences$Editor r2 = r2.edit()
            r2.apply()
            return
    }

    public void setSubscriptionStatus(int r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "subscription_status"
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r2)
            r1.apply()
            return
    }

    public void setTvShowMaxRatingAllowed(int r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "max_tv_show_rating_allowed"
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r2)
            r1.apply()
            return
    }

    public void setUseDefaultBandwidthMeter(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_use_default_bandwidth_meter"
            Hd.w.c(r1, r0, r2)
            return
    }

    public void setVolumeNormalizationEnabled(boolean r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            java.lang.String r0 = "key_volume_normalization_enabled"
            Hd.w.c(r1, r0, r2)
            return
    }

    @androidx.annotation.Keep
    public void setWifiAudioQuality(com.apple.android.music.playback.model.AudioQuality r3) {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            android.content.SharedPreferences$Editor r2 = r2.edit()
            int r0 = r3.getValue()
            java.lang.String r1 = "key_wifi_audio_quality"
            android.content.SharedPreferences$Editor r2 = r2.putInt(r1, r0)
            r2.apply()
            java.lang.String r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.TAG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Wifi audio quality - "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            com.google.android.exoplayer2.util.Log.d(r2, r3)
            return
    }

    public void settFlavorModeSelected(com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection r2) {
            r1 = this;
            android.content.SharedPreferences r1 = r1.preferences
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r0 = "key_audio_flavor_mode_selection"
            int r2 = r2.ordinal()
            android.content.SharedPreferences$Editor r1 = r1.putInt(r0, r2)
            r1.apply()
            return
    }

    public boolean shouldAlwaysPlayHLS() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_always_stream_hls"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }

    public boolean useDefaultBandwidthMeter() {
            r2 = this;
            android.content.SharedPreferences r2 = r2.preferences
            java.lang.String r0 = "key_use_default_bandwidth_meter"
            r1 = 0
            boolean r2 = r2.getBoolean(r0, r1)
            return r2
    }
}
