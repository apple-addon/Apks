.class public Lcom/auraudio/music/smartplayer/meta/OftastAudio;
.super Lcom/activeandroid/Model;
.source "SourceFile"


# annotations
.annotation runtime Lcom/activeandroid/annotation/Table;
    name = "OftastAudio"
.end annotation


# static fields
.field public static final COL_ALBUM:Ljava/lang/String; = "Album"

.field public static final COL_ARTIST:Ljava/lang/String; = "Artist"

.field public static final COL_LAST_PLAY_TIME:Ljava/lang/String; = "LastPlayTime"

.field public static final COL_LENGHT:Ljava/lang/String; = "Length"

.field public static final COL_NAME:Ljava/lang/String; = "name"

.field public static final COL_PATH:Ljava/lang/String; = "path"

.field public static final COL_PLAY_COUNT:Ljava/lang/String; = "PlayCount"

.field public static final COL_START_LACATION:Ljava/lang/String; = "StartLocation"

.field public static final COL_STYLE:Ljava/lang/String; = "Style"


# instance fields
.field public album:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Album"
    .end annotation
.end field

.field public artist:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Artist"
    .end annotation
.end field

.field public lastPlayTime:J
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "LastPlayTime"
    .end annotation
.end field

.field public length:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "Length"
    .end annotation
.end field

.field public name:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "name"
    .end annotation
.end field

.field public path:Ljava/lang/String;
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "path"
    .end annotation
.end field

.field public playCount:I
    .annotation runtime Lcom/activeandroid/annotation/Column;
        name = "PlayCount"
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/activeandroid/Model;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->name:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->path:Ljava/lang/String;

    .line 5
    iput-wide p3, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->lastPlayTime:J

    .line 6
    iput p5, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->playCount:I

    .line 7
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->album:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->artist:Ljava/lang/String;

    .line 9
    iput-object p8, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->style:Ljava/lang/String;

    .line 10
    iput p9, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->length:I

    .line 11
    iput p10, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->startLocation:I

    return-void
.end method

.method private checkValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->name:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->path:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method


# virtual methods
.method public save()Ljava/lang/Long;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/OftastAudio;->checkValid()Z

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
