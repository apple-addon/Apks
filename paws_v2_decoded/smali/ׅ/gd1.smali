.class public abstract Lׅ/gd1;
.super Lׅ/id1;
.source "_"

# interfaces
.implements Lׅ/kf1;
.implements Lׅ/ai1;
.implements Lׅ/fh1;
.implements Lׅ/wh1;
.implements Lׅ/mg1;


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-interface {p0}, Lׅ/ae1;->E0()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final P(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0, p1}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public final V0()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.BaseRestLibraryEntity"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/ie;

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/ie;->l()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, ".shuffle_order, albums.shuffle_order"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public final W(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JZ)V
    .locals 8

    .line 1
    const-string v0, "UPDATE albums SET shuffle_order=-ABS(MAX(-9223372036854775807, RANDOM())) WHERE albums._id IN("

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1, p2}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 5
    .line 6
    .line 7
    move-result-wide v5

    .line 8
    const-wide/16 v1, 0x0

    .line 9
    .line 10
    cmp-long v3, v5, v1

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    invoke-super/range {p0 .. p5}, Lׅ/ie;->W(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JZ)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 19
    .line 20
    .line 21
    :try_start_0
    const-string v3, "UPDATE albums SET shuffle_order=ABS(MAX(-9223372036854775807, RANDOM()))"

    .line 22
    .line 23
    invoke-virtual {p1, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lׅ/gd1;->a1()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    new-instance v4, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, ")"

    .line 39
    .line 40
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    filled-new-array {v3}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {p1, v0, v3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    cmp-long v0, p3, v1

    .line 59
    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    const-string v0, "UPDATE albums SET shuffle_order=-9223372036854775808 WHERE _id=?"

    .line 63
    .line 64
    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    filled-new-array {p3}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-virtual {p1, v0, p3}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    :goto_0
    move-object p2, v0

    .line 78
    goto :goto_2

    .line 79
    :cond_1
    :goto_1
    invoke-interface {p0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    const-string p4, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.BaseRestLibraryEntity"

    .line 84
    .line 85
    invoke-static {p3, p4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    move-object v2, p3

    .line 89
    check-cast v2, Lׅ/ie;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 90
    .line 91
    move-object v3, p1

    .line 92
    move-object v4, p2

    .line 93
    move v7, p5

    .line 94
    :try_start_1
    invoke-virtual/range {v2 .. v7}, Lׅ/ie;->W(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 95
    .line 96
    .line 97
    move-object p1, v3

    .line 98
    :try_start_2
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :catchall_1
    move-exception v0

    .line 106
    move-object p1, v3

    .line 107
    goto :goto_0

    .line 108
    :goto_2
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 109
    .line 110
    .line 111
    throw p2
.end method

.method public abstract a1()Ljava/lang/String;
.end method

.method public final b1()I
    .locals 2

    .line 1
    invoke-interface {p0}, Lׅ/rg1;->k()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0xfffffff

    .line 6
    .line 7
    .line 8
    and-int/2addr v0, v1

    .line 9
    return v0
.end method

.method public final c1(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lׅ/gd1;->b1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Lׅ/a20;->P:Lׅ/mt1;

    .line 6
    .line 7
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const-string v1, ""

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v1, " WHERE folder_files.cue_folder_id IS NULL "

    .line 15
    .line 16
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v3, "INSERT OR IGNORE INTO cat_stats (type, ref_id, ref_id2, num_files, duration)  SELECT "

    .line 19
    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, ", "

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, ", album_id, COUNT(*), IFNULL(SUM(folder_files.duration), 0)  FROM folder_files "

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, " GROUP BY "

    .line 40
    .line 41
    invoke-static {v2, p3, v1, v0, p2}, Lׅ/cz0;->С(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string p2, ", album_id"

    .line 45
    .line 46
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public final l0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "cat_stats.num_files||\' | \'||cat_stats.dur_meta||(CASE album_year WHEN 10000 THEN \'\' ELSE \' | \'||album_year END)"

    .line 2
    .line 3
    return-object v0
.end method

.method public final х(Landroid/net/Uri;)J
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
