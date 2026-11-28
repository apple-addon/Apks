.class public Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "AlbumAudioInfo"
.end annotation


# static fields
.field public static final COL_ALBUMID:Ljava/lang/String; = "albumid"

.field public static final COL_ALBUMIMG:Ljava/lang/String; = "albumimg"

.field public static final COL_ALBUMNAME:Ljava/lang/String; = "albumname"

.field public static final COL_ARTIST:Ljava/lang/String; = "artist"

.field public static final COL_ARTISTID:Ljava/lang/String; = "artistid"

.field public static final COL_DURATION:Ljava/lang/String; = "duration"

.field public static final COL_ID:Ljava/lang/String; = "id"

.field public static final COL_ISFLAC:Ljava/lang/String; = "isFlac"

.field public static final COL_KWID:Ljava/lang/String; = "kwid"

.field public static final COL_NAME:Ljava/lang/String; = "name"

.field public static final COL_PLAYURL:Ljava/lang/String; = "playurl"

.field public static final COL_PRICE:Ljava/lang/String; = "price"

.field public static final COL_PRODUCTID:Ljava/lang/String; = "productid"

.field public static final COL_SAMPLEBITS:Ljava/lang/String; = "sampleBits"

.field public static final COL_STATE:Ljava/lang/String; = "state"

.field public static final COL_TAFID:Ljava/lang/String; = "tafid"

.field public static final COL_TESTURL:Ljava/lang/String; = "testurl"

.field public static final COL_TOTALTIME:Ljava/lang/String; = "totaltime"

.field public static final COL_TRACKNO:Ljava/lang/String; = "trackno"


# instance fields
.field public albumid:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "albumid"
    .end annotation
.end field

.field public albumimg:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "albumimg"
    .end annotation
.end field

.field public albumname:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "albumname"
    .end annotation
.end field

.field public artist:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "artist"
    .end annotation
.end field

.field public artistid:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "artistid"
    .end annotation
.end field

.field private duration:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "duration"
    .end annotation
.end field

.field public id:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "id"
    .end annotation
.end field

.field public isFlac:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "isFlac"
    .end annotation
.end field

.field public kwid:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "kwid"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "name"
    .end annotation
.end field

.field public playurl:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "playurl"
    .end annotation
.end field

.field public price:D
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "price"
    .end annotation
.end field

.field public productid:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "productid"
    .end annotation
.end field

.field private sampleBits:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "sampleBits"
    .end annotation
.end field

.field public state:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "state"
    .end annotation
.end field

.field public tafid:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "tafid"
    .end annotation
.end field

.field public testurl:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "testurl"
    .end annotation
.end field

.field public totaltime:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "totaltime"
    .end annotation
.end field

.field public trackno:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "trackno"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 21
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const-wide/16 v0, 0x0

    .line 22
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->duration:J

    const/4 v0, 0x0

    .line 23
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->sampleBits:I

    return-void
.end method

.method public constructor <init>(JLjava/lang/String;IJJIDILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;IJI)V
    .locals 3

    move-object v0, p0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    move-wide v1, p1

    .line 2
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->id:J

    move-object v1, p3

    .line 3
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->name:Ljava/lang/String;

    move v1, p4

    .line 4
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->kwid:I

    move-wide v1, p5

    .line 5
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->albumid:J

    move-wide v1, p7

    .line 6
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->artistid:J

    move v1, p9

    .line 7
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->trackno:I

    move-wide v1, p10

    .line 8
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->price:D

    move v1, p12

    .line 9
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->state:I

    move-object/from16 v1, p13

    .line 10
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->artist:Ljava/lang/String;

    move-object/from16 v1, p14

    .line 11
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->playurl:Ljava/lang/String;

    move-object/from16 v1, p15

    .line 12
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->testurl:Ljava/lang/String;

    move-object/from16 v1, p16

    .line 13
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->totaltime:Ljava/lang/String;

    move-object/from16 v1, p17

    .line 14
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->albumimg:Ljava/lang/String;

    move-wide/from16 v1, p18

    .line 15
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->productid:J

    move-wide/from16 v1, p20

    .line 16
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->tafid:J

    move-object/from16 v1, p22

    .line 17
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->albumname:Ljava/lang/String;

    move/from16 v1, p23

    .line 18
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->isFlac:I

    move-wide/from16 v1, p24

    .line 19
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->duration:J

    move/from16 v1, p26

    .line 20
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->sampleBits:I

    return-void
.end method

