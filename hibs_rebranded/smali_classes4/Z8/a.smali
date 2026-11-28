.class public LZ8/a;
.super Lcom/activeandroid/Model;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final C1:Ljava/lang/String; = "LastPlayTime"

.field public static final C2:Ljava/lang/String; = "Create_Time"

.field public static final I1:Ljava/lang/String; = "Quality"

.field public static final I2:Ljava/lang/String; = "Codec"

.field public static final K:Ljava/lang/String; = "AudioItem"

.field public static final L:Ljava/lang/String; = "Name"

.field public static final M:Ljava/lang/String; = "Length"

.field public static final O:Ljava/lang/String; = "StartLocation"

.field public static final Q:Ljava/lang/String; = "Size"

.field public static final T:Ljava/lang/String; = "Comment"

.field public static final T1:Ljava/lang/String; = "UserScore"

.field public static final V1:Ljava/lang/String; = "audio_index"

.field public static final V2:I = 0x1

.field public static final X:Ljava/lang/String; = "Album"

.field public static final Y:Ljava/lang/String; = "Artist"

.field public static final Z:Ljava/lang/String; = "Style"

.field public static final b1:Ljava/lang/String; = "BitRate"

.field public static final b2:Ljava/lang/String; = "track_no"

.field public static final g1:Ljava/lang/String; = "SampleRate"

.field public static final g2:Ljava/lang/String; = "disk_no"

.field public static final h1:Ljava/lang/String; = "SampleSize"

.field public static final h2:Ljava/lang/String; = "audio_type"

.field public static final h3:I = 0x2

.field public static final k0:Ljava/lang/String; = "Year"

.field public static final k1:Ljava/lang/String; = "Channel"

.field public static final p1:Ljava/lang/String; = "Path"

.field public static final p2:Ljava/lang/String; = "cue_name"

.field public static final q1:Ljava/lang/String; = "Source"

.field public static final q2:Ljava/lang/String; = "Ascii_Name"

.field public static final q3:I = 0x0

.field private static final serialVersionUID:J = 0x1L

.field public static final x1:Ljava/lang/String; = "PlayCount"

.field public static final x2:Ljava/lang/String; = "Ascii_FileName"

.field public static final y1:Ljava/lang/String; = "FirstPlayTime"

.field public static final y2:Ljava/lang/String; = "Last_Modified"


# instance fields
.field public C:I

.field public D:I

.field public E:Ljava/lang/String;

.field public H:I

.field public I:I

.field public a:Ljava/lang/String;

.field public b:I

.field public c:I

.field public d:J

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:J

.field public k:J

.field public l:I

.field public m:I

.field public n:Ljava/lang/String;

.field public o:I

.field public p:I

.field public q:I

.field public r:I

.field public s:Ljava/lang/String;

.field public t:J

.field public u:J

.field public v:J

.field public w:J

.field public x:I

.field public y:J

