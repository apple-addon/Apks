.class final Lcom/apple/android/music/playback/player/PlayerPersistenceHelper;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final PROPERTIES_FILE_NAME:Ljava/lang/String; = "properties"

.field private static final TAG:Ljava/lang/String; = "PlayerPersistenceHelper"

.field private static final TIMESTAMP_DELTA:J = 0x2932e00L

.field private static final VERSION:I = 0x1


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static loadState(Lcom/apple/android/music/playback/player/MediaPlayerContext;J)J
    .locals 8

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlayerStorageDirectory()Ljava/io/File;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_6

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/io/File;->canWrite()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_1
    new-instance v2, Landroid/util/AtomicFile;

    .line 22
    .line 23
    new-instance v3, Ljava/io/File;

    .line 24
    .line 25
    const-string v4, "properties"

    .line 26
    .line 27
    invoke-direct {v3, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v2, v3}, Landroid/util/AtomicFile;-><init>(Ljava/io/File;)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    :try_start_0
    new-instance v3, Ljava/io/ObjectInputStream;

    .line 35
    .line 36
    invoke-virtual {v2}, Landroid/util/AtomicFile;->openRead()Ljava/io/FileInputStream;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-direct {v3, v2}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_6
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 41
    .line 42
    .line 43
    :try_start_1
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->readInt()I

    .line 44
    .line 45
    .line 46
    move-result p0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    const/4 v2, 0x1

    .line 48
    if-eq p0, v2, :cond_2

    .line 49
    .line 50
    :try_start_2
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 51
    .line 52
    .line 53
    :catch_0
    return-wide v0

    .line 54
    :cond_2
    :try_start_3
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->readLong()J

    .line 55
    .line 56
    .line 57
    move-result-wide v4

    .line 58
    cmp-long p0, v4, p1

    .line 59
    .line 60
    if-eqz p0, :cond_3

    .line 61
    .line 62
    const-string p0, "invalid id: %d"

    .line 63
    .line 64
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 73
    .line 74
    .line 75
    :try_start_4
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 76
    .line 77
    .line 78
    :catch_1
    return-wide v0

    .line 79
    :catchall_0
    move-exception p0

    .line 80
    goto :goto_0

    .line 81
    :catch_2
    move-object p0, v3

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    :try_start_5
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->readLong()J

    .line 84
    .line 85
    .line 86
    move-result-wide p0

    .line 87
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->readLong()J

    .line 88
    .line 89
    .line 90
    move-result-wide v4

    .line 91
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 92
    .line 93
    .line 94
    move-result-wide v6
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 95
    sub-long/2addr v6, v4

    .line 96
    const-wide/32 v4, 0x2932e00

    .line 97
    .line 98
    .line 99
    cmp-long p2, v6, v4

    .line 100
    .line 101
    if-lez p2, :cond_4

    .line 102
    .line 103
    :try_start_6
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3

    .line 104
    .line 105
    .line 106
    :catch_3
    return-wide v0

    .line 107
    :cond_4
    :try_start_7
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_4

    .line 108
    .line 109
    .line 110
    :catch_4
    return-wide p0

    .line 111
    :catchall_1
    move-exception p1

    .line 112
    move-object v3, p0

    .line 113
    move-object p0, p1

    .line 114
    :goto_0
    if-eqz v3, :cond_5

    .line 115
    .line 116
    :try_start_8
    invoke-virtual {v3}, Ljava/io/ObjectInputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_5

    .line 117
    .line 118
    .line 119
    :catch_5
    :cond_5
    throw p0

    .line 120
    :catch_6
    :goto_1
    if-eqz p0, :cond_6

    .line 121
    .line 122
    :try_start_9
    invoke-virtual {p0}, Ljava/io/ObjectInputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_7

    .line 123
    .line 124
    .line 125
    :catch_7
    :cond_6
    :goto_2
    return-wide v0
.end method

.method public static saveState(Lcom/apple/android/music/playback/player/MediaPlayerContext;JJ)V
    .locals 5

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getPlayerStorageDirectory()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->canWrite()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Landroid/util/AtomicFile;

    .line 15
    .line 16
    new-instance v1, Ljava/io/File;

    .line 17
    .line 18
    const-string v2, "properties"

    .line 19
    .line 20
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {v0, v1}, Landroid/util/AtomicFile;-><init>(Ljava/io/File;)V

    .line 24
    .line 25
    .line 26
    :try_start_0
    invoke-virtual {v0}, Landroid/util/AtomicFile;->startWrite()Ljava/io/FileOutputStream;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :try_start_1
    new-instance v1, Ljava/io/ObjectOutputStream;

    .line 31
    .line 32
    invoke-direct {v1, p0}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 33
    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-virtual {v1, v2}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 37
    .line 38
    .line 39
    const-string v2, "saving: %d %d"

    .line 40
    .line 41
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-static {p3, p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    filled-new-array {v3, v4}, [Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1, p2}, Ljava/io/ObjectOutputStream;->writeLong(J)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, p3, p4}, Ljava/io/ObjectOutputStream;->writeLong(J)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 63
    .line 64
    .line 65
    move-result-wide p1

    .line 66
    invoke-virtual {v1, p1, p2}, Ljava/io/ObjectOutputStream;->writeLong(J)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/io/ObjectOutputStream;->flush()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p0}, Landroid/util/AtomicFile;->finishWrite(Ljava/io/FileOutputStream;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :catch_0
    const/4 p0, 0x0

    .line 77
    :catch_1
    invoke-virtual {v0, p0}, Landroid/util/AtomicFile;->failWrite(Ljava/io/FileOutputStream;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    :goto_0
    return-void
.end method
