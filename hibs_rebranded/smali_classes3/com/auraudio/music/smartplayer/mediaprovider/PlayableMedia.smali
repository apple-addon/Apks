.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "PlayableMedia"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static sCurrentMediaList:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;"
        }
    .end annotation
.end field

.field private static sExpectJiShiHouBoSize:I

.field private static sExpectModCount:I

.field private static sInsertOrMoveModCount:I


# instance fields
.field private executorService:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    sput v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sExpectModCount:I

    .line 11
    .line 12
    sput v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sExpectJiShiHouBoSize:I

    .line 13
    .line 14
    sput v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sInsertOrMoveModCount:I

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    return-void
.end method

.method private static Am_I_Belongto_JiShiHouBo(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->ownerName()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    :goto_0
    return p0
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->lambda$play$0(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->getAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static acquirePlaylist(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;I)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;"
        }
    .end annotation

    .line 1
    const/4 p2, 0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 4
    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v2, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    const-string v2, "Songlist"

    .line 23
    .line 24
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-nez v2, :cond_0

    .line 41
    .line 42
    const-string v2, "|.JiShiHouBo.|"

    .line 43
    .line 44
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-eqz p0, :cond_0

    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    monitor-exit v1

    .line 55
    return-object p0

    .line 56
    :catchall_0
    move-exception p0

    .line 57
    goto/16 :goto_6

    .line 58
    .line 59
    :cond_0
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sCurrentMediaList:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 60
    .line 61
    if-ne p0, p1, :cond_2

    .line 62
    .line 63
    sget p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sExpectModCount:I

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->modifyCount()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-ne p0, v2, :cond_2

    .line 70
    .line 71
    sget p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sExpectJiShiHouBoSize:I

    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-ne p0, v2, :cond_2

    .line 82
    .line 83
    sget p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sInsertOrMoveModCount:I

    .line 84
    .line 85
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->getModifyCount()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eq p0, v2, :cond_1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    goto/16 :goto_5

    .line 97
    .line 98
    :cond_2
    :goto_0
    sput-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sCurrentMediaList:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->modifyCount()I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    sput p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sExpectModCount:I

    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->getModifyCount()I

    .line 107
    .line 108
    .line 109
    move-result p0

    .line 110
    sput p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sInsertOrMoveModCount:I

    .line 111
    .line 112
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    const/16 v2, 0x7530

    .line 117
    .line 118
    if-ge p0, v2, :cond_3

    .line 119
    .line 120
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->loadAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    goto :goto_1

    .line 125
    :cond_3
    const/4 p0, 0x0

    .line 126
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 139
    .line 140
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-eqz v2, :cond_a

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->query()Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 155
    .line 156
    if-ne v3, v2, :cond_4

    .line 157
    .line 158
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 163
    .line 164
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    const-string v4, "path"

    .line 173
    .line 174
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 179
    .line 180
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 185
    .line 186
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 187
    .line 188
    .line 189
    new-array p2, p2, [Ljava/lang/Object;

    .line 190
    .line 191
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    aput-object v3, p2, v0

    .line 196
    .line 197
    invoke-virtual {v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result p2

    .line 201
    invoke-virtual {v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 202
    .line 203
    .line 204
    goto/16 :goto_3

    .line 205
    .line 206
    :cond_4
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 207
    .line 208
    if-ne v3, v2, :cond_8

    .line 209
    .line 210
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/AlbumMediaListProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 215
    .line 216
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->elements()Ljava/util/List;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    if-ne v4, p2, :cond_5

    .line 233
    .line 234
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 235
    .line 236
    .line 237
    move-result-object v3

    .line 238
    const-string v4, "Album"

    .line 239
    .line 240
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    if-eqz v3, :cond_9

    .line 245
    .line 246
    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->logger:Lorg/apache/log4j/Logger;

    .line 247
    .line 248
    const-string v5, "tag-f nice active album medialist"

    .line 249
    .line 250
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 254
    .line 255
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    check-cast v3, Ljava/lang/String;

    .line 260
    .line 261
    new-array p2, p2, [Ljava/lang/Object;

    .line 262
    .line 263
    aput-object v3, p2, v0

    .line 264
    .line 265
    invoke-virtual {v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result p2

    .line 269
    invoke-virtual {v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 270
    .line 271
    .line 272
    goto :goto_3

    .line 273
    :cond_5
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    const/4 v4, 0x2

    .line 278
    if-ne v3, v4, :cond_9

    .line 279
    .line 280
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    const-string v4, "Album"

    .line 285
    .line 286
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 291
    .line 292
    .line 293
    move-result-object v4

    .line 294
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->elements()Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v4

    .line 298
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    :cond_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 303
    .line 304
    .line 305
    move-result v5

    .line 306
    if-eqz v5, :cond_7

    .line 307
    .line 308
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v5

    .line 312
    check-cast v5, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 313
    .line 314
    instance-of v5, v5, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OrderBy;

    .line 315
    .line 316
    if-eqz v5, :cond_6

    .line 317
    .line 318
    const/4 v4, 0x1

    .line 319
    goto :goto_2

    .line 320
    :cond_7
    const/4 v4, 0x0

    .line 321
    :goto_2
    if-eqz v3, :cond_9

    .line 322
    .line 323
    if-eqz v4, :cond_9

    .line 324
    .line 325
    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->logger:Lorg/apache/log4j/Logger;

    .line 326
    .line 327
    const-string v5, "tag-f nice active album medialist"

    .line 328
    .line 329
    invoke-virtual {v4, v5}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 333
    .line 334
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    check-cast v3, Ljava/lang/String;

    .line 339
    .line 340
    new-array p2, p2, [Ljava/lang/Object;

    .line 341
    .line 342
    aput-object v3, p2, v0

    .line 343
    .line 344
    invoke-virtual {v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result p2

    .line 348
    invoke-virtual {v2, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 349
    .line 350
    .line 351
    goto :goto_3

    .line 352
    :cond_8
    new-instance p2, Ljava/lang/StringBuilder;

    .line 353
    .line 354
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 355
    .line 356
    .line 357
    const-string v0, "known queryClz clz "

    .line 358
    .line 359
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 367
    .line 368
    .line 369
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object p2

    .line 373
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    :cond_9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 377
    .line 378
    .line 379
    move-result-object p2

    .line 380
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->disable()V

    .line 381
    .line 382
    .line 383
    :cond_a
    :goto_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 384
    .line 385
    .line 386
    move-result-object p2

    .line 387
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->cancelCurrentTask()V

    .line 388
    .line 389
    .line 390
    if-eqz p0, :cond_b

    .line 391
    .line 392
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->acquire(Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 397
    .line 398
    .line 399
    move-object p0, p1

    .line 400
    goto :goto_4

    .line 401
    :cond_b
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->beginAcquire()V

    .line 402
    .line 403
    .line 404
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->loadAndAddAudioInfosToJiShiHouBo(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 405
    .line 406
    .line 407
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->endAcquire()V

    .line 408
    .line 409
    .line 410
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 411
    .line 412
    .line 413
    move-result-object p0

    .line 414
    :goto_4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 415
    .line 416
    .line 417
    move-result p1

    .line 418
    sput p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sExpectJiShiHouBoSize:I

    .line 419
    .line 420
    :goto_5
    monitor-exit v1

    .line 421
    return-object p0

    .line 422
    :goto_6
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 423
    throw p0
.end method

.method private acquirePlaylistToPlay(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/player/IPlayer;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;I",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;",
            ")V"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->query()Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->sqlWithArgs()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->sqlArgs()[Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->sqlArgs()[Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    array-length v1, v1

    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    const-string v1, "SELECT * FROM AudioItem"

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->sqlWithArgs()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    goto :goto_0

    .line 59
    :catch_0
    move-exception v0

    .line 60
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    :goto_0
    invoke-static {p0, p3, p4}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->acquirePlaylist(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;I)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0, p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-eqz v0, :cond_1

    .line 82
    .line 83
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setProvider(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isChangeToStop(Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    if-eqz p2, :cond_1

    .line 99
    .line 100
    return-void

    .line 101
    :cond_1
    invoke-interface {p1, p3, p4, p5}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public static checkPlayHibyLinkAudio(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;",
            "Lcom/auraudio/music/smartplayer/player/IPlayer;",
            "I)V"
        }
    .end annotation

    .line 1
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 2
    .line 3
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-nez p0, :cond_0

    .line 11
    .line 12
    const-string p0, "PlayableMedia"

    .line 13
    .line 14
    const-string p1, "checkPlayHibyLinkAudio  mediaInfo == null"

    .line 15
    .line 16
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    instance-of p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 24
    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 28
    .line 29
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    instance-of p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 34
    .line 35
    if-eqz p2, :cond_2

    .line 36
    .line 37
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->playAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    monitor-exit v0

    .line 47
    return-void

    .line 48
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    throw p0
.end method

.method private static getAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    :goto_0
    new-instance v3, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const-class v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    if-eqz v1, :cond_b

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    const/16 v6, 0xbb8

    .line 39
    .line 40
    div-int/2addr v5, v6

    .line 41
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    rem-int/2addr v7, v6

    .line 50
    if-eqz v7, :cond_1

    .line 51
    .line 52
    const/4 v7, 0x1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/4 v7, 0x0

    .line 55
    :goto_1
    add-int/2addr v5, v7

    .line 56
    const/4 v7, 0x1

    .line 57
    :goto_2
    if-gt v7, v5, :cond_f

    .line 58
    .line 59
    if-eqz p2, :cond_2

    .line 60
    .line 61
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_2

    .line 66
    .line 67
    return-object v3

    .line 68
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    invoke-virtual {v8, v7, v6}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAudios(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    if-nez v8, :cond_3

    .line 77
    .line 78
    return-object v3

    .line 79
    :cond_3
    :try_start_0
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    .line 82
    const/4 v9, 0x0

    .line 83
    :goto_3
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 84
    .line 85
    .line 86
    move-result v10

    .line 87
    if-ge v9, v10, :cond_9

    .line 88
    .line 89
    if-eqz p2, :cond_4

    .line 90
    .line 91
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    if-eqz v10, :cond_4

    .line 96
    .line 97
    return-object v3

    .line 98
    :cond_4
    invoke-virtual {v8, v9}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    check-cast v10, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 103
    .line 104
    if-nez v10, :cond_5

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_5
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    invoke-virtual {v4, v11}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    if-eqz v11, :cond_7

    .line 116
    .line 117
    check-cast v10, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 118
    .line 119
    instance-of v11, v10, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 120
    .line 121
    if-eqz v11, :cond_6

    .line 122
    .line 123
    move-object v11, v10

    .line 124
    check-cast v11, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 125
    .line 126
    iput-object v2, v11, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 127
    .line 128
    :cond_6
    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_7
    check-cast v10, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 133
    .line 134
    invoke-virtual {v10}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 135
    .line 136
    .line 137
    move-result-object v10

    .line 138
    instance-of v11, v10, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 139
    .line 140
    if-eqz v11, :cond_8

    .line 141
    .line 142
    move-object v11, v10

    .line 143
    check-cast v11, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 144
    .line 145
    iput-object v2, v11, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 146
    .line 147
    :cond_8
    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    :goto_4
    add-int/2addr v9, v0

    .line 151
    goto :goto_3

    .line 152
    :cond_9
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 153
    .line 154
    .line 155
    if-eqz v1, :cond_a

    .line 156
    .line 157
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 158
    .line 159
    .line 160
    move-result-object v9

    .line 161
    instance-of v9, v9, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 162
    .line 163
    if-eqz v9, :cond_a

    .line 164
    .line 165
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    check-cast v8, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 170
    .line 171
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->clearAudioItems()V

    .line 172
    .line 173
    .line 174
    :cond_a
    add-int/2addr v7, v0

    .line 175
    goto :goto_2

    .line 176
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 181
    .line 182
    .line 183
    return-object v3

    .line 184
    :cond_b
    const/4 v1, 0x0

    .line 185
    :goto_5
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    if-ge v1, v5, :cond_f

    .line 190
    .line 191
    if-eqz p2, :cond_c

    .line 192
    .line 193
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;->isCanceled()Z

    .line 194
    .line 195
    .line 196
    move-result v5

    .line 197
    if-eqz v5, :cond_c

    .line 198
    .line 199
    return-object v2

    .line 200
    :cond_c
    invoke-virtual {p1, v1}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    check-cast v5, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 205
    .line 206
    if-nez v5, :cond_d

    .line 207
    .line 208
    goto :goto_6

    .line 209
    :cond_d
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    invoke-virtual {v4, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    if-eqz v6, :cond_e

    .line 218
    .line 219
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 220
    .line 221
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    goto :goto_6

    .line 225
    :cond_e
    check-cast v5, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 226
    .line 227
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 228
    .line 229
    .line 230
    move-result-object v5

    .line 231
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    :goto_6
    add-int/2addr v1, v0

    .line 235
    goto :goto_5

    .line 236
    :cond_f
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 249
    .line 250
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result p2

    .line 254
    if-eqz p2, :cond_16

    .line 255
    .line 256
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->query()Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 257
    .line 258
    .line 259
    move-result-object p2

    .line 260
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->getDataClass()Ljava/lang/Class;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 265
    .line 266
    if-ne v1, p2, :cond_10

    .line 267
    .line 268
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 273
    .line 274
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 275
    .line 276
    .line 277
    move-result-object p2

    .line 278
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    const-string v1, "path"

    .line 283
    .line 284
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 289
    .line 290
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 295
    .line 296
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->resolveMetaFromHibyUri()V

    .line 297
    .line 298
    .line 299
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    new-array v0, v0, [Ljava/lang/Object;

    .line 304
    .line 305
    aput-object p1, v0, p0

    .line 306
    .line 307
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result p0

    .line 311
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 312
    .line 313
    .line 314
    goto/16 :goto_8

    .line 315
    .line 316
    :cond_10
    if-ne v4, p2, :cond_14

    .line 317
    .line 318
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 319
    .line 320
    .line 321
    move-result-object p2

    .line 322
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/AlbumMediaListProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 323
    .line 324
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;

    .line 325
    .line 326
    .line 327
    move-result-object p2

    .line 328
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->elements()Ljava/util/List;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    const-string v4, "tag-f nice active album medialist"

    .line 341
    .line 342
    const-string v5, "Album"

    .line 343
    .line 344
    if-ne v2, v0, :cond_11

    .line 345
    .line 346
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    invoke-virtual {p1, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 351
    .line 352
    .line 353
    move-result-object p1

    .line 354
    if-eqz p1, :cond_15

    .line 355
    .line 356
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->logger:Lorg/apache/log4j/Logger;

    .line 357
    .line 358
    invoke-virtual {v1, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 362
    .line 363
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    check-cast p1, Ljava/lang/String;

    .line 368
    .line 369
    new-array v0, v0, [Ljava/lang/Object;

    .line 370
    .line 371
    aput-object p1, v0, p0

    .line 372
    .line 373
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result p0

    .line 377
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 378
    .line 379
    .line 380
    goto :goto_8

    .line 381
    :cond_11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    const/4 v2, 0x2

    .line 386
    if-ne v1, v2, :cond_15

    .line 387
    .line 388
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    invoke-virtual {v1, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->myWhere()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 397
    .line 398
    .line 399
    move-result-object p1

    .line 400
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->elements()Ljava/util/List;

    .line 401
    .line 402
    .line 403
    move-result-object p1

    .line 404
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 405
    .line 406
    .line 407
    move-result-object p1

    .line 408
    :cond_12
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 409
    .line 410
    .line 411
    move-result v2

    .line 412
    if-eqz v2, :cond_13

    .line 413
    .line 414
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 419
    .line 420
    instance-of v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OrderBy;

    .line 421
    .line 422
    if-eqz v2, :cond_12

    .line 423
    .line 424
    const/4 p1, 0x1

    .line 425
    goto :goto_7

    .line 426
    :cond_13
    const/4 p1, 0x0

    .line 427
    :goto_7
    if-eqz v1, :cond_15

    .line 428
    .line 429
    if-eqz p1, :cond_15

    .line 430
    .line 431
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->logger:Lorg/apache/log4j/Logger;

    .line 432
    .line 433
    invoke-virtual {p1, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 434
    .line 435
    .line 436
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 437
    .line 438
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object p1

    .line 442
    check-cast p1, Ljava/lang/String;

    .line 443
    .line 444
    new-array v0, v0, [Ljava/lang/Object;

    .line 445
    .line 446
    aput-object p1, v0, p0

    .line 447
    .line 448
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->configure([Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result p0

    .line 452
    invoke-virtual {p2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->active(Z)Z

    .line 453
    .line 454
    .line 455
    goto :goto_8

    .line 456
    :cond_14
    new-instance p0, Ljava/lang/StringBuilder;

    .line 457
    .line 458
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 459
    .line 460
    .line 461
    const-string p1, "known queryClz clz "

    .line 462
    .line 463
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 464
    .line 465
    .line 466
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object p1

    .line 470
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 471
    .line 472
    .line 473
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object p0

    .line 477
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    :cond_15
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 481
    .line 482
    .line 483
    move-result-object p0

    .line 484
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->disable()V

    .line 485
    .line 486
    .line 487
    :cond_16
    :goto_8
    return-object v3
.end method

.method public static final invalidCurrentList()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    sput v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sExpectModCount:I

    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$play$0(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 6

    .line 1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 2
    .line 3
    iget v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mIndexInList:I

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move-object v2, p2

    .line 8
    move-object v5, p3

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->acquirePlaylistToPlay(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static loadAndAddAudioInfosToJiShiHouBo(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    :goto_0
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    const/16 v3, 0xbb8

    .line 21
    .line 22
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    .line 24
    .line 25
    const-class v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    if-eqz v0, :cond_8

    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    div-int/2addr p0, v3

    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    rem-int/2addr v0, v3

    .line 48
    const/4 v1, 0x1

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v0, 0x0

    .line 54
    :goto_1
    add-int/2addr p0, v0

    .line 55
    :goto_2
    if-gt v1, p0, :cond_d

    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, v1, v3}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAudios(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    return-void

    .line 68
    :cond_2
    :try_start_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    const/4 v6, 0x0

    .line 72
    :goto_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    if-ge v6, v7, :cond_7

    .line 77
    .line 78
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    check-cast v7, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 83
    .line 84
    if-nez v7, :cond_3

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_3
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    invoke-virtual {v4, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    const/4 v9, 0x0

    .line 96
    if-eqz v8, :cond_5

    .line 97
    .line 98
    check-cast v7, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 99
    .line 100
    instance-of v8, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 101
    .line 102
    if-eqz v8, :cond_4

    .line 103
    .line 104
    move-object v8, v7

    .line 105
    check-cast v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 106
    .line 107
    iput-object v9, v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 108
    .line 109
    :cond_4
    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_5
    check-cast v7, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 114
    .line 115
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    instance-of v8, v7, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 120
    .line 121
    if-eqz v8, :cond_6

    .line 122
    .line 123
    move-object v8, v7

    .line 124
    check-cast v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 125
    .line 126
    iput-object v9, v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 127
    .line 128
    :cond_6
    invoke-interface {v2, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_7
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->add(Ljava/util/List;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 141
    .line 142
    .line 143
    add-int/lit8 v1, v1, 0x1

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_8
    :goto_5
    if-ge v5, v1, :cond_c

    .line 155
    .line 156
    invoke-virtual {p0, v5}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 161
    .line 162
    if-nez v0, :cond_9

    .line 163
    .line 164
    goto :goto_7

    .line 165
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {v4, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    if-eqz v3, :cond_a

    .line 174
    .line 175
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 176
    .line 177
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_a
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 182
    .line 183
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    :goto_6
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    const/16 v3, 0x7530

    .line 195
    .line 196
    if-lt v0, v3, :cond_b

    .line 197
    .line 198
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->add(Ljava/util/List;)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 202
    .line 203
    .line 204
    :cond_b
    :goto_7
    add-int/lit8 v5, v5, 0x1

    .line 205
    .line 206
    goto :goto_5

    .line 207
    :cond_c
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 208
    .line 209
    .line 210
    move-result p0

    .line 211
    if-nez p0, :cond_d

    .line 212
    .line 213
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->add(Ljava/util/List;)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 217
    .line 218
    .line 219
    :cond_d
    return-void
.end method

.method private static loadAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    :goto_0
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    .line 22
    .line 23
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    if-eqz v0, :cond_9

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    const/16 v4, 0xbb8

    .line 37
    .line 38
    div-int/2addr p0, v4

    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getCountOfAudioItems()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    rem-int/2addr v5, v4

    .line 48
    const/4 v6, 0x1

    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    const/4 v5, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/4 v5, 0x0

    .line 54
    :goto_1
    add-int/2addr p0, v5

    .line 55
    :goto_2
    if-gt v6, p0, :cond_c

    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v5, v6, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAudios(II)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    if-nez v5, :cond_2

    .line 66
    .line 67
    return-object v2

    .line 68
    :cond_2
    :try_start_0
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    const/4 v7, 0x0

    .line 72
    :goto_3
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v8

    .line 76
    if-ge v7, v8, :cond_7

    .line 77
    .line 78
    invoke-virtual {v5, v7}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 79
    .line 80
    .line 81
    move-result-object v8

    .line 82
    check-cast v8, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 83
    .line 84
    if-nez v8, :cond_3

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_3
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    move-result-object v9

    .line 91
    invoke-virtual {v1, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 92
    .line 93
    .line 94
    move-result v9

    .line 95
    const/4 v10, 0x0

    .line 96
    if-eqz v9, :cond_5

    .line 97
    .line 98
    check-cast v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 99
    .line 100
    instance-of v9, v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 101
    .line 102
    if-eqz v9, :cond_4

    .line 103
    .line 104
    move-object v9, v8

    .line 105
    check-cast v9, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 106
    .line 107
    iput-object v10, v9, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 108
    .line 109
    :cond_4
    invoke-interface {v2, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_5
    check-cast v8, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 114
    .line 115
    invoke-virtual {v8}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    instance-of v9, v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 120
    .line 121
    if-eqz v9, :cond_6

    .line 122
    .line 123
    move-object v9, v8

    .line 124
    check-cast v9, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 125
    .line 126
    iput-object v10, v9, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 127
    .line 128
    :cond_6
    invoke-interface {v2, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_7
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 135
    .line 136
    .line 137
    if-eqz v0, :cond_8

    .line 138
    .line 139
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 140
    .line 141
    .line 142
    move-result-object v7

    .line 143
    instance-of v7, v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 144
    .line 145
    if-eqz v7, :cond_8

    .line 146
    .line 147
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    check-cast v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 152
    .line 153
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->clearAudioItems()V

    .line 154
    .line 155
    .line 156
    :cond_8
    add-int/lit8 v6, v6, 0x1

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    .line 164
    .line 165
    .line 166
    return-object v2

    .line 167
    :cond_9
    :goto_5
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-ge v3, v0, :cond_c

    .line 172
    .line 173
    invoke-virtual {p0, v3}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;

    .line 178
    .line 179
    if-nez v0, :cond_a

    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v1, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    if-eqz v4, :cond_b

    .line 191
    .line 192
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 193
    .line 194
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    goto :goto_6

    .line 198
    :cond_b
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 199
    .line 200
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :cond_c
    return-object v2
.end method


# virtual methods
.method public canPlay(Lcom/auraudio/music/smartplayer/player/IPlayer;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public play()V
    .locals 1

    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    return-void
.end method

.method public play(Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 1

    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public play(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public play(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 3

    if-eqz p1, :cond_5

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    if-nez v0, :cond_0

    goto/16 :goto_1

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    if-nez v0, :cond_1

    return-void

    .line 4
    :cond_1
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 6
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 10
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 13
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 16
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_0

    .line 17
    :cond_2
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object p2

    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 18
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mIndexInList:I

    invoke-static {p2, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->checkPlayHibyLinkAudio(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    return-void

    .line 19
    :cond_3
    const-string p1, "PlayableMedia"

    const-string p2, "unknown provider : + belongto.displayName()"

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 20
    :cond_4
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->executorService:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/a;

    invoke-direct {v2, p0, p1, v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/a;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_5
    :goto_1
    return-void
.end method

.method public playlist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->sCurrentMediaList:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method
