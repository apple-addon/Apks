.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/ItemExtraPersistence;


# static fields
.field private static final CREATE_TIDAL_AUDIO_INFO_TABLE_SQL:Ljava/lang/String; = "CREATE TABLE IF NOT EXISTS TidalAudioInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, id TEXT, name TEXT, artist TEXT, artistId INTEGER, album TEXT, albumId INTEGER, coverUrl TEXT, audioQuality TEXT, duration INTEGER, replayGain REAL, peak REAL, allowStreaming INTEGER, streamReady INTEGER, premiumStreamingOnly INTEGER, trackNumber INTEGER, volumeNumber INTEGER, popularity INTEGER, url TEXT, isrc TEXT, editable INTEGER, explicit INTEGER, itemId TEXT)"

.field private static final TAG:Ljava/lang/String; = "AudioInfoDatabasePersis"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final sSupportType:[I


# instance fields
.field private mAlbumInfoTableExist:Z

.field private mCustomInfoTableExist:Z

.field private mHttpInfoTableExist:Z

.field private mOnlineSourceAudioInfoTableExist:Z

.field private mPathbaseInfoTableExist:Z

.field private mQobuzAudioInfoTableExist:Z

.field private mSearchInfoTableExist:Z

.field private mSonyAudioInfoTableExist:Z

.field private mSonyLocalAudioInfoTableExist:Z

.field private mStreamAudioInfoTableExist:Z

.field private mTidalAudioInfoTableExist:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const/16 v0, 0xc

    .line 10
    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    fill-array-data v0, :array_0

    .line 14
    .line 15
    .line 16
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->sSupportType:[I

    .line 17
    .line 18
    return-void

    .line 19
    :array_0
    .array-data 4
        0x64
        0x65
        0x6f
        0x2
        0x6e
        0x66
        0x67
        0x6a
        0x6b
        0x68
        0x69
        0x134b09e
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mAlbumInfoTableExist:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSearchInfoTableExist:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mCustomInfoTableExist:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mPathbaseInfoTableExist:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mHttpInfoTableExist:Z

    .line 14
    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mTidalAudioInfoTableExist:Z

    .line 16
    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mQobuzAudioInfoTableExist:Z

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSonyAudioInfoTableExist:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSonyLocalAudioInfoTableExist:Z

    .line 22
    .line 23
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mOnlineSourceAudioInfoTableExist:Z

    .line 24
    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mStreamAudioInfoTableExist:Z

    .line 26
    .line 27
    return-void
.end method

.method private createAlbumAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mAlbumInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists DingFangAlbumAudioInfo  (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, id INTEGER, name TEXT, kwid INTEGER, albumid INTEGER, artistid INTEGER, trackno INTEGER, price INTEGER, state INTEGER, artist TEXT, playurl TEXT, testurl TEXT, totaltime TEXT, albumimg TEXT, productid INTEGER, tafid INTEGER, albumname TEXT, isFlac INTEGER, samplebits INTEGER, userId INTEGER)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mAlbumInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    return v1
.end method

.method private createCustomAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mCustomInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists DingFingCustomAudioInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, albumname TEXT, audioCategoryId INTEGER, artistname TEXT, name TEXT, trackId INTEGER, albumId INTEGER, artistId INTEGER, albumImage TEXT, duration INTEGER)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mCustomInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    return v1
.end method

.method private createHttpAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mHttpInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists HttpAudioInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT,display_name TEXT,uri TEXT,album TEXT,artist TEXT,style TEXT,start_location INTEGER,audio_index INTEGER,length INTEGER,form_where INTEGER,main_file TEXT,args TEXT)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mHttpInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    return v1
.end method

.method private createIfNeedColumn(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v3, "SELECT * FROM "

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v3, " LIMIT 0"

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0, p2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v1
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    const/4 v2, -0x1

    .line 37
    if-eq v1, v2, :cond_0

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 v1, 0x0

    .line 42
    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 43
    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception v1

    .line 51
    :try_start_1
    const-string v2, "AudioInfoDatabasePersis"

    .line 52
    .line 53
    new-instance v3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v4, "createIfNeedColumn: "

    .line 59
    .line 60
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    .line 76
    .line 77
    if-eqz v0, :cond_1

    .line 78
    .line 79
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 80
    .line 81
    .line 82
    :cond_1
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v1, "ALTER TABLE "

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string p1, " ADD COLUMN "

    .line 96
    .line 97
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string p1, " "

    .line 104
    .line 105
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string p1, ";"

    .line 112
    .line 113
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-static {p1}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_2
    return-void

    .line 124
    :goto_2
    if-eqz v0, :cond_3

    .line 125
    .line 126
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 127
    .line 128
    .line 129
    :cond_3
    throw p1
.end method

.method private createOnlineSourceAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mOnlineSourceAudioInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists OnlineSourceAudioInfo  (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, id TEXT, name TEXT, artist TEXT, artistId INTEGER, album TEXT, albumId TEXT, style TEXT, styleId TEXT, coverUrl TEXT, audioQuality TEXT, startLocation INTEGER, duration INTEGER, allowStreaming INTEGER, url TEXT, trackNumber INTEGER, isrc TEXT, fromWhere TEXT, mainFile TEXT, VirtualPath TEXT, LyricPath TEXT, args TEXT)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mOnlineSourceAudioInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    return v1
.end method

.method private createPathbaseAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mPathbaseInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists PathbaseAudioInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT,display_name TEXT,uri TEXT,album TEXT,artist TEXT,style TEXT,start_location INTEGER,audio_index INTEGER,length INTEGER,form_where INTEGER,IsMmqEncoding INTEGER,AlbumArtist TEXT,main_file TEXT)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mPathbaseInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->updateMainFileColumn()V

    .line 28
    .line 29
    .line 30
    return v1
.end method