.method public static getAlbumAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;)Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v28, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;

    .line 4
    .line 5
    move-object/from16 v1, v28

    .line 6
    .line 7
    iget-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 8
    .line 9
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->name:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->kwid:I

    .line 12
    .line 13
    iget-wide v6, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumid:J

    .line 14
    .line 15
    iget-wide v8, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->artistid:J

    .line 16
    .line 17
    iget v10, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->trackno:I

    .line 18
    .line 19
    iget-wide v11, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->price:D

    .line 20
    .line 21
    iget v13, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->state:I

    .line 22
    .line 23
    iget-object v14, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->artist:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v15, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->playurl:Ljava/lang/String;

    .line 26
    .line 27
    move-object/from16 v29, v1

    .line 28
    .line 29
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->testurl:Ljava/lang/String;

    .line 30
    .line 31
    move-object/from16 v16, v1

    .line 32
    .line 33
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->totaltime:Ljava/lang/String;

    .line 34
    .line 35
    move-object/from16 v17, v1

    .line 36
    .line 37
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumimg:Ljava/lang/String;

    .line 38
    .line 39
    move-object/from16 v18, v1

    .line 40
    .line 41
    move-wide/from16 v30, v2

    .line 42
    .line 43
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->productid:J

    .line 44
    .line 45
    move-wide/from16 v19, v1

    .line 46
    .line 47
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->tafid:J

    .line 48
    .line 49
    move-wide/from16 v21, v1

    .line 50
    .line 51
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumname:Ljava/lang/String;

    .line 52
    .line 53
    move-object/from16 v23, v1

    .line 54
    .line 55
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->isFlac:I

    .line 56
    .line 57
    move/from16 v24, v1

    .line 58
    .line 59
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->duration:J

    .line 60
    .line 61
    move-wide/from16 v25, v1

    .line 62
    .line 63
    invoke-virtual/range {p0 .. p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 64
    .line 65
    .line 66
    move-result v27

    .line 67
    move-object/from16 v1, v29

    .line 68
    .line 69
    move-wide/from16 v2, v30

    .line 70
    .line 71
    invoke-direct/range {v1 .. v27}, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;-><init>(JLjava/lang/String;IJJIDILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;IJI)V

    .line 72
    .line 73
    .line 74
    return-object v28
.end method


# virtual methods
.method public ToDingFingAlbumAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v26, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 4
    .line 5
    move-object/from16 v1, v26

    .line 6
    .line 7
    iget-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->id:J

    .line 8
    .line 9
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->name:Ljava/lang/String;

    .line 10
    .line 11
    iget v5, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->kwid:I

    .line 12
    .line 13
    iget-wide v6, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->albumid:J

    .line 14
    .line 15
    iget-wide v8, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->artistid:J

    .line 16
    .line 17
    iget v10, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->trackno:I

    .line 18
    .line 19
    iget-wide v11, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->price:D

    .line 20
    .line 21
    iget v13, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->state:I

    .line 22
    .line 23
    iget-object v14, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->artist:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v15, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->playurl:Ljava/lang/String;

    .line 26
    .line 27
    move-object/from16 v27, v1

    .line 28
    .line 29
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->testurl:Ljava/lang/String;

    .line 30
    .line 31
    move-object/from16 v16, v1

    .line 32
    .line 33
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->totaltime:Ljava/lang/String;

    .line 34
    .line 35
    move-object/from16 v17, v1

    .line 36
    .line 37
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->albumimg:Ljava/lang/String;

    .line 38
    .line 39
    move-object/from16 v18, v1

    .line 40
    .line 41
    move-wide/from16 v28, v2

    .line 42
    .line 43
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->productid:J

    .line 44
    .line 45
    move-wide/from16 v19, v1

    .line 46
    .line 47
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->tafid:J

    .line 48
    .line 49
    move-wide/from16 v21, v1

    .line 50
    .line 51
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->albumname:Ljava/lang/String;

    .line 52
    .line 53
    move-object/from16 v23, v1

    .line 54
    .line 55
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->isFlac:I

    .line 56
    .line 57
    move/from16 v24, v1

    .line 58
    .line 59
    iget v1, v0, Lcom/auraudio/music/smartplayer/meta/AlbumAudioInfo;->sampleBits:I

    .line 60
    .line 61
    move/from16 v25, v1

    .line 62
    .line 63
    move-object/from16 v1, v27

    .line 64
    .line 65
    move-wide/from16 v2, v28

    .line 66
    .line 67
    invoke-direct/range {v1 .. v25}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(JLjava/lang/String;IJJIDILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;II)V

    .line 68
    .line 69
    .line 70
    return-object v26
.end method
