.class public Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "DownloadWaitList"
.end annotation


# static fields
.field public static final JSON_ALBUM:Ljava/lang/String; = "album"

.field public static final JSON_ALBUM_ID:Ljava/lang/String; = "id"

.field public static final JSON_ALBUM_NAME:Ljava/lang/String; = "name"

.field public static final JSON_ALBUM_PLAYURL:Ljava/lang/String; = "playurl"

.field public static final JSON_ARTIST:Ljava/lang/String; = "artist"

.field public static final RESULT_ALBUMNAME:Ljava/lang/String; = "albumname"

.field public static final STATUS_DOWNLOADING:I = 0x1

.field public static final STATUS_FAILED:I = 0x3

.field public static final STATUS_WAIT:I = 0x2


# instance fields
.field public albumName:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "albumName"
    .end annotation
.end field

.field public artists:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "artists"
    .end annotation
.end field

.field public audioId:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "audioId"
    .end annotation
.end field

.field public currentDownloadSize:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "currentDownloadSize"
    .end annotation
.end field

.field public diskNum:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "diskNum"
    .end annotation
.end field

.field public downId:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "downId"
    .end annotation
.end field

.field public downloadPath:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "downloadPath"
    .end annotation
.end field

.field public downloadStatus:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "downloadStatus"
    .end annotation
.end field

.field public failedResult:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "failedResult"
    .end annotation
.end field

.field public handlePath:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "handlePath"
        unique = true
    .end annotation
.end field

.field public isNeedPrice:Z
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "isNeedPrice"
    .end annotation
.end field

.field private final mFormat:Ljava/text/DecimalFormat;

.field public musicName:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "musicName"
    .end annotation
.end field

.field private final oneGB:D

.field private final oneKB:D

.field private final oneMB:D

.field public playUrl:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "playUrl"
    .end annotation
.end field

.field public progress:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "progress"
    .end annotation
.end field

.field public realDownloadPath:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "realDownloadPath"
    .end annotation
.end field

.field private final showGB:I

.field private final showKB:I

.field private final showMB:I

.field public startTime:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "startTime"
    .end annotation
.end field

.field public status:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "status"
    .end annotation
.end field

