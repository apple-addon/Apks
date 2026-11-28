.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SortWrapper"
.end annotation


# instance fields
.field info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field timestamp:J


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;->info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;->timestamp:J

    .line 7
    .line 8
    return-void
.end method
