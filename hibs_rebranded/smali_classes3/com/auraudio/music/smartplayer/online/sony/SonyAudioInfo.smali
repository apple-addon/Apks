.class public Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;
.super Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;
.source "SourceFile"


# static fields
.field public static final MY_TYPE:I = 0x6a

.field private static final TAG:Ljava/lang/String; = "SonyAudioInfo"


# instance fields
.field public album:Ljava/lang/String;

.field public albumId:I

.field public artist:Ljava/lang/String;

.field public audioQuality:Ljava/lang/String;

.field public audition:Z

.field public auditionUrl:Ljava/lang/String;

.field public cdNo:I

.field public composer:Ljava/lang/String;

.field public coverUrl:Ljava/lang/String;

.field public duration:I

.field public format:Ljava/lang/String;

.field public free:Z

.field public grade:I

.field public hiresFlag:Z

.field public id:Ljava/lang/String;

.field public name:Ljava/lang/String;

.field public resourceExists:Z

.field public sampleRate:J

.field public sampleSize:I

.field public size:Ljava/lang/Long;

.field public trackNumber:I

.field public workName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;J)V
    .locals 25

    move-object/from16 v0, p0

    .line 45
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbum()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbumId()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getComposer()Ljava/lang/String;

    move-result-object v6

    .line 46
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getWorkName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->getAudioQuality()Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getDuration()I

    move-result v10

    mul-int/lit16 v10, v10, 0x3e8

    .line 47
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->isFree()Z

    move-result v11

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->isAllowStreaming()Z

    move-result v12

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getCdNo()I

    move-result v13

    .line 48
    invoke-static/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->getGrade(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)I

    move-result v14

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getTrackNo()I

    move-result v15

    invoke-static/range {p2 .. p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v19

    .line 49
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAuditionUrl()Ljava/lang/String;

    move-result-object v20

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIsrc()Ljava/lang/String;

    move-result-object v21

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getResourceExists()Z

    move-result v22

    const-string v23, "mp3"

    const/16 v24, 0x0

    const-wide/32 v16, 0xbb80

    const/16 v18, 0x10

    .line 50
    invoke-direct/range {v0 .. v24}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZIIIJILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;JIJZ)V
    .locals 25

    move-object/from16 v0, p0

    move-wide/from16 v16, p2

    move/from16 v18, p4

    move/from16 v24, p7

    .line 33
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbum()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbumId()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getComposer()Ljava/lang/String;

    move-result-object v6

    .line 34
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getWorkName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->getAudioQuality()Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getDuration()I

    move-result v10

    mul-int/lit16 v10, v10, 0x3e8

    .line 35
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->isFree()Z

    move-result v11

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->isAllowStreaming()Z

    move-result v12

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getCdNo()I

    move-result v13

    .line 36
    invoke-static/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->getGrade(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)I

    move-result v14

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getTrackNo()I

    move-result v15

    invoke-static/range {p5 .. p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v19

    .line 37
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAuditionUrl()Ljava/lang/String;

    move-result-object v20

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIsrc()Ljava/lang/String;

    move-result-object v21

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getResourceExists()Z

    move-result v22

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getFormat()Ljava/lang/String;

    move-result-object v23

    .line 38
    invoke-direct/range {v0 .. v24}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZIIIJILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;JIJZ)V
    .locals 25

    move-object/from16 v0, p0

    move-wide/from16 v16, p2

    move/from16 v18, p4

    move/from16 v24, p7

    .line 39
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getArtist()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getAlbum()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getAlbumId()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getComposer()Ljava/lang/String;

    move-result-object v6

    .line 40
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getIcon()Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getWorkName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->getAudioQuality()Ljava/lang/String;

    move-result-object v9

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getDuration()I

    move-result v10

    mul-int/lit16 v10, v10, 0x3e8

    .line 41
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->isAllowStreaming()Z

    move-result v12

    .line 42
    invoke-static/range {p5 .. p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v19

    .line 43
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getAuditionUrl()Ljava/lang/String;

    move-result-object v20

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;->getIsrc()Ljava/lang/String;

    move-result-object v21

    const/16 v22, 0x1

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelAudioInfoBean;->getFormat()Ljava/lang/String;

    move-result-object v23

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    .line 44
    invoke-direct/range {v0 .. v24}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZIIIJILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZIIIJILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V
    .locals 23

    move-object/from16 v13, p0

    move-object/from16 v10, p2

    move-object/from16 v9, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move-wide/from16 v14, p16

    move/from16 v1, p18

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v7, p4

    move-object/from16 v11, p7

    move-object/from16 v12, p9

    move/from16 v14, p10

    move/from16 v15, p12

    move/from16 v17, p15

    move-object/from16 v16, p20

    move-object/from16 v18, p21

    .line 1
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ""

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/4 v1, 0x0

    const-wide/16 v19, 0x0

    move-wide/from16 v5, v19

    const/16 v19, 0x0

    move-object/from16 v9, v19

    move-object/from16 v10, v19

    const/16 v19, 0x0

    move/from16 v13, v19

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v0 .. v22}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, p1

    .line 2
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    move-object/from16 v1, p2

    .line 3
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->name:Ljava/lang/String;

    move-object/from16 v2, p3

    .line 4
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

    move-object/from16 v3, p4

    .line 5
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    move/from16 v4, p5

    .line 6
    iput v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->albumId:I

    move-object/from16 v4, p6

    .line 7
    iput-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->composer:Ljava/lang/String;

    move-object/from16 v4, p7

    .line 8
    iput-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->coverUrl:Ljava/lang/String;

    move-object/from16 v4, p8

    .line 9
    iput-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->workName:Ljava/lang/String;

    move-object/from16 v4, p9

    .line 10
    iput-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->audioQuality:Ljava/lang/String;

    move/from16 v4, p10

    .line 11
    iput v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    move/from16 v4, p11

    .line 12
    iput-boolean v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->free:Z

    move/from16 v4, p13

    .line 13
    iput v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->cdNo:I

    move/from16 v4, p12

    .line 14
    iput-boolean v4, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->allowStreaming:Z

    move/from16 v4, p14

    .line 15
    iput v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->grade:I

    move/from16 v4, p15

    .line 16
    iput v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->trackNumber:I

    move-wide/from16 v4, p16

    .line 17
    iput-wide v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleRate:J

    move/from16 v6, p18

    .line 18
    iput v6, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleSize:I

    move-object/from16 v7, p19

    .line 19
    iput-object v7, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    move-object/from16 v7, p20

    .line 20
    iput-object v7, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->auditionUrl:Ljava/lang/String;

    move-object/from16 v7, p21

    .line 21
    iput-object v7, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->isrc:Ljava/lang/String;

    move/from16 v7, p22

    .line 22
    iput-boolean v7, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->resourceExists:Z

    move-object/from16 v7, p23

    .line 23
    iput-object v7, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->format:Ljava/lang/String;

    move/from16 v7, p24

    .line 24
    iput-boolean v7, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->hiresFlag:Z

    .line 25
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 26
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 27
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 28
    iput-wide v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleRate:J

    .line 29
    iput v6, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mSampleSize:I

    const-wide/16 v1, 0x7d00

    cmp-long v3, v4, v1

    if-gtz v3, :cond_0

    const/4 v1, 0x1

    .line 30
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    goto :goto_0

    :cond_0
    const-wide/32 v1, 0xbb80

    cmp-long v3, v4, v1

    if-gtz v3, :cond_1

    const/4 v1, 0x2

    .line 31
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    goto :goto_0

    :cond_1
    const/4 v1, 0x3

    .line 32
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    :goto_0
    return-void