.field public totalDownloadSize:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "totalDownloadSize"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 89
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v0, 0x0

    .line 90
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    const-wide/16 v1, 0x0

    .line 91
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 92
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    const-wide/16 v3, -0x1

    .line 93
    iput-wide v3, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    const/4 v5, -0x1

    .line 94
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->progress:I

    .line 95
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadStatus:I

    .line 96
    iput-wide v3, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->startTime:J

    .line 97
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->failedResult:I

    .line 98
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 99
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->currentDownloadSize:J

    .line 100
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->totalDownloadSize:J

    .line 101
    new-instance v0, Ljava/text/DecimalFormat;

    const-string v1, "#0.0"

    invoke-direct {v0, v1}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->mFormat:Ljava/text/DecimalFormat;

    const/16 v0, 0x64

    .line 102
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showKB:I

    const v0, 0x19000

    .line 103
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showMB:I

    const/high16 v0, 0x6400000

    .line 104
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showGB:I

    const-wide/high16 v0, 0x4090000000000000L    # 1024.0

    .line 105
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneKB:D

    const-wide/high16 v0, 0x4130000000000000L    # 1048576.0

    .line 106
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneMB:D

    const-wide/high16 v0, 0x41d0000000000000L    # 1.073741824E9

    .line 107
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneGB:D

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lorg/json/JSONObject;IIZ)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 30
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v0, 0x0

    .line 31
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    const-wide/16 v1, 0x0

    .line 32
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 33
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    const-wide/16 v3, -0x1

    .line 34
    iput-wide v3, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    const/4 v5, -0x1

    .line 35
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->progress:I

    .line 36
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadStatus:I

    .line 37
    iput-wide v3, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->startTime:J

    .line 38
    iput v5, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->failedResult:I

    .line 39
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 40
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->currentDownloadSize:J

    .line 41
    iput-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->totalDownloadSize:J

    .line 42
    new-instance v0, Ljava/text/DecimalFormat;

    const-string v1, "#0.0"

    invoke-direct {v0, v1}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->mFormat:Ljava/text/DecimalFormat;

    const/16 v0, 0x64

    .line 43
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showKB:I

    const v0, 0x19000

    .line 44
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showMB:I

    const/high16 v0, 0x6400000

    .line 45
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showGB:I

    const-wide/high16 v0, 0x4090000000000000L    # 1024.0

    .line 46
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneKB:D

    const-wide/high16 v0, 0x4130000000000000L    # 1048576.0

    .line 47
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneMB:D

    const-wide/high16 v0, 0x41d0000000000000L    # 1.073741824E9

    .line 48
    iput-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneGB:D

    .line 49
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getHandleMessageForMusicInfo(Landroid/content/Context;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    .line 50
    const-string p1, "name"

    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->musicName:Ljava/lang/String;

    .line 51
    const-string p1, "playurl"

    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    .line 52
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 53
    const-string p1, "downloadUrl"

    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    .line 54
    :cond_0
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getArtsitName(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->artists:Ljava/lang/String;

    .line 55
    const-string p1, "albumname"

    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->albumName:Ljava/lang/String;

    .line 56
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    .line 57
    const-string p1, "id"

    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 58
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    .line 59
    iput-boolean p5, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIZLjava/lang/String;)V
    .locals 7

    move-object v0, p0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v1, 0x0

    .line 2
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    const-wide/16 v2, 0x0

    .line 3
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 4
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    const-wide/16 v4, -0x1

    .line 5
    iput-wide v4, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    const/4 v6, -0x1

    .line 6
    iput v6, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->progress:I

    .line 7
    iput v6, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadStatus:I

    .line 8
    iput-wide v4, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->startTime:J

    .line 9
    iput v6, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->failedResult:I

    .line 10
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 11
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->currentDownloadSize:J

    .line 12
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->totalDownloadSize:J

    .line 13
    new-instance v1, Ljava/text/DecimalFormat;

    const-string v2, "#0.0"

    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->mFormat:Ljava/text/DecimalFormat;

    const/16 v1, 0x64

    .line 14
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showKB:I

    const v1, 0x19000

    .line 15
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showMB:I

    const/high16 v1, 0x6400000

    .line 16
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showGB:I

    const-wide/high16 v1, 0x4090000000000000L    # 1024.0

    .line 17
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneKB:D

    const-wide/high16 v1, 0x4130000000000000L    # 1048576.0

    .line 18
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneMB:D

    const-wide/high16 v1, 0x41d0000000000000L    # 1.073741824E9

    .line 19
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneGB:D

    move-object v1, p1

    .line 20
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    move-object v1, p2

    .line 21
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->musicName:Ljava/lang/String;

    move-object v1, p3

    .line 22
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    move-object v1, p4

    .line 23
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->artists:Ljava/lang/String;

    move-object v1, p5

    .line 24
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->albumName:Ljava/lang/String;

    move v1, p6

    .line 25
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    move-wide v1, p7

    .line 26
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    move/from16 v1, p9

    .line 27
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    move/from16 v1, p10

    .line 28
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    move-object/from16 v1, p11

    .line 29
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIZLjava/lang/String;Ljava/lang/String;)V
    .locals 7

    move-object v0, p0

    .line 60
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    const/4 v1, 0x0

    .line 61
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    const-wide/16 v2, 0x0

    .line 62
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    .line 63
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    const-wide/16 v4, -0x1

    .line 64
    iput-wide v4, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    const/4 v6, -0x1

    .line 65
    iput v6, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->progress:I

    .line 66
    iput v6, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadStatus:I

    .line 67
    iput-wide v4, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->startTime:J

    .line 68
    iput v6, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->failedResult:I

    .line 69
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    .line 70
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->currentDownloadSize:J

    .line 71
    iput-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->totalDownloadSize:J

    .line 72
    new-instance v1, Ljava/text/DecimalFormat;

    const-string v2, "#0.0"

    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->mFormat:Ljava/text/DecimalFormat;

    const/16 v1, 0x64

    .line 73
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showKB:I

    const v1, 0x19000

    .line 74
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showMB:I

    const/high16 v1, 0x6400000

    .line 75
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->showGB:I

    const-wide/high16 v1, 0x4090000000000000L    # 1024.0

    .line 76
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneKB:D

    const-wide/high16 v1, 0x4130000000000000L    # 1048576.0

    .line 77
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneMB:D

    const-wide/high16 v1, 0x41d0000000000000L    # 1.073741824E9

    .line 78
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->oneGB:D

    move-object v1, p1

    .line 79
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->handlePath:Ljava/lang/String;

    move-object v1, p2

    .line 80
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->musicName:Ljava/lang/String;

    move-object v1, p3

    .line 81
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->playUrl:Ljava/lang/String;

    move-object v1, p4

    .line 82
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->artists:Ljava/lang/String;

    move-object v1, p5

    .line 83
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->albumName:Ljava/lang/String;

    move v1, p6

    .line 84
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->diskNum:I

    move-wide v1, p7

    .line 85
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->audioId:J

    move/from16 v1, p9

    .line 86
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    move/from16 v1, p10

    .line 87
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->isNeedPrice:Z

    move-object/from16 v1, p11

    .line 88
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadPath:Ljava/lang/String;

    return-void
