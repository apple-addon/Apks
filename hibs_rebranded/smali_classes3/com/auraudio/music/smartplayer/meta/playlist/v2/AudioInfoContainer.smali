.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "AudioInfoContainer"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field hasBeenPlayed:Z

.field mDbId:J

.field mExtraId:Ljava/lang/String;

.field mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field mType:I

.field mUuid:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-wide/from16 v2, p2

    .line 1
    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    move-result v7

    .line 2
    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->type()I

    move-result v9

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->seq()I

    move-result v10

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    move-result v11

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object v12

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->aliaName()Ljava/lang/String;

    move-result-object v13

    .line 3
    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    move-result v14

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    move-result-object v15

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->playCount()I

    move-result v16

    invoke-virtual/range {p4 .. p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->lastPlay()I

    move-result v17

    const/4 v8, 0x0

    .line 4
    invoke-direct/range {v0 .. v17}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;II)V

    move-object/from16 v1, p4

    .line 5
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 7
    iput-wide p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mDbId:J

    .line 8
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 9
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 10
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 11
    iput p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 12
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mExtraId:Ljava/lang/String;

    .line 13
    iput p9, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mType:I

    .line 14
    iput p10, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSeq:I

    .line 15
    iput p11, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 16
    iput-object p12, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mUuid:Ljava/lang/String;

    .line 17
    iput-object p13, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAliaName:Ljava/lang/String;

    .line 18
    iput p14, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    .line 19
    iput-object p15, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbumArtist:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;II)V
    .locals 3

    move-object v0, p0

    .line 20
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    move-wide v1, p2

    .line 21
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mDbId:J

    move-object v1, p4

    .line 22
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    move-object v1, p5

    .line 23
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    move-object v1, p6

    .line 24
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    move v1, p7

    .line 25
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    move-object v1, p8

    .line 26
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mExtraId:Ljava/lang/String;

    move v1, p9

    .line 27
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mType:I

    move v1, p10

    .line 28
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSeq:I

    move v1, p11

    .line 29
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    move-object v1, p12

    .line 30
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mUuid:Ljava/lang/String;

    move-object/from16 v1, p13

    .line 31
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAliaName:Ljava/lang/String;

    move/from16 v1, p14

    .line 32
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mIsMmqEncoding:I

    move-object/from16 v1, p15

    .line 33
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbumArtist:Ljava/lang/String;

    move/from16 v1, p16

    .line 34
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mPlayCount:I

    move/from16 v1, p17

    .line 35
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mLastPlay:I

    return-void
.end method

.method public static copyWithoutStoreInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-wide/16 v2, -0x1

    .line 11
    .line 12
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method


# virtual methods
.method public album()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public artist()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    return-object v0
.end method

.method public canPlay(Lcom/auraudio/music/smartplayer/player/IPlayer;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->canPlay(Lcom/auraudio/music/smartplayer/player/IPlayer;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public dbId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mDbId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public displayName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public ensureAudioInfo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    const-string v0, "PersistenceManager"

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->logger:Lorg/apache/log4j/Logger;

    .line 16
    .line 17
    const-string v1, "wtf?! pm is null"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mType:I

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findItemPersistenceBySupportType(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mExtraId:Ljava/lang/String;

    .line 32
    .line 33
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;->restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->logger:Lorg/apache/log4j/Logger;

    .line 41
    .line 42
    const-string v1, "ItemExtraPersistence is null"

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-nez v0, :cond_2

    .line 52
    .line 53
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->logger:Lorg/apache/log4j/Logger;

    .line 54
    .line 55
    const-string v1, "tag-n !!! AudioInfoContainer is null !!!"

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 61
    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->logger:Lorg/apache/log4j/Logger;

    .line 65
    .line 66
    const-string v1, "tag-n !!! mImpl is null !!!"

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->setProvider(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 83
    .line 84
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 85
    .line 86
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 87
    .line 88
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 89
    .line 90
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    .line 91
    .line 92
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSeq:I

    .line 93
    .line 94
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSeq:I

    .line 95
    .line 96
    :cond_4
    return-void
.end method

.method public extraId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mExtraId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return-object v0
.end method

.method public getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return-object v0
.end method

.method public getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return-object p1
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public getMeta(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1
.end method

.method public isCooked()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isCooked()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return v0
.end method

.method public isHasBeenPlayed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->hasBeenPlayed:Z

    .line 2
    .line 3
    return v0
.end method

.method public onCreateHibyUri()Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaInfoBase;->onCreateHibyUri()Lcom/auraudio/music/smartplayer/mediaprovider/HibyURI;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public play()V
    .locals 0

    .line 2
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    return-void
.end method

.method public play(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    return-void
.end method

.method public playlist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->playlist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public quality()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 11
    .line 12
    :goto_0
    return v0
.end method

.method public setCookedAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->ensureAudioInfo()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->setCookedAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setDbId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mDbId:J

    .line 2
    .line 3
    return-void
.end method

.method public setExtraId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mExtraId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHasBeenPlayed(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->hasBeenPlayed:Z

    .line 2
    .line 3
    return-void
.end method

.method public type()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mType:I

    .line 2
    .line 3
    return v0
.end method

.method public uuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mImpl:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->mUuid:Ljava/lang/String;

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method
