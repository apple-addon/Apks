.class public final Lׅ/kc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/io0;
.implements Lׅ/om;
.implements Lׅ/in2;


# static fields
.field public static final A:Lׅ/kc0;

.field public static final B:Lׅ/kc0;

.field public static final H:Lׅ/kc0;

.field public static final K:Lׅ/kc0;

.field public static final X:Lׅ/kc0;

.field public static final x:Lׅ/kc0;

.field public static final y:Lׅ/kc0;

.field public static final Р:Lׅ/kc0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/kc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/kc0;->B:Lׅ/kc0;

    .line 7
    .line 8
    new-instance v0, Lׅ/kc0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/kc0;->A:Lׅ/kc0;

    .line 14
    .line 15
    new-instance v0, Lׅ/kc0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/kc0;->X:Lׅ/kc0;

    .line 21
    .line 22
    new-instance v0, Lׅ/kc0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/kc0;->x:Lׅ/kc0;

    .line 28
    .line 29
    new-instance v0, Lׅ/kc0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/kc0;->y:Lׅ/kc0;

    .line 35
    .line 36
    new-instance v0, Lׅ/kc0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/kc0;->K:Lׅ/kc0;

    .line 42
    .line 43
    new-instance v0, Lׅ/kc0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/kc0;->H:Lׅ/kc0;

    .line 49
    .line 50
    new-instance v0, Lׅ/kc0;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Lׅ/kc0;->Р:Lׅ/kc0;

    .line 56
    .line 57
    return-void
.end method