.method private createQobuzAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mQobuzAudioInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists QobuzAudioInfo  (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, id TEXT, name TEXT, artist TEXT, artistId INTEGER, album TEXT, albumId TEXT, coverUrl TEXT, audioQuality TEXT, duration INTEGER, allowStreaming INTEGER, trackNumber INTEGER, url TEXT, isrc TEXT, sampleRate REAL, bitDepth REAL, channel INTEGER, version TEXT,itemId TEXT)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mQobuzAudioInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    const-string v0, "itemId"

    .line 28
    .line 29
    const-string v2, "TEXT"

    .line 30
    .line 31
    const-string v3, "QobuzAudioInfo"

    .line 32
    .line 33
    invoke-direct {p0, v3, v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createIfNeedColumn(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return v1
.end method

.method private createSearchAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSearchInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists DingFingSearchAudioInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, artistname TEXT, albumimg TEXT, contentid INTEGER, kuwoid INTEGER, name TEXT, state TEXT, albumname TEXT, artistid INTEGER, type INTEGER, albumid INTEGER, imgurl TEXT, userId INTEGER)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSearchInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    return v1
.end method

.method private createSonyAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSonyAudioInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists SonyAudioInfo  (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, id TEXT, name TEXT, artist TEXT, album TEXT, albumId INTEGER, auditionUrl TEXT, composer TEXT, coverUrl TEXT, workName TEXT, audioQuality TEXT, duration INTEGER, free INTEGER, allowStreaming INTEGER, streamReady INTEGER, grade INTEGER, trackNumber INTEGER, cdNo INTEGER, sampleRate INTEGER, sampleSize INTEGER, size INTEGER, url TEXT, isrc TEXT, resourceExists INTEGER, format TEXT,hiresFlag INTEGER)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSonyAudioInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    return v1
.end method

.method private createSonyLocalAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSonyLocalAudioInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists SonyLocalAudioInfo  (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, id TEXT, name TEXT, artist TEXT, album TEXT, albumId INTEGER, composer TEXT, coverUrl TEXT, workName TEXT, duration INTEGER, path TEXT, size INTEGER, sampleRate TEXT, exist INTEGER, format TEXT)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mSonyLocalAudioInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    return v1
.end method

.method private createStreamAudioInfoTableIfNotExist()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mStreamAudioInfoTableExist:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const-string v0, "create table if not exists StreamAudioInfo  (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, id TEXT, name TEXT, artist TEXT, album TEXT, albumId TEXT, composer TEXT, coverUrl TEXT, workName TEXT, audioQuality TEXT, duration INTEGER, free INTEGER, allowStreaming INTEGER, streamReady INTEGER, grade INTEGER, trackNumber INTEGER, cdNo INTEGER, sampleRate INTEGER, sampleSize INTEGER, size INTEGER, url TEXT, isrc TEXT, resourceExists INTEGER, format TEXT,hiresFlag INTEGER)"

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    new-array v3, v2, [Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :try_start_0
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mStreamAudioInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    return v1
.end method

.method private createTidalAudioInfoTableIfNotExist()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mTidalAudioInfoTableExist:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->repairTidalAudioInfoTable()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method private saveAlbumAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createAlbumAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 20
    .line 21
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v2, "id"

    .line 26
    .line 27
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 28
    .line 29
    .line 30
    const-string p1, "name"

    .line 31
    .line 32
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->name:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->kwid:I

    .line 38
    .line 39
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const-string v2, "kwid"

    .line 44
    .line 45
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 46
    .line 47
    .line 48
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumid:J

    .line 49
    .line 50
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string v2, "albumid"

    .line 55
    .line 56
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 57
    .line 58
    .line 59
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->artistid:J

    .line 60
    .line 61
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const-string v2, "artistid"

    .line 66
    .line 67
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 68
    .line 69
    .line 70
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->trackno:I

    .line 71
    .line 72
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    const-string v2, "trackno"

    .line 77
    .line 78
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 79
    .line 80
    .line 81
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->price:D

    .line 82
    .line 83
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    const-string v2, "price"

    .line 88
    .line 89
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Double;)V

    .line 90
    .line 91
    .line 92
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->state:I

    .line 93
    .line 94
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const-string v2, "state"

    .line 99
    .line 100
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 101
    .line 102
    .line 103
    const-string p1, "artist"

    .line 104
    .line 105
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->artist:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const-string p1, "playurl"

    .line 111
    .line 112
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->playurl:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    const-string p1, "testurl"

    .line 118
    .line 119
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->testurl:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const-string p1, "totaltime"

    .line 125
    .line 126
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->totaltime:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const-string p1, "albumimg"

    .line 132
    .line 133
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumimg:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->productid:J

    .line 139
    .line 140
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    const-string v2, "productid"

    .line 145
    .line 146
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 147
    .line 148
    .line 149
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->tafid:J

    .line 150
    .line 151
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    const-string v2, "tafid"

    .line 156
    .line 157
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 158
    .line 159
    .line 160
    const-string p1, "albumname"

    .line 161
    .line 162
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumname:Ljava/lang/String;

    .line 163
    .line 164
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->isFlac:I

    .line 168
    .line 169
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    const-string v2, "isFlac"

    .line 174
    .line 175
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    const-string v2, "samplebits"

    .line 187
    .line 188
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 189
    .line 190
    .line 191
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    const-string v2, "DingFangAlbumAudioInfo"

    .line 196
    .line 197
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 198
    .line 199
    .line 200
    move-result-wide v2

    .line 201
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 202
    .line 203
    new-instance v0, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 206
    .line 207
    .line 208
    const-string v4, "save DingFangAlbumAudioInfo "

    .line 209
    .line 210
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->name:Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    const-wide/16 v4, -0x1

    .line 219
    .line 220
    cmp-long v6, v2, v4

    .line 221
    .line 222
    if-nez v6, :cond_1

    .line 223
    .line 224
    const-string v4, " failed"

    .line 225
    .line 226
    goto :goto_0

    .line 227
    :cond_1
    const-string v4, " success"

    .line 228
    .line 229
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    new-instance p1, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->type()I

    .line 245
    .line 246
    .line 247
    move-result p2

    .line 248
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    const-string p2, ";"

    .line 252
    .line 253
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    if-eqz v6, :cond_2

    .line 260
    .line 261
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    :cond_2
    return-object v1
.end method

.method private saveCustomAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createCustomAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->albumname:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "albumname"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->audioCategoryId:I

    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v2, "audioCategoryId"

    .line 33
    .line 34
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 35
    .line 36
    .line 37
    const-string p1, "artistname"

    .line 38
    .line 39
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->artistname:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string p1, "trackId"

    .line 45
    .line 46
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->trackId:Ljava/lang/Long;

    .line 47
    .line 48
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 49
    .line 50
    .line 51
    const-string p1, "name"

    .line 52
    .line 53
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->name:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->albumId:J

    .line 59
    .line 60
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v2, "albumId"

    .line 65
    .line 66
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 67
    .line 68
    .line 69
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->artistId:J

    .line 70
    .line 71
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const-string v2, "artistId"

    .line 76
    .line 77
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 78
    .line 79
    .line 80
    const-string p1, "albumImage"

    .line 81
    .line 82
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->albumImage:Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->duration:J

    .line 88
    .line 89
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string v2, "duration"

    .line 94
    .line 95
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string v2, "DingFingCustomAudioInfo"

    .line 103
    .line 104
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 105
    .line 106
    .line 107
    move-result-wide v2

    .line 108
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 109
    .line 110
    new-instance v0, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    const-string v4, "save DingFingCustomAudioInfo "

    .line 116
    .line 117
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->name:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-wide/16 v4, -0x1

    .line 126
    .line 127
    cmp-long v6, v2, v4

    .line 128
    .line 129
    if-nez v6, :cond_1

    .line 130
    .line 131
    const-string v4, " failed"

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_1
    const-string v4, " success"

    .line 135
    .line 136
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    new-instance p1, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;->type()I

    .line 152
    .line 153
    .line 154
    move-result p2

    .line 155
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string p2, ";"

    .line 159
    .line 160
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    if-eqz v6, :cond_2

    .line 167
    .line 168
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    :cond_2
    return-object v1
.end method

.method private saveHttpAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createPathbaseAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v2, "display_name"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p1, "uri"

    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->uri()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string p1, "album"

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p1, "artist"

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string p1, "style"

    .line 56
    .line 57
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->style()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->startLocation()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string v2, "start_location"

    .line 73
    .line 74
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->length()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v2, "length"

    .line 86
    .line 87
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->index()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const-string v2, "audio_index"

    .line 99
    .line 100
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const-string v2, "form_where"

    .line 112
    .line 113
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const-string p1, "main_file"

    .line 117
    .line 118
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->mainFile()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    const-string p1, "args"

    .line 126
    .line 127
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->args()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    const-string v2, "HttpAudioInfo"

    .line 139
    .line 140
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 141
    .line 142
    .line 143
    move-result-wide v2

    .line 144
    new-instance p1, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->type()I

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string p2, ";"

    .line 157
    .line 158
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-wide/16 v4, -0x1

    .line 165
    .line 166
    cmp-long p2, v2, v4

    .line 167
    .line 168
    if-eqz p2, :cond_1

    .line 169
    .line 170
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    :cond_1
    return-object v1
.end method

.method private saveOnlineSourceAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createOnlineSourceAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "id"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "name"

    .line 27
    .line 28
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p1, "artist"

    .line 34
    .line 35
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artistId:J

    .line 41
    .line 42
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v2, "artistId"

    .line 47
    .line 48
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 49
    .line 50
    .line 51
    const-string p1, "album"

    .line 52
    .line 53
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string p1, "albumId"

    .line 59
    .line 60
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->albumId:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string p1, "style"

    .line 66
    .line 67
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->style:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string p1, "styleId"

    .line 73
    .line 74
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->styleId:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string p1, "coverUrl"

    .line 80
    .line 81
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p1, "audioQuality"

    .line 87
    .line 88
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->audioQuality:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->startLocation:I

    .line 94
    .line 95
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string v2, "startLocation"

    .line 100
    .line 101
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 102
    .line 103
    .line 104
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    .line 105
    .line 106
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string v2, "duration"

    .line 111
    .line 112
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 113
    .line 114
    .line 115
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->allowStreaming:Z

    .line 116
    .line 117
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const-string v2, "allowStreaming"

    .line 122
    .line 123
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 124
    .line 125
    .line 126
    const-string p1, "url"

    .line 127
    .line 128
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->trackNumber:I

    .line 134
    .line 135
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    const-string v2, "trackNumber"

    .line 140
    .line 141
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 142
    .line 143
    .line 144
    const-string p1, "isrc"

    .line 145
    .line 146
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->isrc:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    const-string p1, "fromWhere"

    .line 152
    .line 153
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->fromWhere:Ljava/lang/String;

    .line 154
    .line 155
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    const-string p1, "mainFile"

    .line 159
    .line 160
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->mainFile:Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    const-string p1, "args"

    .line 166
    .line 167
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->args:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const-string p1, "VirtualPath"

    .line 173
    .line 174
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getVirtualPath()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    const-string p1, "LyricPath"

    .line 182
    .line 183
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->getLyricPath()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    const-string v2, "OnlineSourceAudioInfo"

    .line 195
    .line 196
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 197
    .line 198
    .line 199
    move-result-wide v2

    .line 200
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 201
    .line 202
    new-instance v0, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 205
    .line 206
    .line 207
    const-string v4, "save OnlineSourceAudioInfo "

    .line 208
    .line 209
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    const-wide/16 v4, -0x1

    .line 218
    .line 219
    cmp-long v6, v2, v4

    .line 220
    .line 221
    if-nez v6, :cond_1

    .line 222
    .line 223
    const-string v4, " failed"

    .line 224
    .line 225
    goto :goto_0

    .line 226
    :cond_1
    const-string v4, " success"

    .line 227
    .line 228
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    new-instance p1, Ljava/lang/StringBuilder;

    .line 239
    .line 240
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->type()I

    .line 244
    .line 245
    .line 246
    move-result p2

    .line 247
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    const-string p2, ";"

    .line 251
    .line 252
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    if-eqz v6, :cond_2

    .line 259
    .line 260
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    :cond_2
    return-object v1
.end method

.method private savePathbaseAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createPathbaseAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v2, "display_name"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p1, "uri"

    .line 29
    .line 30
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string p1, "album"

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->album()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p1, "artist"

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string p1, "style"

    .line 56
    .line 57
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->style()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string v2, "start_location"

    .line 73
    .line 74
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v2, "length"

    .line 86
    .line 87
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->index()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    const-string v2, "audio_index"

    .line 99
    .line 100
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const-string v2, "form_where"

    .line 112
    .line 113
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    const-string p1, "main_file"

    .line 117
    .line 118
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->mainFile()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const-string v2, "IsMmqEncoding"

    .line 134
    .line 135
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 136
    .line 137
    .line 138
    const-string p1, "AlbumArtist"

    .line 139
    .line 140
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->albumArtist()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    const-string v2, "PathbaseAudioInfo"

    .line 152
    .line 153
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 154
    .line 155
    .line 156
    move-result-wide v2

    .line 157
    new-instance p1, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->type()I

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string p2, ";"

    .line 170
    .line 171
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const-wide/16 v4, -0x1

    .line 178
    .line 179
    cmp-long p2, v2, v4

    .line 180
    .line 181
    if-eqz p2, :cond_1

    .line 182
    .line 183
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    :cond_1
    return-object v1
.end method

.method private saveQobuzAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createQobuzAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "id"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "name"

    .line 27
    .line 28
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p1, "artist"

    .line 34
    .line 35
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artistId:J

    .line 41
    .line 42
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v2, "artistId"

    .line 47
    .line 48
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 49
    .line 50
    .line 51
    const-string p1, "album"

    .line 52
    .line 53
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const-string p1, "albumId"

    .line 59
    .line 60
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->albumId:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string p1, "coverUrl"

    .line 66
    .line 67
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string p1, "audioQuality"

    .line 73
    .line 74
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->audioQuality:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    .line 80
    .line 81
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v2, "duration"

    .line 86
    .line 87
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 88
    .line 89
    .line 90
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->allowStreaming:Z

    .line 91
    .line 92
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    const-string v2, "allowStreaming"

    .line 97
    .line 98
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 99
    .line 100
    .line 101
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->trackNumber:I

    .line 102
    .line 103
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const-string v2, "trackNumber"

    .line 108
    .line 109
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 110
    .line 111
    .line 112
    const-string p1, "url"

    .line 113
    .line 114
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    const-string p1, "isrc"

    .line 120
    .line 121
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->isrc:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->sampleRate:D

    .line 127
    .line 128
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    const-string v2, "sampleRate"

    .line 133
    .line 134
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Double;)V

    .line 135
    .line 136
    .line 137
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->bitDepth:D

    .line 138
    .line 139
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    const-string v2, "bitDepth"

    .line 144
    .line 145
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Double;)V

    .line 146
    .line 147
    .line 148
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->channel:I

    .line 149
    .line 150
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    const-string v2, "channel"

    .line 155
    .line 156
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 157
    .line 158
    .line 159
    const-string p1, "version"

    .line 160
    .line 161
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->version:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    const-string p1, "itemId"

    .line 167
    .line 168
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->itemId:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    const-string v2, "QobuzAudioInfo"

    .line 178
    .line 179
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 180
    .line 181
    .line 182
    move-result-wide v2

    .line 183
    new-instance p1, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;->type()I

    .line 189
    .line 190
    .line 191
    move-result p2

    .line 192
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    const-string p2, ";"

    .line 196
    .line 197
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    const-wide/16 v4, -0x1

    .line 204
    .line 205
    cmp-long p2, v2, v4

    .line 206
    .line 207
    if-eqz p2, :cond_1

    .line 208
    .line 209
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    :cond_1
    return-object v1
