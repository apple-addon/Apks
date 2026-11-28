.class public final Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;,
        Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;
    }
.end annotation


# static fields
.field private static final CERTIFICATE_URL:Ljava/lang/String; = "certificate_url"

.field private static final CURRENT_VERSION:I = 0x2

.field private static final DEFAULT_ASSET_CACHE_SIZE:J = 0xbebc200L

.field public static final DEFAULT_CROSSFADE_DURATION:I = 0x6

.field public static final DEFAULT_VOLUME_NORMALIZATION_SETTING:Z = true

.field public static final KEY_AGE_VERIFICATION_EXPIRATION_DATE:Ljava/lang/String; = "age_verification_expiration_date"

.field private static final KEY_ALWAYS_STREAM_HLS:Ljava/lang/String; = "key_always_stream_hls"

.field private static final KEY_ASSET_CACHE_SIZE:Ljava/lang/String; = "asset_cache_size"

.field private static final KEY_CELLULAR_AUDIO_QUALITY:Ljava/lang/String; = "key_cellular_audio_quality"

.field private static final KEY_CELLULAR_DATA_ENABLED:Ljava/lang/String; = "cellular_data_enabled"

.field private static final KEY_CELLULAR_DATA_SAVER_ENABLED:Ljava/lang/String; = "cellular_data_saver_enabled"

.field private static final KEY_CROSSFADE_DURATION:Ljava/lang/String; = "crossfade_duration"

.field private static final KEY_CROSSFADE_STATE:Ljava/lang/String; = "key_crossfade_state"

.field private static final KEY_DEBUG_ADAPTIVE_VARIANT_SELECTION:Ljava/lang/String; = "key_debug_adaptive_variant_selection"

.field private static final KEY_DEBUG_ALWAYS_PLAY_CACHED:Ljava/lang/String; = "key_debug_always_play_cached"

.field private static final KEY_DEBUG_DISPLAY_AUDIO_VARIANT:Ljava/lang/String; = "key_debug_display_audio_variant"

.field private static final KEY_DEBUG_REQUIRES_DELAY_ON_AUDIO_TRACK_RECONFIGURATION:Ljava/lang/String; = "key_debug_requires_delay_on_audio_track_reconfiguration"

.field private static final KEY_DOLBY_ATMOS_STATE:Ljava/lang/String; = "key_dolby_atmos_state"

.field private static final KEY_ENHANCED_AUDIO_ENABLED:Ljava/lang/String; = "key_enhanced_audio_enabled"

.field private static final KEY_EQUALIZER_SUPPORT_CHECKED:Ljava/lang/String; = "key_eq_support_checked"

.field private static final KEY_EQ_BASS_BOOST:Ljava/lang/String; = "key_eq_bass_boost"

.field private static final KEY_EQ_CURRENT_PRESET_IDX:Ljava/lang/String; = "key_eq_current_preset_idx"

.field private static final KEY_EQ_ENABLED:Ljava/lang/String; = "key_eq_enabled"

.field private static final KEY_EQ_SURROUND_SOUND:Ljava/lang/String; = "key_eq_surround_sound"

.field private static final KEY_EXPERIMENTAL_ADAPTIVE_TRACK_SELECTION:Ljava/lang/String; = "experimental_adaptive_track_selection"

.field private static final KEY_EXPLICIT_CONTENT_ALLOWED:Ljava/lang/String; = "explicit_content_allowed"

.field private static final KEY_FLAVOR_LAST:Ljava/lang/String; = "key_audio_flavor_last_selection"

.field private static final KEY_FLAVOR_MODE_SELECTION:Ljava/lang/String; = "key_audio_flavor_mode_selection"

.field private static final KEY_FORCED_BITRATE_ESTIMATE:Ljava/lang/String; = "key_forced_bitrate_estimate"

.field private static final KEY_FORCED_TRACK_SELECTION_VARIANTS:Ljava/lang/String; = "key_forced_track_selection_variants"

.field private static final KEY_FORCE_DATA_SAVER_ENABLED:Ljava/lang/String; = "key_debug_data_saver_enabled"

.field private static final KEY_FORCE_TRACK_SELECTION_ENABLED:Ljava/lang/String; = "key_force_track_selection_enabled"

.field private static final KEY_HIGH_BITRATE_ATMOS_ENABLED:Ljava/lang/String; = "high_bitrate_atmos_enabled"

