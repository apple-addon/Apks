.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioInfoCallback;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;
    }
.end annotation


# static fields
.field public static final COLUMN_ALBUM_INDEX:I = 0x3

.field public static final COLUMN_ALIANAME_INDEX:I = 0xd

.field public static final COLUMN_ARTIST_INDEX:I = 0x4

.field public static final COLUMN_DB_ID_INDEX:I = 0x1

.field public static final COLUMN_DISPLAY_NAME_INDEX:I = 0x2

.field public static final COLUMN_EXTRA_ID_INDEX:I = 0xb

.field public static final COLUMN_EXTRA_TYPE_INDEX:I = 0xa

.field public static final COLUMN_INDEX_VALUE_INDEX:I = 0xc

.field public static final COLUMN_NAMES:[Ljava/lang/String;

.field public static final COLUMN_PAGE_INDEX:I = 0xe

.field public static final COLUMN_PLAYCOUNT_INDEX:I = 0xf

.field public static final COLUMN_QUALITY_INDEX:I = 0x7

.field public static final COLUMN_SAMPLE_SIZE:I = 0x5

.field public static final COLUMN_SEQ_INDEX:I = 0x8

.field public static final COLUMN_TYPE_INDEX:I = 0x6

.field public static final COLUMN_UUID_INDEX:I = 0x9

.field public static final COL_ALBUM:Ljava/lang/String; = "album"

.field public static final COL_ALBUMARTIST:Ljava/lang/String; = "AlbumArtist"

.field public static final COL_ALIANAME:Ljava/lang/String; = "alia_name"

.field public static final COL_ARTIST:Ljava/lang/String; = "artist"

.field public static final COL_DB_ID:Ljava/lang/String; = "_id"

.field public static final COL_DISPLAYNAME:Ljava/lang/String; = "display_name"

.field public static final COL_EXTRA_ID:Ljava/lang/String; = "extra_id"

.field public static final COL_EXTRA_TYPE:Ljava/lang/String; = "extra_type"

.field public static final COL_INDEX_VALUE:Ljava/lang/String; = "index_value"

.field public static final COL_ISMMQECODING:Ljava/lang/String; = "IsMmqEncoding"

.field public static final COL_LAST_PLAYED:Ljava/lang/String; = "last_played"

.field public static final COL_PAGE:Ljava/lang/String; = "page"

.field public static final COL_PLAYCOUNT:Ljava/lang/String; = "play_count"

.field public static final COL_QUALITY:Ljava/lang/String; = "quality"

.field public static final COL_SAMPLE_SIZE:Ljava/lang/String; = "sample_size"

.field public static final COL_SEQ:Ljava/lang/String; = "seq"

.field public static final COL_TYPE:Ljava/lang/String; = "type"

.field public static final COL_UUID:Ljava/lang/String; = "uuid"

.field private static final TAG:Ljava/lang/String; = "GenenicPlaylist"

.field private static final serialVersionUID:J = 0x41de04605b50c28eL


# instance fields
.field final MESSAGE_NOTIFY_ON_STOP:I

.field final MESSAGE_PLAY_DELAY:I

.field private handler:Landroid/os/Handler;

.field private lastTime:J

.field protected mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

.field protected mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

.field protected mName:Ljava/lang/String;

.field protected mPersistType:I

.field protected mPlayedAudioCount:I

.field protected mPosition:I

.field mRemoveMessage:Landroid/os/Message;

.field private onErrorListener:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;

.field private post:I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    const-string v14, "IsMmqEncoding"

    .line 2
    .line 3
    const-string v15, "play_count"

    .line 4
    .line 5
    const-string v0, "_id"

    .line 6
    .line 7
    const-string v1, "display_name"

    .line 8
    .line 9
    const-string v2, "album"

    .line 10
    .line 11
    const-string v3, "artist"

    .line 12
    .line 13
    const-string v4, "sample_size"

    .line 14
    .line 15
    const-string v5, "type"

    .line 16
    .line 17
    const-string v6, "quality"

    .line 18
    .line 19
    const-string v7, "seq"

    .line 20
    .line 21
    const-string v8, "uuid"

    .line 22
    .line 23
    const-string v9, "extra_type"

    .line 24
    .line 25
    const-string v10, "extra_id"

    .line 26
    .line 27
    const-string v11, "index_value"

    .line 28
    .line 29
    const-string v12, "alia_name"

    .line 30
    .line 31
    const-string v13, "page"

    .line 32
    .line 33
    filled-new-array/range {v0 .. v15}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->COLUMN_NAMES:[Ljava/lang/String;

    .line 38
    .line 39
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V
    .locals 2

    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>()V

    const/4 v0, 0x0

    .line 22
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 23
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 24
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    const-wide/16 v0, 0x0

    .line 25
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lastTime:J

    .line 26
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$2;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$2;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    const/16 v0, 0x65

    .line 27
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->MESSAGE_PLAY_DELAY:I

    const/16 v0, 0x66

    .line 28
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->MESSAGE_NOTIFY_ON_STOP:I

    .line 29
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->name()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mName:Ljava/lang/String;

    .line 30
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->persistType()I

    move-result v0

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPersistType:I

    .line 31
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 32
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object p1

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getStorePolicyByVersion(I)Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->setStorePolicy(Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;)V

    .line 34
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->initOnErrorListener()V

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Ljava/util/List;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;Z)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 3
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 4
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    const-wide/16 v1, 0x0

    .line 5
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lastTime:J

    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$2;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$2;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Landroid/os/Looper;)V

    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    const/16 v1, 0x65

    .line 7
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->MESSAGE_PLAY_DELAY:I

    const/16 v1, 0x66

    .line 8
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->MESSAGE_NOTIFY_ON_STOP:I

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mName:Ljava/lang/String;

    if-eqz p3, :cond_0

    const/16 p3, 0x3e9

    .line 10
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPersistType:I

    goto :goto_0

    :cond_0
    const/16 p3, 0x3ea

    .line 11
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPersistType:I

    .line 12
    :goto_0
    iget p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPersistType:I

    const/4 v1, 0x1

    invoke-static {p1, p3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->open(Ljava/lang/String;II)Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    if-eqz p1, :cond_2

    .line 13
    new-instance p3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;

    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    if-eqz p2, :cond_1

    .line 14
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1

    .line 15
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    move-result-object p1

    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->addAll(Ljava/util/List;)I

    .line 18
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    move-result-object p1

    const/4 p2, 0x3

    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;->getStorePolicyByVersion(I)Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->setStorePolicy(Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;)V

    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->initOnErrorListener()V

    return-void

    .line 20
    :cond_2
    new-instance p1, Ljava/io/IOException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "wtf?! PlaylistFileSystem open file "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mName:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " failed."

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;I)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lambda$initOnErrorListener$0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;I)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mPreparingPositison:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mIsPreparing:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->optimizeErrorReason(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;II)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->optimizeError(II)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->onErrorListener:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lambda$initOnErrorListener$1(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p0

    return p0
.end method

.method public static checkHasFileExists(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;I)I
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    invoke-interface {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->isCloudAudio()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 34
    .line 35
    const/16 v3, 0x17

    .line 36
    .line 37
    if-lt v1, v3, :cond_2

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isNetworkNormalForAndroidM(Landroid/content/Context;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCar()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    return v0

    .line 56
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isNetworkNormal(Landroid/content/Context;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_3

    .line 65
    .line 66
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCar()Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_3

    .line 71
    .line 72
    return v0

    .line 73
    :cond_3
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-static {p0, p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getPlayPosition(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;II)I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-ne v1, v0, :cond_4

    .line 82
    .line 83
    invoke-static {p0, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getPlayPosition(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;II)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v0, "checkHasFileExists currentPlayPosition:"

    .line 93
    .line 94
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string p1, " - canPlayPosition:"

    .line 101
    .line 102
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    const-string p1, "PlayModelImpl"

    .line 113
    .line 114
    invoke-static {p1, p0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    return v1
.end method

.method public static create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->create(Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    move-result-object p0

    return-object p0
.end method

.method public static create(Ljava/lang/String;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    return-object v0
.end method

.method public static createByAudioInfo(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-ge v3, v2, :cond_1

    .line 15
    .line 16
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 21
    .line 22
    instance-of v5, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 23
    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    sget-object v7, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 37
    .line 38
    invoke-virtual {v6, v7}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    const-wide/16 v7, -0x1

    .line 43
    .line 44
    invoke-direct {v5, v6, v7, v8, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 54
    .line 55
    invoke-direct {p1, p0, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    .line 56
    .line 57
    .line 58
    return-object p1
.end method

.method public static createByAudioItem(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->createByAudioItem(Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    move-result-object p0

    return-object p0
.end method

.method public static createByAudioItem(Ljava/lang/String;Ljava/util/List;Z)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;Z)",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    .line 4
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    invoke-direct {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 5
    new-instance v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v5

    sget-object v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v5

    const-wide/16 v6, -0x1

    invoke-direct {v4, v5, v6, v7, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 6
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    invoke-direct {p1, p0, v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    return-object p1
.end method

.method private getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private static getPlayPosition(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;II)I
    .locals 2

    .line 1
    :goto_0
    if-ge p1, p2, :cond_2

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->isCloudAudio()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_3

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    new-instance v1, Ljava/io/File;

    .line 33
    .line 34
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p1, -0x1

    .line 48
    :cond_3
    :goto_1
    return p1
.end method

.method private getPlaylistManager()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
    .locals 1

    .line 1
    const-string v0, "PlaylistManager"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 8
    .line 9
    return-object v0
.end method

.method private getRemoveMessage(I)Landroid/os/Message;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Message;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mRemoveMessage:Landroid/os/Message;

    .line 7
    .line 8
    const/16 v1, 0x65

    .line 9
    .line 10
    iput v1, v0, Landroid/os/Message;->what:I

    .line 11
    .line 12
    iput p1, v0, Landroid/os/Message;->arg1:I

    .line 13
    .line 14
    return-object v0
.end method

.method private initOnErrorListener()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/a;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->setOnErrorListener(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private isCloudAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    check-cast p1, Ljava/lang/String;

    .line 10
    .line 11
    const-string v0, "[common]"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const-string v0, "http://"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    const-string v0, "smb://"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    const-string v0, "https://"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    :cond_0
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_1
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method private isNetwork_Normal2(Landroid/content/Context;)Z
    .locals 1

    .line 1
    const-string v0, "connectivity"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/net/ConnectivityManager;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/net/NetworkInfo;->getState()Landroid/net/NetworkInfo$State;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object v0, Landroid/net/NetworkInfo$State;->CONNECTED:Landroid/net/NetworkInfo$State;

    .line 26
    .line 27
    if-ne p1, v0, :cond_0

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method private synthetic lambda$initOnErrorListener$0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;I)V
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Ld4/g;->p()Ld4/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Ld4/g;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->setmUri(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p3, p4, p5, p6}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->execCook(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p1

    .line 17
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    if-eqz p4, :cond_0

    .line 21
    .line 22
    invoke-interface {p4, p7}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onError(I)V

    .line 23
    .line 24
    .line 25
    :cond_0
    :goto_0
    return-void
.end method

.method private synthetic lambda$initOnErrorListener$1(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 12

    .line 1
    move-object v0, p1

    .line 2
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 3
    .line 4
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    check-cast v1, Ljava/lang/String;

    .line 11
    .line 12
    :try_start_0
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    instance-of v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    move-object v5, v0

    .line 27
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 28
    .line 29
    const-string v0, "alicloudccp.com"

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/aliyunpan/AliyunpanManager;->getFileId(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v1, "###alicloudccp fileId:"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    .line 66
    .line 67
    :try_start_1
    invoke-static {}, Lc7/a;->b()Lc7/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lc7/a;->a()Ld7/d;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0}, Ld7/d;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;

    .line 80
    .line 81
    move-object v3, v1

    .line 82
    move-object v4, p0

    .line 83
    move v7, p3

    .line 84
    move-object/from16 v8, p4

    .line 85
    .line 86
    move/from16 v9, p5

    .line 87
    .line 88
    move-object/from16 v10, p6

    .line 89
    .line 90
    move v11, p2

    .line 91
    invoke-direct/range {v3 .. v11}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/b;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;I)V

    .line 92
    .line 93
    .line 94
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    .line 96
    .line 97
    const/4 v0, 0x1

    .line 98
    return v0

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    goto :goto_0

    .line 101
    :catch_0
    move-exception v0

    .line 102
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :goto_0
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :cond_0
    :goto_1
    const/4 v0, 0x0

    .line 110
    return v0
.end method

.method private optimizeError(II)Z
    .locals 8

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lastTime:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x1

    .line 7
    cmp-long v6, v0, v2

    .line 8
    .line 9
    if-eqz v6, :cond_2

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iget-wide v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lastTime:J

    .line 16
    .line 17
    sub-long/2addr v0, v2

    .line 18
    const-wide/16 v2, 0x3e8

    .line 19
    .line 20
    cmp-long v6, v0, v2

    .line 21
    .line 22
    if-lez v6, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    iget-wide v6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lastTime:J

    .line 30
    .line 31
    sub-long/2addr v0, v6

    .line 32
    cmp-long v6, v0, v2

    .line 33
    .line 34
    if-lez v6, :cond_1

    .line 35
    .line 36
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lastTime:J

    .line 41
    .line 42
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    .line 43
    .line 44
    add-int/2addr v0, v5

    .line 45
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    iput v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->lastTime:J

    .line 56
    .line 57
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    .line 58
    .line 59
    add-int/2addr v0, v5

    .line 60
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    .line 61
    .line 62
    :goto_1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    .line 63
    .line 64
    const/4 v1, 0x5

    .line 65
    if-lt v0, v1, :cond_8

    .line 66
    .line 67
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->isNetwork_Normal2(Landroid/content/Context;)Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const-string v1, "networkError"

    .line 76
    .line 77
    if-nez v0, :cond_3

    .line 78
    .line 79
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    .line 84
    .line 85
    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p2, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_3
    const/16 v0, 0x110

    .line 93
    .line 94
    if-eq p2, v0, :cond_7

    .line 95
    .line 96
    const/16 v0, 0x111

    .line 97
    .line 98
    if-ne p2, v0, :cond_4

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_4
    const/16 v0, 0x107

    .line 102
    .line 103
    if-ne p2, v0, :cond_5

    .line 104
    .line 105
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    .line 110
    .line 111
    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    goto :goto_3

    .line 118
    :cond_5
    const/16 v0, 0x113

    .line 119
    .line 120
    if-ne p2, v0, :cond_6

    .line 121
    .line 122
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    .line 127
    .line 128
    const-string v1, "loginError"

    .line 129
    .line 130
    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_6
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    .line 142
    .line 143
    const-string v1, "playError"

    .line 144
    .line 145
    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_7
    :goto_2
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;

    .line 157
    .line 158
    const-string v1, "sonyMember"

    .line 159
    .line 160
    invoke-direct {v0, v1, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$SonyDataMessage;-><init>(Ljava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p2, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :goto_3
    iput v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->post:I

    .line 167
    .line 168
    return v5

    .line 169
    :cond_8
    return v4
.end method

.method private optimizeErrorReason(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)I
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return p2

    .line 8
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    return p2

    .line 17
    :cond_1
    check-cast v1, Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->isCloudAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_4

    .line 24
    .line 25
    const-string p1, "[common]http"

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/16 v2, 0x107

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->isNetwork_Normal2(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    :goto_0
    const/16 p2, 0x107

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    const-string p1, "[common]smb"

    .line 45
    .line 46
    invoke-virtual {v1, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    const-string p1, "http://127.0.0.1"

    .line 53
    .line 54
    invoke-virtual {v1, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_5

    .line 59
    .line 60
    :cond_3
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->isNetwork_Normal2(Landroid/content/Context;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_5

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_4
    new-instance p1, Ljava/io/File;

    .line 68
    .line 69
    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_5

    .line 77
    .line 78
    const/16 p2, 0x101

    .line 79
    .line 80
    :cond_5
    :goto_1
    return p2
.end method

.method public static restore(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->open(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method private saveStatisticsData()V
    .locals 9

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "saveStatisticsData audioInfo:"

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "GenenicPlaylist"

    .line 27
    .line 28
    invoke-static {v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/LogUtil;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    int-to-long v3, v1

    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPosition()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 56
    .line 57
    invoke-virtual {v0, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    int-to-double v5, v1

    .line 67
    long-to-double v7, v3

    .line 68
    div-double/2addr v5, v7

    .line 69
    new-instance v7, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v8, "saveStatisticsData  progressPercent: "

    .line 75
    .line 76
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v7, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    const-string v8, " ;musicDuration:"

    .line 83
    .line 84
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v7, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v8, " ;currentPosition:"

    .line 91
    .line 92
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v1, " ;endTime:"

    .line 99
    .line 100
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const/4 v1, 0x0

    .line 104
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-static {v2, v1}, Lcom/auraudio/music/smartplayer/online/sony/LogUtil;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    const-wide v1, 0x3feccccccccccccdL    # 0.9

    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    cmpl-double v7, v5, v1

    .line 120
    .line 121
    if-ltz v7, :cond_1

    .line 122
    .line 123
    const-wide/16 v1, 0x0

    .line 124
    .line 125
    cmp-long v5, v3, v1

    .line 126
    .line 127
    if-lez v5, :cond_1

    .line 128
    .line 129
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsPlayList;->insertOrUpdateCount(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 134
    .line 135
    .line 136
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    new-instance v2, Lcom/auraudio/music/smartplayer/event/OnAudioPlayComplete;

    .line 141
    .line 142
    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/event/OnAudioPlayComplete;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_1
    return-void
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 2
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v1

    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v1

    const-wide/16 v2, -0x1

    invoke-direct {p1, v1, v2, v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    move-result p1

    return p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    const/4 v0, 0x1

    if-eqz p1, :cond_3

    .line 4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_1

    .line 5
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    new-instance v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-direct {v4, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 8
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v5

    sget-object v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v5

    const-wide/16 v6, -0x1

    invoke-direct {v3, v5, v6, v7, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 9
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 10
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    move-result-object v2

    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->addAll(Ljava/util/List;)I

    move-result v1

    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-ne v1, p1, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :cond_3
    :goto_1
    return v0
.end method

.method public addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 4

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->setHasBeenPlayed(Z)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-wide/16 v2, -0x1

    .line 26
    .line 27
    invoke-direct {v0, v1, v2, v3, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 28
    .line 29
    .line 30
    move-object p1, v0

    .line 31
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 32
    .line 33
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1
.end method

.method public addAudioInfoList(Ljava/util/List;)I
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, -0x1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_2

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 31
    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 35
    .line 36
    invoke-virtual {v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->setHasBeenPlayed(Z)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    sget-object v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 47
    .line 48
    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    const-wide/16 v6, -0x1

    .line 53
    .line 54
    invoke-direct {v4, v5, v6, v7, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p1, v2, v4}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 62
    .line 63
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->addAll(Ljava/util/List;)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    new-instance v0, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    .line 75
    .line 76
    const-string v1, "successCount :"

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v1, "GenenicPlaylist"

    .line 89
    .line 90
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    return p1

    .line 94
    :cond_3
    :goto_1
    return v0
.end method

.method public cacheModify()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->beginBatchUpdate()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public cleanPlayedAudioCount()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 3
    .line 4
    return-void
.end method

.method public clear()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->clear()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->clearPlayedState()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public clearPlayedState()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->cleanPlayedAudioCount()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public commitModify()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->endBatchUpdate()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public copy(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
    .locals 6

    .line 1
    const/16 v0, 0x3e9

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->exist(Ljava/lang/String;I)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-object v1

    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 17
    .line 18
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_0
    if-ge v3, v2, :cond_2

    .line 28
    .line 29
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 30
    .line 31
    invoke-interface {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-interface {v4, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    instance-of v5, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 40
    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 44
    .line 45
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->copyWithoutStoreInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    :cond_1
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    add-int/lit8 v3, v3, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    :try_start_0
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->createByAudioInfo(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 56
    .line 57
    .line 58
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    return-object p1

    .line 60
    :catch_0
    move-exception p1

    .line 61
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    return-object v1
.end method

.method public delete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->close()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->delete()Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public execCook(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;Z)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/queue/Cooker;->getInstance()Lcom/auraudio/music/smartplayer/queue/Cooker;

    move-result-object v0

    const/4 v5, 0x0

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move v4, p3

    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/queue/Cooker;->put(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void
.end method

.method public execCook(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;ZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    move-result-object v0

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    move-result v0

    const/4 v1, 0x0

    if-ge p1, v0, :cond_b

    if-gez p1, :cond_0

    goto/16 :goto_1

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    .line 4
    const-string v2, "GenenicPlaylist"

    if-nez v0, :cond_1

    .line 5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "can\'t not get audioinfo with index "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " for list "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 6
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object v3

    .line 7
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "cookedAudioInfo:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isCooked()Z

    move-result v4

    if-eqz v4, :cond_3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->isExpired()Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_0

    .line 9
    :cond_2
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onComplete()V

    return-void

    .line 10
    :cond_3
    :goto_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    move-result v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoCooker;->findCooker(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;

    move-result-object v9

    if-nez v9, :cond_4

    .line 11
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "playIndex error, can\'t find cooker for type : "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    move-result p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onError(I)V

    return-void

    .line 13
    :cond_4
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "cooker:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    move-result v3

    invoke-interface {v9, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;->cookMode(I)I

    move-result v3

    and-int/lit8 v4, v3, 0x1

    const/4 v5, 0x1

    if-eqz v4, :cond_8

    .line 15
    instance-of v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;

    if-eqz v4, :cond_5

    .line 16
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mPreparingPositison:I

    .line 17
    iput-boolean v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mIsPreparing:Z

    .line 18
    :cond_5
    invoke-interface {v9, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;->cook(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    move-result-object v6

    .line 19
    instance-of v7, v9, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalAudioCooker;

    if-eqz v7, :cond_6

    if-nez v6, :cond_6

    .line 20
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onError(I)V

    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/ErrorPlay;->getInstance()Lcom/auraudio/music/smartplayer/ErrorPlay;

    move-result-object p1

    const/16 p2, 0x116

    invoke-virtual {p1, p2, v5, p3}, Lcom/auraudio/music/smartplayer/ErrorPlay;->showErrorPlayDialog(IZZ)V

    return-void

    :cond_6
    if-eqz v4, :cond_7

    const/4 v4, -0x1

    .line 22
    iput v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mPreparingPositison:I

    .line 23
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mIsPreparing:Z

    :cond_7
    if-eqz v6, :cond_8

    .line 24
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->setCookedAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 25
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onComplete()V

    return-void

    :cond_8
    and-int/lit8 v3, v3, 0x2

    if-eqz v3, :cond_a

    .line 26
    instance-of v1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;

    if-eqz v1, :cond_9

    .line 27
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mPreparingPositison:I

    .line 28
    iput-boolean v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mIsPreparing:Z

    .line 29
    :cond_9
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;

    move-object v2, v1

    move-object v3, p0

    move-object v4, p2

    move-object v5, v0

    move v6, p1

    move v7, p3

    move-object v8, p4

    invoke-direct/range {v2 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$1;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IZLcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    invoke-interface {v9, v0, v1, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;->cookAsyn(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    return-void

    .line 30
    :cond_a
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "exec error,  can\'t cook audio "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onError(I)V

    return-void

    .line 32
    :cond_b
    :goto_1
    invoke-interface {p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;->onError(I)V

    return-void
.end method

.method public fillAudioInfo(I)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioInfoCallback;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;I)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioInfoCallback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {p0, p1, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->execCook(ILcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    return-object v1

    .line 15
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isCooked()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    :cond_2
    return-object v1

    .line 39
    :cond_3
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v2, "get index "

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string p1, " that not been cooked."

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string v0, "GenenicPlaylist"

    .line 62
    .line 63
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-object v1
.end method

.method public getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-object v0
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 3
    .line 4
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    monitor-exit p0

    .line 24
    return-object p1

    .line 25
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p1
.end method

.method public getPlayedAudioCount()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 2
    .line 3
    return v0
.end method

.method public getPlaylistFile()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 2
    .line 3
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lt p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return p1

    .line 17
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 18
    return p1
.end method

.method public index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "GenenicPlaylist don\'t support index(AudioItem item)."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "GenenicPlaylist"

    .line 4
    .line 5
    const-string v0, "indexOf receive null audio."

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, -0x1

    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 13
    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->position(Ljava/lang/String;)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    long-to-int p1, v0

    .line 27
    return p1
.end method

.method public initIfNeeded()V
    .locals 0

    return-void
.end method

.method public declared-synchronized insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    :try_start_0
    const-string p1, "GenenicPlaylist"

    .line 5
    .line 6
    const-string p2, "insert receive null audio."

    .line 7
    .line 8
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit p0

    .line 12
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 23
    .line 24
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-interface {v1, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 37
    .line 38
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->position(Ljava/lang/String;)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    long-to-int p2, v0

    .line 51
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    .line 53
    :cond_1
    monitor-exit p0

    .line 54
    return p1

    .line 55
    :goto_0
    monitor-exit p0

    .line 56
    throw p1
.end method

.method public insertAll(Ljava/util/List;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 17
    .line 18
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->insertAll(Ljava/util/List;I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 29
    .line 30
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->position(Ljava/lang/String;)J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    long-to-int p2, v0

    .line 43
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 44
    .line 45
    :cond_1
    return p1

    .line 46
    :cond_2
    :goto_0
    const-string p1, "GenenicPlaylist"

    .line 47
    .line 48
    const-string p2, "insert receive null audio."

    .line 49
    .line 50
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const/4 p1, -0x1

    .line 54
    return p1
.end method

.method public insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "GenenicPlaylist"

    .line 4
    .line 5
    const-string p2, "insertOrMove receive null audio."

    .line 6
    .line 7
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ltz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->move(II)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    :goto_0
    if-eqz p1, :cond_2

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 38
    .line 39
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->position(Ljava/lang/String;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    long-to-int p2, v0

    .line 52
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 53
    .line 54
    :cond_2
    return p1
.end method

.method public insertOrMoveAll(Ljava/util/List;I)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 17
    .line 18
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->insertOrMoveAll(Ljava/util/List;I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 29
    .line 30
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->position(Ljava/lang/String;)J

    .line 39
    .line 40
    .line 41
    move-result-wide v0

    .line 42
    long-to-int p2, v0

    .line 43
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 44
    .line 45
    :cond_1
    return p1

    .line 46
    :cond_2
    :goto_0
    const/4 p1, -0x1

    .line 47
    return p1
.end method

.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "GenenicPlaylist"

    .line 4
    .line 5
    const-string p2, "insertOrMove receive null audio."

    .line 6
    .line 7
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 30
    .line 31
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->position(Ljava/lang/String;)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    long-to-int p2, v0

    .line 44
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 45
    .line 46
    :cond_1
    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    if-eq v1, v2, :cond_0

    .line 23
    .line 24
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 25
    .line 26
    add-int/lit8 v2, v0, -0x1

    .line 27
    .line 28
    if-ne v1, v2, :cond_0

    .line 29
    .line 30
    return v3

    .line 31
    :cond_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 32
    .line 33
    if-ne v1, v0, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v3, 0x0

    .line 37
    :goto_0
    return v3
.end method

.method public items()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "GenenicPlaylist don\'t support items()"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "GenenicPlaylist don\'t support Iterator<AudioItem> iterator()"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public move(II)Z
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "tag-n before move from "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, " to "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string v2, ", position "

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 28
    .line 29
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v3, "GenenicPlaylist"

    .line 37
    .line 38
    invoke-static {v3, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 42
    .line 43
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->move(II)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->size()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-eqz v0, :cond_9

    .line 56
    .line 57
    iget v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 58
    .line 59
    if-ge p1, v5, :cond_2

    .line 60
    .line 61
    if-ge p2, v5, :cond_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    if-le p2, v5, :cond_1

    .line 65
    .line 66
    add-int/lit8 v5, v5, -0x1

    .line 67
    .line 68
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    add-int/lit8 v5, v5, -0x1

    .line 72
    .line 73
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    if-le p1, v5, :cond_5

    .line 77
    .line 78
    if-ge p2, v5, :cond_3

    .line 79
    .line 80
    add-int/lit8 v5, v5, 0x1

    .line 81
    .line 82
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    if-le p2, v5, :cond_4

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 89
    .line 90
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_5
    if-ge p2, v5, :cond_6

    .line 94
    .line 95
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_6
    if-le p2, v5, :cond_7

    .line 99
    .line 100
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 101
    .line 102
    :cond_7
    :goto_0
    iget v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 103
    .line 104
    if-ltz v5, :cond_8

    .line 105
    .line 106
    if-gt v5, v4, :cond_8

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 110
    .line 111
    new-instance p2, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v0, "wtf?! after move position is "

    .line 117
    .line 118
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 122
    .line 123
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p1

    .line 134
    :cond_9
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v5, "tag-n after move from "

    .line 140
    .line 141
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string p1, " : "

    .line 154
    .line 155
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 165
    .line 166
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-static {v3, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public newPlayIndexArg(IILjava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;IILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public newPlayIndexCookCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public originalIndex2RealIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lt p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return p1

    .line 17
    :cond_1
    :goto_0
    const/4 p1, -0x1

    .line 18
    return p1
.end method

.method public playIndex(I)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(IILjava/lang/String;)Z
    .locals 1

    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(IILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playIndex(IILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 8

    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "test playIndex index:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " ;mPosition:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "GenenicPlaylist"

    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LogUtil;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->saveStatisticsData()V

    .line 13
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/queue/Cooker;->getInstance()Lcom/auraudio/music/smartplayer/queue/Cooker;

    move-result-object v2

    move-object v3, p0

    move v4, p1

    move v5, p2

    move-object v6, p3

    move-object v7, p4

    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/queue/Cooker;->put(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;IILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V

    const/4 p1, 0x1

    return p1
.end method

.method public playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 2

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    const/4 v0, 0x1

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->isHasBeenPlayed()Z

    move-result v1

    if-nez v1, :cond_0

    .line 4
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->setHasBeenPlayed(Z)V

    .line 5
    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    add-int/2addr p2, v0

    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 6
    :cond_0
    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    .line 7
    :try_start_0
    const-string v1, "playNextFromUser"

    invoke-virtual {p2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 8
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(IILjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public playInternal(IILjava/lang/String;)Z
    .locals 5

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 6
    .line 7
    const-string v1, "GenenicPlaylist"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance p2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string p3, "playInternal error, no AudioInfo found at index "

    .line 18
    .line 19
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return v2

    .line 33
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    new-instance p2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string p3, "playInternal error, no cooked audio found at index "

    .line 45
    .line 46
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return v2

    .line 60
    :cond_1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->currentRender()Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-nez p1, :cond_2

    .line 71
    .line 72
    return v2

    .line 73
    :cond_2
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    new-instance v1, Lorg/json/JSONObject;

    .line 86
    .line 87
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :catch_0
    move-exception v1

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    new-instance v1, Lorg/json/JSONObject;

    .line 94
    .line 95
    invoke-direct {v1, p3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :goto_0
    const-string v2, "isMmqFormat"

    .line 99
    .line 100
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->getIsMmqEncoding()I

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    invoke-virtual {v1, v2, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-interface {p1, v3, p2, v1}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->render(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;ILjava/lang/String;)V

    .line 112
    .line 113
    .line 114
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->getIsMmqEncoding()I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setMmqFlagForSystemAudioManger(I)V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_4
    invoke-interface {p1, v3, p2, p3}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->render(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;ILjava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :goto_1
    const-string v1, "DAP17"

    .line 130
    .line 131
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_5

    .line 138
    .line 139
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setNextPlaytoKernel()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :goto_2
    invoke-interface {p1, v3, p2, p3}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->render(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;ILjava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    :cond_5
    :goto_3
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    new-instance p2, Lcom/auraudio/music/smartplayer/event/OnPlayAfterCookEvent;

    .line 158
    .line 159
    invoke-direct {p2, v0}, Lcom/auraudio/music/smartplayer/event/OnPlayAfterCookEvent;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    const/4 p1, 0x1

    .line 166
    return p1
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const-string v0, "GenenicPlaylist"

    .line 2
    .line 3
    const-string v1, "playNext"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LogUtil;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_3

    .line 10
    .line 11
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->next(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 16
    .line 17
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->checkHasFileExists(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;I)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, -0x1

    .line 26
    if-ne v1, v2, :cond_0

    .line 27
    .line 28
    return v0

    .line 29
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 30
    .line 31
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-lt p1, v1, :cond_1

    .line 40
    .line 41
    return v0

    .line 42
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->isHasBeenPlayed()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_2

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->setHasBeenPlayed(Z)V

    .line 58
    .line 59
    .line 60
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 61
    .line 62
    add-int/2addr v1, v2

    .line 63
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 64
    .line 65
    :cond_2
    new-instance v1, Lorg/json/JSONObject;

    .line 66
    .line 67
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 68
    .line 69
    .line 70
    :try_start_0
    const-string v2, "playNextFromUser"

    .line 71
    .line 72
    invoke-virtual {v1, v2, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :catch_0
    move-exception p2

    .line 77
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(IILjava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    return p1

    .line 89
    :cond_3
    return v0
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const-string v0, "GenenicPlaylist"

    .line 2
    .line 3
    const-string v1, "playPrevious"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LogUtil;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->saveStatisticsData()V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x4

    .line 15
    const/4 v3, 0x3

    .line 16
    const/4 v4, 0x2

    .line 17
    const/4 v5, 0x1

    .line 18
    if-ne v0, v5, :cond_2

    .line 19
    .line 20
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$3;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 21
    .line 22
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    aget v0, v0, v6

    .line 31
    .line 32
    if-eq v0, v5, :cond_1

    .line 33
    .line 34
    if-eq v0, v4, :cond_0

    .line 35
    .line 36
    if-eq v0, v3, :cond_0

    .line 37
    .line 38
    if-eq v0, v2, :cond_0

    .line 39
    .line 40
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 41
    .line 42
    if-nez v0, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playPrevoiusInternal(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_1
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance p2, Lcom/auraudio/music/smartplayer/event/PlaylistPreviousEvent;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mName:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-direct {p2, v0}, Lcom/auraudio/music/smartplayer/event/PlaylistPreviousEvent;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    return v1

    .line 69
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$3;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 70
    .line 71
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    aget v0, v0, v6

    .line 80
    .line 81
    if-eq v0, v5, :cond_3

    .line 82
    .line 83
    if-eq v0, v4, :cond_3

    .line 84
    .line 85
    if-eq v0, v3, :cond_3

    .line 86
    .line 87
    if-eq v0, v2, :cond_3

    .line 88
    .line 89
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 90
    .line 91
    if-nez v0, :cond_3

    .line 92
    .line 93
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    new-instance p2, Lcom/auraudio/music/smartplayer/event/PlaylistPreviousEvent;

    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mName:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-direct {p2, v0}, Lcom/auraudio/music/smartplayer/event/PlaylistPreviousEvent;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    return v1

    .line 112
    :cond_3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playPrevoiusInternal(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    return p1
.end method

.method public playPrevoiusInternal(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 3

    .line 1
    const-string v0, "GenenicPlaylist"

    .line 2
    .line 3
    const-string v1, "playPrevoiusInternal"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/LogUtil;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 12
    .line 13
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-interface {p1, p0, p2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ltz p1, :cond_2

    .line 26
    .line 27
    if-lt p1, v1, :cond_0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 31
    .line 32
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->setHasBeenPlayed(Z)V

    .line 41
    .line 42
    .line 43
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 44
    .line 45
    add-int/lit8 v1, v1, -0x1

    .line 46
    .line 47
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 48
    .line 49
    if-gez v1, :cond_1

    .line 50
    .line 51
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPlayedAudioCount:I

    .line 52
    .line 53
    :cond_1
    new-instance v1, Lorg/json/JSONObject;

    .line 54
    .line 55
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 56
    .line 57
    .line 58
    :try_start_0
    const-string v2, "playNextFromUser"

    .line 59
    .line 60
    invoke-virtual {v1, v2, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catch_0
    move-exception p2

    .line 65
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p0, p1, v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(IILjava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    return p1

    .line 77
    :cond_2
    :goto_1
    return v0
.end method

.method public playRealIndex(I)Z
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(IILjava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, p2, v0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(IILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z

    move-result p1

    return p1
.end method

.method public query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->createCursor(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public remove([I)I
    .locals 7

    .line 29
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v0

    .line 30
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 31
    array-length v2, p1

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    const/4 v5, 0x1

    if-ge v4, v2, :cond_1

    aget v6, p1, v4

    if-ne v6, v1, :cond_0

    const/4 v2, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    .line 32
    :goto_1
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    move-result-object v4

    invoke-interface {v4, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->removeAll([I)Z

    move-result v4

    if-eqz v4, :cond_a

    if-eqz v0, :cond_2

    .line 33
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    move-result-object v3

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v3, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->position(Ljava/lang/String;)J

    move-result-wide v3

    long-to-int v0, v3

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 34
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    if-eqz v2, :cond_8

    if-eqz v0, :cond_8

    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->name()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v2

    const/16 v3, 0x66

    const/16 v4, 0x65

    if-eqz v2, :cond_6

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v2

    if-lt v1, v2, :cond_3

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v1

    sub-int/2addr v1, v5

    .line 38
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->hasMessages(I)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 39
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 40
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {v2, v4}, Landroid/os/Handler;->hasMessages(I)Z

    move-result v2

    if-eqz v2, :cond_5

    .line 41
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {v2, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 42
    :cond_5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getRemoveMessage(I)Landroid/os/Message;

    move-result-object v1

    const-wide/16 v3, 0x1f4

    invoke-virtual {v2, v1, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    goto :goto_2

    .line 43
    :cond_6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {v1, v4}, Landroid/os/Handler;->hasMessages(I)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 44
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {v1, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 45
    :cond_7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    const-wide/16 v4, 0x3e8

    invoke-virtual {v1, v3, v4, v5}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    :cond_8
    :goto_2
    if-eqz v0, :cond_9

    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v0

    if-nez v0, :cond_9

    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 48
    :cond_9
    array-length p1, p1

    return p1

    :cond_a
    return v3
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->remove(I)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Playlist remove pos "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " failed."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "GenenicPlaylist"

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 3
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    .line 4
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    if-gt p1, v2, :cond_1

    add-int/lit8 v3, v2, -0x1

    .line 5
    iput v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 6
    :cond_1
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    if-gez v3, :cond_2

    const/4 v3, 0x0

    .line 7
    iput v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    :cond_2
    const-wide/16 v3, 0x1f4

    if-ne p1, v2, :cond_6

    if-eqz v0, :cond_6

    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->name()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v2

    const/4 v5, 0x1

    if-eqz v2, :cond_4

    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result v2

    if-lt p1, v2, :cond_3

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result p1

    sub-int/2addr p1, v5

    .line 11
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getRemoveMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {v2, p1, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    goto :goto_0

    .line 12
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {p1, v5}, Landroid/os/Handler;->hasMessages(I)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {p1, v5}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    const/16 v2, 0x66

    const-wide/16 v5, 0x3e8

    invoke-virtual {p1, v2, v5, v6}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    :cond_6
    :goto_0
    if-eqz v0, :cond_7

    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_7

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    const/16 v2, 0x65

    invoke-virtual {p1, v2}, Landroid/os/Handler;->hasMessages(I)Z

    move-result p1

    if-eqz p1, :cond_7

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mRemoveMessage:Landroid/os/Message;

    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 18
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-virtual {v5, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 19
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->handler:Landroid/os/Handler;

    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->getRemoveMessage(I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {v2, p1, v3, v4}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    :cond_7
    if-eqz v0, :cond_8

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    move-result p1

    if-nez p1, :cond_8

    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setCurrentPlayingAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 22
    :cond_8
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>()V

    return-object p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1

    .line 27
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "GenenicPlaylist don\'t support remove(AudioItem item)."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 3

    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object p1

    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->position(Ljava/lang/String;)J

    move-result-wide v0

    long-to-int v1, v0

    const/4 v0, 0x0

    if-gez v1, :cond_0

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "can\'t get position for uuid = "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "GenenicPlaylist"

    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    return v0

    .line 26
    :cond_0
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p1

    if-eqz p1, :cond_1

    const/4 v0, 0x1

    :cond_1
    return v0
.end method

.method public remove(Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 28
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "GenenicPlaylist don\'t support remove(List<AudioItem> items)."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->rename(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mName:Ljava/lang/String;

    .line 10
    .line 11
    :cond_0
    return v0
.end method

.method public save()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->flush()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    return v0
.end method

.method public saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOnErrorListener(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->onErrorListener:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$OnErrorListener;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mPosition:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mController:Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;->readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method
