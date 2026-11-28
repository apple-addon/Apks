.class public Lcom/auraudio/music/smartplayer/InitUtil;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static mHibyLinkPlayer:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

.field private static mLocalPlayer:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

.field private static sAppContext:Landroid/content/Context;

.field private static sGson:Lcom/google/gson/Gson;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/InitUtil;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getApplicationContext()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->sAppContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getGsonMapper()Lcom/google/gson/Gson;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->sGson:Lcom/google/gson/Gson;

    .line 2
    .line 3
    return-object v0
.end method

.method private static gsonInit()V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/gson/GsonBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/InitUtil$1;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/InitUtil$1;-><init>()V

    .line 9
    .line 10
    .line 11
    const-class v2, Ljava/util/Date;

    .line 12
    .line 13
    invoke-virtual {v0, v2, v1}, Lcom/google/gson/GsonBuilder;->registerTypeAdapter(Ljava/lang/reflect/Type;Ljava/lang/Object;)Lcom/google/gson/GsonBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->sGson:Lcom/google/gson/Gson;

    .line 21
    .line 22
    return-void
.end method

.method public static init(Landroid/content/Context;Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->sAppContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->gsonInit()V

    .line 8
    .line 9
    .line 10
    sget-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->mLocalPlayer:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 15
    .line 16
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/SmartPlayerConfiguration;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->mLocalPlayer:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 20
    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->mLocalPlayer:Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerPlayer(Lcom/auraudio/music/smartplayer/player/BasePlayer;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;

    .line 35
    .line 36
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, Lcom/auraudio/music/smartplayer/mediarender/local/LocalMediaRender;

    .line 47
    .line 48
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediarender/local/LocalMediaRender;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->registerRender(Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;)V

    .line 52
    .line 53
    .line 54
    sget-object p1, Lcom/auraudio/music/smartplayer/InitUtil;->mHibyLinkPlayer:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 55
    .line 56
    if-nez p1, :cond_1

    .line 57
    .line 58
    new-instance p1, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 59
    .line 60
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;-><init>(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    sput-object p1, Lcom/auraudio/music/smartplayer/InitUtil;->mHibyLinkPlayer:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 64
    .line 65
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    sget-object v0, Lcom/auraudio/music/smartplayer/InitUtil;->mHibyLinkPlayer:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerPlayer(Lcom/auraudio/music/smartplayer/player/BasePlayer;)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;

    .line 79
    .line 80
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduProvider;

    .line 91
    .line 92
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduProvider;-><init>()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;

    .line 103
    .line 104
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 108
    .line 109
    .line 110
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaProvider;

    .line 115
    .line 116
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaProvider;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 120
    .line 121
    .line 122
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaProvider;

    .line 127
    .line 128
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dlna/DlnaProvider;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 132
    .line 133
    .line 134
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbProvider;

    .line 139
    .line 140
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbProvider;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 144
    .line 145
    .line 146
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;

    .line 151
    .line 152
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;-><init>()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 156
    .line 157
    .line 158
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;

    .line 163
    .line 164
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 168
    .line 169
    .line 170
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;

    .line 175
    .line 176
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 180
    .line 181
    .line 182
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaProvider;

    .line 187
    .line 188
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaProvider;-><init>()V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 192
    .line 193
    .line 194
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaProvider;

    .line 199
    .line 200
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaProvider;-><init>()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 204
    .line 205
    .line 206
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;

    .line 211
    .line 212
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;-><init>()V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 216
    .line 217
    .line 218
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;

    .line 223
    .line 224
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/stream/StreamMediaProvider;-><init>()V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 228
    .line 229
    .line 230
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider;

    .line 235
    .line 236
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanMediaProvider;-><init>()V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 240
    .line 241
    .line 242
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->init()V

    .line 243
    .line 244
    .line 245
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/RecentlyPlaylist;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/RecentlyPlaylist;

    .line 246
    .line 247
    .line 248
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 249
    .line 250
    .line 251
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;

    .line 256
    .line 257
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;-><init>()V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;)V

    .line 261
    .line 262
    .line 263
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/AlbumMediaListProvider;

    .line 268
    .line 269
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/AlbumMediaListProvider;-><init>()V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;)V

    .line 273
    .line 274
    .line 275
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->init(Landroid/content/Context;)V

    .line 276
    .line 277
    .line 278
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/InitUtil;->restorePlayState(Landroid/content/Context;)V

    .line 279
    .line 280
    .line 281
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/user/UserManager;->init(Landroid/content/Context;)V

    .line 282
    .line 283
    .line 284
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/user/PayManager;->init(Landroid/content/Context;)V

    .line 285
    .line 286
    .line 287
    return-void
.end method

.method private static restorePlayState(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->isPlayLastSong:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/PlayerStateRecorder;->getRecorder()Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;->playlist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v2, "|.JiShiHouBo.|"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;->index()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    return-void
.end method
