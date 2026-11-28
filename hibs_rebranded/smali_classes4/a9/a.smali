.class public abstract La9/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La9/c;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La9/a$a;,
        La9/a$b;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public a:Z

.field public transient b:La9/a$a;

.field public transient c:Landroid/os/Handler;

.field public transient d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

.field public e:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

.field public f:Z

.field public g:Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_READY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    iput-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, La9/a;-><init>()V

    .line 2
    iput-object p1, p0, La9/a;->e:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

    .line 3
    iput-boolean p2, p0, La9/a;->a:Z

    if-eqz p2, :cond_1

    .line 4
    new-instance p1, La9/a$a;

    invoke-direct {p1, p0}, La9/a$a;-><init>(La9/a;)V

    iput-object p1, p0, La9/a;->b:La9/a$a;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 6
    iget-object p1, p0, La9/a;->b:La9/a$a;

    monitor-enter p1

    .line 7
    :catch_0
    :goto_0
    :try_start_0
    iget-object p2, p0, La9/a;->b:La9/a$a;

    iget-boolean v0, p2, La9/a$a;->b:Z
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
.method public autoSort(Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, La9/a;->f:Z

    .line 2
    .line 3
    return-void
.end method

.method public delete()V
    .locals 0

    .line 1
    return-void
.end method

.method public destroy()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public f(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, La9/a;->a:Z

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
    invoke-virtual {p0, v0}, La9/a;->g(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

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
    iget-object v0, p0, La9/a;->e:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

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
    invoke-virtual {p0, v0}, La9/a;->g(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public g(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z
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
    iget-object v1, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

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
    iput-object p1, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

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

.method public h(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, La9/a;->a:Z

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

.method public i()V
    .locals 1

    .line 1
    iget-boolean v0, p0, La9/a;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, La9/a;->sortAsync(La9/c$d;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public initIfNeeded()V
    .locals 1

    .line 1
    iget-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_READY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 6
    .line 7
    iput-object v0, p0, La9/a;->d:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public varargs j(ILa9/c$b;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public k(Landroid/os/Message;)V
    .locals 0

    .line 1
    return-void
.end method

.method public l()V
    .locals 0

    .line 1
    return-void
.end method

.method public m(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;Lcom/auraudio/music/smartplayer/meta/playlist/Command;)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-boolean p1, p0, La9/a;->a:Z

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, La9/a;->c:Landroid/os/Handler;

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

.method public onSaving(La9/c$c;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSort(La9/c$d;)V
    .locals 0

    .line 1
    return-void
.end method

.method public save()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public saveAsync(La9/c$c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    return-void
.end method

.method public setSorter(Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;)V
    .locals 0

    .line 1
    iput-object p1, p0, La9/a;->e:Lcom/auraudio/music/smartplayer/meta/playlist/ISorter;

    .line 2
    .line 3
    return-void
.end method

.method public setStorePolicy(Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;)V
    .locals 0

    .line 1
    iput-object p1, p0, La9/a;->g:Lcom/auraudio/music/smartplayer/meta/playlist/IStorePolicy;

    .line 2
    .line 3
    return-void
.end method

.method public sortAsync(La9/c$d;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    new-instance v8, La9/a$b;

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
    invoke-interface {p0}, La9/c;->name()Ljava/lang/String;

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
    invoke-direct/range {v0 .. v7}, La9/a$b;-><init>(La9/a;La9/c;ILa9/c$b;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-boolean p1, p0, La9/a;->a:Z

    .line 38
    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, La9/a;->c:Landroid/os/Handler;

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