.end method

.method private saveSearchAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createSearchAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->artistname:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "artistname"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "albumimg"

    .line 27
    .line 28
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->albumimg:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->contentid:J

    .line 34
    .line 35
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v2, "contentid"

    .line 40
    .line 41
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 42
    .line 43
    .line 44
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->kuwoid:J

    .line 45
    .line 46
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string v2, "kuwoid"

    .line 51
    .line 52
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 53
    .line 54
    .line 55
    const-string p1, "name"

    .line 56
    .line 57
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->name:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    const-string p1, "state"

    .line 63
    .line 64
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->state:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string p1, "albumname"

    .line 70
    .line 71
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->albumname:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->artistid:J

    .line 77
    .line 78
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const-string v2, "artistid"

    .line 83
    .line 84
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 85
    .line 86
    .line 87
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->type:J

    .line 88
    .line 89
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string v2, "type"

    .line 94
    .line 95
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 96
    .line 97
    .line 98
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->albumid:J

    .line 99
    .line 100
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const-string v2, "albumid"

    .line 105
    .line 106
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 107
    .line 108
    .line 109
    const-string p1, "imgurl"

    .line 110
    .line 111
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->imgurl:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const-string v2, "DingFingSearchAudioInfo"

    .line 121
    .line 122
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 123
    .line 124
    .line 125
    move-result-wide v2

    .line 126
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 127
    .line 128
    new-instance v0, Ljava/lang/StringBuilder;

    .line 129
    .line 130
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 131
    .line 132
    .line 133
    const-string v4, "save DingFingSearchAudioInfo "

    .line 134
    .line 135
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->name:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-wide/16 v4, -0x1

    .line 144
    .line 145
    cmp-long v6, v2, v4

    .line 146
    .line 147
    if-nez v6, :cond_1

    .line 148
    .line 149
    const-string v4, " failed"

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_1
    const-string v4, " success"

    .line 153
    .line 154
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    new-instance p1, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;->type()I

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string p2, ";"

    .line 177
    .line 178
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    if-eqz v6, :cond_2

    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    :cond_2
    return-object v1
.end method

.method private saveSonyAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createSonyAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->id:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "id"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "name"

    .line 27
    .line 28
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p1, "artist"

    .line 34
    .line 35
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->artist:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string p1, "album"

    .line 41
    .line 42
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->album:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->albumId:I

    .line 48
    .line 49
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v2, "albumId"

    .line 54
    .line 55
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 56
    .line 57
    .line 58
    const-string p1, "auditionUrl"

    .line 59
    .line 60
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->auditionUrl:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string p1, "composer"

    .line 66
    .line 67
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->composer:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string p1, "coverUrl"

    .line 73
    .line 74
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->coverUrl:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    const-string p1, "workName"

    .line 80
    .line 81
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->workName:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p1, "audioQuality"

    .line 87
    .line 88
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->audioQuality:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    .line 94
    .line 95
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string v2, "duration"

    .line 100
    .line 101
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 102
    .line 103
    .line 104
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->free:Z

    .line 105
    .line 106
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string v2, "free"

    .line 111
    .line 112
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 113
    .line 114
    .line 115
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->allowStreaming:Z

    .line 116
    .line 117
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const-string v2, "allowStreaming"

    .line 122
    .line 123
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 124
    .line 125
    .line 126
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->grade:I

    .line 127
    .line 128
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    const-string v2, "grade"

    .line 133
    .line 134
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 135
    .line 136
    .line 137
    const-string p1, "size"

    .line 138
    .line 139
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    .line 140
    .line 141
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 142
    .line 143
    .line 144
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->cdNo:I

    .line 145
    .line 146
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    const-string v2, "cdNo"

    .line 151
    .line 152
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 153
    .line 154
    .line 155
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleRate:J

    .line 156
    .line 157
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const-string v2, "sampleRate"

    .line 162
    .line 163
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 164
    .line 165
    .line 166
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleSize:I

    .line 167
    .line 168
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    const-string v2, "sampleSize"

    .line 173
    .line 174
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 175
    .line 176
    .line 177
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->trackNumber:I

    .line 178
    .line 179
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    const-string v2, "trackNumber"

    .line 184
    .line 185
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 186
    .line 187
    .line 188
    const-string p1, "url"

    .line 189
    .line 190
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    const-string p1, "isrc"

    .line 196
    .line 197
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->isrc:Ljava/lang/String;

    .line 198
    .line 199
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->resourceExists:Z

    .line 203
    .line 204
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    const-string v2, "resourceExists"

    .line 209
    .line 210
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 211
    .line 212
    .line 213
    const-string p1, "format"

    .line 214
    .line 215
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->format:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->hiresFlag:Z

    .line 221
    .line 222
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    const-string v2, "hiresFlag"

    .line 227
    .line 228
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 229
    .line 230
    .line 231
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    const-string v2, "SonyAudioInfo"

    .line 236
    .line 237
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 238
    .line 239
    .line 240
    move-result-wide v2

    .line 241
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 242
    .line 243
    new-instance v0, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 246
    .line 247
    .line 248
    const-string v4, "save SonyAudioInfo "

    .line 249
    .line 250
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->name:Ljava/lang/String;

    .line 254
    .line 255
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const-wide/16 v4, -0x1

    .line 259
    .line 260
    cmp-long v6, v2, v4

    .line 261
    .line 262
    if-nez v6, :cond_1

    .line 263
    .line 264
    const-string v4, " failed"

    .line 265
    .line 266
    goto :goto_0

    .line 267
    :cond_1
    const-string v4, " success"

    .line 268
    .line 269
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    new-instance p1, Ljava/lang/StringBuilder;

    .line 280
    .line 281
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->type()I

    .line 285
    .line 286
    .line 287
    move-result p2

    .line 288
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    const-string p2, ";"

    .line 292
    .line 293
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    if-eqz v6, :cond_2

    .line 300
    .line 301
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    :cond_2
    return-object v1
