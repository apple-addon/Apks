.class public Lcom/auraudio/music/smartplayer/meta/AudioItem;
.super Lcom/activeandroid/Model;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "AudioItem"
.end annotation


# static fields
.field public static final COL_ALBUM:Ljava/lang/String; = "Album"

.field public static final COL_ALBUMARTIST:Ljava/lang/String; = "AlbumArtist"

.field public static final COL_ARTIST:Ljava/lang/String; = "Artist"

.field public static final COL_ASCII_FILENAME:Ljava/lang/String; = "Ascii_FileName"

.field public static final COL_ASCII_NAME:Ljava/lang/String; = "Ascii_Name"

.field public static final COL_AUDIO_TYPE:Ljava/lang/String; = "audio_type"

.field public static final COL_BITRATE:Ljava/lang/String; = "BitRate"

.field public static final COL_CHANNEL:Ljava/lang/String; = "Channel"

.field public static final COL_CODEC:Ljava/lang/String; = "Codec"

.field public static final COL_COMMENT:Ljava/lang/String; = "Comment"

.field public static final COL_CREATE_TIME:Ljava/lang/String; = "Create_Time"

.field public static final COL_CUE_NAME:Ljava/lang/String; = "cue_name"

.field public static final COL_DISK_NO:Ljava/lang/String; = "disk_no"

.field public static final COL_FIST_PLAY_TIME:Ljava/lang/String; = "FirstPlayTime"

.field public static final COL_INDEX:Ljava/lang/String; = "audio_index"

.field public static final COL_ISMMQENCORDING:Ljava/lang/String; = "IsMmqEncoding"

.field public static final COL_LAST_MODIFIED:Ljava/lang/String; = "Last_Modified"

.field public static final COL_LAST_PLAY_TIME:Ljava/lang/String; = "LastPlayTime"

.field public static final COL_LENGHT:Ljava/lang/String; = "Length"

.field public static final COL_NAME:Ljava/lang/String; = "Name"

.field public static final COL_PATH:Ljava/lang/String; = "Path"

.field public static final COL_PLAY_COUNT:Ljava/lang/String; = "PlayCount"

.field public static final COL_QUALITY:Ljava/lang/String; = "Quality"

.field public static final COL_SAFORMAT:Ljava/lang/String; = "SaFormat"

.field public static final COL_SAMPLERATE:Ljava/lang/String; = "SampleRate"

.field public static final COL_SAMPLESIZE:Ljava/lang/String; = "SampleSize"

.field public static final COL_SIZE:Ljava/lang/String; = "Size"

.field public static final COL_SOURCE:Ljava/lang/String; = "Source"

.field public static final COL_START_LACATION:Ljava/lang/String; = "StartLocation"

.field public static final COL_STYLE:Ljava/lang/String; = "Style"

.field public static final COL_TRACK_NO:Ljava/lang/String; = "track_no"

.field public static final COL_USER_SCORE:Ljava/lang/String; = "UserScore"

.field public static final COL_YEAR:Ljava/lang/String; = "Year"

.field public static final DATA_COMMENT:I = 0x0

.field public static final DATA_CUE:I = 0x1

.field public static final DATA_ISO:I = 0x2

.field public static final TAG:Ljava/lang/String; = "AudioItem"

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public album:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Album"
    .end annotation
.end field

.field public albumArtist:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "AlbumArtist"
    .end annotation
.end field

.field public albumIdInMediaStore:I

.field public artist:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Artist"
    .end annotation
.end field

.field public asciifilename:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Ascii_FileName"
    .end annotation
.end field

.field public asciiname:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Ascii_Name"
    .end annotation
.end field

.field public audiotype:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "audio_type"
    .end annotation
.end field

.field public bitRate:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "BitRate"
    .end annotation
.end field

.field public channel:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Channel"
    .end annotation
.end field

.field public codec:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Codec"
    .end annotation
.end field

.field public comment:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Comment"
    .end annotation
.end field

.field public createTime:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Create_Time"
    .end annotation
.end field

.field public cuename:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "cue_name"
    .end annotation
.end field

.field public diskno:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "disk_no"
    .end annotation
.end field

.field public firstPlayTime:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "FirstPlayTime"
    .end annotation
.end field

