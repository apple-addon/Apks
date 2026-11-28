.class public final Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "MusicApp"


# static fields
.field private static final DATABASE_VERSION:I = 0xd

.field private static final TAG:Ljava/lang/String; = "QueueDatabaseHelper"


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlaybackQueueDatabaseName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v1, 0x0

    .line 10
    const/16 v2, 0xd

    .line 11
    .line 12
    invoke-direct {p0, v0, p1, v1, v2}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public deleteProviderData()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/playback/queue/persistence/ProviderItemMapper;->deleteData(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->deleteData(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->createTables(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/persistence/ProviderItemMapper;->createTables(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onDowngrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;->onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onOpen(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->onOpen(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/playback/model/StoreMediaItemMapper;->deleteTables(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/persistence/ProviderItemMapper;->deleteTables(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/queue/persistence/QueueDatabaseHelper;->onCreate(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
