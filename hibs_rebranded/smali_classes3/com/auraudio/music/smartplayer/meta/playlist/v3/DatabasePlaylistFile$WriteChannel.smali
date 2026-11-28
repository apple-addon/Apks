.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "WriteChannel"
.end annotation


# instance fields
.field private mClosed:Z

.field mPlaylistName:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 8
    .line 9
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method private invalideReadChannel()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$200(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$ReadChannel;->invalidate()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "try to write closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->add(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    monitor-exit v0

    .line 40
    return p1

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p1
.end method

.method public addAll(Ljava/util/List;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "try to get write closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->addAll(Ljava/lang/String;Ljava/util/List;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-lez p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    monitor-exit v0

    .line 40
    return p1

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p1
.end method

.method public addPlayCount(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, "try to get write closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, -0x1

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, p1, v2, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->addPlayCount(ILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-ltz p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    monitor-exit v0

    .line 40
    return p1

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p1
.end method

.method public beginBatchUpdate()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->beginBatchUpdate(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public clear()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "try to get write closed channel."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 16
    .line 17
    monitor-enter v0

    .line 18
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->clear(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 30
    .line 31
    .line 32
    monitor-exit v0

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw v1
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$300(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public endBatchUpdate()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->endBatchUpdate(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public flush()V
    .locals 0

    return-void
.end method

.method public insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, "try to get write closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->insert(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    monitor-exit v0

    .line 40
    return p1

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p1
.end method

.method public insertAll(Ljava/util/List;I)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, "try to get write closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, -0x1

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->insertAll(Ljava/lang/String;Ljava/util/List;I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-ltz p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    monitor-exit v0

    .line 40
    return p1

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p1
.end method

.method public insertOrMoveAll(Ljava/util/List;I)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;I)I"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, "try to get write closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, -0x1

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->insertOrMoveAll(Ljava/lang/String;Ljava/util/List;I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-ltz p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    monitor-exit v0

    .line 40
    return p1

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p1
.end method

.method public move(II)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string p2, "try to \'move\' closed write channel."

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->move(Ljava/lang/String;II)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    monitor-exit v0

    .line 40
    return p1

    .line 41
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p1
.end method

.method public remove(I)Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "try to get write closed channel."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "remove "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    invoke-interface {v1, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->remove(Ljava/lang/String;I)Z

    move-result p1

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v1

    const-string v2, "remove done"

    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    if-eqz p1, :cond_1

    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 8
    :cond_1
    :goto_0
    monitor-exit v0

    return p1

    .line 9
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public remove(Ljava/lang/String;)Z
    .locals 4

    .line 10
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mClosed:Z

    if-eqz v0, :cond_0

    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "try to get write closed channel."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    monitor-enter v0

    .line 13
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "remove "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    invoke-interface {v1, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->remove(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v1

    const-string v2, "remove done"

    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    if-eqz p1, :cond_1

    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    monitor-exit v0

    return p1

    .line 18
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public removeAll([I)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    .line 5
    .line 6
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 11
    .line 12
    invoke-interface {v1, v2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->removeAll(Ljava/lang/String;[I)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile$WriteChannel;->invalideReadChannel()V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit v0

    .line 25
    return p1

    .line 26
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw p1
.end method
