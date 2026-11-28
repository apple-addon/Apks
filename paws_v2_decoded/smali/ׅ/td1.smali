.class public final Lׅ/td1;
.super Lׅ/ie1;
.source "_"

# interfaces
.implements Lׅ/qg1;
.implements Lׅ/og1;
.implements Lׅ/ig1;
.implements Lׅ/nf1;
.implements Lׅ/cg1;
.implements Lׅ/wf1;
.implements Lׅ/ng1;


# static fields
.field public static final о:[Ljava/lang/String;


# instance fields
.field public final O:Lׅ/au0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "folder_files._id"

    .line 2
    .line 3
    const-string v1, "bookmarks._id"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/td1;->о:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/je1;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/au0;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/td1;->O:Lׅ/au0;

    .line 10
    .line 11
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

.method public final C()I
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    return v0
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
    const v0, 0x7f080132

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->Z0:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final H()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bookmarks INNER JOIN folder_files ON folder_files._id=bookmarks.folder_file_id"

    .line 2
    .line 3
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
    const-string v1, "SELECT bookmarks.folder_file_id FROM bookmarks WHERE _id=?"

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
    const-string p1, "bookmarks.sort"

    .line 2
    .line 3
    return-object p1
.end method

.method public final P(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v5, p3

    .line 7
    move-object v6, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lׅ/td1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/td1;->о:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final R0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "SELECT played_at FROM bookmarks INNER JOIN folder_files ON folder_files._id=bookmarks.folder_file_id ORDER BY played_at LIMIT 1 OFFSET ?"

    .line 2
    .line 3
    return-object p1
.end method

.method public final S(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;I)Z
    .locals 9

    .line 1
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 9
    .line 10
    .line 11
    :try_start_0
    const-string v4, "bookmarks"

    .line 12
    .line 13
    const-string v5, "bookmarks._id"

    .line 14
    .line 15
    const-string v6, "bookmarks.sort"

    .line 16
    .line 17
    const-string v7, "bookmarks.created_at"

    .line 18
    .line 19
    move-object v2, p1

    .line 20
    move-object v3, p2

    .line 21
    move v8, p3

    .line 22
    invoke-static/range {v2 .. v8}, Lׅ/mr;->E(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-lez p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    return p1

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    move-object p1, v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    return p1

    .line 44
    :goto_0
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public final S0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "SELECT MIN(played_at)||\'|\'||MAX(played_at) FROM bookmarks"

    .line 2
    .line 3
    return-object p1
.end method

.method public final T0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "UPDATE bookmarks SET shuffle_order=-ABS(MAX(-9223372036854775807, RANDOM()))  WHERE folder_file_id IN(SELECT _id FROM folder_files WHERE played_at<=?)"

    .line 2
    .line 3
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bookmarks._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final U0(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "UPDATE bookmarks SET shuffle_order=ABS(MAX(-9223372036854775807, RANDOM())) WHERE folder_file_id IN(SELECT _id FROM folder_files WHERE played_at>?)"

    .line 2
    .line 3
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 1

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
    const-string v0, "bookmarks INNER JOIN folder_files ON bookmarks.folder_file_id = folder_files._id INNER JOIN folders ON folders._id=folder_files.folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object p1, Lׅ/a20;->g1:Lׅ/mt1;

    .line 21
    .line 22
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 27
    .line 28
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    sget-object p1, Lׅ/je1;->P:[Ljava/lang/String;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    sget-object p1, Lׅ/je1;->р:[Ljava/lang/String;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 39
    .line 40
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    sget-object p1, Lׅ/je1;->Р:[Ljava/lang/String;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    sget-object p1, Lׅ/je1;->H:[Ljava/lang/String;

    .line 48
    .line 49
    :goto_1
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 50
    .line 51
    .line 52
    const-string p1, "bookmarks.sort"

    .line 53
    .line 54
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 55
    .line 56
    sget-object p1, Lׅ/td1;->о:[Ljava/lang/String;

    .line 57
    .line 58
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f01057e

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

.method public final c()I
    .locals 1

    .line 1
    const v0, 0x7f080133

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/td1;->O:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1()Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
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
    const-string v2, "SELECT COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name), folder_files.title_tag, COALESCE(albums.album, album_tag), COALESCE(artists.artist, artist_tag), folder_files.duration, folder_files.tag_status, folder_files.file_type, folder_files.folder_id, folder_files._id, folders.is_cue, folder_files.offset_ms, folder_files.track_number, folder_files.album_id, folder_files.artist_id, eq_preset_songs.preset_id, folder_files.updated_at, NULL, NULL, folder_files.rating, album_artists.album_artist, folder_files.album_artist_id, folder_files.wave, bookmarks.offset_ms, folder_files.url, folder_files.bit_rate, folder_files.replay_gain, (has_lyrics_tag OR lrc_files_id IS NOT NULL OR cached_lyrics_id IS NOT NULL AND cached_lyrics_loading_started_at IS NULL AND file_type!=23) AS _has_lyrics, in_playlist, substr((SELECT group_concat(g, \', \') FROM (SELECT genres.genre AS g FROM genre_entries INNER JOIN genres ON genres._id=genre_entries.genre_id WHERE genre_entries.folder_file_id=folder_files._id AND genre_entries.genre_id!=1000 ORDER BY genre_entries._id LIMIT 8)), 1, 128) FROM folder_files INNER JOIN bookmarks ON bookmarks.folder_file_id=folder_files._id LEFT JOIN folders ON folders._id=folder_files.folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id LEFT JOIN album_artists ON album_artists._id=folder_files.album_artist_id LEFT JOIN eq_preset_songs ON eq_preset_songs.file_id=folder_files._id WHERE bookmarks._id=?"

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

.method public final e0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 6

    .line 1
    new-instance p4, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v0, "SELECT "

    .line 4
    .line 5
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    array-length v0, p2

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_2

    .line 11
    .line 12
    aget-object v2, p2, v1

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-lez v1, :cond_0

    .line 17
    .line 18
    const-string v3, ", "

    .line 19
    .line 20
    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const-string p2, "  FROM bookmarks INNER JOIN folder_files ON bookmarks.folder_file_id = folder_files._id INNER JOIN folders ON folders._id=folder_files.folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id WHERE bookmarks._id=? AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC LIMIT 1"

    .line 30
    .line 31
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const-string v4, ""

    .line 39
    .line 40
    const/4 v5, 0x0

    .line 41
    const/4 v1, 0x0

    .line 42
    move-object v0, p1

    .line 43
    move-object v3, p3

    .line 44
    invoke-virtual/range {v0 .. v5}, Landroid/database/sqlite/SQLiteDatabase;->rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public final bridge synthetic f()[I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bookmarks"

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
    .locals 0

    .line 1
    const-string p1, "bookmarks"

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-virtual {p2, p1, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    return-wide p1
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j1()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x1000032a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bookmarks"

    .line 2
    .line 3
    return-object v0
.end method

.method public final l0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bookmarks.meta||\' | \'||folder_files.meta||IFNULL(\' | \'||(SELECT eq_presets.name FROM eq_presets INNER JOIN eq_preset_songs ON eq_preset_songs.preset_id=eq_presets._id WHERE eq_preset_songs.file_id=folder_files._id),\'\')"

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bookmarks.sort"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bookmarks"

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Lׅ/dx;
    .locals 10

    .line 1
    iget-object v2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    iget-object v0, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 4
    .line 5
    array-length v1, v2

    .line 6
    const/4 v9, 0x0

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v1, "force_files_deletion"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v3, 0x0

    .line 17
    const-string v4, "num_cats"

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 22
    .line 23
    invoke-virtual {v1}, Lׅ/bf1;->getBookmarksFilesForced()Lׅ/ud1;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    invoke-virtual {v5}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    invoke-virtual {v1}, Lׅ/bf1;->getBookmarksFilesForced()Lׅ/ud1;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    move-object v3, v2

    .line 40
    move-object v2, v5

    .line 41
    array-length v5, v3

    .line 42
    sget-object v1, Lׅ/a20;->О:Lׅ/mt1;

    .line 43
    .line 44
    iget-boolean v8, v1, Lׅ/hh;->А:Z

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    move-object v1, p1

    .line 48
    move-object v7, p2

    .line 49
    invoke-virtual/range {v0 .. v8}, Lׅ/je1;->Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_1
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    new-instance v6, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    array-length v0, v2

    .line 61
    mul-int/lit8 v0, v0, 0x5

    .line 62
    .line 63
    add-int/lit8 v0, v0, 0x40

    .line 64
    .line 65
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 66
    .line 67
    .line 68
    new-instance v7, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v1, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 74
    .line 75
    array-length v4, v2

    .line 76
    const/4 v8, 0x0

    .line 77
    const/4 v3, 0x0

    .line 78
    move-object v0, p0

    .line 79
    invoke-virtual/range {v0 .. v8}, Lׅ/je1;->d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-nez v1, :cond_2

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_2
    if-nez v5, :cond_3

    .line 87
    .line 88
    iget-object p2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 89
    .line 90
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p1, p2, v0, v9}, Lcom/maxmpz/audioplayer/rest/RestProvider;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    new-instance p1, Lׅ/dx;

    .line 98
    .line 99
    invoke-direct {p1, v2}, Lׅ/dx;-><init>([J)V

    .line 100
    .line 101
    .line 102
    return-object p1

    .line 103
    :cond_3
    :goto_0
    return-object v9
.end method

.method public final o1()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final p(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[I)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    array-length p2, p3

    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v8, 0x1

    .line 8
    if-gt p2, v8, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "bookmarks._id"

    .line 19
    .line 20
    const-string v2, "bookmarks.sort"

    .line 21
    .line 22
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    move-object v0, p1

    .line 31
    invoke-virtual/range {v0 .. v6}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    :try_start_0
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 38
    .line 39
    .line 40
    invoke-static {p2, p1, p3, p0}, Lׅ/vp0;->M(Landroid/database/sqlite/SQLiteDatabase;Landroid/database/Cursor;[ILׅ/ie1;)Z

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    if-eqz p3, :cond_1

    .line 45
    .line 46
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 53
    .line 54
    .line 55
    return v8

    .line 56
    :catchall_0
    move-exception v0

    .line 57
    move-object p3, v0

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 63
    .line 64
    .line 65
    return v7

    .line 66
    :goto_0
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 70
    .line 71
    .line 72
    throw p3

    .line 73
    :cond_2
    :goto_1
    return v7
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->Z0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f01057d

    .line 2
    .line 3
    .line 4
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

.method public final synthetic v()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final v1(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/bg1;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)I
    .locals 18

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, -0x1

    .line 5
    move-object/from16 v3, p1

    .line 6
    .line 7
    move-object/from16 v4, p2

    .line 8
    .line 9
    invoke-interface {v4, v3, v0, v1, v2}, Lׅ/bg1;->D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const/4 v5, 0x1

    .line 21
    if-eq v4, v5, :cond_1

    .line 22
    .line 23
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 24
    .line 25
    .line 26
    return v2

    .line 27
    :cond_1
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const-string v3, "bookmarks.folder_file_id"

    .line 35
    .line 36
    invoke-static {v3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const-string v4, "bookmarks.sort"

    .line 41
    .line 42
    invoke-static {v4}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    const-string v6, "bookmarks.offset_ms"

    .line 47
    .line 48
    invoke-static {v6}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    const-string v7, "bookmarks.meta"

    .line 53
    .line 54
    invoke-static {v7}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    const-string v8, "bookmarks.created_at"

    .line 59
    .line 60
    invoke-static {v8}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    const-string v9, "INSERT INTO bookmarks ("

    .line 65
    .line 66
    const-string v10, ", "

    .line 67
    .line 68
    invoke-static {v9, v3, v10, v4, v10}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-static {v3, v6, v10, v7, v10}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v4, ") VALUES (?, ?, ?, ?, ?)"

    .line 79
    .line 80
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    invoke-virtual {v2, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    const-string v4, "SELECT MAX(sort) FROM bookmarks"

    .line 92
    .line 93
    invoke-virtual {v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 101
    .line 102
    .line 103
    move-result-wide v6

    .line 104
    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 105
    .line 106
    .line 107
    const-wide/16 v8, 0x0

    .line 108
    .line 109
    cmp-long v4, v6, v8

    .line 110
    .line 111
    if-gez v4, :cond_2

    .line 112
    .line 113
    move-wide v6, v8

    .line 114
    :cond_2
    const-wide/16 v10, 0x1

    .line 115
    .line 116
    add-long/2addr v6, v10

    .line 117
    iget-object v0, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 118
    .line 119
    const-string v4, "pos_ms"

    .line 120
    .line 121
    const/4 v12, 0x0

    .line 122
    invoke-virtual {v0, v4, v12}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    new-instance v4, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 132
    .line 133
    .line 134
    move-result-wide v13

    .line 135
    const/4 v15, 0x0

    .line 136
    :goto_0
    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 137
    .line 138
    .line 139
    move-result v16

    .line 140
    if-eqz v16, :cond_7

    .line 141
    .line 142
    invoke-interface {v1, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 143
    .line 144
    .line 145
    move-result v16

    .line 146
    if-eqz v16, :cond_3

    .line 147
    .line 148
    move-wide/from16 p1, v8

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_3
    move-wide/from16 p1, v8

    .line 152
    .line 153
    sget-object v8, Lׅ/a20;->P:Lׅ/mt1;

    .line 154
    .line 155
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 156
    .line 157
    const/4 v9, 0x3

    .line 158
    if-nez v8, :cond_4

    .line 159
    .line 160
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    if-nez v8, :cond_5

    .line 165
    .line 166
    :cond_4
    move-wide/from16 v16, v10

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_5
    :goto_1
    move-wide/from16 v8, p1

    .line 170
    .line 171
    goto :goto_0

    .line 172
    :catchall_0
    move-exception v0

    .line 173
    goto :goto_3

    .line 174
    :goto_2
    invoke-interface {v1, v12}, Landroid/database/Cursor;->getLong(I)J

    .line 175
    .line 176
    .line 177
    move-result-wide v10

    .line 178
    invoke-static {v4, v0, v12}, Lcom/maxmpz/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    invoke-virtual {v3, v5, v10, v11}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 186
    .line 187
    .line 188
    add-long v10, v6, v16

    .line 189
    .line 190
    const/4 v5, 0x2

    .line 191
    invoke-virtual {v3, v5, v6, v7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 192
    .line 193
    .line 194
    int-to-long v5, v0

    .line 195
    invoke-virtual {v3, v9, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 196
    .line 197
    .line 198
    const/4 v5, 0x4

    .line 199
    invoke-virtual {v3, v5, v8}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 200
    .line 201
    .line 202
    const/4 v5, 0x5

    .line 203
    invoke-virtual {v3, v5, v13, v14}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 207
    .line 208
    .line 209
    move-result-wide v5

    .line 210
    cmp-long v7, v5, p1

    .line 211
    .line 212
    if-lez v7, :cond_6

    .line 213
    .line 214
    add-int/lit8 v15, v15, 0x1

    .line 215
    .line 216
    :cond_6
    move-wide/from16 v8, p1

    .line 217
    .line 218
    move-wide v6, v10

    .line 219
    move-wide/from16 v10, v16

    .line 220
    .line 221
    const/4 v5, 0x1

    .line 222
    goto :goto_0

    .line 223
    :cond_7
    if-lez v15, :cond_8

    .line 224
    .line 225
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 226
    .line 227
    .line 228
    :cond_8
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 229
    .line 230
    .line 231
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 235
    .line 236
    .line 237
    return v15

    .line 238
    :goto_3
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 239
    .line 240
    .line 241
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 245
    .line 246
    .line 247
    throw v0
.end method

.method public final x(Landroid/database/sqlite/SQLiteDatabase;JJ)J
    .locals 0

    .line 1
    const-string p2, "RestBookmarks"

    .line 2
    .line 3
    const-string p3, "SELECT bookmarks._id FROM bookmarks WHERE bookmarks.folder_file_id=?"

    .line 4
    .line 5
    invoke-static {p2, p1, p3, p4, p5}, Lׅ/i2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public final x0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "bookmarks.folder_file_id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final z()I
    .locals 1

    .line 1
    const/16 v0, 0x13

    .line 2
    .line 3
    return v0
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

.method public final о(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x1000032a

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
