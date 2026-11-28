.class public Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;
.super Lcom/activeandroid/Model;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "nativedb_peractioninfo"
.end annotation


# static fields
.field public static final COLUMN_BITS:Ljava/lang/String; = "bits"

.field public static final COLUMN_CHANNELS:Ljava/lang/String; = "channels"

.field public static final COLUMN_DAC_INFO:Ljava/lang/String; = "dac_info"

.field public static final COLUMN_DURATION:Ljava/lang/String; = "duration"

.field public static final COLUMN_FORMAT:Ljava/lang/String; = "format"

.field public static final COLUMN_RATE:Ljava/lang/String; = "rate"

.field public static final COLUMN_RENDER_TYPE:Ljava/lang/String; = "render_type"

.field public static final COLUMN_SOURCE:Ljava/lang/String; = "source"

.field public static final COLUMN_SUFFIX:Ljava/lang/String; = "suffix"

.field public static final COLUMN_TIME:Ljava/lang/String; = "time"

.field public static final COLUMN_USER:Ljava/lang/String; = "userId"

.field public static final COLUMN_UUID:Ljava/lang/String; = "uuid"

.field public static final TABLE_NAME:Ljava/lang/String; = "nativedb_peractioninfo"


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

.field public dacInfo:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "dac_info"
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

.field public rate:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "rate"
    .end annotation
.end field

.field public renderType:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "render_type"
    .end annotation
.end field

.field public source:Ljava/lang/Integer;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "source"
    .end annotation
.end field

.field public suffix:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "suffix"
    .end annotation
.end field

.field public time:Ljava/util/Date;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "time"
        unique = true
    .end annotation
.end field

.field public userId:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "userId"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->time:Ljava/util/Date;

    .line 4
    iput-object p9, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->userId:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->format:Ljava/lang/Integer;

    .line 6
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->rate:Ljava/lang/Integer;

    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->bits:Ljava/lang/Integer;

    .line 8
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->channels:Ljava/lang/Integer;

    .line 9
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->duration:Ljava/lang/Integer;

    .line 10
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->suffix:Ljava/lang/String;

    .line 11
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->source:Ljava/lang/Integer;

    .line 12
    iput p10, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->renderType:I

    .line 13
    iput-object p11, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->dacInfo:Ljava/lang/String;

    return-void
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
    invoke-super {p0, p1}, Lcom/activeandroid/Model;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    return v2

    .line 13
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-eq v1, v3, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    check-cast p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->time:Ljava/util/Date;

    .line 27
    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->time:Ljava/util/Date;

    .line 31
    .line 32
    if-eqz p1, :cond_4

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->time:Ljava/util/Date;

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/util/Date;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_4

    .line 42
    .line 43
    return v2

    .line 44
    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->time:Ljava/util/Date;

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
    invoke-virtual {v0}, Ljava/util/Date;->hashCode()I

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
