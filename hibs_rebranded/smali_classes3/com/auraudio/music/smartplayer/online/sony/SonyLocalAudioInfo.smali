.class public Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.source "SourceFile"


# static fields
.field public static final MY_TYPE:I = 0x6b


# instance fields
.field public album:Ljava/lang/String;

.field public albumId:I

.field public artist:Ljava/lang/String;

.field public composer:Ljava/lang/String;

.field public coverUrl:Ljava/lang/String;

.field public duration:I

.field public exist:Z

.field public format:Ljava/lang/String;

.field public id:Ljava/lang/String;

.field private mExist:Ljava/lang/Boolean;

.field public name:Ljava/lang/String;

.field public path:Ljava/lang/String;

.field public sampleRate:Ljava/lang/String;

.field public size:Ljava/lang/String;

.field public workName:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Z)V
    .locals 15

    .line 19
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbum()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getAlbumId()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    .line 20
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getComposer()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getWorkName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getDuration()I

    move-result v0

    mul-int/lit16 v9, v0, 0x3e8

    .line 21
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getLocalPath()Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getFormat()Ljava/lang/String;

    move-result-object v12

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getBitrate()Ljava/lang/String;

    move-result-object v13

    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getSize()Ljava/lang/String;

    move-result-object v14

    move-object v0, p0

    move/from16 v11, p2

    .line 22
    invoke-direct/range {v0 .. v14}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->name:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    .line 6
    iput p5, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->albumId:I

    .line 7
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->composer:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->coverUrl:Ljava/lang/String;

    .line 9
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->workName:Ljava/lang/String;

    .line 10
    iput p9, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    .line 11
    iput-object p14, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    .line 12
    iput-object p12, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    .line 13
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 14
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 15
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    .line 16
    iput-object p13, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->sampleRate:Ljava/lang/String;

    .line 17
    iput-object p10, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 18
    iput-boolean p11, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->exist:Z

    return-void
.end method


# virtual methods
.method public exist()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->mExist:Ljava/lang/Boolean;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljava/io/File;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->mExist:Ljava/lang/Boolean;

    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->mExist:Ljava/lang/Boolean;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :pswitch_0
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->albumId:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 3
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    return-object p1

    .line 4
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    return-object p1

    .line 5
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

    return-object p1

    .line 6
    :pswitch_4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->coverUrl:Ljava/lang/String;

    return-object p1

    .line 7
    :pswitch_5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->name:Ljava/lang/String;

    return-object p1

    .line 8
    :pswitch_6
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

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
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->name:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->coverUrl:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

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
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->albumId:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_9
    return-object v0
.end method

.method public index()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public isMmqEncoding()I
    .locals 2

    .line 1
    const-string v0, "MQA"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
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
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyLocalCookedAudioInfo;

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

.method public startLocation()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public type()I
    .locals 1

    const/16 v0, 0x6b

    return v0
.end method

.method public uri()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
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
    const-string v1, "[sonypathbase][uri="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "][id="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "][albumid="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->albumId:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, "][startLocation=0][fromWhere=AUDIO_FILE]"

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method