.field private static final KEY_HIGH_QUALITY_ON_CELLULAR_ENABLED:Ljava/lang/String; = "high_quality_on_cellular_enabled"

.field private static final KEY_IS_BIT_STREAM_SWITCHING_ENABLED:Ljava/lang/String; = "key_is_bit_stream_switching_enabled"

.field private static final KEY_IS_DEBUG_BUILD:Ljava/lang/String; = "key_debug_is_debug_build"

.field private static final KEY_IS_PLAYBACK_CACHE_WRITABLE:Ljava/lang/String; = "key_is_playback_cache_writable"

.field private static final KEY_LOCATION:Ljava/lang/String; = "location"

.field private static final KEY_LOSSLESS_ENABLED:Ljava/lang/String; = "key_lossless_enabled"

.field private static final KEY_MOVIE_MAX_RATING_ALLOWED:Ljava/lang/String; = "max_movie_rating_allowed"

.field private static final KEY_PAF_FILE:Ljava/lang/String; = "key_paf_file"

.field private static final KEY_PLAY_SUMMARY_FILE:Ljava/lang/String; = "key_play_summary_file"

.field private static final KEY_PRIVATE_LISTENING_ENABLED:Ljava/lang/String; = "private_listening_enabled"

.field private static final KEY_RENDERV2_ENABLED:Ljava/lang/String; = "key_renderv2_enabled"

.field private static final KEY_SUBSCRIPTION_STATUS:Ljava/lang/String; = "subscription_status"

.field private static final KEY_TV_SHOW_MAX_RATING_ALLOWED:Ljava/lang/String; = "max_tv_show_rating_allowed"

.field private static final KEY_USE_CELLULAR_DATA:Ljava/lang/String; = "key_use_cellular_data"

.field private static final KEY_USE_DEFAULT_BANDWIDTH_METER:Ljava/lang/String; = "key_use_default_bandwidth_meter"

.field private static final KEY_VERSION:Ljava/lang/String; = "version"

.field private static final KEY_VOLUME_NORMALIZATION_ENABLED:Ljava/lang/String; = "key_volume_normalization_enabled"

.field private static final KEY_WIFI_AUDIO_QUALITY:Ljava/lang/String; = "key_wifi_audio_quality"

.field private static final LICENSE_URL:Ljava/lang/String; = "license_url"

.field private static final MAX_RATING_VALUE:I = 0x3e8

.field public static final PREFERENCES_FILE_NAME:Ljava/lang/String; = "com.apple.android.music.playback_preferences"

.field private static final PREFERENCE_RESTRICT_MUSIC_VIDEO_CONTENT:Ljava/lang/String; = "restrictMusicVideoContent"

.field private static final TAG:Ljava/lang/String; = "MediaPlaybackPreferences"

.field private static volatile instance:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;


# instance fields
.field private connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;",
            ">;"
        }
    .end annotation
.end field

.field playbackAudioConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;

.field playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

.field private final preferences:Landroid/content/SharedPreferences;


