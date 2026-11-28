.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.source "SourceFile"


# static fields
.field public static final MY_TYPE:I = 0x4

.field private static final extraUuid:Ljava/lang/String; = "<name>"


# instance fields
.field protected audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

.field protected mChannel:I

.field protected mDuration:I

.field protected mIndex:I

.field protected mParentPlaylistName:Ljava/lang/String;

.field protected mPlaylistName:Ljava/lang/String;

.field protected mUuid:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    const/4 p1, -0x1

    .line 2
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 3
    const-string p1, ""

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 2

    .line 45
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    const/4 p2, -0x1

    .line 46
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 47
    const-string p2, ""

    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 48
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v0

    const-string v1, "2#0@[06]"

    if-eqz v0, :cond_0

    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    goto :goto_0

    .line 51
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 52
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->index()I

    move-result v0

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->name()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 55
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    if-eqz v0, :cond_1

    .line 56
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;

    .line 57
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkMediaPath;->uuid()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    goto :goto_1

    .line 58
    :cond_1
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 59
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    iget p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setMmqInfomation(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 9

    .line 42
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    iget v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v4

    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->duration()I

    move-result v5

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    move-result v6

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->uuid()Ljava/lang/String;

    move-result-object v8

    move-object v0, p0

    move-object v7, p2

    .line 44
    invoke-direct/range {v0 .. v8}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 37
    invoke-direct {p0, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 38
    const-string p4, ""

    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    .line 39
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 40
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 41
    invoke-direct {p0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setData(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;)V
    .locals 0

    .line 5
    invoke-direct {p0, p7}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 6
    const-string p7, ""

    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    .line 7
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 8
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 9
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 11
    iput p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mDuration:I

    .line 12
    iput p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 13
    invoke-direct {p0, p8, p6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setMmqInfomation(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJJILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 14
    invoke-direct {p0, p13}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 15
    const-string p13, ""

    iput-object p13, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    .line 16
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 17
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 18
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 19
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 20
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 21
    iput p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mDuration:I

    .line 22
    iput p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 23
    iput-wide p8, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    .line 24
    iput-wide p10, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    .line 25
    iput p12, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mChannel:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 2

    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 61
    const-string v0, ""

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 62
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    .line 63
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 64
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 65
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 66
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setMmqInfomation(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IJILcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 26
    invoke-direct {p0, p10}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 27
    const-string p10, ""

    iput-object p10, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 29
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 30
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 31
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 32
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 33
    iput p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 34
    iput p9, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 35
    iput-wide p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    .line 36
    invoke-direct {p0, p1, p6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setMmqInfomation(Ljava/lang/String;I)V

    return-void
.end method

.method private deleteExtraUuid(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "<name>"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    return-object p1
.end method

.method private setData(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mStyle:Ljava/lang/String;

    .line 18
    .line 19
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 20
    .line 21
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mDuration:I

    .line 22
    .line 23
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 24
    .line 25
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 26
    .line 27
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 28
    .line 29
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    .line 30
    .line 31
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 32
    .line 33
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    .line 34
    .line 35
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 36
    .line 37
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mChannel:I

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->quality:I

    .line 50
    .line 51
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 52
    .line 53
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 54
    .line 55
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 56
    .line 57
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 58
    .line 59
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setMmqInfomation(Ljava/lang/String;I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method

.method private setMmqInfomation(Ljava/lang/String;I)V
    .locals 3

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "."

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getMmqFlag()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const/4 v0, 0x0

    .line 29
    const/4 v1, 0x1

    .line 30
    const/16 v2, 0x50

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    if-ne p2, v2, :cond_0

    .line 35
    .line 36
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    if-le p2, v2, :cond_1

    .line 40
    .line 41
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    if-ne p2, v2, :cond_3

    .line 48
    .line 49
    iput v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 53
    .line 54
    :cond_4
    :goto_0
    return-void
.end method


# virtual methods
.method public audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    return-object v0
.end method

.method public channel()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mChannel:I

    .line 2
    .line 3
    return v0
.end method

.method public duration()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mDuration:I

    .line 2
    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-class v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    invoke-virtual {v3, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_2

    .line 20
    .line 21
    return v1

    .line 22
    :cond_2
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->uuid()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-nez v2, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    return v1

    .line 37
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->uuid()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->deleteExtraUuid(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->deleteExtraUuid(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_4

    .line 58
    .line 59
    return v1

    .line 60
    :cond_4
    return v0
.end method

.method public fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const-string v1, "<cue_id>"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 12
    .line 13
    const-string v2, "<name>"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-lez v0, :cond_0

    .line 20
    .line 21
    if-lez v1, :cond_0

    .line 22
    .line 23
    if-le v1, v0, :cond_0

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v2, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/16 v1, 0x8

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :try_start_0
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-ltz v0, :cond_0

    .line 42
    .line 43
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    return-object v0

    .line 46
    :catch_0
    move-exception v0

    .line 47
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 51
    .line 52
    const-string v1, "[fromWhere=ISO]"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 64
    .line 65
    const-string v1, "[fromWhere="

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-lez v0, :cond_2

    .line 72
    .line 73
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 74
    .line 75
    add-int/lit8 v0, v0, 0xb

    .line 76
    .line 77
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const-string v1, ","

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-lez v1, :cond_2

    .line 88
    .line 89
    const/4 v2, 0x0

    .line 90
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v1, "CUE"

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_2

    .line 101
    .line 102
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 103
    .line 104
    return-object v0

    .line 105
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 106
    .line 107
    return-object v0
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 2

    .line 27
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const-string v0, ""

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    .line 28
    :pswitch_0
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 29
    :pswitch_1
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mChannel:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 30
    :pswitch_2
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 31
    :pswitch_3
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 32
    :pswitch_4
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 33
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    return-object p1

    .line 34
    :pswitch_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mStyle:Ljava/lang/String;

    return-object p1

    .line 35
    :pswitch_7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    return-object p1

    .line 36
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    return-object p1

    :pswitch_9
    return-object v0

    .line 37
    :pswitch_a
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mDuration:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_b
    const/4 p1, 0x0

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 39
    :pswitch_c
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    return-object p1

    .line 40
    :pswitch_d
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    if-nez p1, :cond_0

    return-object v0

    .line 41
    :cond_0
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    if-eqz p1, :cond_1

    move-object v0, p1

    :cond_1
    return-object v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_d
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
    .locals 3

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

    const-string v2, ""

    if-eqz v1, :cond_3

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    if-nez p1, :cond_1

    return-object v2

    .line 3
    :cond_1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    if-eqz p1, :cond_2

    move-object v2, p1

    :cond_2
    return-object v2

    .line 4
    :cond_3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    return-object p1

    .line 6
    :cond_4
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    const/4 p1, 0x0

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 8
    :cond_5
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 9
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mDuration:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 10
    :cond_6
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    return-object v2

    .line 11
    :cond_7
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    return-object p1

    .line 13
    :cond_8
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ARTIST:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    return-object p1

    .line 15
    :cond_9
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUM:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    return-object p1

    .line 17
    :cond_a
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->BIT_RATE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    .line 18
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mBitRate:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 19
    :cond_b
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->SAMPLE_RATE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    .line 20
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 21
    :cond_c
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->SAMPLE_SIZE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_d

    .line 22
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 23
    :cond_d
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->CHANNEL:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_e

    .line 24
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mChannel:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 25
    :cond_e
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->QUALITY:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_f

    .line 26
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_f
    return-object v0
.end method

.method public getParentPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mParentPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public index()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mIndex:I

    .line 2
    .line 3
    return v0
.end method

.method public path()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->audio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    return-object v0
.end method

.method public playlistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->setData(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setPlaylistName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mPlaylistName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public type()I
    .locals 1

    const/4 v0, 0x4

    return v0
.end method

.method public uuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;->mUuid:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, ""

    .line 6
    .line 7
    :cond_0
    return-object v0
.end method
