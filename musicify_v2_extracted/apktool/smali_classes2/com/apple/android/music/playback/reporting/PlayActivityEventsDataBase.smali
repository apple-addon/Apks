.class public Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;
.super Landroid/database/sqlite/SQLiteOpenHelper;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase$EventEntry;
    }
.end annotation


# static fields
.field private static final DB_VERSION:I = 0x12

.field private static final SQL_CREATE_EVENTS_TABLE:Ljava/lang/String; = "CREATE TABLE IF NOT EXISTS pafevents (_id INTEGER PRIMARY KEY, containerType INTEGER NOT NULL, containerAdamId INTEGER NOT NULL, containerCloudAlbumId TEXT, playlistCloudId INTEGER NOT NULL, universalLibraryId TEXT, playlistGlobalId TEXT, playlistVersionHash TEXT, stationId TEXT, stationHash TEXT, itemType INTEGER NOT NULL, itemMediaType INTEGER NOT NULL, itemCloudId INTEGER NOT NULL, itemPurchaseId INTEGER NOT NULL, itemSubscriptionId INTEGER NOT NULL, itemLyricsId TEXT, itemDuration INTEGER NOT NULL, itemStartPosition INTEGER NOT NULL, itemEndPosition INTEGER NOT NULL, eventType INTEGER NOT NULL, eventEndReasonType INTEGER NOT NULL, eventReasonHintType INTEGER NOT NULL, offline INTEGER NOT NULL, subscriptionEnabled INTEGER NOT NULL, featureName TEXT, storeFrontId TEXT, persistentId INTEGER NOT NULL, universalId BLOB, timestamp INTEGER NOT NULL, timeZoneOffset INTEGER NOT NULL, privateEnabled INTEGER NOT NULL, recommendationId TEXT, timedMetadata BLOB, trackInfo BLOB, clientAppPackageName TEXT, clientAppVersion TEXT, displayType TEXT, lyricsLanguage TEXT, audioVariantIndex TEXT, playMode TEXT, audioQualityProvided TEXT, audioQualityTargeted TEXT, reportingAdamId INTEGER, debug TEXT, userPreferenceLyricsSyllable INTEGER, displayTransliteration INTEGER, displayTranslation INTEGER, attenuationAvailable INTEGER, vocalAttenuationDurationMs INTEGER, isCollaborative INTEGER );"

.field private static final SQL_DROP_EVENTS_TABLE:Ljava/lang/String; = "DROP TABLE IF EXISTS pafevents"

.field private static final SQL_UNREPORTED_EVENTS_QUERY:Ljava/lang/String; = "SELECT * FROM pafevents"

