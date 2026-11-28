.class public final Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "QueueItemProviderDao"


# instance fields
.field private final playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/queue/PlaybackQueueManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public deleteAllItems()V
    .locals 2

    .line 1
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemProviderWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "provider_media_item"

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    :catch_0
    return-void
.end method

.method public deleteItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemProviderWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "provider_media_item"

    .line 8
    .line 9
    const-string v1, "provider_id = ?"

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    filled-new-array {p1}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, v0, v1, p1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    :catch_0
    return-void
.end method

.method public insertItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;)I"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->insertItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/util/List;I)I

    move-result p0

    return p0
.end method

.method public insertItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Ljava/util/List;I)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            ">;I)I"
        }
    .end annotation

    .line 2
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemProviderWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object p0

    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/playback/model/StoreMediaItem;

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->toContentValues(Lcom/apple/android/music/playback/model/StoreMediaItem;)Landroid/content/ContentValues;

    move-result-object v1

    .line 6
    invoke-static {p1, v0, p3}, Lcom/apple/android/music/playback/queue/persistence/ProviderItemMapper;->toContentValues(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;Lcom/apple/android/music/playback/model/StoreMediaItem;I)Landroid/content/ContentValues;

    move-result-object v0

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    .line 7
    const-string v2, "media_item"

    const/4 v3, 0x5

    const/4 v4, 0x0

    invoke-virtual {p0, v2, v4, v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 8
    const-string v1, "provider_media_item"

    invoke-virtual {p0, v1, v4, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_1
    return p3

    :catch_0
    const/4 p0, -0x1

    return p0
.end method

.method public queryItems(Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;)Landroid/database/Cursor;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/persistence/StorePlaybackQueueItemProviderDao;->playbackQueueManager:Lcom/apple/android/music/playback/queue/PlaybackQueueManager;

    .line 3
    .line 4
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->getItemProviderWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const-string v1, "SELECT %1$s.* FROM %2$s, %1$s WHERE %2$s.%3$s = :providerId AND %1$s.%4$s = %2$s.%5$s ORDER BY %2$s.%6$s ASC"

    .line 17
    .line 18
    const-string v2, "media_item"

    .line 19
    .line 20
    const-string v3, "provider_media_item"

    .line 21
    .line 22
    const-string v4, "provider_id"

    .line 23
    .line 24
    const-string v5, "store_id"

    .line 25
    .line 26
    const-string v6, "media_item_id"

    .line 27
    .line 28
    const-string v7, "position"

    .line 29
    .line 30
    filled-new-array/range {v2 .. v7}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {p1}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;->getId()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    filled-new-array {p1}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p0, v1, p1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 51
    .line 52
    .line 53
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    return-object p0

    .line 55
    :catch_0
    :cond_0
    return-object v0
.end method
