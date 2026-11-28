.class public Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$Callback;
    }
.end annotation


# static fields
.field public static mInstance:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;


# instance fields
.field private final COUNT_TRY_MAX:I

.field private final TIME_DELAY:I

.field private final UPDATE_DATAS:I

.field private mCover:Landroid/graphics/Bitmap;

.field private mDeviceWidth:I

.field mHandle:Landroid/os/Handler;

.field private mList_Callback:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$Callback;",
            ">;"
        }
    .end annotation
.end field

.field private mLoadBitmapTarget:Lcom/bumptech/glide/request/target/j;

.field private mRequestBuilder:LI2/b;

.field private mTryCount:I


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x67

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->UPDATE_DATAS:I

    .line 7
    .line 8
    const/16 v0, 0x12c

    .line 9
    .line 10
    iput v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->TIME_DELAY:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mTryCount:I

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    iput v1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->COUNT_TRY_MAX:I

    .line 17
    .line 18
    new-instance v1, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$4;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$4;-><init>(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mHandle:Landroid/os/Handler;

    .line 24
    .line 25
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mList_Callback:Ljava/util/List;

    .line 31
    .line 32
    iput v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mDeviceWidth:I

    .line 33
    .line 34
    new-instance v0, Ljava/io/File;

    .line 35
    .line 36
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCacheDir()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/io/File;->mkdir()Z

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->initGlideRequestBuilder()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->updateCover(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->updateDatasImpl()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getDeviceWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mDeviceWidth:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->getDeviceWidth(Landroid/content/Context;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mDeviceWidth:I

    .line 20
    .line 21
    :cond_0
    iget v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mDeviceWidth:I

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const/16 v0, 0x3e8

    .line 26
    .line 27
    iput v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mDeviceWidth:I

    .line 28
    .line 29
    :cond_1
    iget v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mDeviceWidth:I

    .line 30
    .line 31
    return v0
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mInstance:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mInstance:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mInstance:Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 13
    .line 14
    return-object v0
.end method

.method private getSongInfo()Lcom/auraudio/music/smartplayer/model/ItemModel;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method

.method private initGlideRequestBuilder()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LI2/b;->g0()LI2/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, LO2/c;->e:LO2/c;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$2;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$2;-><init>(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mRequestBuilder:LI2/b;

    .line 39
    .line 40
    new-instance v0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$3;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$3;-><init>(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mLoadBitmapTarget:Lcom/bumptech/glide/request/target/j;

    .line 46
    .line 47
    return-void
.end method

.method private notifyCallback(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mList_Callback:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$Callback;

    .line 21
    .line 22
    invoke-interface {v1, p1}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$Callback;->onChooseOnlineCover(Landroid/graphics/Bitmap;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return-void
.end method

.method private resetTryCount()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mTryCount:I

    .line 3
    .line 4
    return-void
.end method

.method private updateCover(Landroid/graphics/Bitmap;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "updateCover"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "MMMM"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    goto/16 :goto_0

    .line 32
    .line 33
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const/16 v3, 0x2d0

    .line 53
    .line 54
    if-le v2, v3, :cond_1

    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-le v2, v3, :cond_1

    .line 61
    .line 62
    invoke-static {p1, v3, v3}, Lcom/auraudio/music/tools/BitmapTool;->zoomBitmap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :cond_1
    if-eqz p1, :cond_2

    .line 67
    .line 68
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 69
    .line 70
    const/16 v3, 0x64

    .line 71
    .line 72
    invoke-virtual {p1, v2, v3, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    new-instance v3, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCacheDir()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v4, "-"

    .line 111
    .line 112
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v2, ".0"

    .line 123
    .line 124
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-static {v0, v2}, Lcom/hiby/music/smartlink/util/FileUtil;->writeBytesToFile([BLjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    new-instance v3, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v4, "save cover path = "

    .line 140
    .line 141
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    array-length v1, v0

    .line 155
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_cover([BI)I

    .line 156
    .line 157
    .line 158
    :cond_2
    iput-object p1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mCover:Landroid/graphics/Bitmap;

    .line 159
    .line 160
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->notifyCallback(Landroid/graphics/Bitmap;)V

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_3
    :goto_0
    iget p1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mTryCount:I

    .line 165
    .line 166
    const/4 v0, 0x2

    .line 167
    if-ge p1, v0, :cond_4

    .line 168
    .line 169
    add-int/lit8 p1, p1, 0x1

    .line 170
    .line 171
    iput p1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mTryCount:I

    .line 172
    .line 173
    invoke-direct {p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->updateDatasForDefaultCover()V

    .line 174
    .line 175
    .line 176
    :cond_4
    :goto_1
    return-void
.end method

.method private updateDatasForDefaultCover()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f08048d

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/16 v1, 0x2d0

    .line 25
    .line 26
    invoke-virtual {v0, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mLoadBitmapTarget:Lcom/bumptech/glide/request/target/j;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private updateDatasImpl()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->getSongInfo()Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/16 v1, 0x2d0

    .line 30
    .line 31
    invoke-virtual {v0, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iget-object v1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mLoadBitmapTarget:Lcom/bumptech/glide/request/target/j;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v2, "defaultImg"

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_1

    .line 56
    .line 57
    invoke-direct {p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->updateDatasForDefaultCover()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    invoke-static {v0}, Lcom/auraudio/music/musicinfofetchermaster/glide/a;->k(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getImgUrl()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const-class v2, Ljava/io/InputStream;

    .line 84
    .line 85
    invoke-virtual {v1, v2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, LI2/g;->K0()LI2/c;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1}, LI2/b;->g0()LI2/b;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    sget-object v2, LO2/c;->d:LO2/c;

    .line 98
    .line 99
    invoke-virtual {v1, v2}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    new-instance v2, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$1;

    .line 104
    .line 105
    invoke-direct {v2, p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$1;-><init>(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1, v2}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0}, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;->getLocalPath()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->fetchFromEmbedded(Ljava/lang/String;)Ljava/io/InputStream;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v1, v0}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-object v1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mLoadBitmapTarget:Lcom/bumptech/glide/request/target/j;

    .line 125
    .line 126
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mRequestBuilder:LI2/b;

    .line 131
    .line 132
    invoke-virtual {v1, v0}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    iget-object v1, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mLoadBitmapTarget:Lcom/bumptech/glide/request/target/j;

    .line 137
    .line 138
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 139
    .line 140
    .line 141
    return-void
.end method


# virtual methods
.method public chooseOnlineCover()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->updateDatas()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public removeChooseOnlineCoverCallback(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$Callback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mList_Callback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mList_Callback:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public setChooseOnlineCoverCallback(Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper$Callback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mList_Callback:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mList_Callback:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public updateDatas()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->resetTryCount()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mHandle:Landroid/os/Handler;

    .line 20
    .line 21
    const/16 v1, 0x67

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mHandle:Landroid/os/Handler;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->mHandle:Landroid/os/Handler;

    .line 35
    .line 36
    const-wide/16 v2, 0x12c

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 39
    .line 40
    .line 41
    return-void
.end method