.field public static final TAG:Ljava/lang/String; = "PlayActivityEventsDataBase"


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
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlayActivityDatabaseName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v1, 0x0

    .line 10
    const/16 v2, 0x12

    .line 11
    .line 12
    invoke-direct {p0, v0, p1, v1, v2}, Landroid/database/sqlite/SQLiteOpenHelper;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private runMigration17OrThrow(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 1
    const/4 p0, 0x1

    .line 2
    :try_start_0
    const-string v0, "ALTER TABLE pafevents ADD COLUMN \"universalLibraryId\" TEXT"

    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move v0, p0

    .line 14
    :goto_0
    :try_start_1
    const-string v1, "ALTER TABLE pafevents ADD COLUMN \"isCollaborative\" INTEGER;"

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/database/SQLException; {:try_start_1 .. :try_end_1} :catch_1

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :catch_1
    move-exception p1

    .line 21
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    :goto_1
    if-gt v0, p0, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    new-instance p0, Landroid/database/SQLException;

    .line 30
    .line 31
    const-string p1, "could not upgrade columns for version 17"

    .line 32
    .line 33
    invoke-direct {p0, p1}, Landroid/database/SQLException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0
.end method

.method private upgradeColumns(Landroid/database/sqlite/SQLiteDatabase;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/database/SQLException;
        }
    .end annotation

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"displayType\" INTEGER;"

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"lyricsLanguage\" TEXT;"

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/16 v0, 0xb

    .line 17
    .line 18
    if-ne p2, v0, :cond_1

    .line 19
    .line 20
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"playMode\" INTEGER;"

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    const/16 v0, 0xc

    .line 27
    .line 28
    if-ne p2, v0, :cond_2

    .line 29
    .line 30
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"audioQualityProvided\" TEXT;"

    .line 31
    .line 32
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"audioQualityTargeted\" TEXT;"

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"audioVariantIndex\" TEXT;"

    .line 41
    .line 42
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"debug\" TEXT;"

    .line 46
    .line 47
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    const/16 v0, 0xd

    .line 52
    .line 53
    if-ne p2, v0, :cond_3

    .line 54
    .line 55
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"reportingAdamId\" INTEGER;"

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_3
    const/16 v0, 0xe

    .line 62
    .line 63
    if-ne p2, v0, :cond_4

    .line 64
    .line 65
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"userPreferenceLyricsSyllable\" INTEGER;"

    .line 66
    .line 67
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_4
    const/16 v0, 0xf

    .line 72
    .line 73
    if-ne p2, v0, :cond_5

    .line 74
    .line 75
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"attenuationAvailable\" INTEGER;"

    .line 76
    .line 77
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"vocalAttenuationDurationMs\" INTEGER;"

    .line 81
    .line 82
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_5
    const/16 v0, 0x10

    .line 87
    .line 88
    if-ne p2, v0, :cond_6

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_6
    const/16 v0, 0x11

    .line 92
    .line 93
    if-ne p2, v0, :cond_7

    .line 94
    .line 95
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;->runMigration17OrThrow(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_7
    const/16 p0, 0x12

    .line 100
    .line 101
    if-ne p2, p0, :cond_8

    .line 102
    .line 103
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"displayTransliteration\" INTEGER;"

    .line 104
    .line 105
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string p0, "ALTER TABLE pafevents ADD COLUMN \"displayTranslation\" INTEGER;"

    .line 109
    .line 110
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :cond_8
    :goto_0
    return-void
.end method

.method private static uuidFromByteArray([B)Ljava/util/UUID;
    .locals 5

    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x10

    .line 3
    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-static {p0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance v0, Ljava/util/UUID;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getLong()J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getLong()J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method private static uuidToByteArray(Ljava/util/UUID;)[B
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const/16 v0, 0x10

    .line 6
    .line 7
    new-array v0, v0, [B

    .line 8
    .line 9
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Ljava/util/UUID;->getMostSignificantBits()J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method


# virtual methods
.method public deleteAllEvents()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "pafevents"

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public deleteEventsWithPersistentIDs(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :try_start_0
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/Integer;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const-string v1, "pafevents"

    .line 26
    .line 27
    const-string v2, "_id=?"

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    filled-new-array {v0}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v1, v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception p0

    .line 42
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public getUnreportedEvents()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "SELECT * FROM pafevents"

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-interface {p0}, Landroid/database/Cursor;->getCount()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_c

    .line 26
    .line 27
    :cond_0
    new-instance v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v2, "containerType"

    .line 33
    .line 34
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, "containerAdamId"

    .line 46
    .line 47
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 52
    .line 53
    .line 54
    move-result-wide v2

    .line 55
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 56
    .line 57
    .line 58
    const-string v2, "containerCloudAlbumId"

    .line 59
    .line 60
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->containerCloudAlbumId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 69
    .line 70
    .line 71
    const-string v2, "playlistCloudId"

    .line 72
    .line 73
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 78
    .line 79
    .line 80
    move-result-wide v2

    .line 81
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 82
    .line 83
    .line 84
    const-string v2, "universalLibraryId"

    .line 85
    .line 86
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->cloudLibraryUniversalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 95
    .line 96
    .line 97
    const-string v2, "playlistGlobalId"

    .line 98
    .line 99
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistGlobalId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 108
    .line 109
    .line 110
    const-string v2, "playlistVersionHash"

    .line 111
    .line 112
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v2

    .line 116
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playlistVersionHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 121
    .line 122
    .line 123
    const-string v2, "stationId"

    .line 124
    .line 125
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 134
    .line 135
    .line 136
    const-string v2, "stationHash"

    .line 137
    .line 138
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->stationHash(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 147
    .line 148
    .line 149
    const-string v2, "itemType"

    .line 150
    .line 151
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 160
    .line 161
    .line 162
    const-string v2, "itemMediaType"

    .line 163
    .line 164
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemMediaType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 173
    .line 174
    .line 175
    const-string v2, "itemCloudId"

    .line 176
    .line 177
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 182
    .line 183
    .line 184
    move-result-wide v2

    .line 185
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemCloudId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 186
    .line 187
    .line 188
    const-string v2, "itemPurchaseId"

    .line 189
    .line 190
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 195
    .line 196
    .line 197
    move-result-wide v2

    .line 198
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemPurchaseId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 199
    .line 200
    .line 201
    const-string v2, "itemSubscriptionId"

    .line 202
    .line 203
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 208
    .line 209
    .line 210
    move-result-wide v2

    .line 211
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemSubscriptionId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 212
    .line 213
    .line 214
    const-string v2, "itemLyricsId"

    .line 215
    .line 216
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemLyricsId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 225
    .line 226
    .line 227
    const-string v2, "itemDuration"

    .line 228
    .line 229
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 234
    .line 235
    .line 236
    move-result-wide v2

    .line 237
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemDuration(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 238
    .line 239
    .line 240
    const-string v2, "itemStartPosition"

    .line 241
    .line 242
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 243
    .line 244
    .line 245
    move-result v2

    .line 246
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 247
    .line 248
    .line 249
    move-result-wide v2

    .line 250
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemStartPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 251
    .line 252
    .line 253
    const-string v2, "itemEndPosition"

    .line 254
    .line 255
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 256
    .line 257
    .line 258
    move-result v2

    .line 259
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 260
    .line 261
    .line 262
    move-result-wide v2

    .line 263
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->itemEndPosition(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 264
    .line 265
    .line 266
    const-string v2, "eventType"

    .line 267
    .line 268
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 273
    .line 274
    .line 275
    move-result v2

    .line 276
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 277
    .line 278
    .line 279
    const-string v2, "eventEndReasonType"

    .line 280
    .line 281
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventEndReasonType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 290
    .line 291
    .line 292
    const-string v2, "eventReasonHintType"

    .line 293
    .line 294
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->eventReasonHintType(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 303
    .line 304
    .line 305
    const-string v2, "offline"

    .line 306
    .line 307
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 308
    .line 309
    .line 310
    move-result v2

    .line 311
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 312
    .line 313
    .line 314
    move-result v2

    .line 315
    const/4 v3, 0x0

    .line 316
    const/4 v4, 0x1

    .line 317
    if-lez v2, :cond_1

    .line 318
    .line 319
    move v2, v4

    .line 320
    goto :goto_0

    .line 321
    :cond_1
    move v2, v3

    .line 322
    :goto_0
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->offline(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 323
    .line 324
    .line 325
    const-string v2, "subscriptionEnabled"

    .line 326
    .line 327
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 328
    .line 329
    .line 330
    move-result v2

    .line 331
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 332
    .line 333
    .line 334
    move-result v2

    .line 335
    if-lez v2, :cond_2

    .line 336
    .line 337
    move v2, v4

    .line 338
    goto :goto_1

    .line 339
    :cond_2
    move v2, v3

    .line 340
    :goto_1
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->subscriptionEnabled(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 341
    .line 342
    .line 343
    const-string v2, "featureName"

    .line 344
    .line 345
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->featureName(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 354
    .line 355
    .line 356
    const-string v2, "storeFrontId"

    .line 357
    .line 358
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 359
    .line 360
    .line 361
    move-result v2

    .line 362
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->storeFrontId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 367
    .line 368
    .line 369
    const-string v2, "persistentId"

    .line 370
    .line 371
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 376
    .line 377
    .line 378
    move-result-wide v5

    .line 379
    invoke-virtual {v1, v5, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->persistentId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 380
    .line 381
    .line 382
    const-string v2, "timestamp"

    .line 383
    .line 384
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 389
    .line 390
    .line 391
    move-result-wide v5

    .line 392
    invoke-virtual {v1, v5, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timestamp(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 393
    .line 394
    .line 395
    const-string v2, "timeZoneOffset"

    .line 396
    .line 397
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 398
    .line 399
    .line 400
    move-result v2

    .line 401
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timeZoneOffset(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 406
    .line 407
    .line 408
    const-string v2, "privateEnabled"

    .line 409
    .line 410
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 411
    .line 412
    .line 413
    move-result v2

    .line 414
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 415
    .line 416
    .line 417
    move-result v2

    .line 418
    if-lez v2, :cond_3

    .line 419
    .line 420
    move v2, v4

    .line 421
    goto :goto_2

    .line 422
    :cond_3
    move v2, v3

    .line 423
    :goto_2
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->privateEnabled(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 424
    .line 425
    .line 426
    const-string v2, "recommendationId"

    .line 427
    .line 428
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v2

    .line 436
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->recommendationId(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 437
    .line 438
    .line 439
    const-string v2, "timedMetadata"

    .line 440
    .line 441
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 442
    .line 443
    .line 444
    move-result v2

    .line 445
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->timeMetadata([B)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 450
    .line 451
    .line 452
    const-string v2, "displayType"

    .line 453
    .line 454
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 455
    .line 456
    .line 457
    move-result v2

    .line 458
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 459
    .line 460
    .line 461
    move-result-wide v5

    .line 462
    invoke-virtual {v1, v5, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayType(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 463
    .line 464
    .line 465
    const-string v2, "lyricsLanguage"

    .line 466
    .line 467
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 468
    .line 469
    .line 470
    move-result v2

    .line 471
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v2

    .line 475
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->lyricsLanguage(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 476
    .line 477
    .line 478
    const-string v2, "audioVariantIndex"

    .line 479
    .line 480
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 481
    .line 482
    .line 483
    move-result v2

    .line 484
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 485
    .line 486
    .line 487
    move-result v2

    .line 488
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioVariantIndex(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 489
    .line 490
    .line 491
    const-string v2, "reportingAdamId"

    .line 492
    .line 493
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 494
    .line 495
    .line 496
    move-result v2

    .line 497
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 498
    .line 499
    .line 500
    move-result-wide v5

    .line 501
    invoke-virtual {v1, v5, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->reportingAdamId(J)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 502
    .line 503
    .line 504
    const-string v2, "userPreferenceLyricsSyllable"

    .line 505
    .line 506
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 507
    .line 508
    .line 509
    move-result v2

    .line 510
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 511
    .line 512
    .line 513
    move-result v2

    .line 514
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->userPreferenceLyricsSyllable(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 515
    .line 516
    .line 517
    const-string v2, "displayTransliteration"

    .line 518
    .line 519
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 520
    .line 521
    .line 522
    move-result v2

    .line 523
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 524
    .line 525
    .line 526
    move-result v2

    .line 527
    if-lez v2, :cond_4

    .line 528
    .line 529
    move v2, v4

    .line 530
    goto :goto_3

    .line 531
    :cond_4
    move v2, v3

    .line 532
    :goto_3
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayTransliteration(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 533
    .line 534
    .line 535
    const-string v2, "displayTranslation"

    .line 536
    .line 537
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 538
    .line 539
    .line 540
    move-result v2

    .line 541
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 542
    .line 543
    .line 544
    move-result v2

    .line 545
    if-lez v2, :cond_5

    .line 546
    .line 547
    move v2, v4

    .line 548
    goto :goto_4

    .line 549
    :cond_5
    move v2, v3

    .line 550
    :goto_4
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->displayTranslation(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 551
    .line 552
    .line 553
    const-string v2, "attenuationAvailable"

    .line 554
    .line 555
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 556
    .line 557
    .line 558
    move-result v2

    .line 559
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 560
    .line 561
    .line 562
    move-result v2

    .line 563
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->attenuationAvailable(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 564
    .line 565
    .line 566
    const-string v2, "vocalAttenuationDurationMs"

    .line 567
    .line 568
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 569
    .line 570
    .line 571
    move-result v2

    .line 572
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 573
    .line 574
    .line 575
    move-result v2

    .line 576
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->vocalAttenuationDurationMs(I)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 577
    .line 578
    .line 579
    const-string v2, "universalId"

    .line 580
    .line 581
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 582
    .line 583
    .line 584
    move-result v2

    .line 585
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 586
    .line 587
    .line 588
    move-result-object v2

    .line 589
    if-eqz v2, :cond_6

    .line 590
    .line 591
    invoke-static {v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;->uuidFromByteArray([B)Ljava/util/UUID;

    .line 592
    .line 593
    .line 594
    move-result-object v2

    .line 595
    iput-object v2, v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->universalId:Ljava/util/UUID;

    .line 596
    .line 597
    goto :goto_5

    .line 598
    :catchall_0
    move-exception v0

    .line 599
    goto/16 :goto_7

    .line 600
    .line 601
    :catch_0
    move-exception v1

    .line 602
    goto/16 :goto_6

    .line 603
    .line 604
    :cond_6
    :goto_5
    const-string v2, "trackInfo"

    .line 605
    .line 606
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 607
    .line 608
    .line 609
    move-result v2

    .line 610
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 611
    .line 612
    .line 613
    move-result-object v2

    .line 614
    if-eqz v2, :cond_7

    .line 615
    .line 616
    new-instance v5, Ljava/io/ObjectInputStream;

    .line 617
    .line 618
    new-instance v6, Ljava/io/ByteArrayInputStream;

    .line 619
    .line 620
    invoke-direct {v6, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 621
    .line 622
    .line 623
    invoke-direct {v5, v6}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V

    .line 624
    .line 625
    .line 626
    invoke-virtual {v5}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 627
    .line 628
    .line 629
    move-result-object v2

    .line 630
    check-cast v2, Ljava/util/Map;

    .line 631
    .line 632
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->trackInfo(Ljava/util/Map;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 633
    .line 634
    .line 635
    :cond_7
    const-string v2, "clientAppPackageName"

    .line 636
    .line 637
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 638
    .line 639
    .line 640
    move-result v2

    .line 641
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v2

    .line 645
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->clientAppPackageName(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 646
    .line 647
    .line 648
    const-string v2, "clientAppVersion"

    .line 649
    .line 650
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 651
    .line 652
    .line 653
    move-result v2

    .line 654
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v2

    .line 658
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->clientAppVersion(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 659
    .line 660
    .line 661
    const-string v2, "playMode"

    .line 662
    .line 663
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 664
    .line 665
    .line 666
    move-result v2

    .line 667
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 668
    .line 669
    .line 670
    move-result-object v2

    .line 671
    if-eqz v2, :cond_8

    .line 672
    .line 673
    new-instance v5, Ljava/io/ObjectInputStream;

    .line 674
    .line 675
    new-instance v6, Ljava/io/ByteArrayInputStream;

    .line 676
    .line 677
    invoke-direct {v6, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 678
    .line 679
    .line 680
    invoke-direct {v5, v6}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v5}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    check-cast v2, Ljava/util/Map;

    .line 688
    .line 689
    iput-object v2, v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->playMode:Ljava/util/Map;

    .line 690
    .line 691
    :cond_8
    const-string v2, "audioQualityProvided"

    .line 692
    .line 693
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 694
    .line 695
    .line 696
    move-result v2

    .line 697
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getBlob(I)[B

    .line 698
    .line 699
    .line 700
    move-result-object v2

    .line 701
    if-eqz v2, :cond_9

    .line 702
    .line 703
    new-instance v5, Ljava/io/ObjectInputStream;

    .line 704
    .line 705
    new-instance v6, Ljava/io/ByteArrayInputStream;

    .line 706
    .line 707
    invoke-direct {v6, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 708
    .line 709
    .line 710
    invoke-direct {v5, v6}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V

    .line 711
    .line 712
    .line 713
    invoke-virtual {v5}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object v5

    .line 717
    check-cast v5, Ljava/util/Map;

    .line 718
    .line 719
    iput-object v5, v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityProvided:Ljava/util/Map;

    .line 720
    .line 721
    :cond_9
    const-string v5, "audioQualityTargeted"

    .line 722
    .line 723
    invoke-interface {p0, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 724
    .line 725
    .line 726
    move-result v5

    .line 727
    invoke-interface {p0, v5}, Landroid/database/Cursor;->getBlob(I)[B

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    if-eqz v2, :cond_a

    .line 732
    .line 733
    new-instance v2, Ljava/io/ObjectInputStream;

    .line 734
    .line 735
    new-instance v6, Ljava/io/ByteArrayInputStream;

    .line 736
    .line 737
    invoke-direct {v6, v5}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 738
    .line 739
    .line 740
    invoke-direct {v2, v6}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V

    .line 741
    .line 742
    .line 743
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 744
    .line 745
    .line 746
    move-result-object v2

    .line 747
    check-cast v2, Ljava/util/Map;

    .line 748
    .line 749
    iput-object v2, v1, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->audioQualityTargeted:Ljava/util/Map;

    .line 750
    .line 751
    :cond_a
    const-string v2, "debug"

    .line 752
    .line 753
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 754
    .line 755
    .line 756
    move-result v2

    .line 757
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v2

    .line 761
    invoke-virtual {v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->debugInformation(Ljava/lang/String;)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 762
    .line 763
    .line 764
    const-string v2, "isCollaborative"

    .line 765
    .line 766
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 767
    .line 768
    .line 769
    move-result v2

    .line 770
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 771
    .line 772
    .line 773
    move-result v2

    .line 774
    if-lez v2, :cond_b

    .line 775
    .line 776
    move v3, v4

    .line 777
    :cond_b
    invoke-virtual {v1, v3}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->isCollaborative(Z)Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;

    .line 778
    .line 779
    .line 780
    invoke-virtual {v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventBuilder;->build()Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 781
    .line 782
    .line 783
    move-result-object v1

    .line 784
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 785
    .line 786
    .line 787
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 788
    .line 789
    .line 790
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 791
    if-nez v1, :cond_0

    .line 792
    .line 793
    :cond_c
    invoke-interface {p0}, Landroid/database/Cursor;->isClosed()Z

    .line 794
    .line 795
    .line 796
    move-result v1

    .line 797
    if-nez v1, :cond_d

    .line 798
    .line 799
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 800
    .line 801
    .line 802
    return-object v0

    .line 803
    :goto_6
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 804
    .line 805
    .line 806
    invoke-interface {p0}, Landroid/database/Cursor;->isClosed()Z

    .line 807
    .line 808
    .line 809
    move-result v1

    .line 810
    if-nez v1, :cond_d

    .line 811
    .line 812
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 813
    .line 814
    .line 815
    :cond_d
    return-object v0

    .line 816
    :goto_7
    invoke-interface {p0}, Landroid/database/Cursor;->isClosed()Z

    .line 817
    .line 818
    .line 819
    move-result v1

    .line 820
    if-nez v1, :cond_e

    .line 821
    .line 822
    invoke-interface {p0}, Landroid/database/Cursor;->close()V

    .line 823
    .line 824
    .line 825
    :cond_e
    throw v0
.end method

.method public onCreate(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    .line 1
    const-string p0, "CREATE TABLE IF NOT EXISTS pafevents (_id INTEGER PRIMARY KEY, containerType INTEGER NOT NULL, containerAdamId INTEGER NOT NULL, containerCloudAlbumId TEXT, playlistCloudId INTEGER NOT NULL, universalLibraryId TEXT, playlistGlobalId TEXT, playlistVersionHash TEXT, stationId TEXT, stationHash TEXT, itemType INTEGER NOT NULL, itemMediaType INTEGER NOT NULL, itemCloudId INTEGER NOT NULL, itemPurchaseId INTEGER NOT NULL, itemSubscriptionId INTEGER NOT NULL, itemLyricsId TEXT, itemDuration INTEGER NOT NULL, itemStartPosition INTEGER NOT NULL, itemEndPosition INTEGER NOT NULL, eventType INTEGER NOT NULL, eventEndReasonType INTEGER NOT NULL, eventReasonHintType INTEGER NOT NULL, offline INTEGER NOT NULL, subscriptionEnabled INTEGER NOT NULL, featureName TEXT, storeFrontId TEXT, persistentId INTEGER NOT NULL, universalId BLOB, timestamp INTEGER NOT NULL, timeZoneOffset INTEGER NOT NULL, privateEnabled INTEGER NOT NULL, recommendationId TEXT, timedMetadata BLOB, trackInfo BLOB, clientAppPackageName TEXT, clientAppVersion TEXT, displayType TEXT, lyricsLanguage TEXT, audioVariantIndex TEXT, playMode TEXT, audioQualityProvided TEXT, audioQualityTargeted TEXT, reportingAdamId INTEGER, debug TEXT, userPreferenceLyricsSyllable INTEGER, displayTransliteration INTEGER, displayTranslation INTEGER, attenuationAvailable INTEGER, vocalAttenuationDurationMs INTEGER, isCollaborative INTEGER );"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onUpgrade(Landroid/database/sqlite/SQLiteDatabase;II)V
    .locals 0

    .line 1
    if-lt p2, p3, :cond_0

    .line 2
    .line 3
    goto :goto_2

    .line 4
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    .line 5
    .line 6
    .line 7
    :goto_0
    add-int/lit8 p2, p2, 0x1

    .line 8
    .line 9
    if-gt p2, p3, :cond_1

    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;->upgradeColumns(Landroid/database/sqlite/SQLiteDatabase;I)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p0

    .line 16
    goto :goto_3

    .line 17
    :catch_0
    move-exception p2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_1
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 30
    .line 31
    .line 32
    const-string p2, "DROP TABLE IF EXISTS pafevents"

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;->onCreate(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 38
    .line 39
    .line 40
    :goto_2
    return-void

    .line 41
    :goto_3
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 42
    .line 43
    .line 44
    throw p0
.end method

.method public recordEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :try_start_0
    new-instance v0, Landroid/content/ContentValues;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "containerType"

    .line 11
    .line 12
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 13
    .line 14
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 19
    .line 20
    .line 21
    const-string v1, "containerAdamId"

    .line 22
    .line 23
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 24
    .line 25
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "containerCloudAlbumId"

    .line 33
    .line 34
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v1, "playlistCloudId"

    .line 40
    .line 41
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 42
    .line 43
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 48
    .line 49
    .line 50
    const-string v1, "universalLibraryId"

    .line 51
    .line 52
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudLibraryUniversalId:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v1, "playlistGlobalId"

    .line 58
    .line 59
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v1, "playlistVersionHash"

    .line 65
    .line 66
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v1, "stationId"

    .line 72
    .line 73
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v1, "stationHash"

    .line 79
    .line 80
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationHash:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v1, "itemType"

    .line 86
    .line 87
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 88
    .line 89
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 94
    .line 95
    .line 96
    const-string v1, "itemMediaType"

    .line 97
    .line 98
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemMediaType:I

    .line 99
    .line 100
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 105
    .line 106
    .line 107
    const-string v1, "itemCloudId"

    .line 108
    .line 109
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemCloudId:J

    .line 110
    .line 111
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 116
    .line 117
    .line 118
    const-string v1, "itemPurchaseId"

    .line 119
    .line 120
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemPurchaseId:J

    .line 121
    .line 122
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 127
    .line 128
    .line 129
    const-string v1, "itemSubscriptionId"

    .line 130
    .line 131
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemSubscriptionId:J

    .line 132
    .line 133
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 138
    .line 139
    .line 140
    const-string v1, "itemLyricsId"

    .line 141
    .line 142
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemLyricsId:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string v1, "itemDuration"

    .line 148
    .line 149
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemDuration:J

    .line 150
    .line 151
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 156
    .line 157
    .line 158
    const-string v1, "itemStartPosition"

    .line 159
    .line 160
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemStartPosition:J

    .line 161
    .line 162
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 167
    .line 168
    .line 169
    const-string v1, "itemEndPosition"

    .line 170
    .line 171
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemEndPosition:J

    .line 172
    .line 173
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 178
    .line 179
    .line 180
    const-string v1, "eventType"

    .line 181
    .line 182
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 183
    .line 184
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 189
    .line 190
    .line 191
    const-string v1, "eventEndReasonType"

    .line 192
    .line 193
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventEndReasonType:I

    .line 194
    .line 195
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 200
    .line 201
    .line 202
    const-string v1, "eventReasonHintType"

    .line 203
    .line 204
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventReasonHintType:I

    .line 205
    .line 206
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 211
    .line 212
    .line 213
    const-string v1, "offline"

    .line 214
    .line 215
    iget-boolean v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->offline:Z

    .line 216
    .line 217
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 222
    .line 223
    .line 224
    const-string v1, "subscriptionEnabled"

    .line 225
    .line 226
    iget-boolean v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->subscriptionEnabled:Z

    .line 227
    .line 228
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 233
    .line 234
    .line 235
    const-string v1, "featureName"

    .line 236
    .line 237
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->featureName:Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    const-string v1, "storeFrontId"

    .line 243
    .line 244
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->storeFrontId:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    const-string v1, "persistentId"

    .line 250
    .line 251
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 252
    .line 253
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 258
    .line 259
    .line 260
    const-string v1, "timestamp"

    .line 261
    .line 262
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timestamp:J

    .line 263
    .line 264
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 269
    .line 270
    .line 271
    const-string v1, "timeZoneOffset"

    .line 272
    .line 273
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timeZoneOffset:I

    .line 274
    .line 275
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 280
    .line 281
    .line 282
    const-string v1, "privateEnabled"

    .line 283
    .line 284
    iget-boolean v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->privateEnabled:Z

    .line 285
    .line 286
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 291
    .line 292
    .line 293
    const-string v1, "recommendationId"

    .line 294
    .line 295
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->recommendationId:Ljava/lang/String;

    .line 296
    .line 297
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    const-string v1, "timedMetadata"

    .line 301
    .line 302
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 303
    .line 304
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 305
    .line 306
    .line 307
    const-string v1, "displayType"

    .line 308
    .line 309
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayType:J

    .line 310
    .line 311
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 316
    .line 317
    .line 318
    const-string v1, "lyricsLanguage"

    .line 319
    .line 320
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->lyricsLanguage:Ljava/lang/String;

    .line 321
    .line 322
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    const-string v1, "audioVariantIndex"

    .line 326
    .line 327
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioVariantIndex:I

    .line 328
    .line 329
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 334
    .line 335
    .line 336
    const-string v1, "reportingAdamId"

    .line 337
    .line 338
    iget-wide v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->reportingAdamId:J

    .line 339
    .line 340
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 345
    .line 346
    .line 347
    const-string v1, "userPreferenceLyricsSyllable"

    .line 348
    .line 349
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->userPreferenceLyricsSyllable:I

    .line 350
    .line 351
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 356
    .line 357
    .line 358
    const-string v1, "displayTransliteration"

    .line 359
    .line 360
    iget-boolean v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTransliteration:Z

    .line 361
    .line 362
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 367
    .line 368
    .line 369
    const-string v1, "displayTranslation"

    .line 370
    .line 371
    iget-boolean v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTranslation:Z

    .line 372
    .line 373
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 374
    .line 375
    .line 376
    move-result-object v2

    .line 377
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 378
    .line 379
    .line 380
    const-string v1, "attenuationAvailable"

    .line 381
    .line 382
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->attenuationAvailable:I

    .line 383
    .line 384
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 385
    .line 386
    .line 387
    move-result-object v2

    .line 388
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 389
    .line 390
    .line 391
    const-string v1, "vocalAttenuationDurationMs"

    .line 392
    .line 393
    iget v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->vocalAttenuationDurationMs:I

    .line 394
    .line 395
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 400
    .line 401
    .line 402
    iget-object v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->universalId:Ljava/util/UUID;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 403
    .line 404
    const-string v2, "universalId"

    .line 405
    .line 406
    if-nez v1, :cond_0

    .line 407
    .line 408
    :try_start_1
    invoke-virtual {v0, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 409
    .line 410
    .line 411
    goto :goto_0

    .line 412
    :cond_0
    invoke-static {v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;->uuidToByteArray(Ljava/util/UUID;)[B

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 417
    .line 418
    .line 419
    :goto_0
    iget-object v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 420
    .line 421
    const-string v2, "trackInfo"

    .line 422
    .line 423
    if-nez v1, :cond_1

    .line 424
    .line 425
    :try_start_2
    invoke-virtual {v0, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    goto :goto_1

    .line 429
    :cond_1
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 430
    .line 431
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 432
    .line 433
    .line 434
    new-instance v3, Ljava/io/ObjectOutputStream;

    .line 435
    .line 436
    invoke-direct {v3, v1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 437
    .line 438
    .line 439
    iget-object v4, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;

    .line 440
    .line 441
    invoke-virtual {v3, v4}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 449
    .line 450
    .line 451
    :goto_1
    const-string v1, "clientAppPackageName"

    .line 452
    .line 453
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppPackageName:Ljava/lang/String;

    .line 454
    .line 455
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 456
    .line 457
    .line 458
    const-string v1, "clientAppVersion"

    .line 459
    .line 460
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppVersion:Ljava/lang/String;

    .line 461
    .line 462
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    iget-object v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 466
    .line 467
    const-string v2, "playMode"

    .line 468
    .line 469
    if-nez v1, :cond_2

    .line 470
    .line 471
    :try_start_3
    invoke-virtual {v0, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 472
    .line 473
    .line 474
    goto :goto_2

    .line 475
    :cond_2
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 476
    .line 477
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 478
    .line 479
    .line 480
    new-instance v3, Ljava/io/ObjectOutputStream;

    .line 481
    .line 482
    invoke-direct {v3, v1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 483
    .line 484
    .line 485
    iget-object v4, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 486
    .line 487
    invoke-virtual {v3, v4}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 491
    .line 492
    .line 493
    move-result-object v1

    .line 494
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 495
    .line 496
    .line 497
    :goto_2
    const-string v1, "debug"

    .line 498
    .line 499
    iget-object v2, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->debugInformation:Ljava/lang/String;

    .line 500
    .line 501
    invoke-virtual {v0, v1, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    iget-object v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 505
    .line 506
    const-string v2, "audioQualityProvided"

    .line 507
    .line 508
    if-nez v1, :cond_3

    .line 509
    .line 510
    :try_start_4
    invoke-virtual {v0, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    goto :goto_3

    .line 514
    :cond_3
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 515
    .line 516
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 517
    .line 518
    .line 519
    new-instance v3, Ljava/io/ObjectOutputStream;

    .line 520
    .line 521
    invoke-direct {v3, v1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 522
    .line 523
    .line 524
    iget-object v4, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 525
    .line 526
    invoke-virtual {v3, v4}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 530
    .line 531
    .line 532
    move-result-object v1

    .line 533
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 534
    .line 535
    .line 536
    :goto_3
    iget-object v1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 537
    .line 538
    if-nez v1, :cond_4

    .line 539
    .line 540
    invoke-virtual {v0, v2}, Landroid/content/ContentValues;->putNull(Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    goto :goto_4

    .line 544
    :cond_4
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    .line 545
    .line 546
    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 547
    .line 548
    .line 549
    new-instance v2, Ljava/io/ObjectOutputStream;

    .line 550
    .line 551
    invoke-direct {v2, v1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 552
    .line 553
    .line 554
    iget-object v3, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 555
    .line 556
    invoke-virtual {v2, v3}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 557
    .line 558
    .line 559
    const-string v2, "audioQualityTargeted"

    .line 560
    .line 561
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 562
    .line 563
    .line 564
    move-result-object v1

    .line 565
    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    .line 566
    .line 567
    .line 568
    :goto_4
    const-string v1, "isCollaborative"

    .line 569
    .line 570
    iget-boolean p1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->isCollaborative:Z

    .line 571
    .line 572
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 573
    .line 574
    .line 575
    move-result-object p1

    .line 576
    invoke-virtual {v0, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 577
    .line 578
    .line 579
    const-string p1, "pafevents"

    .line 580
    .line 581
    const/4 v1, 0x0

    .line 582
    invoke-virtual {p0, p1, v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->insertOrThrow(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 583
    .line 584
    .line 585
    return-void

    .line 586
    :catch_0
    move-exception p0

    .line 587
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    return-void
.end method
