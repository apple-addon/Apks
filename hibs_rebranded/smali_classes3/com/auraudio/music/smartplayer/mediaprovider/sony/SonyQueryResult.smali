.class public Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "SonyQueryResult"


# instance fields
.field protected mList_AudioInfo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method private checkIndex(I)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz p1, :cond_1

    .line 6
    .line 7
    if-lt p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method


# virtual methods
.method public checkIfLoaded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 2
    .line 3
    return v0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->checkIfLoaded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->checkIndex(I)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 23
    .line 24
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->attach(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setProvider(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public loadAsync()V
    .locals 15

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 7
    .line 8
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->getSimpleOnlinePlaylist()Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    instance-of v4, v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 19
    .line 20
    if-eqz v4, :cond_2

    .line 21
    .line 22
    move-object v4, v1

    .line 23
    check-cast v4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;

    .line 24
    .line 25
    const/4 v5, 0x0

    .line 26
    :goto_0
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;->getSize()I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    if-ge v5, v6, :cond_7

    .line 31
    .line 32
    invoke-virtual {v1, v5}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    move-object v8, v6

    .line 37
    check-cast v8, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 38
    .line 39
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getBitrate()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatSampleRate(Ljava/lang/String;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v9

    .line 47
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getBitrate()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatSampleSize(Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    move-result v11

    .line 55
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getSize()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-static {v6}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatAudioSize(Ljava/lang/String;)J

    .line 60
    .line 61
    .line 62
    move-result-wide v12

    .line 63
    iget-object v6, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 64
    .line 65
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    const-class v7, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 70
    .line 71
    if-ne v6, v7, :cond_1

    .line 72
    .line 73
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLocalPath()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-nez v7, :cond_0

    .line 82
    .line 83
    new-instance v7, Ljava/io/File;

    .line 84
    .line 85
    invoke-direct {v7, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_0

    .line 93
    .line 94
    const/4 v6, 0x1

    .line 95
    goto :goto_1

    .line 96
    :cond_0
    const/4 v6, 0x0

    .line 97
    :goto_1
    new-instance v7, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 98
    .line 99
    invoke-direct {v7, v8, v6}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Z)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_1
    new-instance v6, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 104
    .line 105
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAlbumListBean;->getHiresFlag()Z

    .line 106
    .line 107
    .line 108
    move-result v14

    .line 109
    move-object v7, v6

    .line 110
    invoke-direct/range {v7 .. v14}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;JIJZ)V

    .line 111
    .line 112
    .line 113
    :goto_2
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    add-int/lit8 v5, v5, 0x1

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_2
    instance-of v4, v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPlaylistBean;

    .line 120
    .line 121
    if-eqz v4, :cond_7

    .line 122
    .line 123
    :goto_3
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;->getSize()I

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    if-ge v2, v4, :cond_7

    .line 128
    .line 129
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    .line 130
    .line 131
    .line 132
    move-result-object v4

    .line 133
    check-cast v4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 134
    .line 135
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->cookSonyAudioInfo(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    add-int/lit8 v2, v2, 0x1

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 146
    .line 147
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->getSimpleOnlinePlaylistItems()Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    if-eqz v1, :cond_7

    .line 154
    .line 155
    :goto_4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-ge v2, v4, :cond_7

    .line 160
    .line 161
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    check-cast v4, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;

    .line 166
    .line 167
    instance-of v5, v4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 168
    .line 169
    if-eqz v5, :cond_5

    .line 170
    .line 171
    check-cast v4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 172
    .line 173
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mQuery:Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 174
    .line 175
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    const-class v6, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 180
    .line 181
    if-ne v5, v6, :cond_4

    .line 182
    .line 183
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->cookSonyLocalAudioInfo(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_4
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->cookSonyAudioInfo(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto :goto_5

    .line 199
    :cond_5
    instance-of v5, v4, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;

    .line 200
    .line 201
    if-eqz v5, :cond_6

    .line 202
    .line 203
    move-object v7, v4

    .line 204
    check-cast v7, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;

    .line 205
    .line 206
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getBitrate()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatSampleRate(Ljava/lang/String;)J

    .line 211
    .line 212
    .line 213
    move-result-wide v8

    .line 214
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getBitrate()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatSampleSize(Ljava/lang/String;)I

    .line 219
    .line 220
    .line 221
    move-result v10

    .line 222
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getSize()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->formatAudioSize(Ljava/lang/String;)J

    .line 227
    .line 228
    .line 229
    move-result-wide v11

    .line 230
    new-instance v4, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 231
    .line 232
    const/4 v13, 0x0

    .line 233
    move-object v6, v4

    .line 234
    invoke-direct/range {v6 .. v13}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;JIJZ)V

    .line 235
    .line 236
    .line 237
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    :cond_6
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 241
    .line 242
    goto :goto_4

    .line 243
    :cond_7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 244
    .line 245
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 246
    .line 247
    .line 248
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 249
    .line 250
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 251
    .line 252
    .line 253
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 254
    .line 255
    monitor-enter v0

    .line 256
    :try_start_0
    iput-boolean v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoaded:Z

    .line 257
    .line 258
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->mLoadLock:Ljava/lang/Object;

    .line 259
    .line 260
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 261
    .line 262
    .line 263
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 264
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->notifyChanged()V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :catchall_0
    move-exception v1

    .line 269
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 270
    throw v1
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQueryResult;->mList_AudioInfo:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
