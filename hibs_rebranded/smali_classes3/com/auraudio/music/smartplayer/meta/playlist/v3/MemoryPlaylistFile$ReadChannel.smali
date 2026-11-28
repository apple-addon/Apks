.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ReadChannel"
.end annotation


# instance fields
.field mClosed:Z

.field mPlaylistName:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mClosed:Z

    .line 8
    .line 9
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mClosed:Z

    .line 3
    .line 4
    return-void
.end method

.method public find(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mClosed:Z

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
    const-string v0, "try to read closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->find(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public getRealSize()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->size()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public invalidate()V
    .locals 0

    return-void
.end method

.method public pauseGetItems()V
    .locals 0

    return-void
.end method

.method public playIndex(II)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v0, v1, v2, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->playIndex(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public position(Ljava/lang/String;)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mClosed:Z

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
    const-string v0, "try to read closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->position(Ljava/lang/String;Ljava/lang/String;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    return-wide v0
.end method

.method public read(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mClosed:Z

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
    const-string v0, "try to read closed channel."

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->load(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public resumeGetItems()V
    .locals 0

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

.method public size()I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mClosed:Z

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
    const-string v1, "try to get closed channel size."

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile$ReadChannel;->mPlaylistName:Ljava/lang/String;

    .line 23
    .line 24
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    return v0
.end method
