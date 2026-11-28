.class public Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;
.super Lcom/activeandroid/Model;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "nativedb_audiostatistical"
.end annotation


# static fields
.field public static final COLUMN_BITS:Ljava/lang/String; = "bits"

.field public static final COLUMN_CHANNELS:Ljava/lang/String; = "channels"

.field public static final COLUMN_DURATION:Ljava/lang/String; = "duration"

.field public static final COLUMN_EMAIL:Ljava/lang/String; = "email"

.field public static final COLUMN_FORMAT:Ljava/lang/String; = "format"

.field public static final COLUMN_LASTLISTENTIME:Ljava/lang/String; = "lastlistentime"

.field public static final COLUMN_LAST_COMMITN_TIME:Ljava/lang/String; = "last_commit_time"

.field public static final COLUMN_NAME:Ljava/lang/String; = "name"

.field public static final COLUMN_PATH:Ljava/lang/String; = "path"

.field public static final COLUMN_RATE:Ljava/lang/String; = "rate"

.field public static final COLUMN_STYLE:Ljava/lang/String; = "style"

.field public static final COLUMN_TOTALCOUNTS:Ljava/lang/String; = "totalcounts"

.field public static final COLUMN_UUID:Ljava/lang/String; = "uuid"

.field public static final TABLE_NAME:Ljava/lang/String; = "nativedb_audiostatistical"


# instance fields
.field public bits:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "bits"
    .end annotation
.end field

.field public channels:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "channels"
    .end annotation
.end field

.field public duration:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "duration"
    .end annotation
.end field

.field public format:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "format"
    .end annotation
.end field

.field public lastCommitTime:Ljava/util/Date;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "last_commit_time"
    .end annotation
.end field

.field public lastListenTime:Ljava/util/Date;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "lastlistentime"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "name"
    .end annotation
.end field

.field public pathOnClient:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "path"
    .end annotation
.end field

.field public rate:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "rate"
    .end annotation
.end field

.field public style:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "style"
    .end annotation
.end field

.field public totalCounts:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "totalcounts"
    .end annotation
.end field

.field public userEmail:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "email"
    .end annotation
.end field

.field public uuid:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "uuid"
        unique = true
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->name:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->totalCounts:Ljava/lang/Integer;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->format:Ljava/lang/Integer;

    .line 6
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->rate:Ljava/lang/Integer;

    .line 7
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->bits:Ljava/lang/Integer;

    .line 8
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->channels:Ljava/lang/Integer;

    .line 9
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->style:Ljava/lang/String;

    .line 10
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->lastListenTime:Ljava/util/Date;

    .line 11
    iput-object p9, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->uuid:Ljava/lang/String;

    .line 12
    iput-object p10, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->userEmail:Ljava/lang/String;

    .line 13
    iput-object p11, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->pathOnClient:Ljava/lang/String;

    .line 14
    iput-object p12, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->duration:Ljava/lang/Integer;

    return-void
.end method

.method public static valueOf(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;
    .locals 15

    if-eqz p0, :cond_1

    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getToken()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 6
    new-instance v1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    iget v5, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    if-ne v5, v2, :cond_0

    const/4 v2, 0x3

    :cond_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    iget-wide v6, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    long-to-int v2, v6

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 7
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->style:Ljava/lang/String;

    new-instance v10, Ljava/util/Date;

    invoke-direct {v10}, Ljava/util/Date;-><init>()V

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getEmail()Ljava/lang/String;

    move-result-object v2

    iget-object v11, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    iget v12, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    int-to-long v12, v12

    invoke-static {v2, v11, v12, v13}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->calculateAudioUuid(Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;

    move-result-object v11

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getEmail()Ljava/lang/String;

    move-result-object v12

    iget-object v13, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    iget p0, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    move-object v2, v1

    invoke-direct/range {v2 .. v14}, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return-object v1
.end method

.method public static valueOf(Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;)Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;
    .locals 14

    if-eqz p0, :cond_0

    .line 1
    new-instance v13, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getTotalCounts()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getFormat()Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getRate()Ljava/lang/Integer;

    move-result-object v4

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getBits()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getChannels()Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getStyle()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getLastListenTime()Ljava/util/Date;

    move-result-object v8

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getUuid()Ljava/lang/String;

    move-result-object v9

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getUserEmail()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getPathOnClient()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->getDuration()Ljava/lang/Integer;

    move-result-object v12

    move-object v0, v13

    invoke-direct/range {v0 .. v12}, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    goto :goto_0

    :cond_0
    const/4 v13, 0x0

    :goto_0
    return-object v13
.end method


# virtual methods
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
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-eq v1, v2, :cond_1

    .line 15
    .line 16
    return v3

    .line 17
    :cond_1
    check-cast p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->duration:Ljava/lang/Integer;

    .line 20
    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->duration:Ljava/lang/Integer;

    .line 24
    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    return v3

    .line 28
    :cond_2
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->duration:Ljava/lang/Integer;

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_3

    .line 35
    .line 36
    return v3

    .line 37
    :cond_3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->pathOnClient:Ljava/lang/String;

    .line 38
    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->pathOnClient:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v1, :cond_5

    .line 44
    .line 45
    return v3

    .line 46
    :cond_4
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->pathOnClient:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_5

    .line 53
    .line 54
    return v3

    .line 55
    :cond_5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->userEmail:Ljava/lang/String;

    .line 56
    .line 57
    if-nez v1, :cond_6

    .line 58
    .line 59
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->userEmail:Ljava/lang/String;

    .line 60
    .line 61
    if-eqz p1, :cond_7

    .line 62
    .line 63
    return v3

    .line 64
    :cond_6
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->userEmail:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_7

    .line 71
    .line 72
    return v3

    .line 73
    :cond_7
    return v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->duration:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    add-int/2addr v0, v2

    .line 15
    mul-int/lit8 v0, v0, 0x1f

    .line 16
    .line 17
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->pathOnClient:Ljava/lang/String;

    .line 18
    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    :goto_1
    add-int/2addr v0, v3

    .line 28
    mul-int/lit8 v0, v0, 0x1f

    .line 29
    .line 30
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->userEmail:Ljava/lang/String;

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    :goto_2
    add-int/2addr v0, v1

    .line 40
    return v0
.end method
