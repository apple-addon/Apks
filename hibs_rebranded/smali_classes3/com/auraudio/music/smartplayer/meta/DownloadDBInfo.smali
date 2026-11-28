.class public Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public cur:I

.field public songName:Ljava/lang/String;

.field public source:Ljava/lang/String;

.field public total:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;->source:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;->songName:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;->cur:I

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/smartplayer/meta/DownloadDBInfo;->total:I

    .line 11
    .line 12
    return-void
.end method
