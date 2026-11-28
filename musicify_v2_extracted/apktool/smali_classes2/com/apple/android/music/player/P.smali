.class public final Lcom/apple/android/music/player/P;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/P$a;,
        Lcom/apple/android/music/player/P$b;
    }
.end annotation


# static fields
.field public static final a:Lcom/apple/android/music/player/P;

.field public static final b:Lcom/google/gson/Gson;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/P;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 7
    .line 8
    new-instance v0, Lcom/google/gson/Gson;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/player/P;->b:Lcom/google/gson/Gson;

    .line 14
    .line 15
    return-void
.end method

.method public static final a(Lz3/y;)Lcom/apple/android/music/model/BaseContentItem;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const-string v2, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"

    .line 9
    .line 10
    invoke-virtual {v1, v2, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v0

    .line 16
    :goto_0
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x4

    .line 18
    const/4 v4, 0x3

    .line 19
    const/4 v5, 0x2

    .line 20
    if-eqz v1, :cond_5

    .line 21
    .line 22
    const/4 v0, 0x6

    .line 23
    if-eq v1, v0, :cond_3

    .line 24
    .line 25
    if-eq v1, v5, :cond_2

    .line 26
    .line 27
    if-eq v1, v4, :cond_3

    .line 28
    .line 29
    if-eq v1, v3, :cond_1

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/model/Album;

    .line 32
    .line 33
    invoke-direct {v0}, Lcom/apple/android/music/model/Album;-><init>()V

    .line 34
    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    new-instance v0, Lcom/apple/android/music/model/Artist;

    .line 38
    .line 39
    invoke-direct {v0}, Lcom/apple/android/music/model/Artist;-><init>()V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    new-instance v0, Lcom/apple/android/music/model/Playlist;

    .line 44
    .line 45
    invoke-direct {v0}, Lcom/apple/android/music/model/Playlist;-><init>()V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    new-instance v0, Lcom/apple/android/music/model/RadioStation;

    .line 50
    .line 51
    invoke-direct {v0}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    .line 52
    .line 53
    .line 54
    if-eqz p0, :cond_4

    .line 55
    .line 56
    iget-object v1, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 57
    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    const-string v6, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_HASH_ID"

    .line 61
    .line 62
    invoke-virtual {v1, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    goto :goto_1

    .line 67
    :cond_4
    move-object v1, v2

    .line 68
    :goto_1
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/RadioStation;->setHashId(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_5
    new-instance v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 73
    .line 74
    invoke-direct {v1, v0}, Lcom/apple/android/music/model/BaseContentItem;-><init>(I)V

    .line 75
    .line 76
    .line 77
    move-object v0, v1

    .line 78
    :goto_2
    if-eqz p0, :cond_8

    .line 79
    .line 80
    iget-object v1, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 81
    .line 82
    if-eqz v1, :cond_8

    .line 83
    .line 84
    const-string v6, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 85
    .line 86
    invoke-virtual {v1, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    if-eqz v6, :cond_6

    .line 91
    .line 92
    invoke-virtual {v0, v6}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    :cond_6
    const-string v6, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_PERSISTENT_ID"

    .line 96
    .line 97
    invoke-virtual {v1, v6}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 98
    .line 99
    .line 100
    move-result-wide v6

    .line 101
    invoke-virtual {v0, v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 102
    .line 103
    .line 104
    const-string v6, "com.apple.android.music.playback.metadata.CONTAINER_ARTWORK_TOKEN"

    .line 105
    .line 106
    invoke-virtual {v1, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    if-eqz v6, :cond_7

    .line 111
    .line 112
    invoke-virtual {v0, v6}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkToken(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    :cond_7
    const-string v6, "com.apple.android.music.playback.playbackstate.EXTRA_SOURCE_CONTAINER_TITLE"

    .line 116
    .line 117
    invoke-virtual {v1, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    if-eqz v1, :cond_8

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_8
    instance-of v1, v0, Lcom/apple/android/music/model/RadioStation;

    .line 127
    .line 128
    if-eqz v1, :cond_11

    .line 129
    .line 130
    if-eqz p0, :cond_9

    .line 131
    .line 132
    iget-object v1, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 133
    .line 134
    if-eqz v1, :cond_9

    .line 135
    .line 136
    sget-object v6, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Other:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 137
    .line 138
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    const-string v7, "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"

    .line 143
    .line 144
    invoke-virtual {v1, v7, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    goto :goto_3

    .line 149
    :cond_9
    sget-object v1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Other:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 150
    .line 151
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    :goto_3
    sget-object v6, Lcom/apple/android/music/player/P$a;->a:Lhi/b;

    .line 156
    .line 157
    invoke-static {v1, v6}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 162
    .line 163
    if-nez v1, :cond_a

    .line 164
    .line 165
    sget-object v1, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->Other:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 166
    .line 167
    :cond_a
    move-object v6, v0

    .line 168
    check-cast v6, Lcom/apple/android/music/model/RadioStation;

    .line 169
    .line 170
    sget-object v7, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 171
    .line 172
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    if-nez v1, :cond_b

    .line 176
    .line 177
    const/4 v1, -0x1

    .line 178
    goto :goto_4

    .line 179
    :cond_b
    sget-object v7, Lcom/apple/android/music/player/P$b;->a:[I

    .line 180
    .line 181
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    aget v1, v7, v1

    .line 186
    .line 187
    :goto_4
    const/4 v7, 0x1

    .line 188
    if-eq v1, v7, :cond_f

    .line 189
    .line 190
    if-eq v1, v5, :cond_e

    .line 191
    .line 192
    if-eq v1, v4, :cond_d

    .line 193
    .line 194
    if-eq v1, v3, :cond_c

    .line 195
    .line 196
    sget-object v1, Lcom/apple/android/music/model/RadioStation$StreamType;->Other:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_c
    sget-object v1, Lcom/apple/android/music/model/RadioStation$StreamType;->Shoutcast:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_d
    sget-object v1, Lcom/apple/android/music/model/RadioStation$StreamType;->M3U:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_e
    sget-object v1, Lcom/apple/android/music/model/RadioStation$StreamType;->PLS:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_f
    sget-object v1, Lcom/apple/android/music/model/RadioStation$StreamType;->HLS:Lcom/apple/android/music/model/RadioStation$StreamType;

    .line 209
    .line 210
    :goto_5
    invoke-virtual {v6, v1}, Lcom/apple/android/music/model/RadioStation;->setStreamType(Lcom/apple/android/music/model/RadioStation$StreamType;)V

    .line 211
    .line 212
    .line 213
    if-eqz p0, :cond_10

    .line 214
    .line 215
    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 216
    .line 217
    if-eqz p0, :cond_10

    .line 218
    .line 219
    const-string v1, "com.apple.android.music.playback.metadata.STATION_PROVIDER_NAME"

    .line 220
    .line 221
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    :cond_10
    invoke-virtual {v6, v2}, Lcom/apple/android/music/model/RadioStation;->setStationProviderName(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    :cond_11
    return-object v0
.end method

.method public static final b(Lz3/y;)Lcom/apple/android/music/model/PlaybackItem;
    .locals 10

    .line 1
    const-string v0, "metadata"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object v1, p0, Lz3/y;->J:Landroid/os/Bundle;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/player/P$d;

    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;-><init>(I)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const-string v2, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const-string v3, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"

    .line 24
    .line 25
    invoke-virtual {v1, v3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const/4 v4, 0x1

    .line 30
    const/4 v5, 0x2

    .line 31
    if-eq v2, v4, :cond_6

    .line 32
    .line 33
    if-eq v2, v5, :cond_5

    .line 34
    .line 35
    const/4 v6, 0x3

    .line 36
    if-eq v2, v6, :cond_4

    .line 37
    .line 38
    const/4 v7, 0x5

    .line 39
    if-eq v2, v7, :cond_3

    .line 40
    .line 41
    const/4 v7, 0x6

    .line 42
    if-eq v2, v7, :cond_2

    .line 43
    .line 44
    if-eq v3, v6, :cond_1

    .line 45
    .line 46
    if-eq v3, v7, :cond_1

    .line 47
    .line 48
    new-instance v2, Lcom/apple/android/music/player/P$c;

    .line 49
    .line 50
    invoke-direct {v2, v0}, Lcom/apple/android/music/model/BasePlaybackItem;-><init>(I)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    new-instance v2, Lcom/apple/android/music/model/RadioStation;

    .line 55
    .line 56
    invoke-direct {v2}, Lcom/apple/android/music/model/RadioStation;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v3, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_HASH_ID"

    .line 60
    .line 61
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/RadioStation;->setHashId(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_2
    new-instance v2, Lcom/apple/android/music/model/UploadedVideo;

    .line 70
    .line 71
    invoke-direct {v2}, Lcom/apple/android/music/model/UploadedVideo;-><init>()V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    new-instance v2, Lcom/apple/android/music/model/UploadedSong;

    .line 76
    .line 77
    invoke-direct {v2}, Lcom/apple/android/music/model/UploadedSong;-><init>()V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_4
    new-instance v2, Lcom/apple/android/music/model/Movie;

    .line 82
    .line 83
    invoke-direct {v2}, Lcom/apple/android/music/model/Movie;-><init>()V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_5
    new-instance v2, Lcom/apple/android/music/model/MusicVideo;

    .line 88
    .line 89
    invoke-direct {v2}, Lcom/apple/android/music/model/MusicVideo;-><init>()V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_6
    new-instance v2, Lcom/apple/android/music/model/Song;

    .line 94
    .line 95
    invoke-direct {v2}, Lcom/apple/android/music/model/Song;-><init>()V

    .line 96
    .line 97
    .line 98
    :goto_0
    const-string v3, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 99
    .line 100
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 101
    .line 102
    .line 103
    move-result-wide v6

    .line 104
    invoke-interface {v2, v6, v7}, Lcom/apple/android/music/model/PlaybackItem;->setQueueId(J)V

    .line 105
    .line 106
    .line 107
    instance-of v3, v2, Lcom/apple/android/music/model/RadioStation;

    .line 108
    .line 109
    const-string v6, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 110
    .line 111
    if-eqz v3, :cond_7

    .line 112
    .line 113
    move-object v3, v2

    .line 114
    check-cast v3, Lcom/apple/android/music/model/RadioStation;

    .line 115
    .line 116
    invoke-virtual {v1, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-virtual {v3, v7}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_7
    const-string v3, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 125
    .line 126
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :goto_1
    const-string v3, "com.apple.android.music.playback.metadata.IS_VOCAL_ATTENUATION_ALLOWED"

    .line 134
    .line 135
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    invoke-interface {v2, v3}, Lcom/apple/android/music/model/PlaybackItem;->setIsVocalAttenuationAllowed(Z)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-interface {v2, v3}, Lcom/apple/android/music/model/PlaybackItem;->setContainerId(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    const-string v3, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 150
    .line 151
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 152
    .line 153
    .line 154
    move-result-wide v6

    .line 155
    invoke-virtual {v2, v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 156
    .line 157
    .line 158
    const-string v3, "com.apple.android.music.playback.metadata.PLAYLIST_ITEM_PERSISTENT_ID"

    .line 159
    .line 160
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 161
    .line 162
    .line 163
    move-result-wide v6

    .line 164
    invoke-virtual {v2, v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setPlaylistItemPersistentId(J)V

    .line 165
    .line 166
    .line 167
    const-string v3, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_URI"

    .line 168
    .line 169
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/BaseContentItem;->setUrl(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    const/4 v3, 0x0

    .line 177
    iget-object v6, p0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 178
    .line 179
    if-eqz v6, :cond_8

    .line 180
    .line 181
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    goto :goto_2

    .line 186
    :cond_8
    move-object v6, v3

    .line 187
    :goto_2
    invoke-virtual {v2, v6}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    iget-object v6, p0, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 191
    .line 192
    if-eqz v6, :cond_9

    .line 193
    .line 194
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v6

    .line 198
    goto :goto_3

    .line 199
    :cond_9
    move-object v6, v3

    .line 200
    :goto_3
    invoke-virtual {v2, v6}, Lcom/apple/android/music/model/BaseContentItem;->setArtistName(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    iget-object v6, p0, Lz3/y;->n:Landroid/net/Uri;

    .line 204
    .line 205
    if-eqz v6, :cond_a

    .line 206
    .line 207
    invoke-virtual {v6}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    goto :goto_4

    .line 212
    :cond_a
    move-object v6, v3

    .line 213
    :goto_4
    invoke-virtual {v2, v6}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    iget-object v6, p0, Lz3/y;->o:Ljava/lang/Integer;

    .line 217
    .line 218
    if-eqz v6, :cond_b

    .line 219
    .line 220
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    :cond_b
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setTrackNumber(I)V

    .line 225
    .line 226
    .line 227
    const-string v0, "com.apple.android.music.playback.metadata.ALBUM_ID"

    .line 228
    .line 229
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setCollectionId(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    iget-object v0, p0, Lz3/y;->c:Ljava/lang/CharSequence;

    .line 237
    .line 238
    if-eqz v0, :cond_c

    .line 239
    .line 240
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    goto :goto_5

    .line 245
    :cond_c
    move-object v0, v3

    .line 246
    :goto_5
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setCollectionName(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    const-string v0, "android.media.IS_EXPLICIT"

    .line 250
    .line 251
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setExplicitContent(Z)V

    .line 256
    .line 257
    .line 258
    const-string v0, "com.apple.android.music.playback.metadata.RADIO_LIKE_STATE"

    .line 259
    .line 260
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setRadioLikeState(I)V

    .line 265
    .line 266
    .line 267
    const-string v0, "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"

    .line 268
    .line 269
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setIsLiveRadio(Z)V

    .line 274
    .line 275
    .line 276
    iget-object v0, p0, Lz3/y;->h:Ljava/lang/Long;

    .line 277
    .line 278
    if-eqz v0, :cond_d

    .line 279
    .line 280
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 281
    .line 282
    .line 283
    move-result-wide v6

    .line 284
    const-wide/16 v8, 0x3e8

    .line 285
    .line 286
    div-long/2addr v6, v8

    .line 287
    goto :goto_6

    .line 288
    :cond_d
    const-wide/16 v6, -0x1

    .line 289
    .line 290
    :goto_6
    invoke-interface {v2, v6, v7}, Lcom/apple/android/music/model/PlaybackItem;->setPlaybackDuration(J)V

    .line 291
    .line 292
    .line 293
    const-string v0, "com.apple.android.music.playback.metadata.HAS_LYRICS"

    .line 294
    .line 295
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setHasLyrics(Z)V

    .line 300
    .line 301
    .line 302
    const-string v0, "com.apple.android.music.playback.metadata.HAS_CUSTOM_LYRICS"

    .line 303
    .line 304
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setHasCustomLyrics(Z)V

    .line 309
    .line 310
    .line 311
    const-string v0, "com.apple.android.music.playback.metadata.CUSTOM_LYRICS"

    .line 312
    .line 313
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v0

    .line 317
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setCustomLyrics(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    const-string v0, "com.apple.android.music.playback.metadata.STATION_PROVIDER_NAME"

    .line 321
    .line 322
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setStationProviderName(Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    const-string v0, "com.apple.android.music.playback.metadata.OFFLINE_LYRICS_FILE_PATH"

    .line 330
    .line 331
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    invoke-interface {v2, v0}, Lcom/apple/android/music/model/PlaybackItem;->setOfflineLyricsFilePath(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    const-string v0, "com.apple.android.music.playback.metadata.ARTIST_ID"

    .line 339
    .line 340
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-virtual {v2, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtistId(Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    const-string v0, "com.apple.android.music.playback.metadata.COLLECTION_PERSISTENT_ID"

    .line 348
    .line 349
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 350
    .line 351
    .line 352
    move-result-wide v6

    .line 353
    invoke-virtual {v2, v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setCollectionPersistentId(J)V

    .line 354
    .line 355
    .line 356
    const-string v0, "com.apple.android.music.playback.metadata.IS_PLAYLIST_COLLABORATIVE"

    .line 357
    .line 358
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    invoke-virtual {v2, v0}, Lcom/apple/android/music/model/BaseContentItem;->setIsFromCollaborativeContainer(Z)V

    .line 363
    .line 364
    .line 365
    const-string v0, "com.apple.android.music.playback.metadata.CONTAINER_COLLABORATOR_STATUS"

    .line 366
    .line 367
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    invoke-virtual {v2, v0}, Lcom/apple/android/music/model/BaseContentItem;->setContainerCollaboratorStatus(I)V

    .line 372
    .line 373
    .line 374
    const-string v0, "com.apple.android.music.playback.metadata.ITEM_REACTION_COUNT"

    .line 375
    .line 376
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 377
    .line 378
    .line 379
    move-result-wide v6

    .line 380
    invoke-virtual {v2, v6, v7}, Lcom/apple/android/music/model/BaseContentItem;->setReactionCount(J)V

    .line 381
    .line 382
    .line 383
    const-string v0, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 384
    .line 385
    const/4 v6, -0x1

    .line 386
    invoke-virtual {v1, v0, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 387
    .line 388
    .line 389
    move-result v0

    .line 390
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 391
    .line 392
    .line 393
    move-result v7

    .line 394
    if-eq v7, v4, :cond_e

    .line 395
    .line 396
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 397
    .line 398
    .line 399
    move-result v4

    .line 400
    if-ne v4, v5, :cond_f

    .line 401
    .line 402
    :cond_e
    if-eq v0, v6, :cond_f

    .line 403
    .line 404
    instance-of v4, v2, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 405
    .line 406
    if-eqz v4, :cond_f

    .line 407
    .line 408
    move-object v4, v2

    .line 409
    check-cast v4, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 410
    .line 411
    invoke-virtual {v4, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setLikeState(I)V

    .line 412
    .line 413
    .line 414
    :cond_f
    const-string v0, "com.apple.android.music.playback.metadata.ARTWORK_BACKGROUND_COLOR"

    .line 415
    .line 416
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    int-to-long v6, v0

    .line 421
    invoke-static {v6, v7}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-virtual {v2, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkBGColor(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    const-string v0, "com.apple.android.music.playback.metadata.ARTWORK_JOE_COLORS"

    .line 429
    .line 430
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    if-eqz v0, :cond_10

    .line 435
    .line 436
    :try_start_0
    sget-object v4, Lcom/apple/android/music/utils/B0;->a:Lgk/r;

    .line 437
    .line 438
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 439
    .line 440
    .line 441
    new-instance v6, Lfk/i0;

    .line 442
    .line 443
    const-class v7, Ljava/lang/String;

    .line 444
    .line 445
    sget-object v8, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 446
    .line 447
    invoke-virtual {v8, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 448
    .line 449
    .line 450
    move-result-object v7

    .line 451
    sget-object v8, Lfk/o0;->a:Lfk/o0;

    .line 452
    .line 453
    invoke-static {v8}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 454
    .line 455
    .line 456
    move-result-object v8

    .line 457
    invoke-direct {v6, v7, v8}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v4, v6, v0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    check-cast v0, [Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 465
    .line 466
    goto :goto_7

    .line 467
    :catch_0
    move-object v0, v3

    .line 468
    :goto_7
    invoke-virtual {v2, v0}, Lcom/apple/android/music/model/BaseContentItem;->setArtworkJoeColors([Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    :cond_10
    instance-of v0, v2, Lcom/apple/android/music/model/Song;

    .line 472
    .line 473
    if-eqz v0, :cond_13

    .line 474
    .line 475
    move-object v0, v2

    .line 476
    check-cast v0, Lcom/apple/android/music/model/Song;

    .line 477
    .line 478
    const-string v4, "com.apple.android.music.playback.metadata.SHOW_COMPOSER_AS_ARTIST"

    .line 479
    .line 480
    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 481
    .line 482
    .line 483
    move-result v4

    .line 484
    invoke-virtual {v0, v4}, Lcom/apple/android/music/model/Song;->setShowComposer(Z)V

    .line 485
    .line 486
    .line 487
    iget-object p0, p0, Lz3/y;->B:Ljava/lang/CharSequence;

    .line 488
    .line 489
    if-eqz p0, :cond_11

    .line 490
    .line 491
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    :cond_11
    invoke-virtual {v0, v3}, Lcom/apple/android/music/model/Song;->setDescription(Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    const-string p0, "com.apple.android.music.playback.metadata.ALBUM_EDITORIAL_VIDEOS"

    .line 499
    .line 500
    invoke-virtual {v1, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object p0

    .line 504
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 505
    .line 506
    .line 507
    move-result v3

    .line 508
    if-nez v3, :cond_12

    .line 509
    .line 510
    invoke-static {}, Lja/u0;->c()Z

    .line 511
    .line 512
    .line 513
    move-result v3

    .line 514
    if-eqz v3, :cond_12

    .line 515
    .line 516
    invoke-static {p0}, Lcom/apple/android/music/playback/util/SerializationUtils;->deserializeStringObjectMap(Ljava/lang/String;)Ljava/util/Map;

    .line 517
    .line 518
    .line 519
    move-result-object p0

    .line 520
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/Song;->setEditorialVideos(Ljava/util/Map;)V

    .line 521
    .line 522
    .line 523
    goto :goto_8

    .line 524
    :cond_12
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 525
    .line 526
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/Song;->setEditorialVideos(Ljava/util/Map;)V

    .line 527
    .line 528
    .line 529
    :cond_13
    :goto_8
    instance-of p0, v2, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 530
    .line 531
    if-eqz p0, :cond_14

    .line 532
    .line 533
    move-object p0, v2

    .line 534
    check-cast p0, Lcom/apple/android/music/model/BasePlaybackItem;

    .line 535
    .line 536
    const-string v0, "com.apple.android.music.playback.metadata.METADATA_KEY_PLAYBACK_ENDPOINT_TYPE"

    .line 537
    .line 538
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 539
    .line 540
    .line 541
    move-result v0

    .line 542
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setPlaybackEndpointType(I)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {p0}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    if-eq v0, v5, :cond_14

    .line 550
    .line 551
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    invoke-virtual {p0, v0}, Lcom/apple/android/music/model/BasePlaybackItem;->setSubscriptionStoreId(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    :cond_14
    return-object v2
.end method

.method public static c(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/controller/MediaPlayerController;)Landroid/os/Bundle;
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    const-string v3, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPersistentId()J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    :cond_0
    const-string v2, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v1, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_URI"

    .line 35
    .line 36
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getUrl()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v1, "com.apple.android.music.playback.metadata.PLAYLIST_ITEM_PERSISTENT_ID"

    .line 44
    .line 45
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaylistItemPersistentId()J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 50
    .line 51
    .line 52
    const-string v1, "com.apple.android.music.playback.metadata.COLLECTION_PERSISTENT_ID"

    .line 53
    .line 54
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getCollectionPersistentId()J

    .line 55
    .line 56
    .line 57
    move-result-wide v2

    .line 58
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 59
    .line 60
    .line 61
    const-string v1, "com.apple.android.music.playback.metadata.METADATA_KEY_PLAYBACK_ENDPOINT_TYPE"

    .line 62
    .line 63
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getPlaybackEndpointType()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    const-string v1, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 73
    .line 74
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentContainerStoreId()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v1, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_PERSISTENT_ID"

    .line 82
    .line 83
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentContainerPersistentId()J

    .line 84
    .line 85
    .line 86
    move-result-wide v2

    .line 87
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 88
    .line 89
    .line 90
    const-string v1, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_HASH_ID"

    .line 91
    .line 92
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentContainerHashId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    const-string v1, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"

    .line 100
    .line 101
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentContainerType()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    const-string v1, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_INDEX"

    .line 109
    .line 110
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentContainerIndex()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 115
    .line 116
    .line 117
    const-string v1, "com.apple.android.music.playback.metadata.CONTAINER_ARTWORK_TOKEN"

    .line 118
    .line 119
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getContainerArtworkToken()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_1
    const-string p1, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 127
    .line 128
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getType()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 133
    .line 134
    .line 135
    const-string p1, "com.apple.android.music.playback.metadata.ARTIST_ID"

    .line 136
    .line 137
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getArtistSubscriptionStoreId()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    const-string p1, "com.apple.android.music.playback.metadata.ALBUM_ID"

    .line 145
    .line 146
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumSubscriptionStoreId()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const-string p1, "com.apple.android.music.playback.metadata.HAS_LYRICS"

    .line 154
    .line 155
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->hasLyricsAvailable()Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 160
    .line 161
    .line 162
    const-string p1, "com.apple.android.music.playback.metadata.HAS_CUSTOM_LYRICS"

    .line 163
    .line 164
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->hasCustomLyrics()Z

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 169
    .line 170
    .line 171
    const-string p1, "com.apple.android.music.playback.metadata.CUSTOM_LYRICS"

    .line 172
    .line 173
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getCustomLyrics()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string p1, "com.apple.android.music.playback.metadata.ARTWORK_BACKGROUND_COLOR"

    .line 181
    .line 182
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getArtworkBackgroundColor()I

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 187
    .line 188
    .line 189
    const-string p1, "android.media.IS_EXPLICIT"

    .line 190
    .line 191
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isExplicitContent()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 196
    .line 197
    .line 198
    const-string p1, "com.apple.android.music.playback.metadata.RADIO_LIKE_STATE"

    .line 199
    .line 200
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getRadioLikeState()I

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 205
    .line 206
    .line 207
    const-string p1, "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"

    .line 208
    .line 209
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 214
    .line 215
    .line 216
    const-string p1, "com.apple.android.music.playback.metadata.IS_LIBRARY_ITEM"

    .line 217
    .line 218
    instance-of v1, p0, Lcom/apple/android/music/playback/model/LibraryMediaItem;

    .line 219
    .line 220
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 221
    .line 222
    .line 223
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->inLibrary()Z

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    if-eqz p1, :cond_2

    .line 228
    .line 229
    const/4 p1, 0x1

    .line 230
    goto :goto_0

    .line 231
    :cond_2
    const/4 p1, 0x2

    .line 232
    :goto_0
    const-string v1, "com.apple.android.music.playback.metadata.IN_LIBRARY"

    .line 233
    .line 234
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 235
    .line 236
    .line 237
    const-string p1, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 238
    .line 239
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getLikeState()I

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 244
    .line 245
    .line 246
    const-string p1, "com.apple.android.music.playback.metadata.STATION_PROVIDER_NAME"

    .line 247
    .line 248
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getStationProviderName()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v1

    .line 252
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    const-string p1, "com.apple.android.music.playback.metadata.SHOW_COMPOSER_AS_ARTIST"

    .line 256
    .line 257
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->shouldShowComposerAsArtist()Z

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 262
    .line 263
    .line 264
    const-string p1, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"

    .line 265
    .line 266
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isFromContinuousPlayback()Z

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 271
    .line 272
    .line 273
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getStreamType()Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 278
    .line 279
    .line 280
    move-result p1

    .line 281
    const-string v1, "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"

    .line 282
    .line 283
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 284
    .line 285
    .line 286
    const-string p1, "com.apple.android.music.playback.metadata.METADATA_KEY_AUDIO_FLAVOR"

    .line 287
    .line 288
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAudioTraits()I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 293
    .line 294
    .line 295
    const-string p1, "com.apple.android.music.playback.metadata.IS_VOCAL_ATTENUATION_ALLOWED"

    .line 296
    .line 297
    const/4 v1, 0x0

    .line 298
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 299
    .line 300
    .line 301
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getEditorialVideos()Ljava/util/Map;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    invoke-static {p1}, Lcom/apple/android/music/playback/util/SerializationUtils;->serializeStringObjectMap(Ljava/util/Map;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p1

    .line 309
    const-string v1, "com.apple.android.music.playback.metadata.ALBUM_EDITORIAL_VIDEOS"

    .line 310
    .line 311
    invoke-virtual {v0, v1, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    const-string p1, "com.apple.android.music.playback.metadata.IS_PLAYLIST_COLLABORATIVE"

    .line 315
    .line 316
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isFromCollaborativeContainer()Z

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 321
    .line 322
    .line 323
    const-string p1, "com.apple.android.music.playback.metadata.CONTAINER_COLLABORATOR_STATUS"

    .line 324
    .line 325
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->containerCollaboratorStatus()I

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 330
    .line 331
    .line 332
    const-string p1, "com.apple.android.music.playback.metadata.ITEM_REACTION_COUNT"

    .line 333
    .line 334
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->reactionCount()J

    .line 335
    .line 336
    .line 337
    move-result-wide v1

    .line 338
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 339
    .line 340
    .line 341
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getArtworkJoeColors()[Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    const/4 v1, 0x0

    .line 346
    sget-object v2, Lcom/apple/android/music/player/P;->b:Lcom/google/gson/Gson;

    .line 347
    .line 348
    if-eqz p1, :cond_3

    .line 349
    .line 350
    invoke-virtual {v2, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object p1

    .line 354
    goto :goto_1

    .line 355
    :cond_3
    move-object p1, v1

    .line 356
    :goto_1
    const-string v3, "com.apple.android.music.playback.metadata.ARTWORK_JOE_COLORS"

    .line 357
    .line 358
    invoke-virtual {v0, v3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    const-string p1, "com.apple.android.music.playback.metadata.OFFLINE_LYRICS_FILE_PATH"

    .line 362
    .line 363
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->offlineLyricsFilePath()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v3

    .line 367
    invoke-virtual {v0, p1, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    invoke-interface {p0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSocialProfile()Lcom/apple/android/music/model/SocialProfile;

    .line 371
    .line 372
    .line 373
    move-result-object p0

    .line 374
    const-string p1, "com.apple.android.music.playback.metadata.METADATA_KEY_SOCIAL_PROFILE"

    .line 375
    .line 376
    if-eqz p0, :cond_4

    .line 377
    .line 378
    invoke-virtual {v2, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object p0

    .line 382
    invoke-virtual {v0, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    return-object v0

    .line 386
    :cond_4
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    return-object v0
.end method

.method public static d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lz3/w;
    .locals 21

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lz3/w$c$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Lz3/w$e$a;

    .line 14
    .line 15
    invoke-direct {v2}, Lz3/w$e$a;-><init>()V

    .line 16
    .line 17
    .line 18
    sget-object v8, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 19
    .line 20
    sget-object v10, LUf/l0;->e:LUf/l0;

    .line 21
    .line 22
    new-instance v13, Lz3/w$f$a;

    .line 23
    .line 24
    invoke-direct {v13}, Lz3/w$f$a;-><init>()V

    .line 25
    .line 26
    .line 27
    sget-object v20, Lz3/w$h;->d:Lz3/w$h;

    .line 28
    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-nez v3, :cond_0

    .line 34
    .line 35
    const-string v3, ""

    .line 36
    .line 37
    :cond_0
    move-object v15, v3

    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const/4 v4, 0x0

    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    move-object v3, v4

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    :goto_0
    new-instance v5, Lz3/y$a;

    .line 52
    .line 53
    invoke-direct {v5}, Lz3/y$a;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    if-eqz v6, :cond_2

    .line 61
    .line 62
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    goto :goto_1

    .line 67
    :cond_2
    move-object v6, v4

    .line 68
    :goto_1
    iput-object v6, v5, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    if-eqz v6, :cond_3

    .line 75
    .line 76
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    goto :goto_2

    .line 81
    :cond_3
    move-object v6, v4

    .line 82
    :goto_2
    iput-object v6, v5, Lz3/y$a;->b:Ljava/lang/CharSequence;

    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    if-eqz v6, :cond_4

    .line 89
    .line 90
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAlbumName()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    goto :goto_3

    .line 95
    :cond_4
    move-object v6, v4

    .line 96
    :goto_3
    iput-object v6, v5, Lz3/y$a;->c:Ljava/lang/CharSequence;

    .line 97
    .line 98
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    const-string v7, "SONGS"

    .line 103
    .line 104
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    const/4 v9, 0x0

    .line 109
    const/4 v11, 0x1

    .line 110
    const-string v12, "MUSIC_VIDEOS"

    .line 111
    .line 112
    if-nez v6, :cond_5

    .line 113
    .line 114
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    invoke-static {v6, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-nez v6, :cond_5

    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    const-string v14, "TVEPISODE"

    .line 129
    .line 130
    invoke-static {v6, v14}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-nez v6, :cond_5

    .line 135
    .line 136
    move v6, v11

    .line 137
    goto :goto_4

    .line 138
    :cond_5
    move v6, v9

    .line 139
    :goto_4
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    iput-object v6, v5, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 144
    .line 145
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 146
    .line 147
    iput-object v6, v5, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    if-eqz v6, :cond_c

    .line 154
    .line 155
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 156
    .line 157
    .line 158
    move-result v14

    .line 159
    sparse-switch v14, :sswitch_data_0

    .line 160
    .line 161
    .line 162
    goto :goto_5

    .line 163
    :sswitch_0
    const-string v7, "GENRES"

    .line 164
    .line 165
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-nez v6, :cond_6

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_6
    const/16 v6, 0xc

    .line 173
    .line 174
    goto :goto_6

    .line 175
    :sswitch_1
    const-string v7, "ALBUMS"

    .line 176
    .line 177
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    if-nez v6, :cond_7

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :cond_7
    const/16 v6, 0xa

    .line 185
    .line 186
    goto :goto_6

    .line 187
    :sswitch_2
    const-string v7, "PLAYLISTS"

    .line 188
    .line 189
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v6

    .line 193
    if-nez v6, :cond_8

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_8
    const/16 v6, 0xd

    .line 197
    .line 198
    goto :goto_6

    .line 199
    :sswitch_3
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    goto :goto_5

    .line 203
    :sswitch_4
    const-string v7, "ARTISTS"

    .line 204
    .line 205
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-nez v6, :cond_9

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_9
    const/16 v6, 0xb

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :sswitch_5
    invoke-virtual {v6, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v6

    .line 219
    if-nez v6, :cond_a

    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_a
    const/4 v6, 0x6

    .line 223
    goto :goto_6

    .line 224
    :sswitch_6
    const-string v7, "MOVIES"

    .line 225
    .line 226
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v6

    .line 230
    if-nez v6, :cond_b

    .line 231
    .line 232
    goto :goto_5

    .line 233
    :cond_b
    const/16 v6, 0x8

    .line 234
    .line 235
    goto :goto_6

    .line 236
    :cond_c
    :goto_5
    move v6, v11

    .line 237
    :goto_6
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    iput-object v6, v5, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 242
    .line 243
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    if-eqz v6, :cond_d

    .line 248
    .line 249
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    if-eqz v6, :cond_d

    .line 254
    .line 255
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v6

    .line 259
    if-eqz v6, :cond_d

    .line 260
    .line 261
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    if-nez v6, :cond_e

    .line 266
    .line 267
    :cond_d
    sget-object v6, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 268
    .line 269
    :cond_e
    iput-object v6, v5, Lz3/y$a;->n:Landroid/net/Uri;

    .line 270
    .line 271
    new-instance v6, Lz3/t;

    .line 272
    .line 273
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    invoke-direct {v6, v1}, Lz3/t;-><init>(Z)V

    .line 278
    .line 279
    .line 280
    iput-object v6, v5, Lz3/y$a;->i:Lz3/G;

    .line 281
    .line 282
    new-instance v1, Lz3/y;

    .line 283
    .line 284
    invoke-direct {v1, v5}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 285
    .line 286
    .line 287
    iget-object v5, v2, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 288
    .line 289
    if-eqz v5, :cond_f

    .line 290
    .line 291
    iget-object v5, v2, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 292
    .line 293
    if-eqz v5, :cond_10

    .line 294
    .line 295
    :cond_f
    move v9, v11

    .line 296
    :cond_10
    invoke-static {v9}, LF3/m;->y(Z)V

    .line 297
    .line 298
    .line 299
    move-object v5, v4

    .line 300
    if-eqz v3, :cond_12

    .line 301
    .line 302
    move-object v4, v3

    .line 303
    new-instance v3, Lz3/w$g;

    .line 304
    .line 305
    iget-object v6, v2, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 306
    .line 307
    if-eqz v6, :cond_11

    .line 308
    .line 309
    new-instance v5, Lz3/w$e;

    .line 310
    .line 311
    invoke-direct {v5, v2}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 312
    .line 313
    .line 314
    :cond_11
    move-object v6, v5

    .line 315
    const/4 v9, 0x0

    .line 316
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    const/4 v5, 0x0

    .line 322
    const/4 v7, 0x0

    .line 323
    invoke-direct/range {v3 .. v12}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 324
    .line 325
    .line 326
    move-object/from16 v17, v3

    .line 327
    .line 328
    goto :goto_7

    .line 329
    :cond_12
    move-object/from16 v17, v5

    .line 330
    .line 331
    :goto_7
    new-instance v14, Lz3/w;

    .line 332
    .line 333
    new-instance v2, Lz3/w$d;

    .line 334
    .line 335
    invoke-direct {v2, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 336
    .line 337
    .line 338
    new-instance v0, Lz3/w$f;

    .line 339
    .line 340
    invoke-direct {v0, v13}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 341
    .line 342
    .line 343
    move-object/from16 v18, v0

    .line 344
    .line 345
    move-object/from16 v19, v1

    .line 346
    .line 347
    move-object/from16 v16, v2

    .line 348
    .line 349
    invoke-direct/range {v14 .. v20}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 350
    .line 351
    .line 352
    return-object v14

    .line 353
    :sswitch_data_0
    .sparse-switch
        -0x781964bd -> :sswitch_6
        -0x5c0a692e -> :sswitch_5
        -0xdb6a14 -> :sswitch_4
        0x4b6b5de -> :sswitch_3
        0x36e1c8c1 -> :sswitch_2
        0x733943e4 -> :sswitch_1
        0x7d191b50 -> :sswitch_0
    .end sparse-switch
.end method

.method public static e(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/w;
    .locals 21

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_7

    .line 3
    .line 4
    new-instance v1, Lz3/w$c$a;

    .line 5
    .line 6
    invoke-direct {v1}, Lz3/w$c$a;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v2, Lz3/w$e$a;

    .line 10
    .line 11
    invoke-direct {v2}, Lz3/w$e$a;-><init>()V

    .line 12
    .line 13
    .line 14
    sget-object v8, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 15
    .line 16
    sget-object v10, LUf/l0;->e:LUf/l0;

    .line 17
    .line 18
    new-instance v13, Lz3/w$f$a;

    .line 19
    .line 20
    invoke-direct {v13}, Lz3/w$f$a;-><init>()V

    .line 21
    .line 22
    .line 23
    sget-object v20, Lz3/w$h;->d:Lz3/w$h;

    .line 24
    .line 25
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getUrl()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    :goto_0
    move-object v4, v3

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    :goto_1
    sget-object v3, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :goto_2
    invoke-interface/range {p1 .. p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-interface {v3}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getSubscriptionStoreId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    const-string v3, ""

    .line 58
    .line 59
    :cond_2
    move-object v15, v3

    .line 60
    invoke-static/range {p0 .. p1}, Lcom/apple/android/music/player/P;->f(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/y;

    .line 61
    .line 62
    .line 63
    move-result-object v19

    .line 64
    iget-object v3, v2, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 65
    .line 66
    if-eqz v3, :cond_4

    .line 67
    .line 68
    iget-object v3, v2, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 69
    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    const/4 v3, 0x0

    .line 74
    goto :goto_4

    .line 75
    :cond_4
    :goto_3
    const/4 v3, 0x1

    .line 76
    :goto_4
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 77
    .line 78
    .line 79
    if-eqz v4, :cond_6

    .line 80
    .line 81
    new-instance v3, Lz3/w$g;

    .line 82
    .line 83
    iget-object v5, v2, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 84
    .line 85
    if-eqz v5, :cond_5

    .line 86
    .line 87
    new-instance v0, Lz3/w$e;

    .line 88
    .line 89
    invoke-direct {v0, v2}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 90
    .line 91
    .line 92
    :cond_5
    move-object v6, v0

    .line 93
    const/4 v9, 0x0

    .line 94
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    const/4 v5, 0x0

    .line 100
    const/4 v7, 0x0

    .line 101
    invoke-direct/range {v3 .. v12}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 102
    .line 103
    .line 104
    move-object/from16 v17, v3

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_6
    move-object/from16 v17, v0

    .line 108
    .line 109
    :goto_5
    new-instance v14, Lz3/w;

    .line 110
    .line 111
    new-instance v0, Lz3/w$d;

    .line 112
    .line 113
    invoke-direct {v0, v1}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 114
    .line 115
    .line 116
    new-instance v1, Lz3/w$f;

    .line 117
    .line 118
    invoke-direct {v1, v13}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 119
    .line 120
    .line 121
    move-object/from16 v16, v0

    .line 122
    .line 123
    move-object/from16 v18, v1

    .line 124
    .line 125
    invoke-direct/range {v14 .. v20}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 126
    .line 127
    .line 128
    return-object v14

    .line 129
    :cond_7
    return-object v0
.end method

.method public static f(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/y;
    .locals 8

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumArtistName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    new-instance v1, Landroid/os/Bundle;

    .line 22
    .line 23
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getItem()Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, "getItem(...)"

    .line 31
    .line 32
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v2, p0}, Lcom/apple/android/music/player/P;->c(Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/playback/controller/MediaPlayerController;)Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    const-string v2, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 43
    .line 44
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 45
    .line 46
    .line 47
    move-result-wide v3

    .line 48
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 49
    .line 50
    .line 51
    const-string v2, "com.apple.android.music.playback.metadata.METADATA_KEY_IS_IN_QUEUE_SECTION"

    .line 52
    .line 53
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->isInQueueSection()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    const-string p1, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 61
    .line 62
    const/4 v2, -0x1

    .line 63
    invoke-virtual {v1, p1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->Liked:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/MediaLibrary$f;->e()I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    const/4 v3, 0x1

    .line 74
    if-ne p1, v2, :cond_0

    .line 75
    .line 76
    move p1, v3

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    const/4 p1, 0x0

    .line 79
    :goto_0
    new-instance v2, Lz3/y$a;

    .line 80
    .line 81
    invoke-direct {v2}, Lz3/y$a;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    iput-object v4, v2, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 89
    .line 90
    iput-object v1, v2, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 91
    .line 92
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    iput-object v1, v2, Lz3/y$a;->H:Ljava/lang/Integer;

    .line 97
    .line 98
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumTitle()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iput-object v1, v2, Lz3/y$a;->c:Ljava/lang/CharSequence;

    .line 103
    .line 104
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getArtworkUrl()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_1

    .line 109
    .line 110
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    if-nez v1, :cond_2

    .line 115
    .line 116
    :cond_1
    sget-object v1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 117
    .line 118
    :cond_2
    iput-object v1, v2, Lz3/y$a;->n:Landroid/net/Uri;

    .line 119
    .line 120
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getAlbumArtistName()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iput-object v1, v2, Lz3/y$a;->d:Ljava/lang/CharSequence;

    .line 125
    .line 126
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getArtistName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    iput-object v1, v2, Lz3/y$a;->b:Ljava/lang/CharSequence;

    .line 131
    .line 132
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 133
    .line 134
    iput-object v1, v2, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 135
    .line 136
    new-instance v1, Lz3/t;

    .line 137
    .line 138
    invoke-direct {v1, p1}, Lz3/t;-><init>(Z)V

    .line 139
    .line 140
    .line 141
    iput-object v1, v2, Lz3/y$a;->i:Lz3/G;

    .line 142
    .line 143
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 144
    .line 145
    .line 146
    move-result-wide v4

    .line 147
    const-wide/16 v6, -0x1

    .line 148
    .line 149
    cmp-long p1, v4, v6

    .line 150
    .line 151
    const/4 v1, 0x0

    .line 152
    if-eqz p1, :cond_3

    .line 153
    .line 154
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getDuration()J

    .line 155
    .line 156
    .line 157
    move-result-wide v4

    .line 158
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    goto :goto_1

    .line 163
    :cond_3
    if-eqz p0, :cond_4

    .line 164
    .line 165
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getDuration()J

    .line 166
    .line 167
    .line 168
    move-result-wide v4

    .line 169
    cmp-long p1, v4, v6

    .line 170
    .line 171
    if-eqz p1, :cond_4

    .line 172
    .line 173
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getDuration()J

    .line 174
    .line 175
    .line 176
    move-result-wide v4

    .line 177
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    goto :goto_1

    .line 182
    :cond_4
    move-object p1, v1

    .line 183
    :goto_1
    invoke-virtual {v2, p1}, Lz3/y$a;->c(Ljava/lang/Long;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getGenreName()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    iput-object p1, v2, Lz3/y$a;->E:Ljava/lang/CharSequence;

    .line 191
    .line 192
    invoke-interface {v0}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getComposerName()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    iput-object p1, v2, Lz3/y$a;->A:Ljava/lang/CharSequence;

    .line 197
    .line 198
    if-eqz p0, :cond_5

    .line 199
    .line 200
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackQueueIndex()I

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    add-int/2addr p1, v3

    .line 205
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    goto :goto_2

    .line 210
    :cond_5
    move-object p1, v1

    .line 211
    :goto_2
    iput-object p1, v2, Lz3/y$a;->o:Ljava/lang/Integer;

    .line 212
    .line 213
    if-eqz p0, :cond_6

    .line 214
    .line 215
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackQueueItemCount()I

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    :cond_6
    iput-object v1, v2, Lz3/y$a;->p:Ljava/lang/Integer;

    .line 224
    .line 225
    new-instance p0, Lz3/y;

    .line 226
    .line 227
    invoke-direct {p0, v2}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 228
    .line 229
    .line 230
    return-object p0

    .line 231
    :cond_7
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 232
    .line 233
    const-string p1, "EMPTY"

    .line 234
    .line 235
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    return-object p0
.end method