.end method

.method private saveSonyLocalAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createSonyLocalAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "id"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "name"

    .line 27
    .line 28
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p1, "artist"

    .line 34
    .line 35
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->artist:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string p1, "album"

    .line 41
    .line 42
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->album:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->albumId:I

    .line 48
    .line 49
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v2, "albumId"

    .line 54
    .line 55
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 56
    .line 57
    .line 58
    const-string p1, "composer"

    .line 59
    .line 60
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->composer:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string p1, "coverUrl"

    .line 66
    .line 67
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->coverUrl:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string p1, "workName"

    .line 73
    .line 74
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->workName:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->duration:I

    .line 80
    .line 81
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v2, "duration"

    .line 86
    .line 87
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 88
    .line 89
    .line 90
    const-string p1, "path"

    .line 91
    .line 92
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->path:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->exist:Z

    .line 98
    .line 99
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    const-string v2, "exist"

    .line 104
    .line 105
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 106
    .line 107
    .line 108
    const-string p1, "size"

    .line 109
    .line 110
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->size:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const-string p1, "sampleRate"

    .line 116
    .line 117
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->sampleRate:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const-string p1, "format"

    .line 123
    .line 124
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->format:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const-string v2, "SonyLocalAudioInfo"

    .line 134
    .line 135
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 136
    .line 137
    .line 138
    move-result-wide v2

    .line 139
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 140
    .line 141
    new-instance v0, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 144
    .line 145
    .line 146
    const-string v4, "save SonyLocalAudioInfo "

    .line 147
    .line 148
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->name:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-wide/16 v4, -0x1

    .line 157
    .line 158
    cmp-long v6, v2, v4

    .line 159
    .line 160
    if-nez v6, :cond_1

    .line 161
    .line 162
    const-string v4, " failed"

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_1
    const-string v4, " success"

    .line 166
    .line 167
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    new-instance p1, Ljava/lang/StringBuilder;

    .line 178
    .line 179
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->type()I

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string p2, ";"

    .line 190
    .line 191
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    if-eqz v6, :cond_2

    .line 198
    .line 199
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    :cond_2
    return-object v1
.end method