.end method

.method public static Update(JIJJIJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 2

    .line 3
    new-instance v0, Lcom/activeandroid/query/Update;

    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 4
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    invoke-static {p5, p6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p4

    invoke-static {p7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p5

    invoke-static {p8, p9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p6

    const/4 p7, 0x5

    new-array p7, p7, [Ljava/lang/Object;

    const/4 p8, 0x0

    aput-object p2, p7, p8

    const/4 p2, 0x1

    aput-object p3, p7, p2

    const/4 p3, 0x2

    aput-object p4, p7, p3

    const/4 p3, 0x3

    aput-object p5, p7, p3

    const/4 p3, 0x4

    aput-object p6, p7, p3

    .line 5
    const-string p3, "progress=?, currentDownloadSize=?, totalDownloadSize=?, downloadStatus=?, startTime=?"

    invoke-virtual {v0, p3, p7}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    move-result-object p3

    .line 6
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p4

    new-array p2, p2, [Ljava/lang/Object;

    aput-object p4, p2, p8

    const-string p4, "downId=?"

    invoke-virtual {p3, p4, p2}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    move-result-object p2

    invoke-virtual {p2}, Lcom/activeandroid/query/Set;->execute()V

    .line 7
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    move-result-object p0

    return-object p0
.end method

.method public static Update(Ljava/lang/String;IJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Update;

    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    const/4 p3, 0x2

    new-array p3, p3, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, p3, v1

    const/4 p1, 0x1

    aput-object p2, p3, p1

    const-string p2, "status=?, downId=?"

    invoke-virtual {v0, p2, p3}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    move-result-object p2

    const-string p3, "handlePath=?"

    new-array p1, p1, [Ljava/lang/Object;

    aput-object p0, p1, v1

    invoke-virtual {p2, p3, p1}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    move-result-object p1

    invoke-virtual {p1}, Lcom/activeandroid/query/Set;->execute()V

    .line 2
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    move-result-object p0

    return-object p0
.end method

.method public static UpdateForFailed(JIII)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 3

    .line 1
    new-instance v0, Lcom/activeandroid/query/Update;

    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    const/4 v1, 0x3

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object p2, v1, v2

    const/4 p2, 0x1

    aput-object p3, v1, p2

    const/4 p3, 0x2

    aput-object p4, v1, p3

    .line 3
    const-string p3, "downloadStatus=?, status=?, failedResult=?"

    invoke-virtual {v0, p3, v1}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    move-result-object p3

    .line 4
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p4

    new-array p2, p2, [Ljava/lang/Object;

    aput-object p4, p2, v2

    const-string p4, "downId=?"

    invoke-virtual {p3, p4, p2}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    move-result-object p2

    invoke-virtual {p2}, Lcom/activeandroid/query/Set;->execute()V

    .line 5
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    move-result-object p0

    return-object p0
.end method

.method public static UpdateForFailed(JII)V
    .locals 4

    .line 6
    new-instance v0, Lcom/activeandroid/query/Update;

    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    const/4 v1, 0x3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p2, v1, v3

    const/4 p2, 0x1

    aput-object v2, v1, p2

    const/4 v2, 0x2

    aput-object p3, v1, v2

    .line 8
    const-string p3, "downloadStatus=?, status=?, failedResult=?"

    invoke-virtual {v0, p3, v1}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    move-result-object p3

    .line 9
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    new-array p1, p2, [Ljava/lang/Object;

    aput-object p0, p1, v3

    const-string p0, "audioId=?"

    invoke-virtual {p3, p0, p1}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    move-result-object p0

    invoke-virtual {p0}, Lcom/activeandroid/query/Set;->execute()V

    return-void
.end method

.method public static deleted(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "handlePath=?"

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
    return-void
.end method

.method public static deletedForAudioId(J)V
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 p1, 0x1

    .line 17
    new-array p1, p1, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, p1, v1

    .line 21
    .line 22
    const-string p0, "audioId=?"

    .line 23
    .line 24
    invoke-virtual {v0, p0, p1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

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

.method public static deletedForDownloadpath(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "downloadPath=?"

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
    return-void
.end method

.method public static deletedForId(J)V
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Delete;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Delete;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Delete;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 p1, 0x1

    .line 17
    new-array p1, p1, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, p1, v1

    .line 21
    .line 22
    const-string p0, "downId=?"

    .line 23
    .line 24
    invoke-virtual {v0, p0, p1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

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

.method public static getAllDownloadingItem()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;",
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
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "status=\"1\""

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;)Lcom/activeandroid/query/From;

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

.method public static getAllFailedItem()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;",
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
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "status=\"3\""

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;)Lcom/activeandroid/query/From;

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

.method public static getAllItem()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;",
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
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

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

.method public static getAllWaitItem()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;",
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
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "status=\"2\""

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;)Lcom/activeandroid/query/From;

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

.method public static getArtsitName(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "artist"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "artistname"

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    return-object p0
.end method

.method public static getHandleMessageForMusicInfo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 13
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 14
    sget p2, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p2

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, ""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "/"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 16
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 17
    sget p3, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    invoke-virtual {p0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p3

    .line 18
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p3}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 19
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p3

    if-eqz p3, :cond_2

    .line 20
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 21
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getHandleMessageForMusicInfo(Landroid/content/Context;Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    const-string v0, "name"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getArtsitName(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v1

    .line 3
    const-string v2, "albumname"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 6
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "/"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 7
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 8
    sget p1, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    .line 9
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 10
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 11
    sget v0, Lcom/auraudio/music/smartplayer/R$string;->unknow:I

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 12
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getItemForAudioId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 p1, 0x1

    .line 17
    new-array p1, p1, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, p1, v1

    .line 21
    .line 22
    const-string p0, "audioId=?"

    .line 23
    .line 24
    invoke-virtual {v0, p0, p1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 33
    .line 34
    return-object p0
.end method

.method public static getItemForDownloadPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "downloadpath=?"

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
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 29
    .line 30
    return-object p0
.end method

.method public static getItemForId(J)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 p1, 0x1

    .line 17
    new-array p1, p1, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p0, p1, v1

    .line 21
    .line 22
    const-string p0, "downId=?"

    .line 23
    .line 24
    invoke-virtual {v0, p0, p1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 33
    .line 34
    return-object p0
.end method

.method public static getItemForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 4

    .line 1
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "handlePath=?"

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
    invoke-virtual {p0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 29
    .line 30
    return-object p0
.end method

.method private int2String(I)Ljava/lang/String;
    .locals 6

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    const/16 v0, 0x64

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p1, "B"

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const v0, 0x19000

    .line 26
    .line 27
    .line 28
    if-ge p1, v0, :cond_1

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->mFormat:Ljava/text/DecimalFormat;

    .line 36
    .line 37
    int-to-double v2, p1

    .line 38
    const-wide/high16 v4, 0x4090000000000000L    # 1024.0

    .line 39
    .line 40
    div-double/2addr v2, v4

    .line 41
    invoke-virtual {v1, v2, v3}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p1, "K"

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/high16 v0, 0x6400000

    .line 59
    .line 60
    if-ge p1, v0, :cond_2

    .line 61
    .line 62
    new-instance v0, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->mFormat:Ljava/text/DecimalFormat;

    .line 68
    .line 69
    int-to-double v2, p1

    .line 70
    const-wide/high16 v4, 0x4130000000000000L    # 1048576.0

    .line 71
    .line 72
    div-double/2addr v2, v4

    .line 73
    invoke-virtual {v1, v2, v3}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string p1, "M"

    .line 81
    .line 82
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->mFormat:Ljava/text/DecimalFormat;

    .line 96
    .line 97
    int-to-double v2, p1

    .line 98
    const-wide/high16 v4, 0x41d0000000000000L    # 1.073741824E9

    .line 99
    .line 100
    div-double/2addr v2, v4

    .line 101
    invoke-virtual {v1, v2, v3}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string p1, "G"

    .line 109
    .line 110
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    goto :goto_0

    .line 118
    :cond_3
    const-string p1, ""

    .line 119
    .line 120
    :goto_0
    return-object p1
.end method

.method public static replaceBadCharOfFileName(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "\\"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "/"

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, ":"

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "*"

    .line 22
    .line 23
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v0, "?"

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v0, "\""

    .line 34
    .line 35
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string v0, "<"

    .line 40
    .line 41
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    const-string v0, ">"

    .line 46
    .line 47
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-string v0, "\\|"

    .line 52
    .line 53
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public static updateDownloadPath(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 1
    new-instance v0, Lcom/activeandroid/query/Update;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "downloadPath=?"

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    new-array v3, v2, [Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    aput-object p1, v3, v4

    .line 15
    .line 16
    invoke-virtual {v0, v1, v3}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "handlePath=?"

    .line 21
    .line 22
    new-array v1, v2, [Ljava/lang/Object;

    .line 23
    .line 24
    aput-object p0, v1, v4

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Lcom/activeandroid/query/Set;->execute()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public static updateForDownloadPath(Ljava/lang/String;IJ)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;
    .locals 2

    .line 1
    new-instance v0, Lcom/activeandroid/query/Update;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/4 p3, 0x2

    .line 17
    new-array p3, p3, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    aput-object p1, p3, v1

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    aput-object p2, p3, p1

    .line 24
    .line 25
    const-string p2, "status=?, downId=?"

    .line 26
    .line 27
    invoke-virtual {v0, p2, p3}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const-string p3, "downloadPath=?"

    .line 32
    .line 33
    new-array p1, p1, [Ljava/lang/Object;

    .line 34
    .line 35
    aput-object p0, p1, v1

    .line 36
    .line 37
    invoke-virtual {p2, p3, p1}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lcom/activeandroid/query/Set;->execute()V

    .line 42
    .line 43
    .line 44
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->getItemForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static updateRealDownloadPath(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 1
    new-instance v0, Lcom/activeandroid/query/Update;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "realDownloadPath=?"

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    new-array v3, v2, [Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    aput-object p1, v3, v4

    .line 15
    .line 16
    invoke-virtual {v0, v1, v3}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "handlePath=?"

    .line 21
    .line 22
    new-array v1, v2, [Ljava/lang/Object;

    .line 23
    .line 24
    aput-object p0, v1, v4

    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Lcom/activeandroid/query/Set;->execute()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public static updateStatusForDownId(IIJ)V
    .locals 3

    .line 1
    new-instance v0, Lcom/activeandroid/query/Update;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/activeandroid/query/Update;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 v1, 0x2

    .line 17
    new-array v1, v1, [Ljava/lang/Object;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    aput-object p0, v1, v2

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    aput-object p1, v1, p0

    .line 24
    .line 25
    const-string p1, "status=?, downloadStatus=?"

    .line 26
    .line 27
    invoke-virtual {v0, p1, v1}, Lcom/activeandroid/query/Update;->set(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    new-array p0, p0, [Ljava/lang/Object;

    .line 36
    .line 37
    aput-object p2, p0, v2

    .line 38
    .line 39
    const-string p2, "downId=?"

    .line 40
    .line 41
    invoke-virtual {p1, p2, p0}, Lcom/activeandroid/query/Set;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/Set;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Lcom/activeandroid/query/Set;->execute()V

    .line 46
    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public getCurrentProgressString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->currentDownloadSize:J

    .line 2
    .line 3
    long-to-int v1, v0

    .line 4
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->int2String(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public getTotalSizeString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->totalDownloadSize:J

    .line 2
    .line 3
    long-to-int v1, v0

    .line 4
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->int2String(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "DownloadWaitList{status="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->status:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", downId="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downId:J

    .line 22
    .line 23
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", progress="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->progress:I

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v1, ", downloadStatus="

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->downloadStatus:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ", startTime="

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->startTime:J

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v1, ", failedResult="

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->failedResult:I

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v1, ", currentDownloadSize="

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->currentDownloadSize:J

    .line 72
    .line 73
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v1, ", totalDownloadSize="

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    iget-wide v1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadWaitList;->totalDownloadSize:J

    .line 82
    .line 83
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const/16 v1, 0x7d

    .line 87
    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    return-object v0
.end method
