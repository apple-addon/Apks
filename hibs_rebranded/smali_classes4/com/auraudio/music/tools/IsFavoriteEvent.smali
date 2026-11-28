.class public Lcom/auraudio/music/tools/IsFavoriteEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public isFavorite:Z


# direct methods
.method public constructor <init>(ZLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/tools/IsFavoriteEvent;->isFavorite:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/IsFavoriteEvent;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    return-void
.end method
