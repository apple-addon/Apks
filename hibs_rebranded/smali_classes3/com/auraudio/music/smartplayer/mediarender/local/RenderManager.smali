.class public Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager$RenderManagerEventListener;
    }
.end annotation


# static fields
.field private static sInstance:Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;


# instance fields
.field private mCurrentRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

.field private mDefaultRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

.field private mListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager$RenderManagerEventListener;",
            ">;"
        }
    .end annotation
.end field

.field private mRenderList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mRenderList:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mListener:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public allRender()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mRenderList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public changeToDefaultRender()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->defaultRender()Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->changeToRender(Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public changeToRender(Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mRenderList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mCurrentRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 10
    .line 11
    if-eq v0, p1, :cond_1

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->onMoveToBackground()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mCurrentRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;->onMoveToForeground()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mCurrentRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->notifyListener(Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public currentRender()Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mCurrentRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 2
    .line 3
    return-object v0
.end method

.method public defaultRender()Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mDefaultRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 2
    .line 3
    return-object v0
.end method

.method public notifyListener(Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager$RenderManagerEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2}, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager$RenderManagerEventListener;->onRenderChanged(Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public registerMediaRenderEventListener(Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager$RenderManagerEventListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public registerRender(Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mRenderList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mRenderList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mCurrentRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mCurrentRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public removeMediaRenderEventListener(Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager$RenderManagerEventListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDefaultRender(Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediarender/local/RenderManager;->mDefaultRender:Lcom/auraudio/music/smartplayer/mediarender/IMediaRender;

    .line 2
    .line 3
    return-void
.end method