.method public static final B(I)Ljava/lang/String;
    .locals 7

    .line 1
    sget-object v0, Lׅ/ri1;->x:[Ljava/lang/String;

    .line 2
    .line 3
    const/high16 v0, 0x40000000    # 2.0f

    .line 4
    .line 5
    and-int/2addr v0, p0

    .line 6
    const-string v1, ""

    .line 7
    .line 8
    const-string v2, " DESC"

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    move-object v3, v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v3, v1

    .line 15
    :goto_0
    const v4, -0x40000001    # -1.9999999f

    .line 16
    .line 17
    .line 18
    and-int/2addr p0, v4

    .line 19
    const-string v4, "playlists.playlist COLLATE NOCASE "

    .line 20
    .line 21
    if-eqz p0, :cond_5

    .line 22
    .line 23
    const/4 v5, 0x1

    .line 24
    const-string v6, ", playlists.playlist COLLATE NOCASE "

    .line 25
    .line 26
    if-eq p0, v5, :cond_4

    .line 27
    .line 28
    const/4 v5, 0x2

    .line 29
    if-eq p0, v5, :cond_3

    .line 30
    .line 31
    const/4 v5, 0x3

    .line 32
    if-eq p0, v5, :cond_1

    .line 33
    .line 34
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :cond_1
    if-eqz v0, :cond_2

    .line 40
    .line 41
    move-object v1, v2

    .line 42
    :cond_2
    const-string p0, "playlists.mtime"

    .line 43
    .line 44
    invoke-static {p0, v1, v6, v1}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :cond_3
    const-string p0, "playlists.num_files"

    .line 50
    .line 51
    invoke-static {p0, v3, v6, v3}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_4
    const-string p0, "playlists.created_at"

    .line 57
    .line 58
    invoke-static {p0, v3, v6, v3}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_5
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method

.method public static final В(Landroid/content/Intent;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    const-string v1, "fromNotification"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/16 p0, 0x20

    .line 13
    .line 14
    return p0

    .line 15
    :cond_0
    return v0
.end method

.method public static Х(Landroid/database/sqlite/SQLiteDatabase;J)V
    .locals 6

    .line 1
    const-string v0, "playlists.duration"

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/u31;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "UPDATE playlists SET dur_meta="

    .line 8
    .line 9
    invoke-static {v1, v0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "dur_meta IS NOT "

    .line 14
    .line 15
    invoke-static {v2, v0}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    const-string v4, "RestPlaylists"

    .line 22
    .line 23
    cmp-long v5, p1, v2

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    filled-new-array {p1}, [Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string p2, "UPDATE playlists SET num_files=(SELECT COUNT(*) FROM playlist_entries WHERE playlist_id=playlists._id), duration=COALESCE((SELECT SUM(duration) FROM folder_files INNER JOIN playlist_entries ON playlist_entries.folder_file_id=folder_files._id AND playlist_id=playlists._id), 0) WHERE _id=? AND (num_files IS NOT (SELECT COUNT(*) FROM playlist_entries WHERE playlist_id=playlists._id) OR duration IS NOT COALESCE((SELECT SUM(duration) FROM folder_files INNER JOIN playlist_entries ON playlist_entries.folder_file_id=folder_files._id AND playlist_id=playlists._id), 0))"

    .line 36
    .line 37
    invoke-static {p0, v4, p2, p1}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    const-string p2, " WHERE _id=? AND "

    .line 41
    .line 42
    invoke-static {v1, p2, v0}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-static {p0, v4, p2, p1}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    const-string p2, "UPDATE folder_files SET in_playlist=1\n                                             WHERE folder_files._id IN (SELECT folder_file_id FROM playlist_entries WHERE playlist_id=?)\n                                             AND in_playlist IS NOT 1"

    .line 50
    .line 51
    invoke-static {p0, v4, p2, p1}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    const-string p1, "UPDATE playlists SET num_files=(SELECT COUNT(*) FROM playlist_entries WHERE playlist_id=playlists._id), duration=COALESCE((SELECT SUM(duration) FROM folder_files INNER JOIN playlist_entries ON playlist_entries.folder_file_id=folder_files._id AND playlist_id=playlists._id), 0) WHERE (num_files IS NOT (SELECT COUNT(*) FROM playlist_entries WHERE playlist_id=playlists._id) OR duration IS NOT COALESCE((SELECT SUM(duration) FROM folder_files INNER JOIN playlist_entries ON playlist_entries.folder_file_id=folder_files._id AND playlist_id=playlists._id), 0))"

    .line 56
    .line 57
    const/4 p2, 0x0

    .line 58
    invoke-static {p0, v4, p1, p2}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v1, " WHERE "

    .line 70
    .line 71
    invoke-static {p1, v1, v0}, Lׅ/fw1;->H(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-static {p0, v4, p1, p2}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 76
    .line 77
    .line 78
    const-string p1, "DELETE FROM folder_files WHERE user_added=0 AND folder_id IS NULL AND file_type=23 AND (SELECT _id FROM playlist_entries WHERE folder_file_id=folder_files._id) IS NULL"

    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string p1, "UPDATE folder_files SET in_playlist=1 WHERE in_playlist IS NOT 1 AND EXISTS(SELECT 1 FROM playlist_entries WHERE folder_file_id=folder_files._id)"

    .line 84
    .line 85
    invoke-static {p0, v4, p1, p2}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    const-string p1, "UPDATE folder_files SET in_playlist=0 WHERE in_playlist IS NOT 0 AND NOT EXISTS(SELECT 1 FROM playlist_entries WHERE folder_file_id=folder_files._id)"

    .line 89
    .line 90
    invoke-static {p0, v4, p1, p2}, Lׅ/qq0;->О(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public static х(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "lib"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v0, ".so"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-static {p0}, Ljava/lang/System;->mapLibraryName(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method


# virtual methods
.method public A(Ljava/lang/Object;)Lׅ/ii0;
    .locals 5

    .line 1
    check-cast p1, Lׅ/ln1;

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    const-wide/32 v3, 0xea60

    .line 15
    .line 16
    .line 17
    :try_start_0
    invoke-virtual {p1, v3, v4}, Ljava/lang/Thread;->join(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    nop

    .line 22
    const/4 v0, 0x1

    .line 23
    :cond_0
    :goto_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move v2, v0

    .line 31
    :goto_1
    new-instance v0, Lׅ/ii0;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    invoke-direct {v0, p1, v2}, Lׅ/ii0;-><init>(ZZ)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public x()J
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public zza()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public А(ILjava/lang/Object;)Lׅ/jb2;
    .locals 4

    .line 1
    check-cast p2, Lׅ/ln1;

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Thread;->isAlive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance p1, Lׅ/jb2;

    .line 12
    .line 13
    invoke-direct {p1, v2, v2, v1}, Lׅ/jb2;-><init>(ZILjava/lang/Exception;)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object v0, p2, Lׅ/ln1;->р:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    new-instance p1, Lׅ/jb2;

    .line 27
    .line 28
    invoke-direct {p1, v2, v2, v1}, Lׅ/jb2;-><init>(ZILjava/lang/Exception;)V

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_1
    iget v0, p2, Lׅ/ln1;->Р:I

    .line 33
    .line 34
    add-int/2addr v0, p1

    .line 35
    iput v2, p2, Lׅ/ln1;->Р:I

    .line 36
    .line 37
    new-instance p1, Lׅ/jb2;

    .line 38
    .line 39
    :try_start_0
    iget-object v2, p2, Lׅ/ln1;->y:Lcom/auris/audioplayer/scanner/TagReader;

    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/auris/audioplayer/scanner/TagReader;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    move-exception v1

    .line 46
    :goto_0
    :try_start_1
    iget-object p2, p2, Lׅ/ln1;->K:Lׅ/k50;

    .line 47
    .line 48
    invoke-virtual {p2}, Lׅ/k50;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :catch_1
    move-exception p2

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    invoke-static {v1, p2}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move-object v1, p2

    .line 60
    :goto_1
    invoke-direct {p1, v3, v0, v1}, Lׅ/jb2;-><init>(ZILjava/lang/Exception;)V

    .line 61
    .line 62
    .line 63
    return-object p1
.end method
