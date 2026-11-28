.class Lcom/auraudio/music/smartplayer/meta/PlayModeImpl$SingleCylePlayMode;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/IPlayMode;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SingleCylePlayMode"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public next(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->getSingleNext(ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :cond_0
    return v0
.end method

.method public previous(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;Z)I
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->getPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->getSinglePrevious(ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :cond_0
    return v0
.end method

.method public reset(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V
    .locals 0

    return-void
.end method

.method public type()Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->SINGLE:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 2
    .line 3
    return-object v0
.end method
