.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;,
        Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;
    }
.end annotation


# static fields
.field private static final COL_PL_NAME:Ljava/lang/String; = "playlist"

.field private static final COL_SNAP_NAME:Ljava/lang/String; = "snapthots_name"

.field private static final SNAPSHOTS_TB_NAME:Ljava/lang/String; = "tb_snapshots"

.field private static logger:Lorg/apache/log4j/Logger;

.field private static sCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;

.field private static sIsTableExist:Z

.field private static sLock:Ljava/lang/Object;

.field private static sOpenedFile:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    new-instance v0, Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sOpenedFile:Ljava/util/HashMap;

    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$1;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    sput-boolean v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sIsTableExist:Z

    .line 30
    .line 31
    new-instance v0, Ljava/lang/Object;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sLock:Ljava/lang/Object;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200()Ljava/util/HashMap;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sOpenedFile:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object v0
.end method

.method private static createTableIfNotExist()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-boolean v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sIsTableExist:Z

    .line 5
    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    const-string v1, "tb_snapshots"

    .line 9
    .line 10
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTableExist(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const-string v1, "create table if not exists tb_snapshots (_id INTEGER PRIMARY KEY AUTOINCREMENT,playlist TEXT, snapthots_name TEXT NOT NULL UNIQUE)"

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    new-array v2, v2, [Ljava/lang/Object;

    .line 21
    .line 22
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    :try_start_1
    invoke-static {v1}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    sput-boolean v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sIsTableExist:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception v1

    .line 36
    :try_start_2
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    monitor-exit v0

    .line 40
    return-void

    .line 41
    :cond_1
    :goto_1
    monitor-exit v0

    .line 42
    return-void

    .line 43
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 44
    throw v1
.end method

.method public static delete(Ljava/lang/String;I)Z
    .locals 3

    .line 1
    const-string v0, "PersistenceManager"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 13
    .line 14
    const-string p1, "wtf?! Can\'t find PersistenceManager"

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return v1

    .line 20
    :cond_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findPolicyByType(I)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sOpenedFile:Ljava/util/HashMap;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/util/List;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v2, "Can\'t delete PlaylistFile "

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p0, " because someone else is using it."

    .line 56
    .line 57
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p1, p0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return v1

    .line 68
    :cond_1
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->delete(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x1

    .line 72
    return p0
.end method

.method public static deleteSnapshots(Ljava/lang/String;)V
    .locals 5

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    :try_start_0
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 5
    .line 6
    .line 7
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->createTableIfNotExist()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v3, ""

    .line 24
    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    filled-new-array {v2}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v4, "SELECT snapthots_name from tb_snapshots where _id=?"

    .line 37
    .line 38
    invoke-virtual {p0, v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-lez v2, :cond_1

    .line 47
    .line 48
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    const-string v2, "snapthots_name"

    .line 55
    .line 56
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const/4 p0, 0x0

    .line 66
    :goto_0
    if-nez p0, :cond_2

    .line 67
    .line 68
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 69
    .line 70
    const-string v0, "snapshotsName is null"

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_2
    const-string v2, "PersistenceManager"

    .line 77
    .line 78
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 83
    .line 84
    if-nez v2, :cond_3

    .line 85
    .line 86
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 87
    .line 88
    const-string v0, "wtf?! Can\'t find PersistenceManager"

    .line 89
    .line 90
    invoke-virtual {p0, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_3
    const-string v4, "Playlist_DatabasePersistencePolicy"

    .line 95
    .line 96
    invoke-virtual {v2, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findPolicyByName(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-interface {v2, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->delete(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    new-instance v2, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    filled-new-array {v0}, [Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const-string v1, "tb_snapshots"

    .line 127
    .line 128
    const-string v2, "_id=?"

    .line 129
    .line 130
    invoke-virtual {p0, v1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :catch_0
    move-exception p0

    .line 135
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public static exist(Ljava/lang/String;I)Z
    .locals 2

    .line 1
    const-string v0, "PersistenceManager"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 13
    .line 14
    const-string p1, "wtf?! Can\'t find PersistenceManager"

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return v1

    .line 20
    :cond_0
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findPolicyByType(I)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    return v1

    .line 27
    :cond_1
    invoke-interface {p1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->exist(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0
.end method

.method public static open(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->open(Ljava/lang/String;II)Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;

    move-result-object p0

    return-object p0
.end method

.method public static open(Ljava/lang/String;II)Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;
    .locals 2

    const/16 v0, 0x3e9

    const/4 v1, 0x0

    if-ne p1, v0, :cond_0

    .line 2
    :try_start_0
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;

    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;

    invoke-direct {p1, p0, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DatabasePlaylistFile;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;)V

    :goto_0
    move-object v1, p1

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/16 v0, 0x3ea

    if-ne p1, v0, :cond_1

    .line 3
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;

    or-int/lit8 p2, p2, 0x2

    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;

    invoke-direct {p1, p0, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/MemoryPlaylistFile;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;)V

    goto :goto_0

    :cond_1
    const/16 v0, 0x3ec

    if-ne p1, v0, :cond_2

    .line 4
    new-instance p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;

    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;

    invoke-direct {p1, p0, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/SmartLinkPlaylistFile;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 5
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_2
    :goto_2
    if-eqz v1, :cond_4

    .line 6
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sOpenedFile:Ljava/util/HashMap;

    invoke-virtual {p1, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-nez p1, :cond_3

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sOpenedFile:Ljava/util/HashMap;

    invoke-virtual {p2, p0, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    :cond_3
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    return-object v1
.end method

.method public static restoreFromSnapshots(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    :try_start_0
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->createTableIfNotExist()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v3, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    filled-new-array {v1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "SELECT * from tb_snapshots where _id=?"

    .line 38
    .line 39
    invoke-virtual {p0, v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-lez v1, :cond_1

    .line 48
    .line 49
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    const-string v1, "snapthots_name"

    .line 56
    .line 57
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-interface {p0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const-string v2, "playlist"

    .line 66
    .line 67
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    move-object p0, v0

    .line 77
    move-object v1, p0

    .line 78
    :goto_0
    if-nez v1, :cond_2

    .line 79
    .line 80
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 81
    .line 82
    const-string v1, "snapshotsName is null"

    .line 83
    .line 84
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-object v0

    .line 88
    :cond_2
    const-string v2, "PersistenceManager"

    .line 89
    .line 90
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 95
    .line 96
    if-nez v2, :cond_3

    .line 97
    .line 98
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 99
    .line 100
    const-string v1, "wtf?! Can\'t find PersistenceManager"

    .line 101
    .line 102
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    return-object v0

    .line 106
    :cond_3
    const-string v3, "Playlist_DatabasePersistencePolicy"

    .line 107
    .line 108
    invoke-virtual {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findPolicyByName(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->getDataAccessProvider()Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-interface {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    const/4 v4, 0x1

    .line 121
    sub-int/2addr v3, v4

    .line 122
    const/4 v5, 0x0

    .line 123
    invoke-interface {v2, v1, v5, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->loadToList(Ljava/lang/String;II)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    if-nez v2, :cond_4

    .line 128
    .line 129
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 130
    .line 131
    new-instance v2, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    const-string v3, "Can\'t load items for "

    .line 137
    .line 138
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    return-object v0

    .line 152
    :cond_4
    :try_start_1
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;

    .line 153
    .line 154
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->sCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$Callback;

    .line 155
    .line 156
    invoke-direct {v3, p0, v4, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;-><init>(Ljava/lang/String;ILcom/auraudio/music/smartplayer/meta/playlist/PlaylistFileSystemCallback;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 157
    .line 158
    .line 159
    :try_start_2
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;->createWriteChannel()Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    if-nez p0, :cond_5

    .line 164
    .line 165
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 166
    .line 167
    new-instance v2, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 170
    .line 171
    .line 172
    const-string v4, "Can\'t create write channel for "

    .line 173
    .line 174
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    return-object v0

    .line 188
    :catch_0
    move-exception p0

    .line 189
    move-object v0, v3

    .line 190
    goto :goto_1

    .line 191
    :cond_5
    invoke-interface {p0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->addAll(Ljava/util/List;)I

    .line 192
    .line 193
    .line 194
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile$IWriteChannel;->close()V

    .line 195
    .line 196
    .line 197
    invoke-static {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;->access$100(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;Z)V

    .line 198
    .line 199
    .line 200
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 201
    .line 202
    const-string v0, "restore snapshots success."

    .line 203
    .line 204
    invoke-virtual {p0, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 205
    .line 206
    .line 207
    goto :goto_2

    .line 208
    :catch_1
    move-exception p0

    .line 209
    :goto_1
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 210
    .line 211
    .line 212
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 213
    .line 214
    const-string v1, "wtf?! restoreFromSnapshots create SnapshotsPlaylistFile failed."

    .line 215
    .line 216
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    move-object v3, v0

    .line 220
    :goto_2
    return-object v3

    .line 221
    :catch_2
    move-exception p0

    .line 222
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 223
    .line 224
    .line 225
    return-object v0
.end method

.method public static snapshots(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;)Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    instance-of v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem$SnapshotsPlaylistFile;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 10
    .line 11
    const-string v1, "cann\'t create snapshots for SnapshotsPlaylistFile"

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->createTableIfNotExist()V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->name()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "PersistenceManager"

    .line 25
    .line 26
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/ComponentManager;->staticFindComponent(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Component;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 35
    .line 36
    const-string v1, "wtf?! Can\'t find PersistenceManager"

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFile;->persistType()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-virtual {v2, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findPolicyByType(I)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->exist(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_3

    .line 55
    .line 56
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 57
    .line 58
    new-instance v2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v3, "targetFile "

    .line 64
    .line 65
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v1, " not exist"

    .line 72
    .line 73
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    return-object v0

    .line 84
    :cond_3
    invoke-interface {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->getDataAccessProvider()Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-interface {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->size(Ljava/lang/String;)I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    add-int/lit8 v3, v3, -0x1

    .line 93
    .line 94
    const/4 v4, 0x0

    .line 95
    invoke-interface {p0, v1, v4, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->loadToList(Ljava/lang/String;II)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_9

    .line 100
    .line 101
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_4

    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :cond_4
    new-instance v3, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 112
    .line 113
    .line 114
    const-string v4, "snapshots_"

    .line 115
    .line 116
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    const-string v5, "-"

    .line 128
    .line 129
    const-string v6, ""

    .line 130
    .line 131
    invoke-virtual {v4, v5, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    const-string v4, "Playlist_DatabasePersistencePolicy"

    .line 143
    .line 144
    invoke-virtual {v2, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PersistenceManager;->findPolicyByName(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->getDataAccessProvider()Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->exist(Ljava/lang/String;)Z

    .line 153
    .line 154
    .line 155
    move-result v5

    .line 156
    if-eqz v5, :cond_5

    .line 157
    .line 158
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 159
    .line 160
    new-instance v1, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    const-string v2, "snapshots "

    .line 166
    .line 167
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v2, " already exist."

    .line 174
    .line 175
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    return-object v0

    .line 186
    :cond_5
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/IPersistencePolicy;->create(Ljava/lang/String;)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    const-string v5, " failed."

    .line 191
    .line 192
    if-nez v2, :cond_6

    .line 193
    .line 194
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 195
    .line 196
    new-instance v1, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 199
    .line 200
    .line 201
    const-string v2, "create snapshots "

    .line 202
    .line 203
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    return-object v0

    .line 220
    :cond_6
    invoke-interface {v4, v3, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/DataAccessProvider;->addAll(Ljava/lang/String;Ljava/util/List;)I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 225
    .line 226
    .line 227
    move-result v4

    .line 228
    if-eq v2, v4, :cond_7

    .line 229
    .line 230
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 231
    .line 232
    new-instance v6, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 235
    .line 236
    .line 237
    const-string v7, "warning! snapshots save count "

    .line 238
    .line 239
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    const-string v2, ", but target PlaylistFile count is "

    .line 246
    .line 247
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 251
    .line 252
    .line 253
    move-result p0

    .line 254
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p0

    .line 261
    invoke-virtual {v4, p0}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    :cond_7
    new-instance p0, Landroid/content/ContentValues;

    .line 265
    .line 266
    invoke-direct {p0}, Landroid/content/ContentValues;-><init>()V

    .line 267
    .line 268
    .line 269
    const-string v2, "playlist"

    .line 270
    .line 271
    invoke-virtual {p0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    const-string v1, "snapthots_name"

    .line 275
    .line 276
    invoke-virtual {p0, v1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    const-string v2, "tb_snapshots"

    .line 284
    .line 285
    invoke-virtual {v1, v2, v0, p0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 286
    .line 287
    .line 288
    move-result-wide v1

    .line 289
    const-wide/16 v6, 0x0

    .line 290
    .line 291
    cmp-long p0, v1, v6

    .line 292
    .line 293
    if-gez p0, :cond_8

    .line 294
    .line 295
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 296
    .line 297
    new-instance v1, Ljava/lang/StringBuilder;

    .line 298
    .line 299
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 300
    .line 301
    .line 302
    const-string v2, "save snapshots "

    .line 303
    .line 304
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    return-object v0

    .line 321
    :cond_8
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    return-object p0

    .line 326
    :cond_9
    :goto_0
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistFileSystem;->logger:Lorg/apache/log4j/Logger;

    .line 327
    .line 328
    const-string v1, "snapshots loadToList failed."

    .line 329
    .line 330
    invoke-virtual {p0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    return-object v0
.end method
