.class public Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;
    }
.end annotation


# static fields
.field private static sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;


# instance fields
.field private mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

.field private mDefaultProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

.field private mListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;",
            ">;"
        }
    .end annotation
.end field

.field private mProviderList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mProviderList:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mListener:Ljava/util/List;

    .line 17
    .line 18
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 27
    .line 28
    return-object v0
.end method

.method private selectProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->state()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;->Disconnected:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->state()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;->Error:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 20
    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mDefaultProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    return-object v0
.end method


# virtual methods
.method public changeToDefaultProvider()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mDefaultProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->changeToProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public changeToProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mProviderList:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 10
    .line 11
    if-eq v0, p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->state()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;->Disconnected:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 18
    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->state()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;->Error:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 26
    .line 27
    if-eq v0, v1, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 30
    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->onMoveToBackground()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->onMoveToForeground()V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->notifyListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public defaultProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mDefaultProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mProviderList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v2

    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-object v1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getProvider(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
    .locals 3

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mProviderList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 4
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->displayName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-object v1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public notifyListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mListener:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;->onProviderChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method public onProviderStateChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->state()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;->Disconnected:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->selectProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->changeToProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-interface {p1, v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;->onProviderChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public registerProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mProviderList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mCurrentProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDefaultProvider(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->mDefaultProvider:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    .line 3
    return-void
.end method
