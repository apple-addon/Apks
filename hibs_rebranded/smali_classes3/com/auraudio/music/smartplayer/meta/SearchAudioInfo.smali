.class public Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "SearchAudioInfo"
.end annotation


# static fields
.field public static final COL_ALBUMID:Ljava/lang/String; = "albumid"

.field public static final COL_ALBUMIMG:Ljava/lang/String; = "albumimg"

.field public static final COL_ALBUMNAME:Ljava/lang/String; = "albumname"

.field public static final COL_ARTISTID:Ljava/lang/String; = "artistid"

.field public static final COL_ARTISTNAME:Ljava/lang/String; = "artistname"

.field public static final COL_CONTENTID:Ljava/lang/String; = "contentid"

.field public static final COL_IMGURL:Ljava/lang/String; = "imgurl"

.field public static final COL_KUWOID:Ljava/lang/String; = "kuwoid"

.field public static final COL_NAME:Ljava/lang/String; = "name"

.field public static final COL_STATE:Ljava/lang/String; = "state"

.field public static final COL_TYPE:Ljava/lang/String; = "type"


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

.field public artistid:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "artistid"
    .end annotation
.end field

.field public artistname:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "artistname"
    .end annotation
.end field

.field public contentid:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "contentid"
    .end annotation
.end field

.field public imgurl:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "imgurl"
    .end annotation
.end field

.field public kuwoid:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "kuwoid"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "name"
    .end annotation
.end field

.field public state:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "state"
    .end annotation
.end field

.field public type:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "type"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;)V
    .locals 3

    move-object v0, p0

    .line 2
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    move-object v1, p1

    .line 3
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->artistname:Ljava/lang/String;

    move-object v1, p2

    .line 4
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->albumimg:Ljava/lang/String;

    move-wide v1, p3

    .line 5
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->contentid:J

    move-wide v1, p5

    .line 6
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->kuwoid:J

    move-object v1, p7

    .line 7
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->name:Ljava/lang/String;

    move-object v1, p8

    .line 8
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->state:Ljava/lang/String;

    move-object v1, p9

    .line 9
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->albumname:Ljava/lang/String;

    move-wide v1, p10

    .line 10
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->artistid:J

    move-wide v1, p12

    .line 11
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->type:J

    move-wide/from16 v1, p14

    .line 12
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->albumid:J

    move-object/from16 v1, p16

    .line 13
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->imgurl:Ljava/lang/String;

    return-void
.end method

.method public static getSearchAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;)Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v18, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;

    .line 4
    .line 5
    move-object/from16 v1, v18

    .line 6
    .line 7
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->artistname:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->albumimg:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v4, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 12
    .line 13
    iget-wide v6, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->kuwoid:J

    .line 14
    .line 15
    iget-object v8, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->name:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v9, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->state:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v10, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->albumname:Ljava/lang/String;

    .line 20
    .line 21
    iget-wide v11, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->artistid:J

    .line 22
    .line 23
    iget-wide v13, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->type:J

    .line 24
    .line 25
    move-object/from16 v19, v1

    .line 26
    .line 27
    move-object/from16 v20, v2

    .line 28
    .line 29
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->albumid:J

    .line 30
    .line 31
    move-wide v15, v1

    .line 32
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->imgurl:Ljava/lang/String;

    .line 33
    .line 34
    move-object/from16 v17, v0

    .line 35
    .line 36
    move-object/from16 v1, v19

    .line 37
    .line 38
    move-object/from16 v2, v20

    .line 39
    .line 40
    invoke-direct/range {v1 .. v17}, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object v18
.end method


# virtual methods
.method public toDingFingSearchAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v18, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 4
    .line 5
    move-object/from16 v1, v18

    .line 6
    .line 7
    iget-object v8, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->artistname:Ljava/lang/String;

    .line 8
    .line 9
    move-object v2, v8

    .line 10
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->albumimg:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v4, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->contentid:J

    .line 13
    .line 14
    iget-wide v6, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->kuwoid:J

    .line 15
    .line 16
    iget-object v9, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->state:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v10, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->albumname:Ljava/lang/String;

    .line 19
    .line 20
    iget-wide v11, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->artistid:J

    .line 21
    .line 22
    iget-wide v13, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->type:J

    .line 23
    .line 24
    move-object/from16 v19, v1

    .line 25
    .line 26
    move-object/from16 v20, v2

    .line 27
    .line 28
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->albumid:J

    .line 29
    .line 30
    move-wide v15, v1

    .line 31
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/meta/SearchAudioInfo;->imgurl:Ljava/lang/String;

    .line 32
    .line 33
    move-object/from16 v17, v1

    .line 34
    .line 35
    move-object/from16 v1, v19

    .line 36
    .line 37
    move-object/from16 v2, v20

    .line 38
    .line 39
    invoke-direct/range {v1 .. v17}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object v18
.end method