.field public index:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "audio_index"
    .end annotation
.end field

.field public isMmqEncoding:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "IsMmqEncoding"
    .end annotation
.end field

.field public lastPlayTime:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "LastPlayTime"
    .end annotation
.end field

.field public lastmodified:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Last_Modified"
    .end annotation
.end field

.field public length:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Length"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Name"
    .end annotation
.end field

.field public path:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Path"
    .end annotation
.end field

.field public playCount:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "PlayCount"
    .end annotation
.end field

.field public quality:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Quality"
    .end annotation
.end field

.field public saformat:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "SaFormat"
    .end annotation
.end field

.field public sampleRate:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "SampleRate"
    .end annotation
.end field

.field public sampleSize:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "SampleSize"
    .end annotation
.end field

.field public size:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Size"
    .end annotation
.end field

.field public source:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Source"
    .end annotation
.end field

.field public startLocation:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "StartLocation"
    .end annotation
.end field

.field public style:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Style"
    .end annotation
.end field

.field public trackno:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "track_no"
    .end annotation
.end field

.field public userScore:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "UserScore"
    .end annotation
.end field

.field public year:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Year"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 25
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V
    .locals 3

    move-object v0, p0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    move-object v1, p1

    .line 2
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    move v1, p2

    .line 3
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    move v1, p3

    .line 4
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    move-wide v1, p4

    .line 5
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    move-object v1, p6

    .line 6
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    move-object v1, p7

    .line 7
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    move-object v1, p8

    .line 8
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    move-object v1, p9

    .line 9
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    move-wide v1, p10

    .line 10
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    move-wide v1, p12

    .line 11
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    move/from16 v1, p14

    .line 12
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    move/from16 v1, p15

    .line 13
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    move/from16 v1, p16

    .line 14
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    move-object/from16 v1, p17

    .line 15
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    move/from16 v1, p18

    .line 16
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    move/from16 v1, p19

    .line 17
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    move/from16 v1, p20

    .line 18
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    move/from16 v1, p21

    .line 19
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    move-object/from16 v1, p23

    .line 20
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->codec:Ljava/lang/String;

    move-object/from16 v1, p22

    .line 21
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    move/from16 v1, p24

    .line 22
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->saformat:I

    move/from16 v1, p25

    .line 23
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    move-object/from16 v1, p26

    .line 24
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    return-void
.end method