.field public z:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 23
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    move-object v0, p0

    .line 2
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    move-object v1, p1

    .line 3
    iput-object v1, v0, LZ8/a;->a:Ljava/lang/String;

    move v1, p2

    .line 4
    iput v1, v0, LZ8/a;->b:I

    move v1, p3

    .line 5
    iput v1, v0, LZ8/a;->c:I

    move-wide v1, p4

    .line 6
    iput-wide v1, v0, LZ8/a;->d:J

    move-object v1, p6

    .line 7
    iput-object v1, v0, LZ8/a;->f:Ljava/lang/String;

    move-object v1, p7

    .line 8
    iput-object v1, v0, LZ8/a;->g:Ljava/lang/String;

    move-object v1, p8

    .line 9
    iput-object v1, v0, LZ8/a;->h:Ljava/lang/String;

    move-object v1, p9

    .line 10
    iput-object v1, v0, LZ8/a;->i:Ljava/lang/String;

    move-wide v1, p10

    .line 11
    iput-wide v1, v0, LZ8/a;->j:J

    move-wide v1, p12

    .line 12
    iput-wide v1, v0, LZ8/a;->k:J

    move/from16 v1, p14

    .line 13
    iput v1, v0, LZ8/a;->l:I

    move/from16 v1, p15

    .line 14
    iput v1, v0, LZ8/a;->m:I

    move/from16 v1, p16

    .line 15
    iput v1, v0, LZ8/a;->C:I

    move-object/from16 v1, p17

    .line 16
    iput-object v1, v0, LZ8/a;->n:Ljava/lang/String;

    move/from16 v1, p18

    .line 17
    iput v1, v0, LZ8/a;->o:I

    move/from16 v1, p19

    .line 18
    iput v1, v0, LZ8/a;->I:I

    move/from16 v1, p20

    .line 19
    iput v1, v0, LZ8/a;->p:I

    move/from16 v1, p21

    .line 20
    iput v1, v0, LZ8/a;->q:I

    move-object/from16 v1, p23

    .line 21
    iput-object v1, v0, LZ8/a;->E:Ljava/lang/String;

    move-object/from16 v1, p22

    .line 22
    iput-object v1, v0, LZ8/a;->s:Ljava/lang/String;

    return-void
.end method

