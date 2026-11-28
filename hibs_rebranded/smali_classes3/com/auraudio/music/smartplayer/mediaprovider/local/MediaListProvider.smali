.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/xmodule/IXModule;


# instance fields
.field private isActive:Z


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
.method public active(Z)Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProviderManager;->active(Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;Z)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->isActive:Z

    .line 12
    .line 13
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->isActive:Z

    .line 14
    .line 15
    return p1
.end method

.method public varargs abstract configure([Ljava/lang/Object;)Z
.end method

.method public isActive()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;->isActive:Z

    .line 2
    .line 3
    return v0
.end method

.method public abstract next()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation
.end method

.method public abstract previous()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation
.end method

.method public abstract release()V
.end method
