.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public album:Ljava/lang/String;

.field public albumArtist:Ljava/lang/String;

.field public artist:Ljava/lang/String;

.field public audiotype:I

.field public bitRate:J

.field public channel:I

.field public cuename:Ljava/lang/String;

.field public diskno:I

.field public index:I

.field public isMmqEncoding:I

.field public length:I

.field public name:Ljava/lang/String;

.field public path:Ljava/lang/String;

.field public playCount:I

.field public quality:I

.field public saformat:I

.field public sampleRate:J

.field public sampleSize:I

.field public size:J

.field public startLocation:I

.field public style:Ljava/lang/String;

.field public trackno:I

.field public year:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 2

    .line 48
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 49
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 50
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 51
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    .line 52
    iget-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 53
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 54
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 55
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 56
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 57
    iget-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 58
    iget-wide v0, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 59
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 60
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 61
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 62
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->trackno:I

    .line 63
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    .line 64
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->audiotype:I

    .line 65
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->cuename:Ljava/lang/String;

    .line 66
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->index:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->index:I

    .line 67
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 68
    iget v0, p1, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->isMmqEncoding:I

    .line 69
    iget-object p1, p1, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 2

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    .line 27
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 28
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    .line 29
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 30
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->filter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 31
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->filter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 32
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->filter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 33
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->filter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 34
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 35
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 36
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 37
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 38
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->filter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 39
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->trackno:I

    .line 40
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    .line 41
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->audiotype:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->audiotype:I

    .line 42
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->filter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->cuename:Ljava/lang/String;

    .line 43
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->index:I

    .line 44
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->quality:I

    .line 45
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->saformat:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 46
    iget v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->isMmqEncoding:I

    .line 47
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIILjava/lang/String;IIILjava/lang/String;IIIILjava/lang/String;)V
    .locals 3

    move-object v0, p0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    .line 3
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->name:Ljava/lang/String;

    move v1, p2

    .line 4
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    move v1, p3

    .line 5
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    move-wide v1, p4

    .line 6
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    move-object v1, p6

    .line 7
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    move-object v1, p7

    .line 8
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    move-object v1, p8

    .line 9
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    move-object v1, p9

    .line 10
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    move-wide v1, p10

    .line 11
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    move-wide v1, p12

    .line 12
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    move/from16 v1, p14

    .line 13
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    move/from16 v1, p15

    .line 14
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    move-object/from16 v1, p16

    .line 15
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    move/from16 v1, p17

    .line 16
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->trackno:I

    move/from16 v1, p18

    .line 17
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    move/from16 v1, p19

    .line 18
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->audiotype:I

    move-object/from16 v1, p20

    .line 19
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->cuename:Ljava/lang/String;

    move/from16 v1, p21

    .line 20
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->index:I

    move/from16 v1, p22

    .line 21
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->quality:I

    move/from16 v1, p23

    .line 22
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    move/from16 v1, p24

    .line 23
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->isMmqEncoding:I

    move-object/from16 v1, p25

    .line 24
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    return-void
.end method

.method private filter(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow_media_name:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_1
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_2
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->db_style_name:I

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    return-object v1

    .line 53
    :cond_3
    sget v2, Lcom/auraudio/music/smartplayer/R$string;->db_year_name:I

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_4
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_5
    return-object p1
.end method


# virtual methods
.method public setPlayCount(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->playCount:I

    .line 2
    .line 3
    return-void
.end method
