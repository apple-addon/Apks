.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SnapshotsPlaylistFile"
.end annotation


# instance fields
.field mReadyOnly:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;->mReadyOnly:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;->enableReadOnly(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private enableReadOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;->mReadyOnly:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;->mReadyOnly:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Snapshots Playlist "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;->name()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v2, " is read only."

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0
.end method
