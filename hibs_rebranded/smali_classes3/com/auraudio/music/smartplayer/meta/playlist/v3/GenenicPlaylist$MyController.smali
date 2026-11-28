.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyController"
.end annotation


# instance fields
.field protected mOpenedCursorList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;",
            ">;"
        }
    .end annotation
.end field

.field private mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

.field private mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

.field private updatePlaylistRunnable:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 12
    .line 13
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/c;

    .line 14
    .line 15
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/c;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->updatePlaylistRunnable:Ljava/lang/Runnable;

    .line 19
    .line 20
    :try_start_0
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->createReadChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    :catch_0
    :try_start_1
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    .line 32
    :catch_1
    invoke-interface {p2, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->registerContentChangedCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public static synthetic a()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->lambda$new$0()V

    return-void
.end method

.method private static synthetic lambda$new$0()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->updatePlaylist()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public createCursor(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 0

    .line 1
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    invoke-direct {p1, p2, p0, p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$GenenicCursor;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p2

    .line 16
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-object p1
.end method

.method public destroyCursor(Landroid/database/Cursor;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 9
    .line 10
    .line 11
    :goto_0
    return-void
.end method

.method public onAdd()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$600(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;)Landroid/os/Handler;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->updatePlaylistRunnable:Ljava/lang/Runnable;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$600(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;)Landroid/os/Handler;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->updatePlaylistRunnable:Ljava/lang/Runnable;

    .line 42
    .line 43
    const-wide/16 v2, 0x12c

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onClear()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public onInserted()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public onMove()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public onRemove()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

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
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 2
    .line 3
    return-object v0
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->close()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->rename(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 26
    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->createReadChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    :catch_0
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 34
    .line 35
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 42
    .line 43
    :catch_1
    return p1
.end method

.method public writeChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$MyController;->mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 2
    .line 3
    return-object v0
.end method
