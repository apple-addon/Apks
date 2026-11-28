.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "WriteChannel"
.end annotation


# instance fields
.field mClosed:Z

.field mPlaylistName:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 8
    .line 9
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->add(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public addAll(Ljava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->addAll(Ljava/lang/String;Ljava/util/List;)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public addPlayCount(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, p1, v2, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->addPlayCount(ILjava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    monitor-exit v0

    .line 32
    return p1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1
.end method

.method public beginBatchUpdate()V
    .locals 0

    return-void
.end method

.method public clear()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "try to \'clear\' from a closed channel."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 22
    .line 23
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->clear(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public close()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "channel already close."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 17
    .line 18
    return-void
.end method

.method public endBatchUpdate()V
    .locals 0

    return-void
.end method

.method public flush()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "try to flush closed channel."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->insert(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    monitor-exit v0

    .line 32
    return p1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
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
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->insertAll(Ljava/lang/String;Ljava/util/List;I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    monitor-exit v0

    .line 32
    return p1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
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
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->insertOrMoveAll(Ljava/lang/String;Ljava/util/List;I)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    monitor-exit v0

    .line 32
    return p1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1
.end method

.method public move(II)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 26
    .line 27
    invoke-interface {v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->move(Ljava/lang/String;II)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    monitor-exit v0

    .line 32
    return p1

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1
.end method

.method public remove(I)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "try to write closed channel."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->remove(Ljava/lang/String;I)Z

    move-result p1

    return p1
.end method

.method public remove(Ljava/lang/String;)Z
    .locals 2

    .line 4
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    if-eqz v0, :cond_0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "try to \'remove\' from a closed channel."

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->remove(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public removeAll([I)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mClosed:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$100()Lorg/apache/log4j/Logger;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$WriteChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->removeAll(Ljava/lang/String;[I)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method