.end method

.method private static getGrade(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getMembershipTypes()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/alibaba/fastjson/JSON;->parseArray(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONArray;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONArray;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lez v1, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0}, Lcom/alibaba/fastjson/JSONArray;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-ge v0, v2, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/alibaba/fastjson/JSONArray;->getJSONObject(I)Lcom/alibaba/fastjson/JSONObject;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v3, "grade"

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lcom/alibaba/fastjson/JSONObject;->getIntValue(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    const/16 v3, 0xc8

    .line 36
    .line 37
    if-eq v1, v3, :cond_0

    .line 38
    .line 39
    move v1, v2

    .line 40
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move v0, v1

    .line 44
    :cond_2
    return v0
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
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :pswitch_0
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->albumId:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 3
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    return-object p1

    .line 4
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

    return-object p1

    .line 5
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    return-object p1

    .line 6
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->coverUrl:Ljava/lang/String;

    return-object p1

    .line 7
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->name:Ljava/lang/String;

    return-object p1

    .line 8
    :pswitch_6
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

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
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->name:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->coverUrl:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    return-object p1

    .line 27
    :cond_8
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUMID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9

    .line 28
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->albumId:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 29
    :cond_9
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->FREE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    .line 30
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->free:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_a
    return-object v0
.end method

.method public type()I
    .locals 1

    const/16 v0, 0x6a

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
    const-string v1, "[sony][track][id="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, "][free="

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->free:Z

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v1, "]"

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    return-object v0
.end method
