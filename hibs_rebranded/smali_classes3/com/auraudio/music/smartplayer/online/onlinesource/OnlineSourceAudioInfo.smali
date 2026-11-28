.class public Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.source "SourceFile"


# static fields
.field public static final COL_ID:Ljava/lang/String; = "id"

.field public static final COL_LYRICPATH:Ljava/lang/String; = "LyricPath"

.field public static final COL_VIRTUALPATH:Ljava/lang/String; = "VirtualPath"

.field public static final MY_TYPE:I = 0x68

.field public static final ONEDRIVE_TYPE:I = 0x69


# instance fields
.field public album:Ljava/lang/String;

.field public albumId:Ljava/lang/String;

.field public allowStreaming:Z

.field public args:Ljava/lang/String;

.field public artist:Ljava/lang/String;

.field public artistId:J

.field public audioQuality:Ljava/lang/String;

.field public coverUrl:Ljava/lang/String;

.field public duration:I

.field public fromWhere:Ljava/lang/String;

.field public id:Ljava/lang/String;

.field public isrc:Ljava/lang/String;

.field private lyricPath:Ljava/lang/String;

.field public mainFile:Ljava/lang/String;

.field public name:Ljava/lang/String;

.field private providerType:I

.field public startLocation:I

.field public style:Ljava/lang/String;

.field public styleId:Ljava/lang/String;

.field public trackNumber:I

.field public url:Ljava/lang/String;

.field private virtualPath:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaInfo;Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 23

    move-object/from16 v15, p0

    move-object/from16 v12, p1

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v20, p4

    move-object/from16 v22, p5

    .line 28
    iget-object v3, v12, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    iget-object v4, v12, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    iget-object v7, v12, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    iget-object v9, v12, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    iget v13, v12, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    iget v14, v12, Lcom/hiby/music/sdk/MediaInfo;->length:I

    iget-object v5, v12, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    move-object/from16 v16, v5

    iget v5, v12, Lcom/hiby/music/sdk/MediaInfo;->index:I

    move/from16 v17, v5

    const/16 v19, 0x0

    const/16 v21, 0x0

    const-wide/16 v5, -0x1

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v18, 0x0

    move-object/from16 v12, v18

    const/16 v18, 0x1

    move/from16 v15, v18

    const/16 v18, 0x0

    invoke-direct/range {v0 .. v22}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v0, p1

    .line 29
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 30
    const-string v2, "iso"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 31
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, p0

    iput-object v0, v1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere:Ljava/lang/String;

    goto :goto_1

    :cond_0
    move-object/from16 v1, p0

    .line 32
    iget-object v2, v0, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    if-nez v2, :cond_2

    iget v0, v0, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    const/4 v2, 0x1

    if-ne v0, v2, :cond_1

    goto :goto_0

    .line 33
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere:Ljava/lang/String;

    goto :goto_1

    .line 34
    :cond_2
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v1, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere:Ljava/lang/String;

    :goto_1
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    move-object v0, p0

    move-object v1, p3

    move-object v2, p4

    move-object v3, p7

    move-object/from16 v4, p9

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    const/16 v5, 0x68

    .line 2
    iput v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->providerType:I

    move-object v5, p2

    .line 3
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 4
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 5
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    move-wide v5, p5

    .line 6
    iput-wide v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artistId:J

    .line 7
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    move-object v5, p8

    .line 8
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->albumId:Ljava/lang/String;

    .line 9
    iput-object v4, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->style:Ljava/lang/String;

    move-object/from16 v5, p10

    .line 10
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->styleId:Ljava/lang/String;

    move-object/from16 v5, p11

    .line 11
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    move-object/from16 v5, p12

    .line 12
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->audioQuality:Ljava/lang/String;

    move/from16 v5, p13

    .line 13
    iput v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->startLocation:I

    move/from16 v5, p14

    .line 14
    iput v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    move/from16 v5, p15

    .line 15
    iput-boolean v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->allowStreaming:Z

    move-object/from16 v5, p16

    .line 16
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    move/from16 v5, p17

    .line 17
    iput v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->trackNumber:I

    move-object/from16 v5, p18

    .line 18
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->isrc:Ljava/lang/String;

    move-object/from16 v5, p19

    .line 19
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere:Ljava/lang/String;

    move-object/from16 v5, p20

    .line 20
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->mainFile:Ljava/lang/String;

    move-object/from16 v5, p21

    .line 21
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->args:Ljava/lang/String;

    move-object/from16 v5, p22

    .line 22
    iput-object v5, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->virtualPath:Ljava/lang/String;

    .line 23
    iput-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mArtist:Ljava/lang/String;

    .line 24
    iput-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mAlbum:Ljava/lang/String;

    .line 25
    iput-object v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mStyle:Ljava/lang/String;

    .line 26
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mDisplayName:Ljava/lang/String;

    const/4 v1, 0x1

    .line 27
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->mQuality:I

    return-void
.end method


# virtual methods
.method public fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere:Ljava/lang/String;

    .line 17
    .line 18
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 32
    .line 33
    :goto_0
    return-object v1
.end method

.method public getLyricPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->lyricPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    packed-switch p1, :pswitch_data_0

    const/4 p1, 0x0

    return-object p1

    .line 2
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->albumId:Ljava/lang/String;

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

    .line 9
    :pswitch_7
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->startLocation:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 10
    :pswitch_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    return-object p1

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->albumId:Ljava/lang/String;

    return-object p1

    :cond_9
    return-object v0
.end method

.method public getProviderType()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->providerType:I

    .line 2
    .line 3
    return v0
.end method

.method public getStartLocation()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->startLocation:I

    .line 2
    .line 3
    return v0
.end method

.method public getVirtualPath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->virtualPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public index()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->trackNumber:I

    .line 2
    .line 3
    return v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    .line 2
    .line 3
    return v0
.end method

.method public setDuration(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    .line 2
    .line 3
    return-void
.end method

.method public setLyricPath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->lyricPath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setProviderType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->providerType:I

    .line 2
    .line 3
    return-void
.end method

.method public setVirtualPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->virtualPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public type()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getProviderType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public uuid()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->providerType:I

    .line 2
    .line 3
    const/16 v1, 0x69

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const-string v0, "[onedrive]"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "[onlinesource]"

    .line 11
    .line 12
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v0, "[track][id="

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, "][uri="

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, "][index="

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->trackNumber:I

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v0, "][startLocation="

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->startLocation:I

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v0, "][fromWhere="

    .line 65
    .line 66
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->mainFile:Ljava/lang/String;

    .line 81
    .line 82
    const-string v2, ""

    .line 83
    .line 84
    if-eqz v0, :cond_1

    .line 85
    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v3, ","

    .line 92
    .line 93
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->mainFile:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    goto :goto_1

    .line 106
    :cond_1
    move-object v0, v2

    .line 107
    :goto_1
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v0, "]["

    .line 111
    .line 112
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v0, "VirtualPath"

    .line 116
    .line 117
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string v0, "="

    .line 121
    .line 122
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->virtualPath:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v0, "]"

    .line 131
    .line 132
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    new-instance v3, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->lyricPath:Ljava/lang/String;

    .line 148
    .line 149
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_2

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 159
    .line 160
    .line 161
    const-string v2, "[LyricPath="

    .line 162
    .line 163
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->lyricPath:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    :goto_2
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    return-object v0
.end method