# direct methods
.method private constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Landroid/content/Context;

    .line 15
    .line 16
    const-string v1, "com.apple.android.music.playback_preferences"

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 24
    .line 25
    invoke-interface {v0, p0}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 26
    .line 27
    .line 28
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->listeners:Ljava/util/Set;

    .line 34
    .line 35
    const-string v1, "version"

    .line 36
    .line 37
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    const/4 v3, 0x2

    .line 42
    if-eq v2, v3, :cond_0

    .line 43
    .line 44
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->onUpgrade(II)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 56
    .line 57
    .line 58
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/configuration/PlaybackAudioConfigurationImpl;

    .line 59
    .line 60
    invoke-direct {v0}, Lcom/apple/android/music/playback/configuration/PlaybackAudioConfigurationImpl;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->playbackAudioConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;

    .line 64
    .line 65
    invoke-static {p0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->with(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;)Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 70
    .line 71
    return-void
.end method

.method private debugLogPreferences()V
    .locals 0

    .line 1
    return-void
.end method

.method public static getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->instance:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->instance:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->instance:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->instance:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 27
    .line 28
    return-object v0
.end method

.method private onUpgrade(II)V
    .locals 9

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "onUpgrade() oldVersion: "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, ", newVersion: "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-static {v0, p2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->debugLogPreferences()V

    .line 29
    .line 30
    .line 31
    const-string p2, "key_dolby_atmos_state"

    .line 32
    .line 33
    const-string v1, "key_wifi_audio_quality"

    .line 34
    .line 35
    const-string v2, "key_cellular_audio_quality"

    .line 36
    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    const/4 v3, 0x1

    .line 40
    if-eq p1, v3, :cond_2

    .line 41
    .line 42
    goto/16 :goto_2

    .line 43
    .line 44
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 45
    .line 46
    invoke-interface {p1, v2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 53
    .line 54
    invoke-interface {p1, v1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_1

    .line 59
    .line 60
    iget-object p1, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 61
    .line 62
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_1

    .line 67
    .line 68
    goto/16 :goto_2

    .line 69
    .line 70
    :cond_1
    const-string p1, "onUpgrade() found corrupted preferences, version is missing"

    .line 71
    .line 72
    invoke-static {v0, p1}, Lcom/google/android/exoplayer2/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    :try_start_0
    sget-object p1, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 76
    .line 77
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 78
    .line 79
    sget-object v4, Lcom/apple/android/music/playback/model/DolbyAtmosState;->OFF:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 80
    .line 81
    iget-object v5, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-interface {v5, v2, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    iget-object v6, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 92
    .line 93
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    invoke-interface {v6, v1, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    iget-object v7, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    invoke-interface {v7, p2, v8}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    invoke-static {v5}, Lcom/apple/android/music/playback/model/AudioQuality;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-static {v6}, Lcom/apple/android/music/playback/model/AudioQuality;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-static {v7}, Lcom/apple/android/music/playback/model/DolbyAtmosState;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    iget-object v8, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 124
    .line 125
    invoke-interface {v8}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    invoke-interface {v8, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    invoke-interface {v8, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 134
    .line 135
    .line 136
    move-result-object v8

    .line 137
    invoke-interface {v8, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    if-eq v5, p1, :cond_3

    .line 142
    .line 143
    invoke-virtual {v5}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    invoke-interface {v8, v2, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 148
    .line 149
    .line 150
    goto :goto_0

    .line 151
    :catch_0
    move-exception p1

    .line 152
    goto :goto_1

    .line 153
    :cond_3
    :goto_0
    if-eq v6, v3, :cond_4

    .line 154
    .line 155
    invoke-virtual {v6}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    invoke-interface {v8, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 160
    .line 161
    .line 162
    :cond_4
    if-eq v7, v4, :cond_5

    .line 163
    .line 164
    invoke-virtual {v7}, Lcom/apple/android/music/playback/model/DolbyAtmosState;->getValue()I

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    invoke-interface {v8, p2, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 169
    .line 170
    .line 171
    :cond_5
    invoke-interface {v8}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 172
    .line 173
    .line 174
    const-string p1, "onUpgrade() Successful upgrade from version 1"

    .line 175
    .line 176
    invoke-static {v0, p1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :goto_1
    sget-object v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->TAG:Ljava/lang/String;

    .line 181
    .line 182
    const-string v3, "onUpgrade() Migration failed, clearing AudioQuality and SpatialAudio settings"

    .line 183
    .line 184
    invoke-static {v0, v3, p1}, Lcom/google/android/exoplayer2/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 185
    .line 186
    .line 187
    iget-object p1, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 188
    .line 189
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-interface {p1, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-interface {p1, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-interface {p1, p2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 206
    .line 207
    .line 208
    :goto_2
    invoke-direct {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->debugLogPreferences()V

    .line 209
    .line 210
    .line 211
    return-void
.end method

.method public static with(Landroid/content/Context;)Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public areMusicVideosAllowed()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "restrictMusicVideoContent"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public clear()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "version"

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public clearDebugPreferences()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;->DISABLED:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->settFlavorModeSelected(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setBitStreamSwitching(Z)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setUseDefaultBandwidthMeter(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setExperimentalAdaptiveTrackSelectorEnabled(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setPAFWriteToFile(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setForceCellularDataSaverEnabled(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setDebugDisplayAudioVariant(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setAdaptiveVariantSelection(Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setDebugAlwaysPlayCached(Z)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 33
    .line 34
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string v0, "key_debug_requires_delay_on_audio_track_reconfiguration"

    .line 39
    .line 40
    invoke-interface {p0, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public getAgeVerificationExpirationDate()J
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "age_verification_expiration_date"

    .line 4
    .line 5
    const-wide/16 v1, -0x1

    .line 6
    .line 7
    invoke-interface {p0, v0, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public getAssetCacheSize()J
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "asset_cache_size"

    .line 4
    .line 5
    const-wide/32 v1, 0xbebc200

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, v0, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public getCellularAudioQuality()Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 4
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const-string v3, "key_cellular_audio_quality"

    .line 10
    .line 11
    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isLosslessEnabled()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-static {v0}, Lcom/apple/android/music/playback/model/AudioQuality;->fromValue(I)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0, v1}, Ljava/util/Objects;->requireNonNullElse(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    sget-object p0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    invoke-static {v0, p0}, Ljava/lang/Math;->min(II)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    invoke-static {p0}, Lcom/apple/android/music/playback/model/AudioQuality;->fromValue(I)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0, v1}, Ljava/util/Objects;->requireNonNullElse(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 51
    .line 52
    return-object p0
.end method

.method public getCertificateUrl()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "certificate_url"

    .line 4
    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getCrossFadeDuration()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "crossfade_duration"

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public getCrossFadeState()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->playbackAudioConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/configurations/PlaybackAudioConfiguration;->isCrossfadeSupported()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x2

    .line 14
    :goto_0
    const-string v1, "key_crossfade_state"

    .line 15
    .line 16
    invoke-interface {v0, v1, p0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public getCurrentEQPresetIdx()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_eq_current_preset_idx"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/playback/model/DolbyAtmosState;->OFF:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/DolbyAtmosState;->getValue()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const-string v2, "key_dolby_atmos_state"

    .line 10
    .line 11
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {p0}, Lcom/apple/android/music/playback/model/DolbyAtmosState;->fromValue(I)Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNullElse(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 24
    .line 25
    return-object p0
.end method

.method public getEQBassBoost()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_eq_bass_boost"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public getEQSurroundSound()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_eq_surround_sound"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public getFlavorModeSelected()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;->values()[Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;->DISABLED:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const-string v2, "key_audio_flavor_mode_selection"

    .line 14
    .line 15
    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    aget-object p0, v0, p0

    .line 20
    .line 21
    return-object p0
.end method

.method public getForcedBitrateEstimate()J
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_forced_bitrate_estimate"

    .line 4
    .line 5
    const-wide/16 v1, -0x1

    .line 6
    .line 7
    invoke-interface {p0, v0, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public getForcedTrackSelectionVariants()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_forced_track_selection_variants"

    .line 4
    .line 5
    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getLastFlavorSelected()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;->DISABLED:Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "key_audio_flavor_last_selection"

    .line 10
    .line 11
    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public getLastKnownLocation()Landroid/util/Pair;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroid/util/Pair<",
            "Ljava/lang/Double;",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "location"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string v0, ":"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance v0, Landroid/util/Pair;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    aget-object v1, p0, v1

    .line 22
    .line 23
    invoke-static {v1}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x1

    .line 28
    aget-object p0, p0, v2

    .line 29
    .line 30
    invoke-static {p0}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-direct {v0, v1, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_0
    return-object v1
.end method

.method public getLicenseServerUrl()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "license_url"

    .line 4
    .line 5
    const-string v1, ""

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getMovieMaxRatingAllowed()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "max_movie_rating_allowed"

    .line 4
    .line 5
    const/16 v1, 0x3e8

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public getSubscriptionStatus()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "subscription_status"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public getTvShowMaxRatingAllowed()I
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "max_tv_show_rating_allowed"

    .line 4
    .line 5
    const/16 v1, 0x3e8

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public getUseCellularData(Landroid/content/Context;)Z
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;->isCellularAvailable()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return p0

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 14
    .line 15
    const-string p1, "key_use_cellular_data"

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public getWifiAudioQuality()Lcom/apple/android/music/playback/model/AudioQuality;
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isLosslessEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "key_wifi_audio_quality"

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-interface {p0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-static {p0}, Lcom/apple/android/music/playback/model/AudioQuality;->fromValue(I)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNullElse(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 33
    .line 34
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-interface {p0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-static {p0, v1}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    invoke-static {p0}, Lcom/apple/android/music/playback/model/AudioQuality;->fromValue(I)Lcom/apple/android/music/playback/model/AudioQuality;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNullElse(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Lcom/apple/android/music/playback/model/AudioQuality;

    .line 61
    .line 62
    return-object p0
.end method

.method public isAdaptiveVariantSelectionEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_adaptive_variant_selection"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isBitStreamSwitchingEnabled()Z
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_is_bit_stream_switching_enabled"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isCellularDataEnabled()Z
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "cellular_data_enabled"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isCellularDataSaverEnabled()Z
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "cellular_data_saver_enabled"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isDebugAlwaysPlayCachedEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_always_play_cached"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isDebugBuild()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_is_debug_build"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isDebugDisplayAudioVariantEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_display_audio_variant"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isDebugRequiresDelayOnAudioTrackReconfigurationEnabled(Z)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_requires_delay_on_audio_track_reconfiguration"

    .line 4
    .line 5
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public isEQEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_eq_enabled"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isEnhancedAudioEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_enhanced_audio_enabled"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isEqualizerSupportChecked()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_eq_support_checked"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isExperimentalAdaptiveTrackSelectorEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "experimental_adaptive_track_selection"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isExplicitContentAllowed()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "explicit_content_allowed"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isForceCellularDataSaverEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_data_saver_enabled"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isForceTrackSelectionEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_force_track_selection_enabled"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isHighBitrateAtmosEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "high_bitrate_atmos_enabled"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isHighQualityOnCellularEnabled()Z
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isCellularDataEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 9
    .line 10
    const-string v0, "high_quality_on_cellular_enabled"

    .line 11
    .line 12
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    return v1
.end method

.method public isLosslessEnabled()Z
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_lossless_enabled"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isPAFWriteToFileEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_paf_file"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isPlaySummaryWriteToFileEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_play_summary_file"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isPlaybackCacheWritable()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_is_playback_cache_writable"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isPrivateListeningEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "private_listening_enabled"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isRenderV2Enabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_renderv2_enabled"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public isVolumeNormalizationEnabled()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_volume_normalization_enabled"

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p1, "explicit_content_allowed"

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_4

    .line 8
    .line 9
    const-string p1, "max_movie_rating_allowed"

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_4

    .line 16
    .line 17
    const-string p1, "max_tv_show_rating_allowed"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    goto/16 :goto_4

    .line 26
    .line 27
    :cond_0
    const-string p1, "asset_cache_size"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->listeners:Ljava/util/Set;

    .line 36
    .line 37
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_5

    .line 46
    .line 47
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;

    .line 52
    .line 53
    invoke-interface {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;->onAssetCacheSizeChanged()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const-string p1, "key_lossless_enabled"

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    const-string p1, "key_wifi_audio_quality"

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_3

    .line 72
    .line 73
    const-string p1, "key_cellular_audio_quality"

    .line 74
    .line 75
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_3

    .line 80
    .line 81
    const-string p1, "key_force_track_selection_enabled"

    .line 82
    .line 83
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_3

    .line 88
    .line 89
    const-string p1, "key_forced_track_selection_variants"

    .line 90
    .line 91
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_2

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_2
    const-string p1, "key_volume_normalization_enabled"

    .line 99
    .line 100
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_5

    .line 105
    .line 106
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->listeners:Ljava/util/Set;

    .line 107
    .line 108
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_5

    .line 117
    .line 118
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;

    .line 123
    .line 124
    invoke-interface {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;->onVolumeNormalizationChanged()V

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_3
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->listeners:Ljava/util/Set;

    .line 129
    .line 130
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_5

    .line 139
    .line 140
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;

    .line 145
    .line 146
    invoke-interface {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;->onAudioQualityChanged()V

    .line 147
    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_4
    :goto_4
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->listeners:Ljava/util/Set;

    .line 151
    .line 152
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_5

    .line 161
    .line 162
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    check-cast p1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;

    .line 167
    .line 168
    invoke-interface {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;->onContentRestrictionPreferencesChanged()V

    .line 169
    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_5
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAdaptiveVariantSelection(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_adaptive_variant_selection"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setAgeVerificationExpirationDate(J)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "age_verification_expiration_date"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setAlwaysPlayHLS(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_always_stream_hls"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setAssetCacheSize(J)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p1

    .line 13
    const-string v0, "asset_cache_size"

    .line 14
    .line 15
    invoke-interface {p0, v0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public setBitStreamSwitching(Z)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_is_bit_stream_switching_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCellularAudioQuality(Lcom/apple/android/music/playback/model/AudioQuality;)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, "key_cellular_audio_quality"

    .line 12
    .line 13
    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v1, "Cellular audio quality - "

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public setCellularDataEnabled(Z)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v1, "cellular_data_enabled"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->playbackStoreConfiguration:Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 9
    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->setCellularDataEnabled(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setCellularDataSaverEnabled(Z)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "cellular_data_saver_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setCertificateUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "certificate_url"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setConnectivityChecker(Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->connectivityChecker:Lcom/apple/android/music/playback/connectivity/ConnectivityChecker;

    .line 2
    .line 3
    return-void
.end method

.method public setCrossFadeDuration(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCrossFadeDuration()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 8
    .line 9
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "crossfade_duration"

    .line 14
    .line 15
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget-object p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->TAG:Ljava/lang/String;

    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v1, "setCrossFadeDuration() duration: "

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public setCrossFadeState(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getCrossFadeState()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 8
    .line 9
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "key_crossfade_state"

    .line 14
    .line 15
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 20
    .line 21
    .line 22
    :cond_0
    sget-object p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->TAG:Ljava/lang/String;

    .line 23
    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    const-string v1, "CrossFade State - "

    .line 27
    .line 28
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public setDebugAlwaysPlayCached(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_always_play_cached"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setDebugDisplayAudioVariant(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_display_audio_variant"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setDebugIsBuild(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_is_debug_build"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setDebugRequiresDelayOnAudioTrackReconfiguration(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_requires_delay_on_audio_track_reconfiguration"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setDolbyAtmosState(Lcom/apple/android/music/playback/model/DolbyAtmosState;)V
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/DolbyAtmosState;->getValue()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const-string v2, "key_dolby_atmos_state"

    .line 12
    .line 13
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v2, "setDolbyAtmosState() dolbyAtmosState: "

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {v0, p1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->listeners:Ljava/util/Set;

    .line 40
    .line 41
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;

    .line 56
    .line 57
    invoke-interface {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$Listener;->onAudioQualityChanged()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    return-void
.end method

.method public setEQBassBoost(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "key_eq_bass_boost"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setEQCurrentPresetIdx(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "key_eq_current_preset_idx"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setEQEnabled(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_eq_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEQSurroundSound(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "key_eq_surround_sound"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setEnhancedAudioEnabled(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_enhanced_audio_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setEqualizerSupportChecked(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_eq_support_checked"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setExperimentalAdaptiveTrackSelectorEnabled(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "experimental_adaptive_track_selection"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setExplicitContentAllowed(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "explicit_content_allowed"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setForceCellularDataSaverEnabled(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_debug_data_saver_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setForceTrackSelectionEnabled(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_force_track_selection_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setForcedBitrateEstimate(J)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "key_forced_bitrate_estimate"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setForcedTrackSelectionVariants(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "key_forced_track_selection_variants"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setHighBitrateAtmosEnabled(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "high_bitrate_atmos_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setHighQualityOnCellularEnabled(Z)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "high_quality_on_cellular_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setLastFlavorSelected(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "key_audio_flavor_last_selection"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setLicenseServerUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "license_url"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setLosslessEnabled(Z)V
    .locals 1
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_lossless_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setMovieMaxRatingAllowed(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "max_movie_rating_allowed"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setMusicVideosAllowed(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "restrictMusicVideoContent"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setPAFWriteToFile(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v1, "key_paf_file"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 9
    .line 10
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setPlaySummaryWriteToFile(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_play_summary_file"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setPlaybackCacheWritable(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_is_playback_cache_writable"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setPlaybackUseCellular(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_use_cellular_data"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setPrivateListeningEnabled(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "private_listening_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setRenderV2Enabled(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v1, "key_renderv2_enabled"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 9
    .line 10
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public setSubscriptionStatus(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "subscription_status"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setTvShowMaxRatingAllowed(I)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "max_tv_show_rating_allowed"

    .line 8
    .line 9
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public setUseDefaultBandwidthMeter(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_use_default_bandwidth_meter"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setVolumeNormalizationEnabled(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_volume_normalization_enabled"

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, LHd/w;->c(Landroid/content/SharedPreferences;Ljava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setWifiAudioQuality(Lcom/apple/android/music/playback/model/AudioQuality;)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/model/AudioQuality;->getValue()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const-string v1, "key_wifi_audio_quality"

    .line 12
    .line 13
    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    new-instance v0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v1, "Wifi audio quality - "

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public settFlavorModeSelected(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "key_audio_flavor_mode_selection"

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public shouldAlwaysPlayHLS()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_always_stream_hls"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public useDefaultBandwidthMeter()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->preferences:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    const-string v0, "key_use_default_bandwidth_meter"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method
