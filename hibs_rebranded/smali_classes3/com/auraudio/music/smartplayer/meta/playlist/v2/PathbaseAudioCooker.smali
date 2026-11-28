.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final sSupportType:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    filled-new-array {v0}, [I

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;->sSupportType:[I

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/a;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/a;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaMetaProvider;->setMetaCallback(Lcom/hiby/music/sdk/MediaMetaProvider$MetaCallback;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;->lambda$new$0(Ljava/lang/String;)V

    return-void
.end method

.method private static synthetic lambda$new$0(Ljava/lang/String;)V
    .locals 5

    .line 1
    :try_start_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/event/TipsEvent;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    sget v4, Lcom/auraudio/music/smartplayer/R$string;->meta_failed:I

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v3, "\n"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/event/TipsEvent;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method


# virtual methods
.method public cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :cond_0
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->setIsMmqEncoding(I)V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/4 v1, 0x0

    .line 47
    if-eqz v0, :cond_c

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v0}, Lcom/hiby/music/sdk/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_5

    .line 62
    .line 63
    const-string v2, "iso"

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaMetaProvider;->getIsoMetaInfo(Ljava/lang/String;)Ljava/util/List;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-nez v0, :cond_2

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_2
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_4

    .line 91
    .line 92
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, Lcom/hiby/music/sdk/MediaInfo;

    .line 97
    .line 98
    iget v3, v2, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->index()I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-ne v3, v4, :cond_3

    .line 105
    .line 106
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    :cond_4
    const/4 v0, 0x0

    .line 111
    goto :goto_0

    .line 112
    :cond_5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0}, Lcom/hiby/music/sdk/MediaMetaProvider;->getMetaInfoSync(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    if-nez v0, :cond_6

    .line 121
    .line 122
    return-object v1

    .line 123
    :cond_6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 138
    .line 139
    iget v0, v0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 140
    .line 141
    iput v0, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    .line 142
    .line 143
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 148
    .line 149
    if-ne v2, v3, :cond_7

    .line 150
    .line 151
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length()I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 156
    .line 157
    :cond_7
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 162
    .line 163
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    if-nez v3, :cond_8

    .line 168
    .line 169
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    sget v5, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 176
    .line 177
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-eqz v3, :cond_9

    .line 186
    .line 187
    :cond_8
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 188
    .line 189
    iput-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 190
    .line 191
    :cond_9
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 192
    .line 193
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    if-nez v3, :cond_a

    .line 198
    .line 199
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    sget v4, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 206
    .line 207
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    if-eqz v2, :cond_b

    .line 216
    .line 217
    :cond_a
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 218
    .line 219
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 220
    .line 221
    :cond_b
    :goto_0
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;

    .line 222
    .line 223
    invoke-direct {v2, p1, v1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->setIsMmqEncoding(I)V

    .line 227
    .line 228
    .line 229
    return-object v2

    .line 230
    :cond_c
    return-object v1
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/os/Handler;)V
    .locals 0

    .line 1
    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 3

    .line 3
    instance-of p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    if-eqz p3, :cond_0

    .line 4
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p1

    .line 5
    :cond_0
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object p3

    if-eqz p3, :cond_1

    .line 7
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    move-result-object v0

    invoke-direct {p3, p1, v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    const/4 v0, 0x0

    invoke-interface {p2, v0, p1, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 8
    :cond_1
    iget-object p3, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 9
    const-string v0, "smb"

    invoke-virtual {p3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "http"

    invoke-virtual {p3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 10
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "[common]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    .line 11
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;

    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;

    invoke-direct {v2, p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    invoke-direct {v1, p3, v2}, Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;)V

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getMetaInfoAsync(Lcom/auraudio/music/smartplayer/GetMetaInfoHandle;)V

    return-void
.end method

.method public cookMode(I)I
    .locals 0

    const/4 p1, 0x3

    return p1
.end method

.method public supportCookMode()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public supportType()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method
