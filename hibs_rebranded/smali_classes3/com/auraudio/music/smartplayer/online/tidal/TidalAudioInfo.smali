.class public Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;
.super Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;
.source "SourceFile"


# static fields
.field public static final MY_TYPE:I = 0x66


# instance fields
.field public albumId:J

.field public allowStreaming:Z

.field public createTime:Ljava/lang/String;

.field public editable:Z

.field public explicit:Z

.field public isrc:Ljava/lang/String;

.field public itemId:Ljava/lang/String;

.field public peak:D

.field public popularity:I

.field public premiumStreamingOnly:Z

.field public replayGain:D

.field public streamReady:Z

.field public trackNumber:I

.field public volumeNumber:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/onlinesource/a;)V
    .locals 27

    move-object/from16 v0, p0

    .line 34
    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    move-result-object v1

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getTitle()Ljava/lang/String;

    move-result-object v2

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getArtistName()Ljava/lang/String;

    move-result-object v3

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getArtistId()J

    move-result-wide v4

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getAlbumName()Ljava/lang/String;

    move-result-object v6

    .line 35
    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getAlbumId()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    int-to-long v7, v7

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    move-result-object v9

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getAudioQuality()Ljava/lang/String;

    move-result-object v10

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getDuration()I

    move-result v11

    mul-int/lit16 v11, v11, 0x3e8

    .line 36
    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getReplayGain()D

    move-result-wide v12

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getPeak()D

    move-result-wide v14

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->isAllowStreaming()Z

    move-result v16

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->isStreamReady()Z

    move-result v17

    .line 37
    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->isPremiumStreamingOnly()Z

    move-result v18

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getTrackNumber()I

    move-result v19

    add-int/lit8 v19, v19, -0x1

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getVolumeNumber()I

    move-result v20

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getPopularity()I

    move-result v21

    .line 38
    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getUrl()Ljava/lang/String;

    move-result-object v22

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getIsrc()Ljava/lang/String;

    move-result-object v23

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->isEditable()Z

    move-result v24

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->isExplicit()Z

    move-result v25

    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getItemId()Ljava/lang/String;

    move-result-object v26

    .line 39
    invoke-direct/range {v0 .. v26}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;IDDZZZIIILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V

    .line 40
    invoke-interface/range {p1 .. p1}, Lcom/auraudio/music/online/onlinesource/a;->getCover()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, p0

    iput-object v0, v1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;IDDZZZIIILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V
    .locals 24

    move-object/from16 v13, p0

    move-object/from16 v10, p2

    move-object/from16 v9, p3

    move-object/from16 v1, p6

    move-wide/from16 v14, p7

    move-object/from16 v8, p10

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-wide/from16 v5, p4

    move-object/from16 v7, p6

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move-object/from16 v23, v11

    move-wide v10, v14

    move/from16 v14, p11

    move/from16 v15, p16

    move/from16 v17, p19

    move-object/from16 v16, p22

    move-object/from16 v18, p23

    .line 1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, ""

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    move-object/from16 v1, p10

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v19, 0x0

    move-object/from16 v1, v19

    move-object/from16 v9, v19

    move-object/from16 v11, p2

    move-object/from16 v10, v19

    const/16 v19, 0x0

    move/from16 v13, v19

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v11, v23

    invoke-direct/range {v0 .. v22}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, p1

    .line 2
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    move-object/from16 v1, p2

    .line 3
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    move-object/from16 v2, p3

    .line 4
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    move-wide/from16 v3, p4

    .line 5
    iput-wide v3, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artistId:J

    move-object/from16 v3, p6

    .line 6
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    move-wide/from16 v4, p7

    .line 7
    iput-wide v4, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->albumId:J

    move-object/from16 v4, p9

    .line 8
    iput-object v4, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    move-object/from16 v4, p10

    .line 9
    iput-object v4, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->audioQuality:Ljava/lang/String;

    move/from16 v5, p11

    .line 10
    iput v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    move-wide/from16 v5, p12

    .line 11
    iput-wide v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->replayGain:D

    move-wide/from16 v5, p14

    .line 12
    iput-wide v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->peak:D

    move/from16 v5, p16

    .line 13
    iput-boolean v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->allowStreaming:Z

    move/from16 v5, p17

    .line 14
    iput-boolean v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->streamReady:Z

    move/from16 v5, p18

    .line 15
    iput-boolean v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->premiumStreamingOnly:Z

    move/from16 v5, p19

    .line 16
    iput v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->trackNumber:I

    move/from16 v5, p20

    .line 17
    iput v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->volumeNumber:I

    move/from16 v5, p21

    .line 18
    iput v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->popularity:I

    move-object/from16 v5, p22

    .line 19
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    move-object/from16 v5, p23

    .line 20
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->isrc:Ljava/lang/String;

    move/from16 v5, p24

    .line 21
    iput-boolean v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->editable:Z

    move/from16 v5, p25

    .line 22
    iput-boolean v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->explicit:Z

    move-object/from16 v5, p26

    .line 23
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->itemId:Ljava/lang/String;

    .line 24
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 25
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 26
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 27
    const-string v1, "HIRES_LOSSLESS"

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    .line 28
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    goto :goto_0

    .line 29
    :cond_0
    const-string v1, "MQA"

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x3

    .line 30
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    goto :goto_0

    .line 31
    :cond_1
    const-string v1, "LOSSLESS"

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 v1, 0x2

    .line 32
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    goto :goto_0

    :cond_2
    const/4 v1, 0x1

    .line 33
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    :goto_0
    return-void
.end method


# virtual methods
.method public fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :pswitch_0
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->albumId:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    .line 3
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    return-object p1

    .line 4
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    return-object p1

    .line 5
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    return-object p1

    .line 6
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    return-object p1

    .line 7
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    return-object p1

    .line 8
    :pswitch_6
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_7
    const/4 p1, 0x0

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 10
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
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

    .line 11
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    return-object p1

    .line 13
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 p1, 0x0

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 15
    :cond_2
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 16
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 17
    :cond_3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    return-object p1

    .line 19
    :cond_4
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->COVER_URI:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    return-object p1

    .line 21
    :cond_5
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    .line 22
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    return-object p1

    .line 23
    :cond_6
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ARTIST:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 24
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    return-object p1

    .line 25
    :cond_7
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUM:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 26
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    return-object p1

    .line 27
    :cond_8
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUMID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    .line 28
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->albumId:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :cond_9
    return-object v0
.end method

.method public isCloudAudio()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public isMmqEncoding()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public type()I
    .locals 1

    const/16 v0, 0x66

    return v0
.end method

.method public uuid()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[tidal][track][id="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, "][uri="

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, "][startLocation="

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget v1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->startLocation:I

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, "][fromWhere="

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v1, "]"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method
