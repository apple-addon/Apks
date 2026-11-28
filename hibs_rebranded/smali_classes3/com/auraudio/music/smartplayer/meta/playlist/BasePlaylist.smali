.class public abstract Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;,
        Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field protected hasEventloop:Z

.field protected transient mH:Landroid/os/Handler;

.field protected mIsAudoSort:Z

.field protected mIsPreparing:Z

.field protected mPreparingPositison:I

.field protected mSorter:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

.field protected transient mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

.field protected mStorePolicy:Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

.field protected transient mWorker:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_READY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mPreparingPositison:I

    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mIsPreparing:Z

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mSorter:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasEventloop:Z

    if-eqz p2, :cond_1

    .line 4
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;

    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;)V

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mWorker:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mWorker:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;

    monitor-enter p1

    .line 7
    :catch_0
    :goto_0
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mWorker:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;

    iget-boolean v0, p2, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;->mRunning:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    .line 8
    :try_start_1
    invoke-virtual {p2}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    .line 9
    :cond_0
    :try_start_2
    monitor-exit p1

    goto :goto_2

    :goto_1
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p2

    :cond_1
    :goto_2
    return-void
.end method


# virtual methods
.method public addAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public addAudioInfoList(Ljava/util/List;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    const/4 p1, 0x0

    return p1
.end method

.method public autoSort(Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mIsAudoSort:Z

    .line 2
    .line 3
    return-void
.end method

.method public cancelAll(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasEventloop:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultTaskExecutor()Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;->cancel(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public delete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mStorePolicy:Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->delete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public destroy()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_DESTROYED:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->enterState(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasEventloop:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mWorker:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BackgroundWorker;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public enterState(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_READY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 7
    .line 8
    if-eq v1, v0, :cond_0

    .line 9
    .line 10
    monitor-exit p0

    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1
.end method

.method public forceSort()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_SORTING:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->enterState(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mSorter:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;->sort()V

    .line 15
    .line 16
    .line 17
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_READY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->enterState(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getPlayedAudioCount()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getPreparingPosition()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mPreparingPositison:I

    .line 2
    .line 3
    return v0
.end method

.method public getRealSize()I
    .locals 1

    .line 1
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public hasCommand(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasEventloop:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultTaskExecutor()Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;->hasCommand(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public indexOf(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public initIfNeeded()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_READY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mState:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public insertAll(Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    const/4 p1, -0x1

    return p1
.end method

.method public insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public insertOrMoveAll(Ljava/util/List;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    const/4 p1, -0x1

    return p1
.end method

.method public isPreparing()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mIsPreparing:Z

    .line 2
    .line 3
    return v0
.end method

.method public move(II)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public notifyDatasetChanged()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mIsAudoSort:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public varargs onCommand(ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;[Ljava/lang/Object;)V
    .locals 0

    const/4 p3, 0x1

    if-eq p1, p3, :cond_1

    const/4 p3, 0x2

    if-eq p1, p3, :cond_0

    .line 2
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Unkonw command : "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    new-array p2, p2, [Ljava/lang/Object;

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/L;->e(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    .line 3
    :cond_0
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;

    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->onSaving(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    goto :goto_0

    .line 4
    :cond_1
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;

    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->onSort(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V

    :goto_0
    return-void
.end method

.method public onCommand(Landroid/os/Message;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onFirstRun()V
    .locals 0

    return-void
.end method

.method public onSaving(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mStorePolicy:Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->save(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)Z

    .line 10
    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    return-void
.end method

.method public onSort(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mSorter:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;->sort()V

    .line 6
    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public pauseGetItems()V
    .locals 0

    return-void
.end method

.method public playIndex(IILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Need to implement playIndex(int index, int startPosition, IAudioCooker.PrepareAudioPlayCallback callback) method."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public playIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Need to implement playIndex(int index, IAudioCooker.PrepareAudioPlayCallback callback) method."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public playRealIndex(IILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    .line 2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Need to implement playRealIndex(int index, int startPosition, IAudioCooker.PrepareAudioPlayCallback callback) method."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public playRealIndex(ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)Z
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Need to implement playRealIndex(int index, IAudioCooker.PrepareAudioPlayCallback callback) method."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public resumeGetItems()V
    .locals 0

    return-void
.end method

.method public save()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mStorePolicy:Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultStorePolicy()Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_SAVING:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 15
    .line 16
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->enterState(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_2

    .line 21
    .line 22
    return v1

    .line 23
    :cond_2
    invoke-interface {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;->save(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_READY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->enterState(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

    .line 30
    .line 31
    .line 32
    return v0
.end method

.method public saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance v8, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;

    .line 2
    .line 3
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_SAVING:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "saveAsync"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    const/4 v0, 0x0

    .line 27
    new-array v7, v0, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v3, 0x2

    .line 30
    move-object v0, v8

    .line 31
    move-object v1, p0

    .line 32
    move-object v2, p0

    .line 33
    move-object v4, p1

    .line 34
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasEventloop:Z

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mH:Landroid/os/Handler;

    .line 42
    .line 43
    invoke-virtual {p1, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultTaskExecutor()Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p1, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;->sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method public sendCommand(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasEventloop:Z

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mH:Landroid/os/Handler;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultTaskExecutor()Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;->sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public setRealSize(I)V
    .locals 0

    return-void
.end method

.method public setSizeChangeCallBack(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;)V
    .locals 0

    return-void
.end method

.method public setSorter(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mSorter:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

    .line 2
    .line 3
    return-void
.end method

.method public setStorePolicy(Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mStorePolicy:Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 2
    .line 3
    return-void
.end method

.method public sortAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSortListener;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance v8, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;

    .line 2
    .line 3
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_SORTING:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;->name()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, "sortAsync"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    const/4 v0, 0x0

    .line 27
    new-array v7, v0, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    move-object v0, v8

    .line 31
    move-object v1, p0

    .line 32
    move-object v2, p0

    .line 33
    move-object v4, p1

    .line 34
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasEventloop:Z

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->mH:Landroid/os/Handler;

    .line 42
    .line 43
    invoke-virtual {p1, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultTaskExecutor()Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p1, v8}, Lcom/auraudio/music/smartplayer/meta/playlist/ITaskExecutor;->sumbit(Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method
