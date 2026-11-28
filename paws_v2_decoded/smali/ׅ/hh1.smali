.class public final Lׅ/hh1;
.super Lׅ/me1;
.source "_"

# interfaces
.implements Lׅ/qg1;
.implements Lׅ/wf1;
.implements Lׅ/ng1;
.implements Lׅ/ef1;
.implements Lׅ/jg1;


# static fields
.field public static final a:[Ljava/lang/String;

.field public static final c:[Ljava/lang/String;

.field public static final С:[Ljava/lang/String;

.field public static final с:[Ljava/lang/String;


# instance fields
.field public final C:Lkotlin/Lazy;

.field public final O:Lׅ/gh1;

.field public final o:Lׅ/dd1;

.field public final о:Lׅ/au0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "COALESCE(title_tag,file_name)"

    .line 2
    .line 3
    const-string v1, "COALESCE(album,\'\')"

    .line 4
    .line 5
    const-string v2, "COALESCE(artist,\'\')"

    .line 6
    .line 7
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    sput-object v3, Lׅ/hh1;->С:[Ljava/lang/String;

    .line 12
    .line 13
    const-string v3, "COALESCE(folder_files.name,file_name)"

    .line 14
    .line 15
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sput-object v2, Lׅ/hh1;->c:[Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "COALESCE(CASE folder_files.album_artist_id WHEN 1000 THEN artist ELSE album_artist END,\'\')"

    .line 22
    .line 23
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lׅ/hh1;->с:[Ljava/lang/String;

    .line 28
    .line 29
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lׅ/hh1;->a:[Ljava/lang/String;

    .line 34
    .line 35
    return-void
.end method

.method public constructor <init>(Lׅ/gh1;)V
    .locals 1

    .line 1
    iget-object v0, p1, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lׅ/hh1;->O:Lׅ/gh1;

    .line 7
    .line 8
    new-instance p1, Lׅ/au0;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/hh1;->о:Lׅ/au0;

    .line 14
    .line 15
    new-instance p1, Lׅ/dd1;

    .line 16
    .line 17
    invoke-direct {p1, p0}, Lׅ/sh1;-><init>(Lׅ/ph1;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lׅ/hh1;->o:Lׅ/dd1;

    .line 21
    .line 22
    new-instance p1, Lׅ/qe1;

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    invoke-direct {p1, v0, p0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lׅ/hh1;->C:Lkotlin/Lazy;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final B0()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/je1;->g1()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final E([ILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)V
    .locals 1

    .line 1
    const/4 p2, 0x1

    .line 2
    const/4 v0, 0x0

    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const p3, 0x7f130009

    .line 6
    .line 7
    .line 8
    aput p3, p1, v0

    .line 9
    .line 10
    const p3, 0x7f130020

    .line 11
    .line 12
    .line 13
    aput p3, p1, p2

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const p3, 0x7f130007

    .line 17
    .line 18
    .line 19
    aput p3, p1, v0

    .line 20
    .line 21
    const p3, 0x7f13001b

    .line 22
    .line 23
    .line 24
    aput p3, p1, p2

    .line 25
    .line 26
    return-void
.end method

.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f080526

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->M0:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final H0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "file_name"

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final I(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final M0(Landroid/database/sqlite/SQLiteDatabase;J)J
    .locals 2

    .line 1
    const-string v0, "RestLibraryUtils"

    .line 2
    .line 3
    const-string v1, "SELECT folder_file_id FROM playlist_entries WHERE _id=?"

    .line 4
    .line 5
    invoke-static {v0, p1, v1, p2, p3}, Lׅ/i2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public final O(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "sort"

    .line 2
    .line 3
    return-object p1
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p1, Lׅ/a20;->о:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p1, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, ""

    .line 11
    .line 12
    :goto_0
    const-string p3, "playlist_entries INNER JOIN playlists ON playlists._id=playlist_id LEFT JOIN folder_files ON folder_files._id=folder_file_id LEFT JOIN folders ON folders._id=folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    iget-object p1, p0, Lׅ/hh1;->O:Lׅ/gh1;

    .line 21
    .line 22
    const-string p2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibrarySortable"

    .line 23
    .line 24
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lׅ/a20;->V:Lׅ/ci0;

    .line 28
    .line 29
    iget p1, p1, Lׅ/zf0;->А:I

    .line 30
    .line 31
    invoke-static {p1}, Lׅ/ta0;->А(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string p2, ", sort"

    .line 36
    .line 37
    invoke-static {p1, p2}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p4, Lׅ/cf1;->B:Ljava/lang/String;

    .line 42
    .line 43
    sget-object p1, Lׅ/gh1;->P:[Ljava/lang/String;

    .line 44
    .line 45
    return-object p1
.end method

.method public final R(I)Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p1, "playlist_entries.file_name"

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    const-string p1, "folder_files.title_tag"

    .line 11
    .line 12
    return-object p1
.end method

.method public final S(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;I)Z
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p2}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v8

    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    const/4 v10, 0x0

    .line 9
    cmp-long v11, v8, v3

    .line 10
    .line 11
    if-nez v11, :cond_0

    .line 12
    .line 13
    return v10

    .line 14
    :cond_0
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 15
    .line 16
    .line 17
    move-result-object v12

    .line 18
    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 22
    .line 23
    .line 24
    :try_start_0
    const-string v3, "playlist_entries"

    .line 25
    .line 26
    const-string v4, "playlist_entries._id"

    .line 27
    .line 28
    const-string v5, "sort"

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    move-object v1, p1

    .line 32
    move-object v2, p2

    .line 33
    move/from16 v7, p3

    .line 34
    .line 35
    invoke-static/range {v1 .. v7}, Lׅ/mr;->E(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-lez v1, :cond_2

    .line 40
    .line 41
    const-string v1, " _id=?"

    .line 42
    .line 43
    const-string v2, "UPDATE playlists SET mtime=CASE mtime WHEN 0 THEN 0 ELSE mtime+1 END, updated_at=? WHERE "

    .line 44
    .line 45
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v12, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    const-wide/16 v4, 0x3e8

    .line 58
    .line 59
    div-long/2addr v2, v4

    .line 60
    invoke-virtual {v1, v0, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 61
    .line 62
    .line 63
    if-eqz v11, :cond_1

    .line 64
    .line 65
    const/4 v2, 0x2

    .line 66
    invoke-virtual {v1, v2, v8, v9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 67
    .line 68
    .line 69
    :cond_1
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    .line 75
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 76
    .line 77
    .line 78
    return v0

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    goto :goto_0

    .line 81
    :cond_2
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 82
    .line 83
    .line 84
    return v10

    .line 85
    :goto_0
    invoke-virtual {v12}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 86
    .line 87
    .line 88
    throw v0
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlist_entries._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lׅ/a20;->о:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-string v1, " LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v1, ""

    .line 11
    .line 12
    :goto_0
    const-string v2, "playlist_entries LEFT JOIN folder_files ON folder_files._id=folder_file_id LEFT JOIN folders ON folders._id=folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    const-string v1, "playlist_id=?"

    .line 21
    .line 22
    invoke-virtual {p2, v1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1}, Lׅ/yy1;->у(Landroid/net/Uri;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    sget-object p1, Lׅ/a20;->P:Lׅ/mt1;

    .line 36
    .line 37
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 38
    .line 39
    if-nez p1, :cond_1

    .line 40
    .line 41
    const-string p1, " AND "

    .line 42
    .line 43
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string p1, "folder_files.cue_folder_id IS NULL"

    .line 47
    .line 48
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    iget-boolean p1, v0, Lׅ/hh;->А:Z

    .line 52
    .line 53
    if-nez p1, :cond_3

    .line 54
    .line 55
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 56
    .line 57
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 58
    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    sget-object p1, Lׅ/hh1;->c:[Ljava/lang/String;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    sget-object p1, Lׅ/hh1;->С:[Ljava/lang/String;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 68
    .line 69
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 70
    .line 71
    if-eqz p1, :cond_4

    .line 72
    .line 73
    sget-object p1, Lׅ/hh1;->a:[Ljava/lang/String;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    sget-object p1, Lׅ/hh1;->с:[Ljava/lang/String;

    .line 77
    .line 78
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 79
    .line 80
    .line 81
    const-string p1, "sort"

    .line 82
    .line 83
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 84
    .line 85
    sget-object p1, Lׅ/gh1;->P:[Ljava/lang/String;

    .line 86
    .line 87
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f0100e6

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hh1;->о:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d1(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Landroid/database/Cursor;
    .locals 6

    .line 1
    const-string v4, ""

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    const-string v2, "SELECT CASE WHEN folder_file_id IS NULL THEN COALESCE(folder_path,\'\')||file_name ELSE COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name) END AS _file_name, CASE WHEN folder_file_id IS NULL THEN file_name ELSE folder_files.title_tag END, COALESCE(albums.album, album_tag), COALESCE(artists.artist, artist_tag), folder_files.duration, folder_files.tag_status, folder_files.file_type, folder_files.folder_id, folder_files._id, folders.is_cue, folder_files.offset_ms, folder_files.track_number, folder_files.album_id, folder_files.artist_id, eq_preset_songs.preset_id, folder_files.updated_at, NULL, NULL, folder_files.rating, album_artists.album_artist, folder_files.album_artist_id, folder_files.wave, folder_files.last_pos, folder_files.url, folder_files.bit_rate, folder_files.replay_gain, (has_lyrics_tag OR lrc_files_id IS NOT NULL OR cached_lyrics_id IS NOT NULL AND cached_lyrics_loading_started_at IS NULL AND file_type!=23) AS _has_lyrics, in_playlist, substr((SELECT group_concat(g, \', \') FROM (SELECT genres.genre AS g FROM genre_entries INNER JOIN genres ON genres._id=genre_entries.genre_id WHERE genre_entries.folder_file_id=folder_files._id AND genre_entries.genre_id!=1000 ORDER BY genre_entries._id LIMIT 8)), 1, 128) FROM playlist_entries LEFT JOIN folder_files ON folder_files._id=playlist_entries.folder_file_id LEFT JOIN folders ON folders._id=folder_files.folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id LEFT JOIN eq_preset_songs ON eq_preset_songs.file_id=folder_files._id WHERE playlist_entries._id=?"

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    move-object v3, p2

    .line 9
    invoke-virtual/range {v0 .. v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->a:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "playlist_entries.file_name"

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, "COALESCE(folder_files.title_tag, playlist_entries.file_name) AS _title"

    .line 11
    .line 12
    return-object v0
.end method

.method public final i(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p3}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long p3, v1, v3

    .line 9
    .line 10
    if-eqz p3, :cond_4

    .line 11
    .line 12
    const-string p3, "playlist_id"

    .line 13
    .line 14
    invoke-static {p3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-virtual {p4, p3, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string p3, "file_name"

    .line 26
    .line 27
    invoke-static {p3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p4, p3}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    if-eqz p3, :cond_3

    .line 36
    .line 37
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-nez v5, :cond_0

    .line 42
    .line 43
    goto/16 :goto_4

    .line 44
    .line 45
    :cond_0
    invoke-static {p3}, Lׅ/ww0;->h(Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-nez v5, :cond_1

    .line 50
    .line 51
    const-string v5, ".m3u"

    .line 52
    .line 53
    invoke-static {p3, v5}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-nez v5, :cond_1

    .line 58
    .line 59
    const-string v5, ".m3u8"

    .line 60
    .line 61
    invoke-static {p3, v5}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-nez v5, :cond_1

    .line 66
    .line 67
    invoke-static {p3}, Lׅ/ww0;->e(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    if-eqz v5, :cond_3

    .line 72
    .line 73
    :cond_1
    const-string v5, "INSERT INTO folder_files (name, title_tag, artist_tag, track_number, tag_status,     track_tag, duration, updated_at, file_type,  file_created_at, created_at, meta) VALUES (?,    ?,         \'...\',      0, 1, 0,         0,        ?, 23, ?,               ?,          ?)"

    .line 74
    .line 75
    invoke-virtual {p2, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 80
    .line 81
    .line 82
    move-result-wide v6

    .line 83
    const/16 v8, 0x3e8

    .line 84
    .line 85
    int-to-long v8, v8

    .line 86
    div-long/2addr v6, v8

    .line 87
    invoke-virtual {v5, v0, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const/4 v8, 0x2

    .line 91
    invoke-virtual {v5, v8, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const/4 p3, 0x3

    .line 95
    invoke-virtual {v5, p3, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 96
    .line 97
    .line 98
    const/4 p3, 0x4

    .line 99
    invoke-virtual {v5, p3, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 100
    .line 101
    .line 102
    const/4 p3, 0x5

    .line 103
    invoke-virtual {v5, p3, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    const p3, 0x7f0809e6

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    const/4 p3, 0x6

    .line 121
    invoke-virtual {v5, p3, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 122
    .line 123
    .line 124
    :try_start_1
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 125
    .line 126
    .line 127
    move-result-wide v6

    .line 128
    cmp-long p1, v6, v3

    .line 129
    .line 130
    if-eqz p1, :cond_2

    .line 131
    .line 132
    const-string p1, "folder_file_id"

    .line 133
    .line 134
    invoke-static {p1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    move-result-object p3

    .line 142
    invoke-virtual {p4, p1, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :catchall_0
    move-exception p1

    .line 147
    goto :goto_3

    .line 148
    :catch_0
    move-exception p1

    .line 149
    goto :goto_1

    .line 150
    :cond_2
    :goto_0
    const-string p1, "SELECT MAX(sort) FROM playlist_entries WHERE playlist_id=?"

    .line 151
    .line 152
    invoke-virtual {p2, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1, v0, v1, v2}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 160
    .line 161
    .line 162
    move-result-wide v6

    .line 163
    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 164
    .line 165
    .line 166
    move-result-wide v6

    .line 167
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 168
    .line 169
    .line 170
    const-string p1, "sort"

    .line 171
    .line 172
    invoke-static {p1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    const-wide/16 v8, 0x1

    .line 177
    .line 178
    add-long/2addr v6, v8

    .line 179
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    invoke-virtual {p4, p1, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    .line 185
    .line 186
    goto :goto_2

    .line 187
    :goto_1
    :try_start_2
    const-string p3, "RestPlaylistsFiles"

    .line 188
    .line 189
    const-string v0, ""

    .line 190
    .line 191
    invoke-static {p3, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 192
    .line 193
    .line 194
    :goto_2
    invoke-interface {v5}, Ljava/io/Closeable;->close()V

    .line 195
    .line 196
    .line 197
    goto :goto_4

    .line 198
    :goto_3
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 199
    :catchall_1
    move-exception p2

    .line 200
    invoke-static {v5, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 201
    .line 202
    .line 203
    throw p2

    .line 204
    :cond_3
    :goto_4
    const-string p1, "playlist_entries"

    .line 205
    .line 206
    const/4 p3, 0x0

    .line 207
    invoke-virtual {p2, p1, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 208
    .line 209
    .line 210
    move-result-wide p3

    .line 211
    cmp-long p1, p3, v3

    .line 212
    .line 213
    if-lez p1, :cond_4

    .line 214
    .line 215
    invoke-static {p2, v1, v2}, Lׅ/ta0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 216
    .line 217
    .line 218
    return-wide p3

    .line 219
    :cond_4
    return-wide v3
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hh1;->O:Lׅ/gh1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    if-nez p5, :cond_0

    .line 2
    .line 3
    const-string p1, ""

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p1, " AND "

    .line 7
    .line 8
    invoke-virtual {p1, p5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    const-string p5, "playlist_entries.playlist_id=?"

    .line 13
    .line 14
    invoke-static {p5, p1}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 p5, 0x1

    .line 19
    invoke-virtual {p3}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-static {p5, p3}, Lׅ/yy1;->y(ILjava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    invoke-static {p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p3, p6}, Lׅ/i2;->b(Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    const-string p5, "playlist_entries"

    .line 35
    .line 36
    invoke-virtual {p2, p5, p4, p1, p3}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    return p1
.end method

.method public final j1()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000066

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlist_entries"

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "sort"

    .line 2
    .line 3
    return-object v0
.end method

.method public final p(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[I)Z
    .locals 14

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-gt v1, v3, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    move-object/from16 v5, p2

    .line 10
    .line 11
    invoke-static {v3, v5}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v11

    .line 15
    const-wide/16 v6, 0x0

    .line 16
    .line 17
    cmp-long v1, v11, v6

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 23
    .line 24
    .line 25
    move-result-object v13

    .line 26
    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const-string v4, "playlist_entries._id"

    .line 30
    .line 31
    const-string v6, "sort"

    .line 32
    .line 33
    filled-new-array {v4, v6}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    const/4 v9, 0x0

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x0

    .line 41
    move-object v4, p1

    .line 42
    invoke-virtual/range {v4 .. v10}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    :try_start_0
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 49
    .line 50
    .line 51
    invoke-static {v13, p1, v0, p0}, Lׅ/vp0;->M(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/Cursor;[ILׅ/ie1;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    const-string v0, " _id=?"

    .line 58
    .line 59
    const-string v2, "UPDATE playlists SET mtime=CASE mtime WHEN 0 THEN 0 ELSE mtime+1 END, updated_at=? WHERE "

    .line 60
    .line 61
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v13, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 70
    .line 71
    .line 72
    move-result-wide v4

    .line 73
    const-wide/16 v6, 0x3e8

    .line 74
    .line 75
    div-long/2addr v4, v6

    .line 76
    invoke-virtual {v0, v3, v4, v5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 77
    .line 78
    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    const/4 v1, 0x2

    .line 82
    invoke-virtual {v0, v1, v11, v12}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 83
    .line 84
    .line 85
    :cond_2
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    .line 90
    .line 91
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 95
    .line 96
    .line 97
    return v3

    .line 98
    :catchall_0
    move-exception v0

    .line 99
    goto :goto_0

    .line 100
    :cond_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 104
    .line 105
    .line 106
    return v2

    .line 107
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v13}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 111
    .line 112
    .line 113
    throw v0

    .line 114
    :cond_4
    :goto_1
    return v2
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->M0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final p1()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final s1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final t1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final u1()Lׅ/ff1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final v()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final x(Landroid/database/sqlite/SQLiteDatabase;JJ)J
    .locals 1

    .line 1
    const-string v0, "SELECT playlist_entries._id FROM playlist_entries WHERE playlist_entries.playlist_id=? AND folder_file_id=?"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0, p2, p3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x2

    .line 12
    invoke-virtual {p1, p2, p4, p5}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 13
    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 16
    .line 17
    .line 18
    move-result-wide p2
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 20
    .line 21
    .line 22
    return-wide p2

    .line 23
    :catchall_0
    move-exception p2

    .line 24
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 25
    .line 26
    .line 27
    throw p2

    .line 28
    :catch_0
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 29
    .line 30
    .line 31
    const-wide/16 p1, 0x0

    .line 32
    .line 33
    return-wide p1
.end method

.method public final x0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_file_id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;
    .locals 12

    .line 1
    const-string v0, "playlist_path IS NOT NULL AND _id IN (SELECT DISTINCT playlist_id FROM playlist_entries WHERE "

    .line 2
    .line 3
    move-object/from16 v9, p7

    .line 4
    .line 5
    iget-object v2, v9, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 6
    .line 7
    const-string v3, "force_files_deletion"

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    iget-object v10, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    iget-object v0, v10, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "playlists/files_forced"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    iget-object v0, p0, Lׅ/hh1;->C:Lkotlin/Lazy;

    .line 34
    .line 35
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    move-object v2, v0

    .line 40
    check-cast v2, Lׅ/ih1;

    .line 41
    .line 42
    const/4 v10, 0x1

    .line 43
    move-object v3, p1

    .line 44
    move-object v5, p3

    .line 45
    move/from16 v6, p4

    .line 46
    .line 47
    move/from16 v7, p5

    .line 48
    .line 49
    move/from16 v8, p6

    .line 50
    .line 51
    invoke-virtual/range {v2 .. v10}, Lׅ/je1;->Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0

    .line 56
    :cond_0
    move/from16 v11, p5

    .line 57
    .line 58
    new-instance v7, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    array-length v2, p3

    .line 61
    mul-int/lit8 v2, v2, 0x5

    .line 62
    .line 63
    add-int/lit8 v2, v2, 0x40

    .line 64
    .line 65
    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 66
    .line 67
    .line 68
    new-instance v8, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    array-length v5, p3

    .line 74
    const/4 v9, 0x0

    .line 75
    const/4 v4, 0x0

    .line 76
    move-object v1, p0

    .line 77
    move-object v2, p2

    .line 78
    move-object v3, p3

    .line 79
    move/from16 v6, p6

    .line 80
    .line 81
    invoke-virtual/range {v1 .. v9}, Lׅ/je1;->d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    const/4 v1, 0x0

    .line 86
    if-nez v4, :cond_1

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_1
    if-nez p6, :cond_5

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    if-nez v2, :cond_2

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_2
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 99
    .line 100
    .line 101
    :try_start_0
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {p1, p2, v4, v1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    const/4 v4, 0x1

    .line 110
    if-lez v1, :cond_4

    .line 111
    .line 112
    invoke-virtual {v10}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    .line 118
    .line 119
    const-wide/16 v5, 0x0

    .line 120
    .line 121
    invoke-static {v2, v5, v6}, Lׅ/ta0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 122
    .line 123
    .line 124
    new-instance v1, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v0, ")"

    .line 133
    .line 134
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    if-nez v0, :cond_3

    .line 142
    .line 143
    const-string v0, " _id=?"

    .line 144
    .line 145
    :cond_3
    const-string v1, "UPDATE playlists SET mtime=CASE mtime WHEN 0 THEN 0 ELSE mtime+1 END, updated_at=? WHERE "

    .line 146
    .line 147
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v2, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 156
    .line 157
    .line 158
    move-result-wide v5

    .line 159
    const-wide/16 v7, 0x3e8

    .line 160
    .line 161
    div-long/2addr v5, v7

    .line 162
    invoke-virtual {v0, v4, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    .line 166
    .line 167
    .line 168
    goto :goto_0

    .line 169
    :catchall_0
    move-exception v0

    .line 170
    goto :goto_1

    .line 171
    :cond_4
    :goto_0
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 175
    .line 176
    .line 177
    new-instance v0, Lׅ/dx;

    .line 178
    .line 179
    invoke-direct {v0, v11, v4}, Lׅ/dx;-><init>(IZ)V

    .line 180
    .line 181
    .line 182
    move/from16 v6, p4

    .line 183
    .line 184
    invoke-virtual {v0, p3, v6, v11}, Lׅ/dx;->B([JII)V

    .line 185
    .line 186
    .line 187
    return-object v0

    .line 188
    :goto_1
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 189
    .line 190
    .line 191
    throw v0

    .line 192
    :cond_5
    :goto_2
    return-object v1
.end method

.method public final Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lׅ/ul0;->a(Lׅ/ie1;Ljava/lang/Object;)Lׅ/ii1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
