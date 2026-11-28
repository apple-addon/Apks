.class Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "FileAudio"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field private cueInfo_LastAudio:Z

.field private cuePath:Ljava/lang/String;

.field private flags:I

.field private index:I

.field private origIndex:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;

.field private uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;Ljava/lang/String;IIILjava/lang/String;)V
    .locals 0

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cueInfo_LastAudio:Z

    .line 13
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    .line 14
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index:I

    .line 15
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->origIndex:I

    .line 16
    iput p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->flags:I

    .line 17
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cuePath:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/AudioItem;IIILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cueInfo_LastAudio:Z

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index:I

    .line 7
    iput p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->origIndex:I

    .line 8
    iput p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->flags:I

    .line 9
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cuePath:Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->origIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->origIndex:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->flags:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    and-int/lit8 v0, v0, 0x10

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 18
    .line 19
    return-object v0
.end method

.method public getAudio()Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_3

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->flags:I

    .line 25
    .line 26
    and-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    if-eqz v1, :cond_3

    .line 29
    .line 30
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 31
    .line 32
    const-wide/16 v3, 0x0

    .line 33
    .line 34
    cmp-long v5, v1, v3

    .line 35
    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 39
    .line 40
    cmp-long v5, v1, v3

    .line 41
    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    iget v0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 49
    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    .line 57
    .line 58
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 65
    .line 66
    iget-wide v2, v0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 67
    .line 68
    iput-wide v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 69
    .line 70
    iget-wide v2, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 71
    .line 72
    iput-wide v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 73
    .line 74
    iget v2, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 75
    .line 76
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 77
    .line 78
    iget v2, v0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 79
    .line 80
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 81
    .line 82
    iget v2, v0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 83
    .line 84
    iput v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 85
    .line 86
    iget-object v2, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 87
    .line 88
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 89
    .line 90
    iget-object v2, v0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 91
    .line 92
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 93
    .line 94
    :cond_2
    if-eqz v0, :cond_3

    .line 95
    .line 96
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cueInfo_LastAudio:Z

    .line 97
    .line 98
    if-eqz v1, :cond_3

    .line 99
    .line 100
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 101
    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    iget v0, v0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 105
    .line 106
    iget v2, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 107
    .line 108
    sub-int/2addr v0, v2

    .line 109
    iput v0, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 110
    .line 111
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 112
    .line 113
    return-object v0
.end method

.method public getCuePath()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cuePath:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :pswitch_0
    const-string p1, "audio_album"

    .line 15
    .line 16
    return-object p1

    .line 17
    :pswitch_1
    const-string p1, "audio_artist"

    .line 18
    .line 19
    return-object p1

    .line 20
    :pswitch_2
    const-string p1, "duration"

    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_3
    const-string p1, "startLocation"

    .line 24
    .line 25
    return-object p1

    .line 26
    :pswitch_4
    const-string p1, "audio_path"

    .line 27
    .line 28
    return-object p1

    .line 29
    :pswitch_5
    const-string p1, "iso_path"

    .line 30
    .line 31
    return-object p1

    .line 32
    :pswitch_6
    const-string p1, "cue_path"

    .line 33
    .line 34
    return-object p1

    .line 35
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$1;->$SwitchMap$com$hiby$music$smartplayer$meta$playlist$IPlaylist$PlaylistItemInfo$MetaKey:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x0

    packed-switch p1, :pswitch_data_0

    goto :goto_0

    .line 3
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_0

    .line 4
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    return-object p1

    :cond_0
    :goto_0
    return-object v1

    .line 5
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_1

    .line 6
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v0

    .line 7
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_2

    .line 8
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_2
    return-object v0

    .line 9
    :pswitch_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    return-object p1

    .line 10
    :pswitch_4
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->flags:I

    and-int/lit8 p1, p1, 0x10

    if-eqz p1, :cond_3

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    return-object p1

    :cond_3
    return-object v1

    .line 12
    :pswitch_5
    iget p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->flags:I

    and-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_4

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cuePath:Ljava/lang/String;

    return-object p1

    :cond_4
    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x1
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

    .line 14
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->CUE_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->flags:I

    and-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_1

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cuePath:Ljava/lang/String;

    return-object p1

    .line 16
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->ISO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->flags:I

    and-int/lit8 v1, v1, 0x10

    if-eqz v1, :cond_2

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    return-object p1

    .line 18
    :cond_2
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    .line 19
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    return-object p1

    .line 20
    :cond_3
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_5

    .line 21
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_4

    .line 22
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 23
    :cond_4
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 24
    :cond_5
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->DURATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 25
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_6

    .line 26
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 27
    :cond_6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    .line 28
    :cond_7
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ARTIST:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 29
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_9

    .line 30
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    return-object p1

    .line 31
    :cond_8
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ALBUM:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    .line 32
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-eqz p1, :cond_9

    .line 33
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    return-object p1

    :cond_9
    return-object v0
.end method

.method public getOriginalFile()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->uri:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public index()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public origIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->origIndex:I

    .line 2
    .line 3
    return v0
.end method

.method public setCueInfo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cueInfo_LastAudio:Z

    .line 2
    .line 3
    return-void
.end method

.method public setCuePath(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/FileListPlaylist$FileAudio;->cuePath:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
