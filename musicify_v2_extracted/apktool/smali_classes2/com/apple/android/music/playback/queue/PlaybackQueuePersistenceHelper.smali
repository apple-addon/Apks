.class final Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final ITEMS_FILE_NAME:Ljava/lang/String; = "queue_items"

.field private static final PROPERTIES_FILE_NAME:Ljava/lang/String; = "queue_properties"

.field private static final TAG:Ljava/lang/String; = "QueuePersistenceHelper"

.field private static final VERSION:I = 0x1


# instance fields
.field private final playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 7
    .line 8
    return-void
.end method

.method private loadQueueItems(Ljava/io/File;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "queue_items"

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    new-instance p1, Landroid/util/AtomicFile;

    .line 18
    .line 19
    invoke-direct {p1, v0}, Landroid/util/AtomicFile;-><init>(Ljava/io/File;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    :try_start_0
    new-instance v1, Ljava/io/ObjectInputStream;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/util/AtomicFile;->openRead()Ljava/io/FileInputStream;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {v1, p1}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 30
    .line 31
    .line 32
    :try_start_1
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 v0, 0x1

    .line 37
    if-eq p1, v0, :cond_0

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 40
    .line 41
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->onStateLoadError(Ljava/lang/Exception;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    .line 48
    .line 49
    :try_start_2
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 50
    .line 51
    .line 52
    :catch_0
    return-void

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    move-object v0, v1

    .line 55
    goto :goto_1

    .line 56
    :catch_1
    move-exception p0

    .line 57
    move-object v0, v1

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    :try_start_3
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->readQueueItems(Ljava/io/ObjectInputStream;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    .line 63
    .line 64
    :try_start_4
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :catchall_1
    move-exception p0

    .line 69
    goto :goto_1

    .line 70
    :catch_2
    move-exception p0

    .line 71
    :goto_0
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 72
    :goto_1
    if-eqz v0, :cond_1

    .line 73
    .line 74
    :try_start_6
    invoke-virtual {v0}, Ljava/io/ObjectInputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    .line 75
    .line 76
    .line 77
    :catch_3
    :cond_1
    throw p0

    .line 78
    :catch_4
    :cond_2
    :goto_2
    return-void
.end method

.method private loadQueueProperties(Ljava/io/File;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "queue_properties"

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p1, Landroid/util/AtomicFile;

    .line 16
    .line 17
    invoke-direct {p1, v0}, Landroid/util/AtomicFile;-><init>(Ljava/io/File;)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    :try_start_0
    new-instance v1, Ljava/io/ObjectInputStream;

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/util/AtomicFile;->openRead()Ljava/io/FileInputStream;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v1, p1}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 28
    .line 29
    .line 30
    :try_start_1
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 v0, 0x1

    .line 35
    if-eq p1, v0, :cond_1

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 38
    .line 39
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->onStateLoadError(Ljava/lang/Exception;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    .line 46
    .line 47
    :try_start_2
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 48
    .line 49
    .line 50
    :catch_0
    return-void

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    move-object v0, v1

    .line 53
    goto :goto_1

    .line 54
    :catch_1
    move-exception p0

    .line 55
    move-object v0, v1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    :try_start_3
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 58
    .line 59
    invoke-virtual {p0, v1}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->readQueueProperties(Ljava/io/ObjectInputStream;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    .line 61
    .line 62
    :try_start_4
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 63
    .line 64
    .line 65
    :catch_2
    return-void

    .line 66
    :catchall_1
    move-exception p0

    .line 67
    goto :goto_1

    .line 68
    :catch_3
    move-exception p0

    .line 69
    :goto_0
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 70
    :goto_1
    if-eqz v0, :cond_2

    .line 71
    .line 72
    :try_start_6
    invoke-virtual {v0}, Ljava/io/ObjectInputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 73
    .line 74
    .line 75
    :catch_4
    :cond_2
    throw p0
.end method


# virtual methods
.method public loadState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackQueueStorageDirectory()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->loadQueueItems(Ljava/io/File;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->loadQueueProperties(Ljava/io/File;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->onStateLoadCompleted()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception v0

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->onStateLoadError(Ljava/lang/Exception;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance v0, Ljava/io/FileNotFoundException;

    .line 35
    .line 36
    const-string v1, "Invalid directory for playback queue storage"

    .line 37
    .line 38
    invoke-direct {v0, v1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->onStateLoadCompleted()V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method public saveQueueItems()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackQueueStorageDirectory()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Landroid/util/AtomicFile;

    .line 16
    .line 17
    new-instance v2, Ljava/io/File;

    .line 18
    .line 19
    const-string v3, "queue_items"

    .line 20
    .line 21
    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v1, v2}, Landroid/util/AtomicFile;-><init>(Ljava/io/File;)V

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-virtual {v1}, Landroid/util/AtomicFile;->startWrite()Ljava/io/FileOutputStream;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    :try_start_1
    new-instance v2, Ljava/io/ObjectOutputStream;

    .line 32
    .line 33
    invoke-direct {v2, v0}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    invoke-virtual {v2, v3}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 41
    .line 42
    invoke-virtual {p0, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->writeQueueItems(Ljava/io/ObjectOutputStream;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->flush()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v0}, Landroid/util/AtomicFile;->finishWrite(Ljava/io/FileOutputStream;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catch_0
    const/4 v0, 0x0

    .line 53
    :catch_1
    invoke-virtual {v1, v0}, Landroid/util/AtomicFile;->failWrite(Ljava/io/FileOutputStream;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method

.method public saveQueueProperties()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackQueueStorageDirectory()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/File;->canWrite()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    new-instance v1, Landroid/util/AtomicFile;

    .line 16
    .line 17
    new-instance v2, Ljava/io/File;

    .line 18
    .line 19
    const-string v3, "queue_properties"

    .line 20
    .line 21
    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v1, v2}, Landroid/util/AtomicFile;-><init>(Ljava/io/File;)V

    .line 25
    .line 26
    .line 27
    :try_start_0
    invoke-virtual {v1}, Landroid/util/AtomicFile;->startWrite()Ljava/io/FileOutputStream;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    :try_start_1
    new-instance v2, Ljava/io/ObjectOutputStream;

    .line 32
    .line 33
    invoke-direct {v2, v0}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 34
    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    invoke-virtual {v2, v3}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/PlaybackQueuePersistenceHelper;->playbackQueueManager:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 41
    .line 42
    invoke-virtual {p0, v2}, Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;->writeQueueProperties(Ljava/io/ObjectOutputStream;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->flush()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v0}, Landroid/util/AtomicFile;->finishWrite(Ljava/io/FileOutputStream;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :catch_0
    const/4 v0, 0x0

    .line 53
    :catch_1
    invoke-virtual {v1, v0}, Landroid/util/AtomicFile;->failWrite(Ljava/io/FileOutputStream;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
.end method
