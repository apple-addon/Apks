.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.source "SourceFile"


# static fields
.field public static final MY_TYPE:I = 0x2

.field public static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field public audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field protected length:I

.field private mExist:Ljava/lang/Boolean;

.field private mFilePath:Ljava/lang/String;

.field protected mIndex:I

.field protected mMainFile:Ljava/lang/String;

.field protected mStartLocation:I

.field protected mUri:Ljava/lang/String;

.field protected mUuid:Ljava/lang/String;

.field protected mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 1

    const/4 v0, 0x0

    .line 33
    invoke-direct {p0, p1, v0, v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 34
    iget-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-static {p2}, Lcom/hiby/music/sdk/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 35
    const-string v0, "iso"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 36
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    goto :goto_1

    .line 37
    :cond_0
    iget-object p2, p1, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    if-nez p2, :cond_2

    iget p1, p1, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    const/4 p2, 0x1

    if-ne p1, p2, :cond_1

    goto :goto_0

    .line 38
    :cond_1
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    goto :goto_1

    .line 39
    :cond_2
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    :goto_1
    return-void
.end method

.method public constructor <init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 2

    .line 15
    invoke-direct {p0, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 16
    iget-object p4, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 17
    iget-object p4, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 18
    iget-object p4, p1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 19
    iget-object p4, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 20
    iget-object p4, p1, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mStyle:Ljava/lang/String;

    .line 21
    iget p4, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 22
    iget p4, p1, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 23
    iget p4, p1, Lcom/hiby/music/sdk/MediaInfo;->index:I

    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 24
    iget p4, p1, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 25
    iget-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    .line 26
    iget-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    .line 27
    iget p4, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length:I

    .line 28
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mMainFile:Ljava/lang/String;

    .line 29
    iget p4, p1, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 30
    iget-object p1, p1, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbumArtist:Ljava/lang/String;

    .line 31
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 32
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mFilePath:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/hiby/music/sdk/MediaInfo;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 1

    const/4 v0, 0x0

    .line 66
    invoke-direct {p0, p1, v0, v0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 67
    iget-object p3, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-static {p3}, Lcom/hiby/music/sdk/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    if-eqz p3, :cond_0

    .line 68
    const-string v0, "iso"

    invoke-virtual {p3, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_0

    .line 69
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    goto :goto_1

    .line 70
    :cond_0
    iget-object p3, p1, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    if-nez p3, :cond_2

    iget p1, p1, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    const/4 p3, 0x1

    if-ne p1, p3, :cond_1

    goto :goto_0

    .line 71
    :cond_1
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    goto :goto_1

    .line 72
    :cond_2
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 73
    :goto_1
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mFilePath:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;IILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 3
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mStyle:Ljava/lang/String;

    .line 7
    iput-object p9, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 8
    iput p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 9
    iput p8, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 10
    iput p11, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length:I

    .line 11
    iput-object p10, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mMainFile:Ljava/lang/String;

    .line 12
    iput p12, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 13
    iput-object p13, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbumArtist:Ljava/lang/String;

    .line 14
    iput-object p10, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mFilePath:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1

    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 2

    .line 40
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    if-nez p1, :cond_0

    .line 41
    new-instance p2, Ljava/lang/Exception;

    invoke-direct {p2}, Ljava/lang/Exception;-><init>()V

    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 42
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 43
    iget-object p2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 44
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 45
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 46
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 47
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mStyle:Ljava/lang/String;

    .line 48
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 49
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 50
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 51
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 52
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    .line 53
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    .line 54
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length:I

    .line 55
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mMainFile:Ljava/lang/String;

    .line 56
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 57
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbumArtist:Ljava/lang/String;

    .line 58
    invoke-static {p2}, Lcom/hiby/music/sdk/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 59
    const-string v0, "iso"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_1

    .line 60
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    goto :goto_1

    .line 61
    :cond_1
    iget-object p2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    if-nez p2, :cond_3

    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    const/4 p2, 0x1

    if-ne p1, p2, :cond_2

    goto :goto_0

    .line 62
    :cond_2
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    goto :goto_1

    .line 63
    :cond_3
    :goto_0
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 64
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mMainFile:Ljava/lang/String;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mFilePath:Ljava/lang/String;

    return-void
.end method

.method private generateUUID()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->mProvider:Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavMediaProvider;

    .line 4
    .line 5
    const-string v2, "[online][uri="

    .line 6
    .line 7
    const-string v3, "]"

    .line 8
    .line 9
    const-string v4, "][fromWhere="

    .line 10
    .line 11
    const-string v5, "][startLocation="

    .line 12
    .line 13
    const-string v6, "][index="

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    return-object v0

    .line 68
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;

    .line 69
    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    new-instance v0, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    return-object v0

    .line 123
    :cond_1
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2MediaProvider;

    .line 124
    .line 125
    if-eqz v0, :cond_2

    .line 126
    .line 127
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    return-object v0

    .line 178
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 179
    .line 180
    const-string v1, "[common]http://"

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-nez v0, :cond_4

    .line 187
    .line 188
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 189
    .line 190
    const-string v1, "[common]https://"

    .line 191
    .line 192
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_3

    .line 197
    .line 198
    goto :goto_0

    .line 199
    :cond_3
    const-string v0, "[pathbase]"

    .line 200
    .line 201
    goto :goto_1

    .line 202
    :cond_4
    :goto_0
    const-string v0, "[online]"

    .line 203
    .line 204
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const-string v0, "[uri="

    .line 213
    .line 214
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 226
    .line 227
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 234
    .line 235
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mMainFile:Ljava/lang/String;

    .line 253
    .line 254
    if-eqz v0, :cond_5

    .line 255
    .line 256
    new-instance v0, Ljava/lang/StringBuilder;

    .line 257
    .line 258
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 259
    .line 260
    .line 261
    const-string v2, ","

    .line 262
    .line 263
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mMainFile:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    goto :goto_2

    .line 276
    :cond_5
    const-string v0, ""

    .line 277
    .line 278
    :goto_2
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    return-object v0
.end method


# virtual methods
.method public exist()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "/"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mExist:Ljava/lang/Boolean;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljava/io/File;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mExist:Ljava/lang/Boolean;

    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mExist:Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    return v0

    .line 39
    :cond_1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->exist()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    return v0
.end method

.method public fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mWhere:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 2

    .line 27
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    .line 28
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mFilePath:Ljava/lang/String;

    return-object p1

    .line 29
    :pswitch_1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 30
    :pswitch_2
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 31
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAliaName:Ljava/lang/String;

    return-object p1

    .line 32
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mStyle:Ljava/lang/String;

    return-object p1

    .line 33
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    return-object p1

    .line 34
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    return-object p1

    :pswitch_7
    const/4 p1, 0x0

    .line 35
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 36
    :pswitch_8
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "audio-meta-file://"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 37
    :pswitch_9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    return-object p1

    .line 38
    :pswitch_a
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 39
    :pswitch_b
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 40
    :pswitch_c
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getMeta(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 1
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    return-object p1

    .line 3
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 4
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 5
    :cond_2
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 6
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 7
    :cond_3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    return-object p1

    .line 9
    :cond_4
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 10
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "audio-meta-file://"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 11
    :cond_5
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/4 p1, 0x0

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 13
    :cond_6
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ARTIST:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    return-object p1

    .line 15
    :cond_7
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUM:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    return-object p1

    .line 17
    :cond_8
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_STYLE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mStyle:Ljava/lang/String;

    return-object p1

    .line 19
    :cond_9
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->ALIA_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAliaName:Ljava/lang/String;

    return-object p1

    .line 21
    :cond_a
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->BIT_RATE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    .line 22
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 23
    :cond_b
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->SAMPLE_RATE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    .line 24
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 25
    :cond_c
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COMMENT:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_d

    .line 26
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mFilePath:Ljava/lang/String;

    return-object p1

    :cond_d
    return-object v0
.end method

.method public index()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 2
    .line 3
    return v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length:I

    .line 2
    .line 3
    return v0
.end method

.method public mainFile()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mMainFile:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public onCreateHibyUri()Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mIndex:I

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;->create(Ljava/lang/String;II)Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public setCookedAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->setCookedAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mCookedAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 5
    .line 6
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->mAudioDetail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 15
    .line 16
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    .line 17
    .line 18
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 19
    .line 20
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 21
    .line 22
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 23
    .line 24
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length:I

    .line 2
    .line 3
    return-void
.end method

.method public setMmqEncoding(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 2
    .line 3
    return-void
.end method

.method public setmUri(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public startLocation()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mStartLocation:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "PathbaseAudioInfo{, mFilePath=\'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mFilePath:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x27

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v2, ", mUri=\'"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v2, ", mIsMmqEncoding=\'"

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const/16 v1, 0x7d

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method

.method public type()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public uuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUuid:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->generateUUID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUuid:Ljava/lang/String;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mUuid:Ljava/lang/String;

    .line 12
    .line 13
    return-object v0
.end method