.method public static GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/AudioItem$10;->$SwitchMap$com$hiby$music$smartplayer$meta$DefaultDbName:[I

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    aget p1, v0, p1

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    if-eq p1, v0, :cond_3

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    if-eq p1, v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->db_album_artist_name:I

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->db_style_name:I

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    goto :goto_1

    .line 68
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 69
    :goto_1
    return-object p0
.end method

.method public static copy(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 11
    .line 12
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 13
    .line 14
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 15
    .line 16
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 17
    .line 18
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 19
    .line 20
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->size:J

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->album:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->artist:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->year:Ljava/lang/String;

    .line 37
    .line 38
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 39
    .line 40
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->bitRate:J

    .line 41
    .line 42
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 43
    .line 44
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 45
    .line 46
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 47
    .line 48
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 49
    .line 50
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 51
    .line 52
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 57
    .line 58
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 59
    .line 60
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->source:I

    .line 61
    .line 62
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 63
    .line 64
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->index:I

    .line 65
    .line 66
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 67
    .line 68
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->quality:I

    .line 69
    .line 70
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 71
    .line 72
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->trackno:I

    .line 73
    .line 74
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 75
    .line 76
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->diskno:I

    .line 77
    .line 78
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 79
    .line 80
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->cuename:Ljava/lang/String;

    .line 81
    .line 82
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->saformat:I

    .line 83
    .line 84
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->saformat:I

    .line 85
    .line 86
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    .line 87
    .line 88
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->isMmqEncoding:I

    .line 89
    .line 90
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    .line 91
    .line 92
    iput-object p0, v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->albumArtist:Ljava/lang/String;

    .line 93
    .line 94
    return-object v0
.end method

.method public static deleteAll()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {v1, v0}, LG6/e;->g(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static deleteAudioFromSource(I)V
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput-object p0, v0, v1

    .line 10
    .line 11
    const-string p0, "Source=?"

    .line 12
    .line 13
    invoke-static {p0, v0}, LG6/e;->g(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 30

    move-object/from16 v0, p0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 1
    :cond_0
    new-instance v28, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-object/from16 v1, v28

    iget-object v2, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    iget v3, v0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    iget v4, v0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    iget-wide v5, v0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    iget-object v7, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    iget-object v8, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    iget-object v9, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    iget-object v10, v0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    iget-wide v11, v0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    iget-wide v13, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    iget v15, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    move-object/from16 v29, v1

    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    move/from16 v16, v1

    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    move/from16 v17, v1

    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    move-object/from16 v18, v1

    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    move/from16 v20, v1

    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    move/from16 v21, v1

    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    move/from16 v22, v1

    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    move-object/from16 v23, v1

    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    move-object/from16 v24, v1

    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    move/from16 v25, v1

    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    move/from16 v26, v1

    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    move-object/from16 v27, v0

    const/16 v19, 0x0

    move-object/from16 v1, v29

    invoke-direct/range {v1 .. v27}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V

    return-object v28
.end method

.method public static from(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 55

    if-eqz p0, :cond_2

    .line 2
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    .line 4
    const-string v1, "."

    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    :cond_1
    move-object v2, v0

    .line 6
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-object v1, v0

    .line 7
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v18

    const/16 v26, 0x0

    const-string v27, ""

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const-string v7, ""

    const-string v8, ""

    const-string v9, ""

    const-string v10, ""

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-direct/range {v1 .. v27}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V

    return-object v0

    .line 8
    :cond_2
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-object/from16 v28, v0

    const/16 v53, 0x0

    const-string v54, ""

    const-string v29, ""

    const/16 v30, 0x0

    const/16 v31, 0x0

    const-wide/16 v32, 0x0

    const-string v34, ""

    const-string v35, ""

    const-string v36, ""

    const-string v37, ""

    const-wide/16 v38, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const-string v45, ""

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    invoke-direct/range {v28 .. v54}, Lcom/auraudio/music/smartplayer/meta/AudioItem;-><init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;IILjava/lang/String;)V

    return-object v0
.end method

.method public static getAlbumAudioList(Ljava/lang/String;LG6/e$l;)V
    .locals 7

    .line 1
    new-instance v6, LG6/h;

    .line 2
    .line 3
    const-string v4, "Album=? COLLATE NOCASE"

    .line 4
    .line 5
    filled-new-array {p0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, -0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    move-object v0, v6

    .line 13
    invoke-direct/range {v0 .. v5}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v6, p1}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static getAlbumByStyle(Ljava/lang/String;LG6/e$j;)V
    .locals 7

    .line 1
    new-instance v6, LG6/h;

    .line 2
    .line 3
    const-string v4, "Style=? COLLATE NOCASE"

    .line 4
    .line 5
    filled-new-array {p0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const-string v1, "Album"

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/AudioItem$6;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem$6;-><init>(LG6/e$j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v6, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static getAll(LG6/e$l;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static getAllAlbum(LG6/e$l;)V
    .locals 4

    .line 1
    new-instance v0, LG6/h;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "Album"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static getAllArtist(LG6/e$j;)V
    .locals 4

    .line 1
    new-instance v0, LG6/h;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "Artist"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/AudioItem$8;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/meta/AudioItem$8;-><init>(LG6/e$j;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static getAllArtistOrederby(Ljava/lang/String;LG6/e$j;)V
    .locals 3

    .line 1
    new-instance v0, LG6/h;

    .line 2
    .line 3
    const-string v1, "Artist"

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    invoke-direct {v0, v1, v2, p0}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/AudioItem$9;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem$9;-><init>(LG6/e$j;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static getAllOrdered(Ljava/lang/String;LG6/e$l;)V
    .locals 3

    .line 1
    new-instance v0, LG6/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, -0x1

    .line 5
    invoke-direct {v0, v1, v2, p0}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v0, p1}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static getAllStyle(LG6/e$j;)V
    .locals 4

    .line 1
    new-instance v0, LG6/h;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "Style"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/AudioItem$1;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/meta/AudioItem$1;-><init>(LG6/e$j;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public static getArtistAudioList(Ljava/lang/String;LG6/e$l;)V
    .locals 3

    .line 1
    new-instance v0, LG6/h;

    .line 2
    .line 3
    const-string v1, "Artist=? COLLATE NOCASE"

    .line 4
    .line 5
    filled-new-array {p0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v2, v2, v1, p0}, LG6/h;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v0, p1}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static getFirstAudioItems(LG6/e$l;)V
    .locals 4

    .line 1
    new-instance v0, LG6/h;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "count(*) as number"

    .line 6
    .line 7
    invoke-direct {v0, v3, v1, v2}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static getMMqStr()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [C

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/String;->valueOf([C)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    nop

    .line 13
    :array_0
    .array-data 2
        0x4ds
        0x71s
        0x61s
    .end array-data
.end method

.method public static getStyleByAlbum(Ljava/lang/String;LG6/e$j;)V
    .locals 7

    .line 1
    new-instance v6, LG6/h;

    .line 2
    .line 3
    const-string v4, "Album=? COLLATE NOCASE"

    .line 4
    .line 5
    filled-new-array {p0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const-string v1, "Style"

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/AudioItem$7;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem$7;-><init>(LG6/e$j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v6, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static getStyleByArtist(Ljava/lang/String;LG6/e$j;)V
    .locals 7

    .line 1
    new-instance v6, LG6/h;

    .line 2
    .line 3
    const-string v4, "Artist=? COLLATE NOCASE"

    .line 4
    .line 5
    filled-new-array {p0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const-string v1, "Style"

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/AudioItem$3;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem$3;-><init>(LG6/e$j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v6, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static getSum(Ljava/lang/String;)J
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SELECT COUNT(*) FROM "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {}, Lcom/activeandroid/Cache;->openDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    return-wide v0
.end method

.method public static getYearByAlbum(Ljava/lang/String;LG6/e$j;)V
    .locals 7

    .line 1
    new-instance v6, LG6/h;

    .line 2
    .line 3
    const-string v4, "Album=? COLLATE NOCASE"

    .line 4
    .line 5
    filled-new-array {p0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const-string v1, "Year"

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/AudioItem$4;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem$4;-><init>(LG6/e$j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v6, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static getYearByArtist(Ljava/lang/String;LG6/e$j;)V
    .locals 7

    .line 1
    new-instance v6, LG6/h;

    .line 2
    .line 3
    const-string v4, "Artist=? COLLATE NOCASE"

    .line 4
    .line 5
    filled-new-array {p0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const-string v1, "Year"

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/AudioItem$2;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem$2;-><init>(LG6/e$j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v6, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static getYearByStyle(Ljava/lang/String;LG6/e$j;)V
    .locals 7

    .line 1
    new-instance v6, LG6/h;

    .line 2
    .line 3
    const-string v4, "Style=? COLLATE NOCASE"

    .line 4
    .line 5
    filled-new-array {p0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    const-string v1, "Year"

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v0, v6

    .line 14
    invoke-direct/range {v0 .. v5}, LG6/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/auraudio/music/smartplayer/meta/AudioItem$5;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem$5;-><init>(LG6/e$j;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v6, p0}, LG6/e;->c(LG6/h;LG6/e$l;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public checkValid()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    if-nez v0, :cond_2

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const-string v2, "unknow"

    .line 21
    .line 22
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, " checkValid "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "Tag"

    .line 38
    .line 39
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 40
    .line 41
    .line 42
    :cond_2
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
    if-eqz p1, :cond_7

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    return v1

    .line 30
    :cond_2
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_3

    .line 37
    .line 38
    return v1

    .line 39
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 40
    .line 41
    if-nez v2, :cond_4

    .line 42
    .line 43
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v2, :cond_5

    .line 46
    .line 47
    return v1

    .line 48
    :cond_4
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_5

    .line 55
    .line 56
    return v1

    .line 57
    :cond_5
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 58
    .line 59
    iget p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 60
    .line 61
    if-eq v2, p1, :cond_6

    .line 62
    .line 63
    return v1

    .line 64
    :cond_6
    return v0

    .line 65
    :cond_7
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    const/16 v1, 0x1f

    .line 12
    .line 13
    add-int/2addr v1, v0

    .line 14
    return v1
.end method

.method public save()Ljava/lang/Long;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->checkValid()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-super {p0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method