.method private saveStreamAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createStreamAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->id:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "id"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "name"

    .line 27
    .line 28
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p1, "artist"

    .line 34
    .line 35
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->artist:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string p1, "album"

    .line 41
    .line 42
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->album:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string p1, "albumId"

    .line 48
    .line 49
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->albumId:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string p1, "composer"

    .line 55
    .line 56
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->composer:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const-string p1, "coverUrl"

    .line 62
    .line 63
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->coverUrl:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string p1, "workName"

    .line 69
    .line 70
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->workName:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string p1, "audioQuality"

    .line 76
    .line 77
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->audioQuality:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->duration:I

    .line 83
    .line 84
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    const-string v2, "duration"

    .line 89
    .line 90
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 91
    .line 92
    .line 93
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->allowStreaming:Z

    .line 94
    .line 95
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string v2, "allowStreaming"

    .line 100
    .line 101
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 102
    .line 103
    .line 104
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->grade:I

    .line 105
    .line 106
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    const-string v2, "grade"

    .line 111
    .line 112
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 113
    .line 114
    .line 115
    const-string p1, "size"

    .line 116
    .line 117
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->size:Ljava/lang/Long;

    .line 118
    .line 119
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 120
    .line 121
    .line 122
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->cdNo:I

    .line 123
    .line 124
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    const-string v2, "cdNo"

    .line 129
    .line 130
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 131
    .line 132
    .line 133
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->sampleRate:J

    .line 134
    .line 135
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    const-string v2, "sampleRate"

    .line 140
    .line 141
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 142
    .line 143
    .line 144
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->sampleSize:I

    .line 145
    .line 146
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    const-string v2, "sampleSize"

    .line 151
    .line 152
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 153
    .line 154
    .line 155
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->trackNumber:I

    .line 156
    .line 157
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const-string v2, "trackNumber"

    .line 162
    .line 163
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 164
    .line 165
    .line 166
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 167
    .line 168
    const-string v2, "url"

    .line 169
    .line 170
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    const-string p1, "isrc"

    .line 174
    .line 175
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->isrc:Ljava/lang/String;

    .line 176
    .line 177
    invoke-virtual {v0, p1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string p1, "format"

    .line 181
    .line 182
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->format:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v0, p1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->hiresFlag:Z

    .line 188
    .line 189
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    const-string v3, "hiresFlag"

    .line 194
    .line 195
    invoke-virtual {v0, v3, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 196
    .line 197
    .line 198
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    const-string v2, "StreamAudioInfo"

    .line 208
    .line 209
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 210
    .line 211
    .line 212
    move-result-wide v2

    .line 213
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 214
    .line 215
    new-instance v0, Ljava/lang/StringBuilder;

    .line 216
    .line 217
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 218
    .line 219
    .line 220
    const-string v4, "save StreamAudioInfo "

    .line 221
    .line 222
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->name:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-wide/16 v4, -0x1

    .line 231
    .line 232
    cmp-long v6, v2, v4

    .line 233
    .line 234
    if-nez v6, :cond_1

    .line 235
    .line 236
    const-string v4, " failed"

    .line 237
    .line 238
    goto :goto_0

    .line 239
    :cond_1
    const-string v4, " success"

    .line 240
    .line 241
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    new-instance p1, Ljava/lang/StringBuilder;

    .line 252
    .line 253
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;->type()I

    .line 257
    .line 258
    .line 259
    move-result p2

    .line 260
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    const-string p2, ";"

    .line 264
    .line 265
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    if-eqz v6, :cond_2

    .line 272
    .line 273
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    :cond_2
    return-object v1
.end method

.method private saveTidalAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)Ljava/lang/String;
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createTidalAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    new-instance v0, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "belongto"

    .line 15
    .line 16
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->id:Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "id"

    .line 22
    .line 23
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "name"

    .line 27
    .line 28
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string p1, "artist"

    .line 34
    .line 35
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artist:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->artistId:J

    .line 41
    .line 42
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v2, "artistId"

    .line 47
    .line 48
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 49
    .line 50
    .line 51
    const-string p1, "album"

    .line 52
    .line 53
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->album:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->albumId:J

    .line 59
    .line 60
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v2, "albumId"

    .line 65
    .line 66
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 67
    .line 68
    .line 69
    const-string p1, "coverUrl"

    .line 70
    .line 71
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->coverUrl:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string p1, "audioQuality"

    .line 77
    .line 78
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->audioQuality:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->duration:I

    .line 84
    .line 85
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const-string v2, "duration"

    .line 90
    .line 91
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 92
    .line 93
    .line 94
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->replayGain:D

    .line 95
    .line 96
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const-string v2, "replayGain"

    .line 101
    .line 102
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Double;)V

    .line 103
    .line 104
    .line 105
    iget-wide v2, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->peak:D

    .line 106
    .line 107
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    const-string v2, "peak"

    .line 112
    .line 113
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Double;)V

    .line 114
    .line 115
    .line 116
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->allowStreaming:Z

    .line 117
    .line 118
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    const-string v2, "allowStreaming"

    .line 123
    .line 124
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 125
    .line 126
    .line 127
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->streamReady:Z

    .line 128
    .line 129
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const-string v2, "streamReady"

    .line 134
    .line 135
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 136
    .line 137
    .line 138
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->premiumStreamingOnly:Z

    .line 139
    .line 140
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    const-string v2, "premiumStreamingOnly"

    .line 145
    .line 146
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 147
    .line 148
    .line 149
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->trackNumber:I

    .line 150
    .line 151
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    const-string v2, "trackNumber"

    .line 156
    .line 157
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 158
    .line 159
    .line 160
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->volumeNumber:I

    .line 161
    .line 162
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    const-string v2, "volumeNumber"

    .line 167
    .line 168
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 169
    .line 170
    .line 171
    iget p1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->popularity:I

    .line 172
    .line 173
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    const-string v2, "popularity"

    .line 178
    .line 179
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 180
    .line 181
    .line 182
    const-string p1, "url"

    .line 183
    .line 184
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->url:Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const-string p1, "isrc"

    .line 190
    .line 191
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->isrc:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->editable:Z

    .line 197
    .line 198
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    const-string v2, "editable"

    .line 203
    .line 204
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 205
    .line 206
    .line 207
    iget-boolean p1, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->explicit:Z

    .line 208
    .line 209
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 210
    .line 211
    .line 212
    move-result-object p1

    .line 213
    const-string v2, "explicit"

    .line 214
    .line 215
    invoke-virtual {v0, v2, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 216
    .line 217
    .line 218
    const-string p1, "itemId"

    .line 219
    .line 220
    iget-object v2, p2, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->itemId:Ljava/lang/String;

    .line 221
    .line 222
    invoke-virtual {v0, p1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    const-string v2, "TidalAudioInfo"

    .line 230
    .line 231
    invoke-virtual {p1, v2, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 232
    .line 233
    .line 234
    move-result-wide v2

    .line 235
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 236
    .line 237
    new-instance v0, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 240
    .line 241
    .line 242
    const-string v4, "save TidalAudioInfo "

    .line 243
    .line 244
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->name:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    const-wide/16 v4, -0x1

    .line 253
    .line 254
    cmp-long v6, v2, v4

    .line 255
    .line 256
    if-nez v6, :cond_1

    .line 257
    .line 258
    const-string v4, " failed"

    .line 259
    .line 260
    goto :goto_0

    .line 261
    :cond_1
    const-string v4, " success"

    .line 262
    .line 263
    :goto_0
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    new-instance p1, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;->type()I

    .line 279
    .line 280
    .line 281
    move-result p2

    .line 282
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    const-string p2, ";"

    .line 286
    .line 287
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    if-eqz v6, :cond_2

    .line 294
    .line 295
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v1

    .line 299
    :cond_2
    return-object v1
.end method

.method private updateMainFileColumn()V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 7-13 try to fix 5205 update 5326 problem"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    const-string v0, "ALTER TABLE PathbaseAudioInfo ADD COLUMN main_file TEXT"

    .line 9
    .line 10
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    :catch_0
    return-void
.end method


# virtual methods
.method public delete(Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, ";"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_b

    .line 8
    .line 9
    array-length v0, p1

    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    aget-object v2, p1, v0

    .line 17
    .line 18
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x1

    .line 23
    aget-object p1, p1, v3

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    const/16 p1, 0x64

    .line 30
    .line 31
    const-string v6, "_id=?"

    .line 32
    .line 33
    if-ne v2, p1, :cond_1

    .line 34
    .line 35
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v1, "DingFangAlbumAudioInfo"

    .line 40
    .line 41
    new-array v2, v3, [Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    aput-object v3, v2, v0

    .line 48
    .line 49
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :cond_1
    const/16 p1, 0x65

    .line 55
    .line 56
    if-ne v2, p1, :cond_2

    .line 57
    .line 58
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v1, "DingFingSearchAudioInfo"

    .line 63
    .line 64
    new-array v2, v3, [Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    aput-object v3, v2, v0

    .line 71
    .line 72
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 73
    .line 74
    .line 75
    goto/16 :goto_0

    .line 76
    .line 77
    :cond_2
    const/16 p1, 0x6f

    .line 78
    .line 79
    if-ne v2, p1, :cond_3

    .line 80
    .line 81
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v1, "DingFingCustomAudioInfo"

    .line 86
    .line 87
    new-array v2, v3, [Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    aput-object v3, v2, v0

    .line 94
    .line 95
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    goto/16 :goto_0

    .line 99
    .line 100
    :cond_3
    if-ne v2, v1, :cond_4

    .line 101
    .line 102
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const-string v1, "PathbaseAudioInfo"

    .line 107
    .line 108
    new-array v2, v3, [Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    aput-object v3, v2, v0

    .line 115
    .line 116
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    goto/16 :goto_0

    .line 120
    .line 121
    :cond_4
    const/16 p1, 0x6e

    .line 122
    .line 123
    if-ne v2, p1, :cond_5

    .line 124
    .line 125
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    const-string v1, "HttpAudioInfo"

    .line 130
    .line 131
    new-array v2, v3, [Ljava/lang/String;

    .line 132
    .line 133
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    aput-object v3, v2, v0

    .line 138
    .line 139
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_5
    const/16 p1, 0x66

    .line 145
    .line 146
    if-ne v2, p1, :cond_6

    .line 147
    .line 148
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    const-string v1, "TidalAudioInfo"

    .line 153
    .line 154
    new-array v2, v3, [Ljava/lang/String;

    .line 155
    .line 156
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    aput-object v3, v2, v0

    .line 161
    .line 162
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_6
    const/16 p1, 0x67

    .line 167
    .line 168
    if-ne v2, p1, :cond_7

    .line 169
    .line 170
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    const-string v1, "QobuzAudioInfo"

    .line 175
    .line 176
    new-array v2, v3, [Ljava/lang/String;

    .line 177
    .line 178
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    aput-object v3, v2, v0

    .line 183
    .line 184
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 185
    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_7
    const/16 p1, 0x6a

    .line 189
    .line 190
    if-ne v2, p1, :cond_8

    .line 191
    .line 192
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    const-string v1, "SonyAudioInfo"

    .line 197
    .line 198
    new-array v2, v3, [Ljava/lang/String;

    .line 199
    .line 200
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    aput-object v3, v2, v0

    .line 205
    .line 206
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 207
    .line 208
    .line 209
    goto :goto_0

    .line 210
    :cond_8
    const/16 p1, 0x6b

    .line 211
    .line 212
    if-ne v2, p1, :cond_9

    .line 213
    .line 214
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    const-string v1, "SonyLocalAudioInfo"

    .line 219
    .line 220
    new-array v2, v3, [Ljava/lang/String;

    .line 221
    .line 222
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    aput-object v3, v2, v0

    .line 227
    .line 228
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 229
    .line 230
    .line 231
    goto :goto_0

    .line 232
    :cond_9
    const/16 p1, 0x68

    .line 233
    .line 234
    if-eq v2, p1, :cond_a

    .line 235
    .line 236
    const/16 p1, 0x69

    .line 237
    .line 238
    if-ne v2, p1, :cond_b

    .line 239
    .line 240
    :cond_a
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    const-string v1, "OnlineSourceAudioInfo"

    .line 245
    .line 246
    new-array v2, v3, [Ljava/lang/String;

    .line 247
    .line 248
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    aput-object v3, v2, v0

    .line 253
    .line 254
    invoke-virtual {p1, v1, v6, v2}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 255
    .line 256
    .line 257
    :catch_0
    :cond_b
    :goto_0
    return-void
.end method

.method public deleteAll(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "belongto=?"

    .line 2
    .line 3
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "PathbaseAudioInfo"

    .line 8
    .line 9
    filled-new-array {p1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    :catch_0
    :try_start_1
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "DingFangAlbumAudioInfo"

    .line 21
    .line 22
    filled-new-array {p1}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 27
    .line 28
    .line 29
    :catch_1
    :try_start_2
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "DingFingSearchAudioInfo"

    .line 34
    .line 35
    filled-new-array {p1}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    .line 41
    .line 42
    :catch_2
    :try_start_3
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "DingFingCustomAudioInfo"

    .line 47
    .line 48
    filled-new-array {p1}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 53
    .line 54
    .line 55
    :catch_3
    :try_start_4
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const-string v2, "HttpAudioInfo"

    .line 60
    .line 61
    filled-new-array {p1}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 66
    .line 67
    .line 68
    :catch_4
    :try_start_5
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const-string v2, "TidalAudioInfo"

    .line 73
    .line 74
    filled-new-array {p1}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 79
    .line 80
    .line 81
    :catch_5
    :try_start_6
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v2, "QobuzAudioInfo"

    .line 86
    .line 87
    filled-new-array {p1}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    .line 92
    .line 93
    .line 94
    :catch_6
    :try_start_7
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    const-string v2, "SonyAudioInfo"

    .line 99
    .line 100
    filled-new-array {p1}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    .line 105
    .line 106
    .line 107
    :catch_7
    :try_start_8
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    const-string v2, "OnlineSourceAudioInfo"

    .line 112
    .line 113
    filled-new-array {p1}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v1, v2, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8

    .line 118
    .line 119
    .line 120
    :catch_8
    :try_start_9
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    const-string v2, "SonyLocalAudioInfo"

    .line 125
    .line 126
    filled-new-array {p1}, [Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-virtual {v1, v2, v0, p1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_9

    .line 131
    .line 132
    .line 133
    :catch_9
    return-void
.end method

.method public init()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createPathbaseAudioInfoTableIfNotExist()Z

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createAlbumAudioInfoTableIfNotExist()Z

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createSearchAudioInfoTableIfNotExist()Z

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createCustomAudioInfoTableIfNotExist()Z

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createHttpAudioInfoTableIfNotExist()Z

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createTidalAudioInfoTableIfNotExist()Z

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createQobuzAudioInfoTableIfNotExist()Z

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createSonyAudioInfoTableIfNotExist()Z

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createSonyLocalAudioInfoTableIfNotExist()Z

    .line 26
    .line 27
    .line 28
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createOnlineSourceAudioInfoTableIfNotExist()Z

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createStreamAudioInfoTableIfNotExist()Z

    .line 32
    .line 33
    .line 34
    :try_start_0
    const-string v0, "ALTER TABLE Album ADD coverAudioPath datatype TEXT"

    .line 35
    .line 36
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    :catch_0
    :try_start_1
    const-string v0, "ALTER TABLE Album ADD isAllMmq datatype INTEGER"

    .line 40
    .line 41
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 42
    .line 43
    .line 44
    :catch_1
    :try_start_2
    const-string v0, "CREATE INDEX idx_ai_path ON AudioItem (Path)"

    .line 45
    .line 46
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 47
    .line 48
    .line 49
    :catch_2
    const/4 v0, 0x1

    .line 50
    return v0
.end method

.method public repairTidalAudioInfoTable()Z
    .locals 3

    .line 1
    :try_start_0
    const-string v0, "CREATE TABLE IF NOT EXISTS TidalAudioInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT, belongto TEXT, id TEXT, name TEXT, artist TEXT, artistId INTEGER, album TEXT, albumId INTEGER, coverUrl TEXT, audioQuality TEXT, duration INTEGER, replayGain REAL, peak REAL, allowStreaming INTEGER, streamReady INTEGER, premiumStreamingOnly INTEGER, trackNumber INTEGER, volumeNumber INTEGER, popularity INTEGER, url TEXT, isrc TEXT, editable INTEGER, explicit INTEGER, itemId TEXT)"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/activeandroid/ActiveAndroid;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "TidalAudioInfo"

    .line 7
    .line 8
    const-string v1, "itemId"

    .line 9
    .line 10
    const-string v2, "TEXT"

    .line 11
    .line 12
    invoke-direct {p0, v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->createIfNeedColumn(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->mTidalAudioInfoTableExist:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    return v0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public restore(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 59

    move-object/from16 v1, p1

    .line 1
    const-string v2, ";"

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 2
    array-length v4, v2

    const/4 v5, 0x2

    if-eq v4, v5, :cond_1

    :cond_0
    const/4 v1, 0x0

    goto/16 :goto_21

    :cond_1
    const/4 v4, 0x0

    .line 3
    aget-object v5, v2, v4

    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v5

    const/4 v6, 0x1

    .line 4
    aget-object v2, v2, v6

    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v7

    const/16 v2, 0x64

    .line 5
    const-string v9, "albumname"

    const-string v10, "id"

    const-string v11, "artist"

    const-string v12, "name"

    const-string v13, " failed."

    const-string v14, "retore id "

    const-string v15, ""

    if-ne v5, v2, :cond_3

    .line 6
    :try_start_0
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    const-string v5, "SELECT * from DingFangAlbumAudioInfo where _id=?"

    new-array v6, v6, [Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v6, v4

    invoke-virtual {v2, v5, v6}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v2, :cond_2

    .line 7
    :try_start_1
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 8
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v18

    .line 9
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v20

    .line 10
    const-string v1, "kwid"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v21

    .line 11
    const-string v1, "albumid"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v22

    .line 12
    const-string v1, "artistid"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v24

    .line 13
    const-string v1, "trackno"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v26

    .line 14
    const-string v1, "price"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    .line 15
    const-string v3, "state"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    .line 16
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v30

    .line 17
    const-string v3, "playurl"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v31

    .line 18
    const-string v3, "testurl"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v32

    .line 19
    const-string v3, "totaltime"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v33

    .line 20
    const-string v3, "albumimg"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v34

    .line 21
    const-string v3, "productid"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v35

    .line 22
    const-string v3, "tafid"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v37

    .line 23
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v39

    .line 24
    const-string v3, "isFlac"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v40

    .line 25
    const-string v3, "samplebits"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v41

    .line 26
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    int-to-double v4, v1

    move-wide/from16 v27, v4

    move-object/from16 v17, v3

    invoke-direct/range {v17 .. v41}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(JLjava/lang/String;IJJIDILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;II)V

    :goto_0
    move-object/from16 v16, v3

    :goto_1
    move-object v3, v2

    goto/16 :goto_1d

    :catchall_0
    move-exception v0

    move-object v1, v0

    move-object v3, v2

    goto/16 :goto_20

    :catch_0
    move-exception v0

    move-object v1, v0

    goto/16 :goto_1e

    .line 27
    :cond_2
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_2
    move-object v3, v2

    :goto_3
    const/16 v16, 0x0

    goto/16 :goto_1d

    :catchall_1
    move-exception v0

    move-object v1, v0

    const/4 v3, 0x0

    goto/16 :goto_20

    :catch_1
    move-exception v0

    move-object v1, v0

    const/4 v2, 0x0

    goto/16 :goto_1e

    :cond_3
    const/16 v2, 0x65

    if-ne v5, v2, :cond_5

    .line 28
    :try_start_2
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    const-string v3, "SELECT * from DingFingSearchAudioInfo where _id=?"

    new-array v5, v6, [Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v5, v4

    invoke-virtual {v2, v3, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz v2, :cond_4

    .line 29
    :try_start_3
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    if-eqz v3, :cond_4

    .line 30
    const-string v1, "artistname"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v18

    .line 31
    const-string v1, "albumimg"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v19

    .line 32
    const-string v1, "contentid"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v20

    .line 33
    const-string v1, "kuwoid"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v22

    .line 34
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v24

    .line 35
    const-string v1, "state"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v25

    .line 36
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v26

    .line 37
    const-string v1, "artistid"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v27

    .line 38
    const-string v1, "type"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v29

    .line 39
    const-string v1, "albumid"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v31

    .line 40
    const-string v1, "imgurl"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v33

    .line 41
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    move-object/from16 v17, v1

    invoke-direct/range {v17 .. v33}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;)V

    :goto_4
    move-object/from16 v16, v1

    goto/16 :goto_1

    .line 42
    :cond_4
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto/16 :goto_2

    :cond_5
    const/16 v2, 0x6f

    .line 43
    const-string v3, "artistId"

    const-string v4, "duration"

    const-string v6, "albumId"

    if-ne v5, v2, :cond_7

    .line 44
    :try_start_4
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    const-string v5, "SELECT * from DingFingCustomAudioInfo where _id=?"

    const/4 v10, 0x1

    new-array v10, v10, [Ljava/lang/String;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    aput-object v7, v10, v8

    invoke-virtual {v2, v5, v10}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-eqz v2, :cond_6

    .line 45
    :try_start_5
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v5

    if-eqz v5, :cond_6

    .line 46
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v24

    .line 47
    const-string v1, "audioCategoryId"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v22

    .line 48
    const-string v1, "artistname"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v18

    .line 49
    const-string v1, "trackId"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v20

    .line 50
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v23

    .line 51
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v29

    .line 52
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v25

    .line 53
    const-string v1, "albumImage"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v19

    .line 54
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v27

    .line 55
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    move-object/from16 v17, v1

    invoke-direct/range {v17 .. v30}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;JJJ)V

    goto/16 :goto_4

    .line 56
    :cond_6
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto/16 :goto_2

    :cond_7
    const/4 v2, 0x2

    .line 57
    const-string v9, "style"

    move-object/from16 v19, v4

    const-string v4, "album"

    if-ne v5, v2, :cond_e

    .line 58
    :try_start_6
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    const-string v3, "SELECT * from PathbaseAudioInfo where _id=?"

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    aput-object v6, v5, v7

    invoke-virtual {v2, v3, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-eqz v2, :cond_d

    .line 59
    :try_start_7
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    if-eqz v3, :cond_d

    .line 60
    const-string v1, "display_name"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v24

    .line 61
    const-string v1, "uri"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v20

    .line 62
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v21

    .line 63
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v22

    .line 64
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v23

    .line 65
    const-string v1, "start_location"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v25

    .line 66
    const-string v1, "length"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v29

    .line 67
    const-string v1, "audio_index"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v26

    .line 68
    const-string v1, "form_where"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 69
    const-string v3, "main_file"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v28

    .line 70
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsOpenMmqFunction()Z

    move-result v3

    if-eqz v3, :cond_8

    .line 71
    const-string v3, "IsMmqEncoding"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v4

    move/from16 v30, v4

    goto :goto_5

    :cond_8
    const/16 v30, 0x0

    .line 72
    :goto_5
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_9

    :goto_6
    move-object/from16 v27, v3

    goto :goto_7

    .line 73
    :cond_9
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    goto :goto_6

    .line 74
    :cond_a
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_b

    goto :goto_6

    .line 75
    :cond_b
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_c

    goto :goto_6

    :cond_c
    const/16 v27, 0x0

    .line 76
    :goto_7
    const-string v1, "AlbumArtist"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v31

    .line 77
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v3

    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v19

    move-object/from16 v18, v1

    invoke-direct/range {v18 .. v31}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;IILjava/lang/String;)V

    goto/16 :goto_4

    .line 78
    :cond_d
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto/16 :goto_2

    :cond_e
    const/16 v2, 0x6e

    if-ne v5, v2, :cond_14

    .line 79
    :try_start_8
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    const-string v3, "SELECT * from HttpAudioInfo where _id=?"

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    aput-object v6, v5, v7

    invoke-virtual {v2, v3, v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    if-eqz v2, :cond_13

    .line 80
    :try_start_9
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    if-eqz v3, :cond_13

    .line 81
    const-string v1, "display_name"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v23

    .line 82
    const-string v1, "uri"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v19

    .line 83
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v20

    .line 84
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v21

    .line 85
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v22

    .line 86
    const-string v1, "start_location"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v24

    .line 87
    const-string v1, "length"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    .line 88
    const-string v1, "audio_index"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v25

    .line 89
    const-string v1, "form_where"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 90
    const-string v3, "main_file"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v27

    .line 91
    const-string v3, "args"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    .line 92
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_f

    :goto_8
    move-object/from16 v26, v3

    goto :goto_9

    .line 93
    :cond_f
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_10

    goto :goto_8

    .line 94
    :cond_10
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    goto :goto_8

    .line 95
    :cond_11
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    goto :goto_8

    :cond_12
    const/16 v26, 0x0

    .line 96
    :goto_9
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v3

    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v18

    move-object/from16 v17, v1

    invoke-direct/range {v17 .. v29}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;ILjava/lang/String;)V

    goto/16 :goto_4

    .line 97
    :cond_13
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    goto/16 :goto_2

    .line 98
    :cond_14
    const-string v2, "url"

    move-object/from16 v21, v9

    const-string v9, "isrc"

    move-object/from16 v22, v13

    const-string v13, "trackNumber"

    const-string v1, "allowStreaming"

    move-object/from16 v23, v14

    const-string v14, "audioQuality"

    move-object/from16 v24, v9

    const-string v9, "coverUrl"

    move-object/from16 v25, v2

    const/16 v2, 0x66

    if-ne v5, v2, :cond_1b

    .line 99
    :try_start_a
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    const-string v5, "SELECT * from TidalAudioInfo where _id=?"

    move-object/from16 v26, v1

    move-object/from16 v20, v13

    const/4 v13, 0x1

    new-array v1, v13, [Ljava/lang/String;

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    aput-object v7, v1, v8

    invoke-virtual {v2, v5, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    if-eqz v2, :cond_1a

    .line 100
    :try_start_b
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v1

    if-eqz v1, :cond_1a

    .line 101
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v28

    .line 102
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    .line 103
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v30

    .line 104
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v31

    .line 105
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v33

    .line 106
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v34

    .line 107
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v36

    .line 108
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v37

    move-object/from16 v1, v19

    .line 109
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v38

    .line 110
    const-string v1, "replayGain"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getDouble(I)D

    move-result-wide v39

    .line 111
    const-string v1, "peak"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getDouble(I)D

    move-result-wide v41

    move-object/from16 v1, v26

    .line 112
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_15

    const/16 v43, 0x1

    goto :goto_a

    :cond_15
    const/16 v43, 0x0

    .line 113
    :goto_a
    const-string v1, "streamReady"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    if-ne v1, v3, :cond_16

    const/16 v44, 0x1

    goto :goto_b

    :cond_16
    const/16 v44, 0x0

    .line 114
    :goto_b
    const-string v1, "premiumStreamingOnly"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    move-object/from16 v13, v20

    if-ne v1, v3, :cond_17

    const/16 v45, 0x1

    goto :goto_c

    :cond_17
    const/16 v45, 0x0

    .line 115
    :goto_c
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v46

    .line 116
    const-string v1, "volumeNumber"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v47

    .line 117
    const-string v1, "popularity"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v48

    move-object/from16 v1, v25

    .line 118
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v49

    move-object/from16 v1, v24

    .line 119
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v50

    .line 120
    const-string v1, "editable"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_18

    const/16 v51, 0x1

    goto :goto_d

    :cond_18
    const/16 v51, 0x0

    .line 121
    :goto_d
    const-string v1, "explicit"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    if-ne v1, v3, :cond_19

    const/16 v52, 0x1

    goto :goto_e

    :cond_19
    const/16 v52, 0x0

    .line 122
    :goto_e
    const-string v1, "itemId"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v53

    .line 123
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    move-object/from16 v27, v1

    invoke-direct/range {v27 .. v53}, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;IDDZZZIIILjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V

    goto/16 :goto_4

    .line 124
    :cond_1a
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v4, v23

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, p1

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, v22

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    goto/16 :goto_2

    :cond_1b
    move-object v2, v1

    move-object/from16 v20, v13

    move-object/from16 v1, v19

    move-object/from16 v54, v22

    move-object/from16 v55, v24

    const/16 v13, 0x67

    move-object/from16 v26, v2

    .line 125
    const-string v2, "sampleRate"

    if-ne v5, v13, :cond_1e

    .line 126
    :try_start_c
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v5

    const-string v13, "SELECT * from QobuzAudioInfo where _id=?"

    move-object/from16 v22, v1

    move-object/from16 v19, v2

    const/4 v2, 0x1

    new-array v1, v2, [Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v7, 0x0

    aput-object v2, v1, v7

    invoke-virtual {v5, v13, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    if-eqz v2, :cond_1d

    .line 127
    :try_start_d
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v1

    if-eqz v1, :cond_1d

    .line 128
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v28

    .line 129
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    .line 130
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v30

    .line 131
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v31

    .line 132
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v33

    .line 133
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v34

    .line 134
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v35

    .line 135
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v36

    move-object/from16 v1, v22

    .line 136
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v37

    move-object/from16 v13, v26

    .line 137
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1c

    move-object/from16 v1, v20

    const/16 v38, 0x1

    goto :goto_f

    :cond_1c
    move-object/from16 v1, v20

    const/16 v38, 0x0

    .line 138
    :goto_f
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v39

    move-object/from16 v1, v25

    .line 139
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v40

    move-object/from16 v1, v55

    .line 140
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v41

    move-object/from16 v1, v19

    .line 141
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getDouble(I)D

    move-result-wide v42

    .line 142
    const-string v1, "bitDepth"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getDouble(I)D

    move-result-wide v44

    .line 143
    const-string v1, "channel"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v46

    .line 144
    const-string v1, "version"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v47

    .line 145
    const-string v1, "itemId"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v48

    .line 146
    new-instance v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    move-object/from16 v27, v1

    invoke-direct/range {v27 .. v48}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZILjava/lang/String;Ljava/lang/String;DDILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 147
    :cond_1d
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v4, v23

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, p1

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, v54

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    goto/16 :goto_2

    :cond_1e
    move-object/from16 v19, v3

    move-object/from16 v3, v20

    move-object/from16 v56, v25

    move-object/from16 v13, v26

    move-object/from16 v22, v54

    move-object/from16 v24, v55

    move-object/from16 v20, v2

    const/16 v2, 0x6a

    if-ne v5, v2, :cond_24

    .line 148
    :try_start_e
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v2

    const-string v5, "SELECT * from SonyAudioInfo where _id=?"

    move-object/from16 v25, v3

    move-object/from16 v26, v13

    const/4 v3, 0x1

    new-array v13, v3, [Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const/4 v7, 0x0

    aput-object v3, v13, v7

    invoke-virtual {v2, v5, v13}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    if-eqz v2, :cond_23

    .line 149
    :try_start_f
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    if-eqz v3, :cond_23

    .line 150
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v28

    .line 151
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    .line 152
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v30

    .line 153
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v31

    .line 154
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v32

    .line 155
    const-string v3, "composer"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v33

    .line 156
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v34

    .line 157
    const-string v3, "workName"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v35

    .line 158
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v36

    .line 159
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v37

    move-object/from16 v3, v26

    .line 160
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1f

    const/16 v39, 0x1

    goto :goto_10

    :cond_1f
    const/16 v39, 0x0

    .line 161
    :goto_10
    const-string v1, "free"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    if-ne v1, v3, :cond_20

    const/16 v38, 0x1

    goto :goto_11

    :cond_20
    const/16 v38, 0x0

    .line 162
    :goto_11
    const-string v1, "grade"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v41

    move-object/from16 v13, v25

    .line 163
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v42

    .line 164
    const-string v1, "cdNo"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v40

    move-object/from16 v1, v20

    .line 165
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v43

    .line 166
    const-string v1, "sampleSize"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v45

    .line 167
    const-string v1, "size"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v46

    .line 168
    const-string v1, "auditionUrl"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v47

    move-object/from16 v1, v24

    .line 169
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v48

    .line 170
    const-string v1, "resourceExists"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_21

    const/16 v49, 0x1

    goto :goto_12

    :cond_21
    const/16 v49, 0x0

    .line 171
    :goto_12
    const-string v1, "format"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v50

    .line 172
    const-string v1, "hiresFlag"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_22

    const/16 v51, 0x1

    goto :goto_13

    :cond_22
    const/16 v51, 0x0

    .line 173
    :goto_13
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    move-object/from16 v27, v1

    invoke-direct/range {v27 .. v51}, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZIIIJILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V

    goto/16 :goto_4

    .line 174
    :cond_23
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v4, v23

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, p1

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, v22

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_0
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    goto/16 :goto_2

    :cond_24
    move-object/from16 v2, p1

    move-object/from16 v26, v13

    move-object/from16 v54, v22

    move-object/from16 v57, v24

    move-object/from16 v22, v14

    move-object/from16 v14, v20

    move-object/from16 v20, v3

    move-object/from16 v3, v23

    const/16 v13, 0x6b

    if-ne v5, v13, :cond_27

    .line 175
    :try_start_10
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v5

    const-string v13, "SELECT * from SonyLocalAudioInfo where _id=?"

    move-object/from16 v23, v3

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v7, 0x0

    aput-object v2, v3, v7

    invoke-virtual {v5, v13, v3}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_1
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    if-eqz v2, :cond_26

    .line 176
    :try_start_11
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    if-eqz v3, :cond_26

    .line 177
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v20

    .line 178
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v21

    .line 179
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v22

    .line 180
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v23

    .line 181
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v24

    .line 182
    const-string v3, "composer"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v25

    .line 183
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v26

    .line 184
    const-string v3, "workName"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v27

    .line 185
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v28

    .line 186
    const-string v1, "size"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v33

    .line 187
    const-string v1, "path"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    .line 188
    const-string v1, "exist"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_25

    const/16 v30, 0x1

    goto :goto_14

    :cond_25
    const/16 v30, 0x0

    .line 189
    :goto_14
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v32

    .line 190
    const-string v1, "format"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v31

    .line 191
    new-instance v1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    move-object/from16 v19, v1

    invoke-direct/range {v19 .. v33}, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 192
    :cond_26
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v13, v23

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, p1

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, v54

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_0
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    goto/16 :goto_2

    :cond_27
    move-object v13, v3

    const v3, 0x134b09e

    if-ne v5, v3, :cond_2d

    .line 193
    :try_start_12
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v3

    const-string v5, "SELECT * from StreamAudioInfo where _id=?"

    move-object/from16 v23, v13

    const/4 v2, 0x1

    new-array v13, v2, [Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v7, 0x0

    aput-object v2, v13, v7

    invoke-virtual {v3, v5, v13}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_1
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    if-eqz v2, :cond_2c

    .line 194
    :try_start_13
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    if-eqz v3, :cond_2c

    .line 195
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v28

    .line 196
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    .line 197
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v30

    .line 198
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v31

    .line 199
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v32

    .line 200
    const-string v3, "composer"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v33

    .line 201
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v34

    .line 202
    const-string v3, "workName"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v35

    move-object/from16 v3, v22

    .line 203
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v36

    .line 204
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v37

    move-object/from16 v13, v26

    .line 205
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_28

    const/16 v39, 0x1

    goto :goto_15

    :cond_28
    const/16 v39, 0x0

    .line 206
    :goto_15
    const-string v1, "free"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    if-ne v1, v3, :cond_29

    const/16 v38, 0x1

    goto :goto_16

    :cond_29
    const/16 v38, 0x0

    .line 207
    :goto_16
    const-string v1, "grade"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v41

    move-object/from16 v1, v20

    .line 208
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v42

    .line 209
    const-string v1, "cdNo"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v40

    .line 210
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v43

    .line 211
    const-string v1, "sampleSize"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v45

    .line 212
    const-string v1, "size"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v46

    move-object/from16 v14, v57

    .line 213
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v48

    .line 214
    const-string v1, "resourceExists"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_2a

    const/16 v49, 0x1

    goto :goto_17

    :cond_2a
    const/16 v49, 0x0

    .line 215
    :goto_17
    const-string v1, "format"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v50

    .line 216
    const-string v1, "hiresFlag"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_2b

    move-object/from16 v1, v56

    const/16 v51, 0x1

    goto :goto_18

    :cond_2b
    move-object/from16 v1, v56

    const/16 v51, 0x0

    .line 217
    :goto_18
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v52

    .line 218
    new-instance v1, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    const-string v47, ""

    move-object/from16 v27, v1

    invoke-direct/range {v27 .. v52}, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZIIIJILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V

    goto/16 :goto_4

    .line 219
    :cond_2c
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v4, v23

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, p1

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, v54

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_0
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    goto/16 :goto_2

    :cond_2d
    move-object/from16 v23, v13

    move-object/from16 v3, v22

    move-object/from16 v13, v26

    move-object/from16 v58, v54

    move-object/from16 v2, v56

    move-object/from16 v24, v57

    const/16 v14, 0x68

    if-eq v5, v14, :cond_2f

    const/16 v14, 0x69

    if-ne v5, v14, :cond_2e

    goto :goto_19

    :cond_2e
    const/4 v3, 0x0

    goto/16 :goto_3

    .line 220
    :cond_2f
    :goto_19
    :try_start_14
    invoke-static {}, Lcom/activeandroid/ActiveAndroid;->getDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v14

    move/from16 v22, v5

    const-string v5, "SELECT * from OnlineSourceAudioInfo where _id=?"

    move-object/from16 v25, v2

    move-object/from16 v26, v13

    const/4 v2, 0x1

    new-array v13, v2, [Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v7, 0x0

    aput-object v2, v13, v7

    invoke-virtual {v14, v5, v13}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_1
    .catchall {:try_start_14 .. :try_end_14} :catchall_1

    if-eqz v2, :cond_32

    .line 221
    :try_start_15
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v5

    if-eqz v5, :cond_32

    .line 222
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v29

    .line 223
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v30

    .line 224
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v31

    move-object/from16 v5, v19

    .line 225
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v2, v5}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v32

    .line 226
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v34

    .line 227
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v35

    move-object/from16 v4, v21

    .line 228
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v36

    .line 229
    const-string v4, "styleId"

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v37

    .line 230
    invoke-interface {v2, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v38

    .line 231
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v39

    .line 232
    const-string v3, "startLocation"

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v3

    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v40

    .line 233
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v41

    move-object/from16 v1, v26

    .line 234
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_30

    move-object/from16 v1, v25

    const/16 v42, 0x1

    goto :goto_1a

    :cond_30
    move-object/from16 v1, v25

    const/16 v42, 0x0

    .line 235
    :goto_1a
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v43

    move-object/from16 v1, v20

    .line 236
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v44

    move-object/from16 v1, v24

    .line 237
    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v45

    .line 238
    const-string v1, "fromWhere"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v46

    .line 239
    const-string v1, "mainFile"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v47

    .line 240
    const-string v1, "args"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v48

    .line 241
    const-string v1, "VirtualPath"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v49

    .line 242
    const-string v1, "LyricPath"

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v1

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v1

    const/16 v3, 0x69

    move/from16 v4, v22

    if-ne v4, v3, :cond_31

    .line 243
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v3

    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    :goto_1b
    move-object/from16 v28, v3

    goto :goto_1c

    .line 244
    :cond_31
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v3

    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v3

    goto :goto_1b

    .line 245
    :goto_1c
    new-instance v3, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    move-object/from16 v27, v3

    invoke-direct/range {v27 .. v49}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 246
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;->setLyricPath(Ljava/lang/String;)V

    goto/16 :goto_0

    .line 247
    :cond_32
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v4, v23

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, p1

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v4, v58

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_0
    .catchall {:try_start_15 .. :try_end_15} :catchall_0

    goto/16 :goto_2

    :goto_1d
    if-eqz v3, :cond_33

    .line 248
    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    :cond_33
    move-object/from16 v3, v16

    goto :goto_1f

    .line 249
    :goto_1e
    :try_start_16
    const-string v3, "AudioInfoDatabasePersis"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "restore: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 250
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_0

    if-eqz v2, :cond_34

    .line 251
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    :cond_34
    const/4 v3, 0x0

    :goto_1f
    return-object v3

    :goto_20
    if-eqz v3, :cond_35

    invoke-interface {v3}, Landroid/database/Cursor;->close()V

    .line 252
    :cond_35
    throw v1

    :goto_21
    return-object v1
.end method

.method public save(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Ljava/lang/String;
    .locals 3

    .line 1
    instance-of v0, p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, p2

    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->logger:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "save audio "

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p2, " failed because of no target."

    .line 37
    .line 38
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object v1

    .line 49
    :cond_1
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 50
    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 54
    .line 55
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveAlbumAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    return-object p1

    .line 60
    :cond_2
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 61
    .line 62
    if-eqz p2, :cond_3

    .line 63
    .line 64
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;

    .line 65
    .line 66
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveSearchAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingSearchAudioInfo;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    return-object p1

    .line 71
    :cond_3
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 72
    .line 73
    if-eqz p2, :cond_4

    .line 74
    .line 75
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;

    .line 76
    .line 77
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveCustomAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCustomAudioInfo;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_4
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 83
    .line 84
    if-eqz p2, :cond_5

    .line 85
    .line 86
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 87
    .line 88
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->savePathbaseAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1

    .line 93
    :cond_5
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 94
    .line 95
    if-eqz p2, :cond_6

    .line 96
    .line 97
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 98
    .line 99
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveHttpAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1

    .line 104
    :cond_6
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 105
    .line 106
    if-eqz p2, :cond_7

    .line 107
    .line 108
    check-cast v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    .line 109
    .line 110
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveTidalAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1

    .line 115
    :cond_7
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 116
    .line 117
    if-eqz p2, :cond_8

    .line 118
    .line 119
    check-cast v0, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;

    .line 120
    .line 121
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveQobuzAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/qobuz/QobuzAudioInfo;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    return-object p1

    .line 126
    :cond_8
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 127
    .line 128
    if-eqz p2, :cond_9

    .line 129
    .line 130
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 131
    .line 132
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveSonyAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    return-object p1

    .line 137
    :cond_9
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 138
    .line 139
    if-eqz p2, :cond_a

    .line 140
    .line 141
    check-cast v0, Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;

    .line 142
    .line 143
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveStreamAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/stream/StreamAudioInfo;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    return-object p1

    .line 148
    :cond_a
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 149
    .line 150
    if-eqz p2, :cond_b

    .line 151
    .line 152
    check-cast v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;

    .line 153
    .line 154
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveOnlineSourceAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceAudioInfo;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    return-object p1

    .line 159
    :cond_b
    instance-of p2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 160
    .line 161
    if-eqz p2, :cond_c

    .line 162
    .line 163
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 164
    .line 165
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->saveSonyLocalAudioInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    return-object p1

    .line 170
    :cond_c
    return-object v1
.end method

.method public supportType()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/AudioInfoDatabasePersistence;->sSupportType:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public type()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
