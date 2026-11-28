.class public Lcom/hiby/music/smartlink/service/MediaInfoService;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;
    }
.end annotation


# static fields
.field private static requestBuilder:LI2/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI2/b<",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Landroid/graphics/Bitmap;Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/MediaInfoService;->sortingBitmap(Landroid/graphics/Bitmap;Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100()LI2/b;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/service/MediaInfoService;->requestBuilder:LI2/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static audioDetail2MetaInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 5
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getCurrnetPlayingMusicLightValue()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getCurrnetMmqSampleRate()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSongName(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setArtist(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setAlbum(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setYear(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setStyle(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 48
    .line 49
    int-to-long v3, v3

    .line 50
    invoke-virtual {v0, v3, v4}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setDuration(J)V

    .line 51
    .line 52
    .line 53
    iget-wide v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 54
    .line 55
    invoke-virtual {v0, v3, v4}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setFileSize(J)V

    .line 56
    .line 57
    .line 58
    iget-wide v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 59
    .line 60
    invoke-virtual {v0, v3, v4}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setBitRate(J)V

    .line 61
    .line 62
    .line 63
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 64
    .line 65
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSampleBits(I)V

    .line 66
    .line 67
    .line 68
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 69
    .line 70
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setChannels(I)V

    .line 71
    .line 72
    .line 73
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setFilePath(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v3, ""

    .line 79
    .line 80
    invoke-virtual {v0, v3}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setNote(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    if-ne v1, v3, :cond_0

    .line 85
    .line 86
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    if-eqz v3, :cond_0

    .line 91
    .line 92
    const v1, 0xfac0

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSongformat(I)V

    .line 96
    .line 97
    .line 98
    int-to-long v1, v2

    .line 99
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSampleRate(J)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    const/4 v3, 0x2

    .line 104
    if-ne v1, v3, :cond_1

    .line 105
    .line 106
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    if-eqz v1, :cond_1

    .line 111
    .line 112
    const v1, 0xfac1

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSongformat(I)V

    .line 116
    .line 117
    .line 118
    int-to-long v1, v2

    .line 119
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSampleRate(J)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_1
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSongformat(I)V

    .line 126
    .line 127
    .line 128
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 129
    .line 130
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setSampleRate(J)V

    .line 131
    .line 132
    .line 133
    :goto_0
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->quality:I

    .line 134
    .line 135
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->setQuality(I)V

    .line 136
    .line 137
    .line 138
    return-object v0
.end method

.method private static cookAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 3
    .line 4
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cookSync(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaInfoService;->audioDetail2MetaInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    aput-object p0, v0, v2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lcom/hiby/music/smartlink/service/MediaInfoService$3;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Lcom/hiby/music/smartlink/service/MediaInfoService$3;-><init>([Lcom/hiby/music/smartlink/source/BriefMetaInfo;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    aget-object p0, v0, v2

    .line 31
    .line 32
    return-object p0
.end method

.method public static getAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaInfoService;->audioDetail2MetaInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaInfoService;->cookAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    :goto_0
    if-nez p0, :cond_2

    .line 29
    .line 30
    new-instance p0, Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/source/BriefMetaInfo;->reset()V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-object p0
.end method

.method public static getCacheDir()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Tmp"

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    return-object v0
.end method

.method public static getCover(Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;Landroid/os/Handler;)V
    .locals 3

    .line 14
    sget-object v0, Lcom/hiby/music/smartlink/service/MediaInfoService;->requestBuilder:LI2/b;

    if-nez v0, :cond_0

    .line 15
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    move-result-object v0

    const-class v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {v0, v1}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    move-result-object v0

    .line 16
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    move-result-object v0

    sget-object v1, LO2/c;->e:LO2/c;

    .line 17
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    move-result-object v0

    new-instance v1, Lcom/hiby/music/smartlink/service/MediaInfoService$1;

    invoke-direct {v1}, Lcom/hiby/music/smartlink/service/MediaInfoService$1;-><init>()V

    .line 18
    invoke-virtual {v0, v1}, LI2/b;->v0(Lh3/f;)LI2/b;

    move-result-object v0

    sput-object v0, Lcom/hiby/music/smartlink/service/MediaInfoService;->requestBuilder:LI2/b;

    .line 19
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 20
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 21
    invoke-static {v1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object v0

    .line 22
    new-instance v1, Lcom/hiby/music/smartlink/service/MediaInfoService$2;

    invoke-direct {v1, v0, p0}, Lcom/hiby/music/smartlink/service/MediaInfoService$2;-><init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V

    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    .line 23
    :cond_1
    invoke-interface {p0}, Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;->CoverProPareFailed()V

    :goto_0
    return-void
.end method

.method public static getCover()[B
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCacheDir()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "-"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".0"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 3
    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "get cover path = "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "MMMM"

    invoke-static {v4, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 5
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 6
    invoke-static {v1}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    goto :goto_0

    .line 7
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 8
    invoke-static {}, LS7/e;->y()LS7/e;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "audio-meta-file://"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, LS7/e;->K(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    const/16 v2, 0x2d0

    if-le v1, v2, :cond_1

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    if-le v1, v2, :cond_1

    .line 10
    invoke-static {v0, v2, v2}, Lcom/hiby/music/smartlink/service/MediaInfoService;->zoomBitmap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    move-result-object v0

    :cond_1
    if-eqz v0, :cond_2

    .line 11
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 12
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v3, 0x64

    invoke-virtual {v0, v2, v3, v1}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 13
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static getCurMetaInfo()Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static getCurPlayUuid()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string v0, "unkown"

    .line 17
    .line 18
    :goto_0
    return-object v0
.end method

.method public static getCurPlaylistName()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const-string v0, "|.JiShiHouBo.|"

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v2, "2#1@[02]"

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :goto_0
    return-object v0
.end method

.method public static getCurVolume()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/hiby/music/smartlink/tools/AudioTools;->getCurMusicVolume(Landroid/content/Context;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public static getPlayMode()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/hiby/music/smartlink/service/MediaInfoService$4;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_3

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    if-eq v0, v2, :cond_2

    .line 22
    .line 23
    const/4 v2, 0x3

    .line 24
    if-eq v0, v2, :cond_1

    .line 25
    .line 26
    const/4 v2, 0x4

    .line 27
    if-eq v0, v2, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v1, 0x3

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 v1, 0x2

    .line 35
    :cond_3
    :goto_0
    return v1
.end method

.method public static getPlayState()I
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/hiby/music/smartlink/service/MediaInfoService$4;->$SwitchMap$com$hiby$music$sdk$MediaPlayer$PlayerState:[I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    aget v0, v1, v0

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    const/4 v2, 0x1

    .line 19
    if-eq v0, v2, :cond_3

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    const/4 v4, 0x2

    .line 23
    if-eq v0, v4, :cond_2

    .line 24
    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    if-eq v0, v3, :cond_0

    .line 28
    .line 29
    const/4 v1, 0x5

    .line 30
    if-eq v0, v1, :cond_3

    .line 31
    .line 32
    :cond_0
    const/4 v1, 0x2

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v1, 0x4

    .line 37
    :cond_3
    :goto_0
    return v1
.end method

.method public static getProgress()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPosition()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private static sortingBitmap(Landroid/graphics/Bitmap;Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;)V
    .locals 3

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x2d0

    .line 8
    .line 9
    if-le v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-le v0, v1, :cond_0

    .line 16
    .line 17
    invoke-static {p0, v1, v1}, Lcom/hiby/music/smartlink/service/MediaInfoService;->zoomBitmap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :cond_0
    if-eqz p0, :cond_1

    .line 22
    .line 23
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 26
    .line 27
    .line 28
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 29
    .line 30
    const/16 v2, 0x64

    .line 31
    .line 32
    invoke-virtual {p0, v1, v2, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {p1, p0}, Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;->CoverProPareSuccess([B)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-interface {p1}, Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;->CoverProPareFailed()V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method

.method private static zoomBitmap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    new-instance v7, Landroid/graphics/Matrix;

    .line 10
    .line 11
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-le v0, v1, :cond_0

    .line 16
    .line 17
    int-to-float v3, p2

    .line 18
    int-to-float v4, v1

    .line 19
    div-float/2addr v3, v4

    .line 20
    mul-int p1, p1, v1

    .line 21
    .line 22
    div-int/2addr p1, p2

    .line 23
    sub-int p1, v0, p1

    .line 24
    .line 25
    div-int/lit8 p1, p1, 0x2

    .line 26
    .line 27
    int-to-float p1, p1

    .line 28
    move v2, p1

    .line 29
    :goto_0
    move p2, v3

    .line 30
    const/4 p1, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    if-ge v0, v1, :cond_1

    .line 33
    .line 34
    int-to-float v3, p1

    .line 35
    int-to-float v4, v0

    .line 36
    div-float/2addr v3, v4

    .line 37
    mul-int p2, p2, v0

    .line 38
    .line 39
    div-int/2addr p2, p1

    .line 40
    sub-int p1, v1, p2

    .line 41
    .line 42
    div-int/lit8 p1, p1, 0x2

    .line 43
    .line 44
    int-to-float p1, p1

    .line 45
    move p2, v3

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    int-to-float p1, p1

    .line 48
    int-to-float p2, v0

    .line 49
    div-float v3, p1, p2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :goto_1
    invoke-virtual {v7, v3, p2}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 53
    .line 54
    .line 55
    float-to-int v3, v2

    .line 56
    float-to-int v4, p1

    .line 57
    int-to-float p2, v0

    .line 58
    sub-float/2addr p2, v2

    .line 59
    float-to-int v5, p2

    .line 60
    int-to-float p2, v1

    .line 61
    sub-float/2addr p2, p1

    .line 62
    float-to-int v6, p2

    .line 63
    const/4 v8, 0x1

    .line 64
    move-object v2, p0

    .line 65
    :try_start_0
    invoke-static/range {v2 .. v8}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 66
    .line 67
    .line 68
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    return-object p0

    .line 70
    :catch_0
    move-exception p1

    .line 71
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    return-object p0
.end method