.method public static GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_3

    .line 2
    .line 3
    sget-object v0, LZ8/a$a;->a:[I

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
    if-eq p1, v0, :cond_2

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->db_album_name:I

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->db_artist_name:I

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->db_style_name:I

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 55
    :goto_1
    return-object p0
.end method

.method public static a(LZ8/a;)LZ8/a;
    .locals 3

    .line 1
    new-instance v0, LZ8/a;

    .line 2
    .line 3
    invoke-direct {v0}, LZ8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LZ8/a;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v1, v0, LZ8/a;->a:Ljava/lang/String;

    .line 9
    .line 10
    iget v1, p0, LZ8/a;->b:I

    .line 11
    .line 12
    iput v1, v0, LZ8/a;->b:I

    .line 13
    .line 14
    iget v1, p0, LZ8/a;->c:I

    .line 15
    .line 16
    iput v1, v0, LZ8/a;->c:I

    .line 17
    .line 18
    iget-wide v1, p0, LZ8/a;->d:J

    .line 19
    .line 20
    iput-wide v1, v0, LZ8/a;->d:J

    .line 21
    .line 22
    iget-object v1, p0, LZ8/a;->f:Ljava/lang/String;

    .line 23
    .line 24
    iput-object v1, v0, LZ8/a;->f:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, p0, LZ8/a;->g:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, v0, LZ8/a;->g:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v1, p0, LZ8/a;->h:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v1, v0, LZ8/a;->h:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p0, LZ8/a;->i:Ljava/lang/String;

    .line 35
    .line 36
    iput-object v1, v0, LZ8/a;->i:Ljava/lang/String;

    .line 37
    .line 38
    iget-wide v1, p0, LZ8/a;->j:J

    .line 39
    .line 40
    iput-wide v1, v0, LZ8/a;->j:J

    .line 41
    .line 42
    iget-wide v1, p0, LZ8/a;->k:J

    .line 43
    .line 44
    iput-wide v1, v0, LZ8/a;->k:J

    .line 45
    .line 46
    iget v1, p0, LZ8/a;->l:I

    .line 47
    .line 48
    iput v1, v0, LZ8/a;->l:I

    .line 49
    .line 50
    iget v1, p0, LZ8/a;->m:I

    .line 51
    .line 52
    iput v1, v0, LZ8/a;->m:I

    .line 53
    .line 54
    iget-object v1, p0, LZ8/a;->n:Ljava/lang/String;

    .line 55
    .line 56
    iput-object v1, v0, LZ8/a;->n:Ljava/lang/String;

    .line 57
    .line 58
    iget v1, p0, LZ8/a;->o:I

    .line 59
    .line 60
    iput v1, v0, LZ8/a;->o:I

    .line 61
    .line 62
    iget v1, p0, LZ8/a;->I:I

    .line 63
    .line 64
    iput v1, v0, LZ8/a;->I:I

    .line 65
    .line 66
    iget v1, p0, LZ8/a;->C:I

    .line 67
    .line 68
    iput v1, v0, LZ8/a;->C:I

    .line 69
    .line 70
    iget v1, p0, LZ8/a;->p:I

    .line 71
    .line 72
    iput v1, v0, LZ8/a;->p:I

    .line 73
    .line 74
    iget v1, p0, LZ8/a;->q:I

    .line 75
    .line 76
    iput v1, v0, LZ8/a;->q:I

    .line 77
    .line 78
    iget-object p0, p0, LZ8/a;->s:Ljava/lang/String;

    .line 79
    .line 80
    iput-object p0, v0, LZ8/a;->s:Ljava/lang/String;

    .line 81
    .line 82
    return-object v0
.end method

.method public static b(Lcom/hiby/music/sdk/MediaInfo;)LZ8/a;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    new-instance v25, LZ8/a;

    .line 8
    .line 9
    move-object/from16 v1, v25

    .line 10
    .line 11
    iget-object v2, v0, Lcom/hiby/music/sdk/MediaInfo;->name:Ljava/lang/String;

    .line 12
    .line 13
    iget v3, v0, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 14
    .line 15
    iget v4, v0, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 16
    .line 17
    iget-wide v5, v0, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 18
    .line 19
    iget-object v7, v0, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v8, v0, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v9, v0, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v10, v0, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 26
    .line 27
    iget-wide v11, v0, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 28
    .line 29
    iget-wide v13, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 30
    .line 31
    iget v15, v0, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 32
    .line 33
    move-object/from16 v26, v1

    .line 34
    .line 35
    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 36
    .line 37
    move/from16 v16, v1

    .line 38
    .line 39
    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 40
    .line 41
    move/from16 v17, v1

    .line 42
    .line 43
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 44
    .line 45
    move-object/from16 v18, v1

    .line 46
    .line 47
    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 48
    .line 49
    move/from16 v20, v1

    .line 50
    .line 51
    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->trackNo:I

    .line 52
    .line 53
    move/from16 v21, v1

    .line 54
    .line 55
    iget v1, v0, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 56
    .line 57
    move/from16 v22, v1

    .line 58
    .line 59
    iget-object v1, v0, Lcom/hiby/music/sdk/MediaInfo;->cuename:Ljava/lang/String;

    .line 60
    .line 61
    move-object/from16 v23, v1

    .line 62
    .line 63
    iget-object v0, v0, Lcom/hiby/music/sdk/MediaInfo;->codecInfo:Ljava/lang/String;

    .line 64
    .line 65
    move-object/from16 v24, v0

    .line 66
    .line 67
    const/16 v19, 0x0

    .line 68
    .line 69
    move-object/from16 v1, v26

    .line 70
    .line 71
    invoke-direct/range {v1 .. v24}, LZ8/a;-><init>(Ljava/lang/String;IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;IIIILjava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-object v25
.end method

.method public static c(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, LZ8/a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "Album=? COLLATE NOCASE"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p0, v2, v3

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static d()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, LZ8/a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public static deleteAll()V
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, LZ8/a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static deleteAudioFromSource(I)V
    .locals 3

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, LZ8/a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 v1, 0x1

    .line 17
    new-array v1, v1, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    aput-object p0, v1, v2

    .line 21
    .line 22
    const-string p0, "Source=?"

    .line 23
    .line 24
    invoke-virtual {v0, p0, v1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static e()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Album"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, LZ8/a;

    .line 46
    .line 47
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-object v0
.end method

.method public static f()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Artist"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, LZ8/a;

    .line 46
    .line 47
    iget-object v2, v2, LZ8/a;->g:Ljava/lang/String;

    .line 48
    .line 49
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    return-object v0
.end method

.method public static g(Ljava/lang/String;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Artist"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, p0}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, LZ8/a;

    .line 50
    .line 51
    iget-object v1, v1, LZ8/a;->g:Ljava/lang/String;

    .line 52
    .line 53
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    return-object v0
.end method

.method public static getAlbumByStyle(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Album"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "Style=? COLLATE NOCASE"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    new-array v3, v3, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    aput-object p0, v3, v4

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, LZ8/a;

    .line 58
    .line 59
    iget-object v1, v1, LZ8/a;->f:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-object v0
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

.method public static h(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, LZ8/a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p0}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static i()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Style"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, LZ8/a;

    .line 46
    .line 47
    iget-object v2, v2, LZ8/a;->h:Ljava/lang/String;

    .line 48
    .line 49
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    return-object v0
.end method

.method public static j(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, LZ8/a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "Artist=? COLLATE NOCASE"

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Ljava/lang/Object;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object p0, v2, v3

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static k()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LZ8/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    const-string v1, "count(*) as number"

    .line 4
    .line 5
    filled-new-array {v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-class v1, LZ8/a;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public static l(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Style"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "Album=? COLLATE NOCASE"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    new-array v3, v3, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    aput-object p0, v3, v4

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, LZ8/a;

    .line 58
    .line 59
    iget-object v1, v1, LZ8/a;->h:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-object v0
.end method

.method public static m(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Style"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "Artist=? COLLATE NOCASE"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    new-array v3, v3, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    aput-object p0, v3, v4

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, LZ8/a;

    .line 58
    .line 59
    iget-object v1, v1, LZ8/a;->h:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-object v0
.end method

.method public static n(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Year"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "Album=? COLLATE NOCASE"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    new-array v3, v3, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    aput-object p0, v3, v4

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, LZ8/a;

    .line 58
    .line 59
    iget-object v1, v1, LZ8/a;->i:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-object v0
.end method

.method public static o(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Year"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "Artist=? COLLATE NOCASE"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    new-array v3, v3, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    aput-object p0, v3, v4

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, LZ8/a;

    .line 58
    .line 59
    iget-object v1, v1, LZ8/a;->i:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-object v0
.end method

.method public static p(Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    const-string v2, "Year"

    .line 9
    .line 10
    filled-new-array {v2}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-direct {v1, v2}, Lcom/activeandroid/query/Select;-><init>([Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/activeandroid/query/Select;->distinct()Lcom/activeandroid/query/Select;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const-class v2, LZ8/a;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "Style=? COLLATE NOCASE"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    new-array v3, v3, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    aput-object p0, v3, v4

    .line 34
    .line 35
    invoke-virtual {v1, v2, v3}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, LZ8/a;

    .line 58
    .line 59
    iget-object v1, v1, LZ8/a;->i:Ljava/lang/String;

    .line 60
    .line 61
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return-object v0
.end method


# virtual methods
.method public checkValid()Z
    .locals 3

    .line 1
    iget v0, p0, LZ8/a;->b:I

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
    iget-object v2, p0, LZ8/a;->n:Ljava/lang/String;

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
    check-cast p1, LZ8/a;

    .line 20
    .line 21
    iget-object v2, p0, LZ8/a;->n:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    iget-object v2, p1, LZ8/a;->n:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v2, :cond_3

    .line 28
    .line 29
    return v1

    .line 30
    :cond_2
    iget-object v3, p1, LZ8/a;->n:Ljava/lang/String;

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
    iget-object v2, p0, LZ8/a;->a:Ljava/lang/String;

    .line 40
    .line 41
    if-nez v2, :cond_4

    .line 42
    .line 43
    iget-object v2, p1, LZ8/a;->a:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz v2, :cond_5

    .line 46
    .line 47
    return v1

    .line 48
    :cond_4
    iget-object v3, p1, LZ8/a;->a:Ljava/lang/String;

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
    iget v2, p0, LZ8/a;->b:I

    .line 58
    .line 59
    iget p1, p1, LZ8/a;->b:I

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
    iget-object v0, p0, LZ8/a;->n:Ljava/lang/String;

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
    invoke-virtual {p0}, LZ8/a;->checkValid()Z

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
