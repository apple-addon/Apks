.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;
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

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 12
    .line 13
    :try_start_0
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->createReadChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    :catch_0
    :try_start_1
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 24
    .line 25
    :catch_1
    invoke-interface {p2, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->registerContentChangedCallback(Lcom/auraudio/music/smartplayer/meta/playlist/v3/ContentChangedCallback;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public createCursor(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;-><init>(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$CommonCursor;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 9
    .line 10
    invoke-direct {p1, p2, p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$CommonCursor;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/IController;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyQuery;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public destroyCursor(Landroid/database/Cursor;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAdd()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "onAdd"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public onClear()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "onClear"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public onInserted()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "onInserted"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public onMove()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "onMove"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public onRemove()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "onRemove"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mOpenedCursorList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/HibyPlaylistCursor;->onChange(Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public readChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 2
    .line 3
    return-object v0
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 16
    .line 17
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->rename(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 26
    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->createReadChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mReadChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IReadChannel;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    :catch_0
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;

    .line 34
    .line 35
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist;->mFile:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    .line 36
    .line 37
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/CommonPlaylist$MyController;->mWriteChannel:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 2
    .line 3
    return-object v0
.end method
