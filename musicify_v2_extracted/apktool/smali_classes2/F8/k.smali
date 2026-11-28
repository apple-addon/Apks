.class public final LF8/k;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Lz8/a;

.field public final e:Ljava/lang/String;

.field public final f:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

.field public g:LF8/h;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz8/a;)V
    .locals 9

    .line 1
    const-string v0, "keyServerUri"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "keyCertUri"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "keyServerProtocolType"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p2, p0, LF8/k;->a:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p3, p0, LF8/k;->b:Ljava/lang/String;

    .line 22
    .line 23
    iput-object p4, p0, LF8/k;->c:Ljava/lang/String;

    .line 24
    .line 25
    iput-object p5, p0, LF8/k;->d:Lz8/a;

    .line 26
    .line 27
    sget-object p2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 28
    .line 29
    sget-object p3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 30
    .line 31
    const-string p4, "ROOT"

    .line 32
    .line 33
    invoke-static {p3, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string p4, "HLS"

    .line 37
    .line 38
    invoke-virtual {p4, p3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    const-string p4, "toLowerCase(...)"

    .line 43
    .line 44
    invoke-static {p3, p4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1, p2, p3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object p3, p5, Lz8/a;->a:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {p1, p2, p3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, LF8/k;->e:Ljava/lang/String;

    .line 58
    .line 59
    new-instance v0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 60
    .line 61
    new-instance v1, Lcom/apple/android/music/playback/player/AppMediaPlayerContext;

    .line 62
    .line 63
    invoke-direct {v1}, Lcom/apple/android/music/playback/player/AppMediaPlayerContext;-><init>()V

    .line 64
    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    const/4 v6, 0x0

    .line 68
    const/4 v2, 0x0

    .line 69
    const/4 v3, 0x0

    .line 70
    const/4 v4, 0x0

    .line 71
    const/16 v7, 0x3e

    .line 72
    .line 73
    const/4 v8, 0x0

    .line 74
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;Lcom/apple/android/music/foothill/javanative/SVFootHillSessionCtrlJNI$SVFootHillSessionCtrlPtr;Lcom/apple/android/music/playback/drm/cache/DrmCache;Lcom/apple/android/music/playback/drm/network/DrmNetworking;Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;ILkotlin/jvm/internal/g;)V

    .line 75
    .line 76
    .line 77
    sget-object p1, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;->getInstance()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-interface {p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isEnhancedAudioEnabled()Z

    .line 84
    .line 85
    .line 86
    invoke-interface {p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 87
    .line 88
    .line 89
    invoke-interface {p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isEnhancedAudioEnabled()Z

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    const-string p3, "https://init.itunes.apple.com/WebObjects/MZInit.woa/wa/fpsCertificate"

    .line 94
    .line 95
    if-eqz p2, :cond_0

    .line 96
    .line 97
    invoke-interface {p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->isHlsConfigurationValid()Z

    .line 98
    .line 99
    .line 100
    move-result p2

    .line 101
    if-eqz p2, :cond_0

    .line 102
    .line 103
    invoke-interface {p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getCertificateUrl()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-interface {p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getLicenseServerUrl()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p4

    .line 111
    invoke-interface {p1}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->getSharedLicenseKeyUri()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {v0, p2, p3, p4, p1}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->saveInitAssetUrls(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_0
    const-string p1, "https://s.mzstatic.com/skdtool_2021_certbundle.bin"

    .line 120
    .line 121
    const-string p2, "https://play.itunes.apple.com/WebObjects/MZPlay.woa/music/fps"

    .line 122
    .line 123
    const-string p4, "skd://itunes.apple.com/P000000000/s1/e1"

    .line 124
    .line 125
    invoke-virtual {v0, p1, p3, p2, p4}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->saveInitAssetUrls(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :goto_0
    iput-object v0, p0, LF8/k;->f:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 129
    .line 130
    return-void
.end method

.method public static b(Ljava/util/Map;)Lkotlin/Pair;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getCodecs()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v3, "mp4a.40.2"

    .line 37
    .line 38
    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 57
    .line 58
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_3

    .line 74
    .line 75
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, Ljava/util/Map$Entry;

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 86
    .line 87
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getAudioGroupId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v3, "downmix"

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    invoke-static {v2, v3, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-nez v3, :cond_2

    .line 99
    .line 100
    const-string v3, "binaural"

    .line 101
    .line 102
    invoke-static {v2, v3, v4}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-nez v2, :cond_2

    .line 107
    .line 108
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {p0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_3
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    check-cast p0, Ljava/lang/Iterable;

    .line 125
    .line 126
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    const/4 v1, 0x0

    .line 135
    if-nez v0, :cond_4

    .line 136
    .line 137
    move-object v0, v1

    .line 138
    goto :goto_2

    .line 139
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-nez v2, :cond_5

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_5
    move-object v2, v0

    .line 151
    check-cast v2, Ljava/util/Map$Entry;

    .line 152
    .line 153
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 158
    .line 159
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getBitrate()I

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    :cond_6
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v3

    .line 167
    move-object v4, v3

    .line 168
    check-cast v4, Ljava/util/Map$Entry;

    .line 169
    .line 170
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    check-cast v4, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 175
    .line 176
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/HlsFormat;->getBitrate()I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-ge v2, v4, :cond_7

    .line 181
    .line 182
    move-object v0, v3

    .line 183
    move v2, v4

    .line 184
    :cond_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    if-nez v3, :cond_6

    .line 189
    .line 190
    :goto_2
    check-cast v0, Ljava/util/Map$Entry;

    .line 191
    .line 192
    if-eqz v0, :cond_8

    .line 193
    .line 194
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    check-cast p0, Landroid/net/Uri;

    .line 199
    .line 200
    if-eqz p0, :cond_8

    .line 201
    .line 202
    new-instance v0, Lkotlin/Pair;

    .line 203
    .line 204
    const/4 v1, 0x1

    .line 205
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    invoke-direct {v0, p0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    return-object v0

    .line 213
    :cond_8
    return-object v1
.end method

.method public static c(Ljava/util/Map;)Lkotlin/Pair;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getCodecs()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v3, "ec+3"

    .line 37
    .line 38
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    check-cast p0, Ljava/lang/Iterable;

    .line 61
    .line 62
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const/4 v1, 0x0

    .line 71
    if-nez v0, :cond_2

    .line 72
    .line 73
    move-object v0, v1

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_3

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    move-object v2, v0

    .line 87
    check-cast v2, Ljava/util/Map$Entry;

    .line 88
    .line 89
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 94
    .line 95
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getBitrate()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    move-object v4, v3

    .line 104
    check-cast v4, Ljava/util/Map$Entry;

    .line 105
    .line 106
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    check-cast v4, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 111
    .line 112
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/HlsFormat;->getBitrate()I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    if-ge v2, v4, :cond_5

    .line 117
    .line 118
    move-object v0, v3

    .line 119
    move v2, v4

    .line 120
    :cond_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-nez v3, :cond_4

    .line 125
    .line 126
    :goto_1
    check-cast v0, Ljava/util/Map$Entry;

    .line 127
    .line 128
    if-eqz v0, :cond_6

    .line 129
    .line 130
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    check-cast p0, Landroid/net/Uri;

    .line 135
    .line 136
    if-eqz p0, :cond_6

    .line 137
    .line 138
    new-instance v0, Lkotlin/Pair;

    .line 139
    .line 140
    const/4 v1, 0x4

    .line 141
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-direct {v0, p0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    return-object v0

    .line 149
    :cond_6
    return-object v1
.end method

.method public static d(Ljava/util/Map;)Lkotlin/Pair;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getCodecs()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const-string v4, "alac"

    .line 37
    .line 38
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    const v3, 0xbb80

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getSampleRate()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-ge v3, v2, :cond_0

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Ljava/lang/Iterable;

    .line 70
    .line 71
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    const/4 v1, 0x0

    .line 80
    if-nez v0, :cond_2

    .line 81
    .line 82
    move-object v0, v1

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-nez v2, :cond_3

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    move-object v2, v0

    .line 96
    check-cast v2, Ljava/util/Map$Entry;

    .line 97
    .line 98
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 103
    .line 104
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getSampleRate()I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    move-object v4, v3

    .line 113
    check-cast v4, Ljava/util/Map$Entry;

    .line 114
    .line 115
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    check-cast v4, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 120
    .line 121
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/HlsFormat;->getSampleRate()I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-ge v2, v4, :cond_5

    .line 126
    .line 127
    move-object v0, v3

    .line 128
    move v2, v4

    .line 129
    :cond_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-nez v3, :cond_4

    .line 134
    .line 135
    :goto_1
    check-cast v0, Ljava/util/Map$Entry;

    .line 136
    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    check-cast p0, Landroid/net/Uri;

    .line 144
    .line 145
    if-eqz p0, :cond_6

    .line 146
    .line 147
    new-instance v0, Lkotlin/Pair;

    .line 148
    .line 149
    const/4 v1, 0x3

    .line 150
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-direct {v0, p0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    return-object v0

    .line 158
    :cond_6
    return-object v1
.end method

.method public static e(Ljava/util/Map;)Lkotlin/Pair;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/Map$Entry;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 31
    .line 32
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getCodecs()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const-string v4, "alac"

    .line 37
    .line 38
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_0

    .line 43
    .line 44
    const v3, 0xbb80

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getSampleRate()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-lt v3, v2, :cond_0

    .line 52
    .line 53
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Ljava/lang/Iterable;

    .line 70
    .line 71
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    const/4 v1, 0x0

    .line 80
    if-nez v0, :cond_2

    .line 81
    .line 82
    move-object v0, v1

    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-nez v2, :cond_3

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    move-object v2, v0

    .line 96
    check-cast v2, Ljava/util/Map$Entry;

    .line 97
    .line 98
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 103
    .line 104
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/HlsFormat;->getSampleRate()I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    move-object v4, v3

    .line 113
    check-cast v4, Ljava/util/Map$Entry;

    .line 114
    .line 115
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    check-cast v4, Lcom/apple/android/music/playback/player/HlsFormat;

    .line 120
    .line 121
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/HlsFormat;->getSampleRate()I

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-le v2, v4, :cond_5

    .line 126
    .line 127
    move-object v0, v3

    .line 128
    move v2, v4

    .line 129
    :cond_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-nez v3, :cond_4

    .line 134
    .line 135
    :goto_1
    check-cast v0, Ljava/util/Map$Entry;

    .line 136
    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    check-cast p0, Landroid/net/Uri;

    .line 144
    .line 145
    if-eqz p0, :cond_6

    .line 146
    .line 147
    new-instance v0, Lkotlin/Pair;

    .line 148
    .line 149
    const/4 v1, 0x2

    .line 150
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-direct {v0, p0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    return-object v0

    .line 158
    :cond_6
    return-object v1
.end method

.method public static f()I
    .locals 3

    .line 1
    sget-object v0, Lja/u0;->a:Lja/u0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    sget-object v2, Lja/u0;->b:LO2/e$a;

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-static {v0}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->isDolbyAtmosAvailable(Lcom/google/android/exoplayer2/audio/AudioCapabilities;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {}, Lja/u0;->i()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "HIGH_QUALITY"

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    return v2

    .line 48
    :cond_1
    const-string v1, "LOSSLESS"

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    const/4 v0, 0x2

    .line 57
    return v0

    .line 58
    :cond_2
    const-string v1, "HIGH_RES_LOSSLESS"

    .line 59
    .line 60
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    const/4 v0, 0x3

    .line 67
    return v0

    .line 68
    :cond_3
    const-string v1, "DOLBY_ATMOS"

    .line 69
    .line 70
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    :goto_0
    const/4 v0, 0x4

    .line 77
    return v0

    .line 78
    :cond_4
    const-string v1, "DOLBY_AUDIO"

    .line 79
    .line 80
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_5

    .line 85
    .line 86
    const/4 v0, 0x5

    .line 87
    return v0

    .line 88
    :cond_5
    const-string v1, "NONE"

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    return v2
.end method

.method public static g(ILjava/util/Map;)Lkotlin/Pair;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-eq p0, v0, :cond_8

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p0, v0, :cond_6

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, LF8/k;->b(Ljava/util/Map;)Lkotlin/Pair;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-static {}, Lja/u0;->i()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string v0, "HIGH_RES_LOSSLESS"

    .line 20
    .line 21
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-static {p1}, LF8/k;->c(Ljava/util/Map;)Lkotlin/Pair;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    invoke-static {p1}, LF8/k;->d(Ljava/util/Map;)Lkotlin/Pair;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    if-nez p0, :cond_1

    .line 38
    .line 39
    invoke-static {p1}, LF8/k;->e(Ljava/util/Map;)Lkotlin/Pair;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-nez p0, :cond_1

    .line 44
    .line 45
    invoke-static {p1}, LF8/k;->b(Ljava/util/Map;)Lkotlin/Pair;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    :cond_1
    return-object p0

    .line 50
    :cond_2
    invoke-static {}, Lja/u0;->i()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const-string v0, "LOSSLESS"

    .line 55
    .line 56
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_4

    .line 61
    .line 62
    invoke-static {p1}, LF8/k;->c(Ljava/util/Map;)Lkotlin/Pair;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-nez p0, :cond_3

    .line 67
    .line 68
    invoke-static {p1}, LF8/k;->e(Ljava/util/Map;)Lkotlin/Pair;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    if-nez p0, :cond_3

    .line 73
    .line 74
    invoke-static {p1}, LF8/k;->b(Ljava/util/Map;)Lkotlin/Pair;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    :cond_3
    return-object p0

    .line 79
    :cond_4
    invoke-static {p1}, LF8/k;->c(Ljava/util/Map;)Lkotlin/Pair;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    if-nez p0, :cond_5

    .line 84
    .line 85
    invoke-static {p1}, LF8/k;->b(Ljava/util/Map;)Lkotlin/Pair;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    :cond_5
    return-object p0

    .line 90
    :cond_6
    invoke-static {p1}, LF8/k;->d(Ljava/util/Map;)Lkotlin/Pair;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    if-nez p0, :cond_7

    .line 95
    .line 96
    invoke-static {p1}, LF8/k;->e(Ljava/util/Map;)Lkotlin/Pair;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-nez p0, :cond_7

    .line 101
    .line 102
    invoke-static {p1}, LF8/k;->b(Ljava/util/Map;)Lkotlin/Pair;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    :cond_7
    return-object p0

    .line 107
    :cond_8
    invoke-static {p1}, LF8/k;->e(Ljava/util/Map;)Lkotlin/Pair;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    if-nez p0, :cond_9

    .line 112
    .line 113
    invoke-static {p1}, LF8/k;->b(Ljava/util/Map;)Lkotlin/Pair;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    :cond_9
    return-object p0
.end method


# virtual methods
.method public final a(LF8/h;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/io/File;

    .line 5
    .line 6
    iget-object p0, p0, LF8/k;->e:Ljava/lang/String;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, LH1/a;->h(Ljava/io/File;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final h(Lcom/apple/android/music/playback/player/HlsPlaylistData;Lgi/c;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/RuntimeException;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LF8/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LF8/i;

    .line 7
    .line 8
    iget v1, v0, LF8/i;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LF8/i;->e:I

    .line 18
    .line 19
    :goto_0
    move-object v9, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, LF8/i;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, LF8/i;-><init>(LF8/k;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v9, LF8/i;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v9, LF8/i;->e:I

    .line 32
    .line 33
    const/4 v10, 0x3

    .line 34
    const/4 v2, 0x2

    .line 35
    const/4 v3, 0x1

    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    if-eq v1, v3, :cond_3

    .line 39
    .line 40
    if-eq v1, v2, :cond_2

    .line 41
    .line 42
    if-ne v1, v10, :cond_1

    .line 43
    .line 44
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_8

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v9, LF8/i;->b:Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 58
    .line 59
    iget-object p1, v9, LF8/i;->a:LF8/k;

    .line 60
    .line 61
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto :goto_5

    .line 65
    :cond_3
    iget-object p1, v9, LF8/i;->b:Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 66
    .line 67
    iget-object p0, v9, LF8/i;->a:LF8/k;

    .line 68
    .line 69
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iput-object p0, v9, LF8/i;->a:LF8/k;

    .line 77
    .line 78
    iput-object p1, v9, LF8/i;->b:Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 79
    .line 80
    iput v3, v9, LF8/i;->e:I

    .line 81
    .line 82
    iget-object p2, p0, LF8/k;->b:Ljava/lang/String;

    .line 83
    .line 84
    const-string v1, "1"

    .line 85
    .line 86
    iget-object v3, p0, LF8/k;->f:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 87
    .line 88
    invoke-virtual {v3, p2, v1, v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->provisionCertificate(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    if-ne p2, v0, :cond_5

    .line 93
    .line 94
    goto/16 :goto_7

    .line 95
    .line 96
    :cond_5
    :goto_2
    iput-object p0, v9, LF8/i;->a:LF8/k;

    .line 97
    .line 98
    iput-object p1, v9, LF8/i;->b:Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 99
    .line 100
    iput v2, v9, LF8/i;->e:I

    .line 101
    .line 102
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getPreFetchEncryptionKeyUri()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    if-nez p2, :cond_6

    .line 114
    .line 115
    const-string p2, "skd://itunes.apple.com/P000000000/s1/e1"

    .line 116
    .line 117
    :goto_3
    move-object v4, p2

    .line 118
    goto :goto_4

    .line 119
    :cond_6
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getPreFetchEncryptionKeyUri()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    goto :goto_3

    .line 124
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getPreFetchEncryptionKeyVersion()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    iget-object v7, p0, LF8/k;->b:Ljava/lang/String;

    .line 129
    .line 130
    const/4 v8, 0x0

    .line 131
    iget-object v1, p0, LF8/k;->f:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 132
    .line 133
    const-string v2, "0"

    .line 134
    .line 135
    iget-object v3, p0, LF8/k;->a:Ljava/lang/String;

    .line 136
    .line 137
    iget-object v5, p0, LF8/k;->c:Ljava/lang/String;

    .line 138
    .line 139
    invoke-virtual/range {v1 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    if-ne p2, v0, :cond_7

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_7
    move-object v11, p1

    .line 147
    move-object p1, p0

    .line 148
    move-object p0, v11

    .line 149
    :goto_5
    check-cast p2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 150
    .line 151
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_d

    .line 160
    .line 161
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 162
    .line 163
    .line 164
    move-result p2

    .line 165
    if-nez p2, :cond_d

    .line 166
    .line 167
    const/4 p2, 0x0

    .line 168
    iput-object p2, v9, LF8/i;->a:LF8/k;

    .line 169
    .line 170
    iput-object p2, v9, LF8/i;->b:Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 171
    .line 172
    iput v10, v9, LF8/i;->e:I

    .line 173
    .line 174
    iget-object v1, p1, LF8/k;->d:Lz8/a;

    .line 175
    .line 176
    iget-object v2, v1, Lz8/a;->a:Ljava/lang/String;

    .line 177
    .line 178
    if-nez v2, :cond_8

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_8
    iget-object v1, v1, Lz8/a;->b:Ljava/lang/String;

    .line 182
    .line 183
    if-eqz v1, :cond_a

    .line 184
    .line 185
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 186
    .line 187
    .line 188
    move-result v1

    .line 189
    if-nez v1, :cond_9

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getEncryptionKeyUri()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getEncryptionKeyVersion()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v6

    .line 200
    iget-object v7, p1, LF8/k;->b:Ljava/lang/String;

    .line 201
    .line 202
    iget-object v8, p1, LF8/k;->e:Ljava/lang/String;

    .line 203
    .line 204
    iget-object v1, p1, LF8/k;->f:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 205
    .line 206
    iget-object v3, p1, LF8/k;->a:Ljava/lang/String;

    .line 207
    .line 208
    iget-object v5, p1, LF8/k;->c:Ljava/lang/String;

    .line 209
    .line 210
    invoke-virtual/range {v1 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->provisionLicenseKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    move-object p2, p0

    .line 215
    :cond_a
    :goto_6
    if-ne p2, v0, :cond_b

    .line 216
    .line 217
    :goto_7
    return-object v0

    .line 218
    :cond_b
    :goto_8
    check-cast p2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 219
    .line 220
    if-eqz p2, :cond_c

    .line 221
    .line 222
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->getKey()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 227
    .line 228
    .line 229
    move-result p0

    .line 230
    if-eqz p0, :cond_c

    .line 231
    .line 232
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->requiresRefresh()Z

    .line 233
    .line 234
    .line 235
    move-result p0

    .line 236
    if-nez p0, :cond_c

    .line 237
    .line 238
    invoke-virtual {p2}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline()Z

    .line 239
    .line 240
    .line 241
    move-result p0

    .line 242
    if-eqz p0, :cond_c

    .line 243
    .line 244
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 245
    .line 246
    return-object p0

    .line 247
    :cond_c
    new-instance p0, Ljava/lang/RuntimeException;

    .line 248
    .line 249
    const-string p1, "ERROR invalid content key"

    .line 250
    .line 251
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    throw p0

    .line 255
    :cond_d
    new-instance p0, Ljava/lang/RuntimeException;

    .line 256
    .line 257
    const-string p1, "ERROR invalid shared key"

    .line 258
    .line 259
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    throw p0
.end method

.method public final i(Landroid/net/Uri;)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "Ljava/util/Map<",
            "Landroid/net/Uri;",
            "Lcom/apple/android/music/playback/player/HlsFormat;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, LF8/k;->e:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    sget-object v1, LA8/c;->a:LAk/G;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "toString(...)"

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-static {v1, v2}, LA8/c;->a(Ljava/lang/String;Ljava/lang/String;)LAk/d;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v1}, LAk/d;->d()LAk/E;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v4, v1, LAk/E;->a:Ljk/D;

    .line 51
    .line 52
    invoke-virtual {v4}, Ljk/D;->c()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_0

    .line 57
    .line 58
    sget-object p1, LF8/h;->NETWORK_CONSTRAINT_ERROR:LF8/h;

    .line 59
    .line 60
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 61
    .line 62
    return-object v2

    .line 63
    :cond_0
    iget-object p0, v1, LAk/E;->b:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p0, Ljk/F;

    .line 66
    .line 67
    if-eqz p0, :cond_1

    .line 68
    .line 69
    invoke-virtual {p0}, Ljk/F;->i()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    new-instance v1, Ljava/io/File;

    .line 74
    .line 75
    invoke-direct {v1, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 79
    .line 80
    .line 81
    new-instance v1, Ljava/io/RandomAccessFile;

    .line 82
    .line 83
    const-string v2, "rw"

    .line 84
    .line 85
    invoke-direct {v1, v0, v2}, Ljava/io/RandomAccessFile;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-wide/16 v2, 0x0

    .line 89
    .line 90
    invoke-virtual {v1, v2, v3}, Ljava/io/RandomAccessFile;->setLength(J)V

    .line 91
    .line 92
    .line 93
    sget-object v0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 94
    .line 95
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v2, "getBytes(...)"

    .line 100
    .line 101
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v0}, Ljava/io/RandomAccessFile;->write([B)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->close()V

    .line 108
    .line 109
    .line 110
    sget-object v0, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser;->Companion:Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;

    .line 111
    .line 112
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;->getVariantsFromHlsMasterPlaylist(Landroid/net/Uri;Ljava/lang/String;)Ljava/util/Map;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_1
    return-object v2
.end method

.method public final j(Landroid/net/Uri;)Lcom/apple/android/music/playback/player/HlsPlaylistData;
    .locals 6

    .line 1
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-object v3, p0, LF8/k;->e:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    sget-object v1, LA8/c;->a:LAk/G;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "toString(...)"

    .line 37
    .line 38
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    invoke-static {v1, v2}, LA8/c;->a(Ljava/lang/String;Ljava/lang/String;)LAk/d;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v1}, LAk/d;->d()LAk/E;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v4, v1, LAk/E;->a:Ljk/D;

    .line 51
    .line 52
    invoke-virtual {v4}, Ljk/D;->c()Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-nez v4, :cond_0

    .line 57
    .line 58
    sget-object p1, LF8/h;->NETWORK_CONSTRAINT_ERROR:LF8/h;

    .line 59
    .line 60
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 61
    .line 62
    return-object v2

    .line 63
    :cond_0
    iget-object v1, v1, LAk/E;->b:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v1, Ljk/F;

    .line 66
    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    invoke-virtual {v1}, Ljk/F;->i()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    new-instance v4, Ljava/io/File;

    .line 74
    .line 75
    invoke-direct {v4, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v4}, Ljava/io/File;->mkdirs()Z

    .line 79
    .line 80
    .line 81
    new-instance v3, Ljava/io/RandomAccessFile;

    .line 82
    .line 83
    const-string v4, "rw"

    .line 84
    .line 85
    invoke-direct {v3, v0, v4}, Ljava/io/RandomAccessFile;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-wide/16 v4, 0x0

    .line 89
    .line 90
    invoke-virtual {v3, v4, v5}, Ljava/io/RandomAccessFile;->setLength(J)V

    .line 91
    .line 92
    .line 93
    sget-object v0, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 94
    .line 95
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v4, "getBytes(...)"

    .line 100
    .line 101
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3, v0}, Ljava/io/RandomAccessFile;->write([B)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V

    .line 108
    .line 109
    .line 110
    sget-object v0, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser;->Companion:Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;

    .line 111
    .line 112
    invoke-virtual {v0, p1, v1}, Lcom/apple/android/music/playback/player/ExoPlayerHlsParser$Companion;->getPlaylistFromHlsPlaylist(Landroid/net/Uri;Ljava/lang/String;)Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-nez p1, :cond_1

    .line 117
    .line 118
    sget-object p1, LF8/h;->STORE_ERROR:LF8/h;

    .line 119
    .line 120
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 121
    .line 122
    return-object v2

    .line 123
    :cond_1
    return-object p1

    .line 124
    :cond_2
    return-object v2
.end method

.method public final k(Lgi/c;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p1, LF8/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LF8/j;

    .line 7
    .line 8
    iget v1, v0, LF8/j;->h:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LF8/j;->h:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LF8/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LF8/j;-><init>(LF8/k;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LF8/j;->f:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LF8/j;->h:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, LF8/j;->e:Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 37
    .line 38
    iget-object v1, v0, LF8/j;->d:Ljava/lang/Integer;

    .line 39
    .line 40
    iget-object v2, v0, LF8/j;->c:Landroid/net/Uri;

    .line 41
    .line 42
    iget-object v3, v0, LF8/j;->b:Landroid/net/Uri;

    .line 43
    .line 44
    iget-object v0, v0, LF8/j;->a:LF8/k;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    move-object v4, p0

    .line 50
    move-object p0, v0

    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :catch_0
    move-object p0, v0

    .line 54
    goto/16 :goto_7

    .line 55
    .line 56
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, LF8/k;->d:Lz8/a;

    .line 68
    .line 69
    iget-object p1, p1, Lz8/a;->o:Ljava/lang/String;

    .line 70
    .line 71
    if-nez p1, :cond_3

    .line 72
    .line 73
    :try_start_1
    sget-object p1, LF8/h;->STORE_ERROR:LF8/h;

    .line 74
    .line 75
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 76
    .line 77
    invoke-virtual {p0, p1}, LF8/k;->a(LF8/h;)V

    .line 78
    .line 79
    .line 80
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_3
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p0, p1}, LF8/k;->i(Landroid/net/Uri;)Ljava/util/Map;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-nez v2, :cond_4

    .line 92
    .line 93
    sget-object p1, LF8/h;->RETRY_ITEM:LF8/h;

    .line 94
    .line 95
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 96
    .line 97
    invoke-virtual {p0, p1}, LF8/k;->a(LF8/h;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object p0

    .line 103
    :cond_4
    invoke-static {}, LF8/k;->f()I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    const/4 v5, -0x1

    .line 108
    if-ne v4, v5, :cond_5

    .line 109
    .line 110
    sget-object p1, LF8/h;->RETRY_DIFFERENT_FLAVOR:LF8/h;

    .line 111
    .line 112
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 113
    .line 114
    invoke-virtual {p0, p1}, LF8/k;->a(LF8/h;)V

    .line 115
    .line 116
    .line 117
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0

    .line 120
    :cond_5
    invoke-static {v4, v2}, LF8/k;->g(ILjava/util/Map;)Lkotlin/Pair;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    const/4 v4, 0x0

    .line 125
    if-eqz v2, :cond_6

    .line 126
    .line 127
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    check-cast v5, Landroid/net/Uri;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_6
    move-object v5, v4

    .line 135
    :goto_1
    if-eqz v2, :cond_7

    .line 136
    .line 137
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    check-cast v2, Ljava/lang/Integer;

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_7
    move-object v2, v4

    .line 145
    :goto_2
    if-nez v5, :cond_8

    .line 146
    .line 147
    sget-object p1, LF8/h;->STORE_ERROR:LF8/h;

    .line 148
    .line 149
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 150
    .line 151
    invoke-virtual {p0, p1}, LF8/k;->a(LF8/h;)V

    .line 152
    .line 153
    .line 154
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0

    .line 157
    :cond_8
    if-nez v2, :cond_9

    .line 158
    .line 159
    sget-object p1, LF8/h;->STORE_ERROR:LF8/h;

    .line 160
    .line 161
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 162
    .line 163
    invoke-virtual {p0, p1}, LF8/k;->a(LF8/h;)V

    .line 164
    .line 165
    .line 166
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 167
    .line 168
    return-object p0

    .line 169
    :cond_9
    invoke-virtual {p0, v5}, LF8/k;->j(Landroid/net/Uri;)Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    if-nez v4, :cond_a

    .line 174
    .line 175
    sget-object p1, LF8/h;->RETRY_ITEM:LF8/h;

    .line 176
    .line 177
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 178
    .line 179
    invoke-virtual {p0, p1}, LF8/k;->a(LF8/h;)V

    .line 180
    .line 181
    .line 182
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object p0

    .line 185
    :cond_a
    iput-object p0, v0, LF8/j;->a:LF8/k;

    .line 186
    .line 187
    iput-object p1, v0, LF8/j;->b:Landroid/net/Uri;

    .line 188
    .line 189
    iput-object v5, v0, LF8/j;->c:Landroid/net/Uri;

    .line 190
    .line 191
    iput-object v2, v0, LF8/j;->d:Ljava/lang/Integer;

    .line 192
    .line 193
    iput-object v4, v0, LF8/j;->e:Lcom/apple/android/music/playback/player/HlsPlaylistData;

    .line 194
    .line 195
    iput v3, v0, LF8/j;->h:I

    .line 196
    .line 197
    invoke-virtual {p0, v4, v0}, LF8/k;->h(Lcom/apple/android/music/playback/player/HlsPlaylistData;Lgi/c;)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    if-ne v0, v1, :cond_b

    .line 202
    .line 203
    return-object v1

    .line 204
    :cond_b
    move-object v3, p1

    .line 205
    move-object v1, v2

    .line 206
    move-object v2, v5

    .line 207
    :goto_3
    iget-object p1, p0, LF8/k;->d:Lz8/a;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 208
    .line 209
    iget-object v0, p0, LF8/k;->e:Ljava/lang/String;

    .line 210
    .line 211
    :try_start_2
    iput-object v0, p1, Lz8/a;->j:Ljava/lang/String;

    .line 212
    .line 213
    invoke-virtual {v3}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    iput-object v3, p1, Lz8/a;->p:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getFileName()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    iput-object v3, p1, Lz8/a;->i:Ljava/lang/String;

    .line 224
    .line 225
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getFileDownloadUri()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    iput-object v3, p1, Lz8/a;->g:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {v4}, Lcom/apple/android/music/playback/player/HlsPlaylistData;->getFileSize()J

    .line 232
    .line 233
    .line 234
    move-result-wide v3

    .line 235
    iput-wide v3, p1, Lz8/a;->h:J

    .line 236
    .line 237
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 238
    .line 239
    .line 240
    move-result v3

    .line 241
    packed-switch v3, :pswitch_data_0

    .line 242
    .line 243
    .line 244
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 245
    .line 246
    goto :goto_4

    .line 247
    :pswitch_0
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->DOLBY_AUDIO:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 248
    .line 249
    goto :goto_4

    .line 250
    :pswitch_1
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->DOLBY_ATMOS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :pswitch_2
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 254
    .line 255
    goto :goto_4

    .line 256
    :pswitch_3
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 257
    .line 258
    goto :goto_4

    .line 259
    :pswitch_4
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 260
    .line 261
    goto :goto_4

    .line 262
    :pswitch_5
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 263
    .line 264
    goto :goto_4

    .line 265
    :pswitch_6
    sget-object v3, Lcom/apple/android/music/playback/model/AudioQuality;->NONE:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 266
    .line 267
    :goto_4
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    iput-object v3, p1, Lz8/a;->l:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 271
    .line 272
    new-instance v4, Lcom/apple/android/music/playback/util/HlsDownloadInfo;

    .line 273
    .line 274
    iget-object v5, p0, LF8/k;->e:Ljava/lang/String;

    .line 275
    .line 276
    iget-object v3, p1, Lz8/a;->p:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 277
    .line 278
    const-string v6, ""

    .line 279
    .line 280
    if-nez v3, :cond_c

    .line 281
    .line 282
    move-object v3, v6

    .line 283
    :cond_c
    :try_start_3
    invoke-virtual {v2}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    if-nez v2, :cond_d

    .line 288
    .line 289
    move-object v7, v6

    .line 290
    goto :goto_5

    .line 291
    :cond_d
    move-object v7, v2

    .line 292
    :goto_5
    iget-object v2, p1, Lz8/a;->i:Ljava/lang/String;

    .line 293
    .line 294
    if-nez v2, :cond_e

    .line 295
    .line 296
    move-object v8, v6

    .line 297
    goto :goto_6

    .line 298
    :cond_e
    move-object v8, v2

    .line 299
    :goto_6
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 300
    .line 301
    .line 302
    move-result v9

    .line 303
    iget-wide v10, p1, Lz8/a;->h:J

    .line 304
    .line 305
    move-object v6, v3

    .line 306
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/playback/util/HlsDownloadInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V

    .line 307
    .line 308
    .line 309
    sget-object p1, Lcom/apple/android/music/playback/util/HlsDownloadInfo;->Companion:Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;

    .line 310
    .line 311
    new-instance v1, Ljava/io/File;

    .line 312
    .line 313
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {p1, v1, v4}, Lcom/apple/android/music/playback/util/HlsDownloadInfo$Companion;->serializing(Ljava/io/File;Lcom/apple/android/music/playback/util/HlsDownloadInfo;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    .line 317
    .line 318
    .line 319
    goto :goto_8

    .line 320
    :catch_1
    :goto_7
    sget-object p1, LF8/h;->RETRY_ITEM:LF8/h;

    .line 321
    .line 322
    iput-object p1, p0, LF8/k;->g:LF8/h;

    .line 323
    .line 324
    invoke-virtual {p0, p1}, LF8/k;->a(LF8/h;)V

    .line 325
    .line 326
    .line 327
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 328
    .line 329
    return-object p0

    .line 330
    nop

    .line 331
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
