.class public final Lׅ/gi1;
.super Lׅ/ie1;
.source "_"

# interfaces
.implements Lׅ/ig1;
.implements Lׅ/og1;
.implements Lׅ/cg1;
.implements Lׅ/fg1;
.implements Lׅ/ai1;
.implements Lׅ/fh1;
.implements Lׅ/wh1;
.implements Lׅ/ef1;
.implements Lׅ/wf1;
.implements Lׅ/jg1;
.implements Lׅ/ng1;


# static fields
.field public static final о:[Ljava/lang/String;


# instance fields
.field public final O:Lׅ/au0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "COALESCE(name_without_number,\'\')"

    .line 2
    .line 3
    const-string v1, "COALESCE(album_tag,\'\')"

    .line 4
    .line 5
    const-string v2, "title_tag"

    .line 6
    .line 7
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lׅ/gi1;->о:[Ljava/lang/String;

    .line 12
    .line 13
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
    iput-object p1, p0, Lׅ/gi1;->O:Lׅ/au0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const p2, 0x7f0809e8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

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

.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f0809e8

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->Y0:Lׅ/ci0;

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
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final H0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "folder_files.name"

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
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->f0:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final O(I)Ljava/lang/String;
    .locals 4

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    and-int/2addr v0, p1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const v1, -0x40000001    # -1.9999999f

    .line 10
    .line 11
    .line 12
    and-int/2addr p1, v1

    .line 13
    const/4 v1, 0x2

    .line 14
    const-string v2, "folder_files.name COLLATE NOCASE DESC"

    .line 15
    .line 16
    const-string v3, "folder_files.name COLLATE NOCASE"

    .line 17
    .line 18
    if-eq p1, v1, :cond_c

    .line 19
    .line 20
    const/4 v1, 0x5

    .line 21
    if-eq p1, v1, :cond_a

    .line 22
    .line 23
    const/4 v1, 0x6

    .line 24
    if-eq p1, v1, :cond_8

    .line 25
    .line 26
    const/4 v1, 0x7

    .line 27
    if-eq p1, v1, :cond_6

    .line 28
    .line 29
    const/16 v1, 0xb

    .line 30
    .line 31
    if-eq p1, v1, :cond_4

    .line 32
    .line 33
    const/16 v1, 0xc

    .line 34
    .line 35
    if-eq p1, v1, :cond_2

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    return-object v3

    .line 40
    :cond_1
    return-object v2

    .line 41
    :cond_2
    if-nez v0, :cond_3

    .line 42
    .line 43
    const-string p1, "folder_files.created_at DESC, folder_files.name"

    .line 44
    .line 45
    return-object p1

    .line 46
    :cond_3
    const-string p1, "folder_files.created_at, folder_files.name"

    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_4
    if-nez v0, :cond_5

    .line 50
    .line 51
    const-string p1, "folder_files.shuffle_order"

    .line 52
    .line 53
    return-object p1

    .line 54
    :cond_5
    const-string p1, "folder_files.shuffle_order DESC"

    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_6
    if-nez v0, :cond_7

    .line 58
    .line 59
    const-string p1, "folder_files.played_fully_at DESC, folder_files.name"

    .line 60
    .line 61
    return-object p1

    .line 62
    :cond_7
    const-string p1, "folder_files.played_fully_at, folder_files.name"

    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_8
    if-nez v0, :cond_9

    .line 66
    .line 67
    const-string p1, "folder_files.played_times DESC, folder_files.name"

    .line 68
    .line 69
    return-object p1

    .line 70
    :cond_9
    const-string p1, "folder_files.played_times, folder_files.name"

    .line 71
    .line 72
    return-object p1

    .line 73
    :cond_a
    if-nez v0, :cond_b

    .line 74
    .line 75
    const-string p1, "rating DESC, folder_files.name"

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_b
    const-string p1, "rating, folder_files.name"

    .line 79
    .line 80
    return-object p1

    .line 81
    :cond_c
    if-nez v0, :cond_d

    .line 82
    .line 83
    return-object v3

    .line 84
    :cond_d
    return-object v2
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
    invoke-virtual/range {v0 .. v6}, Lׅ/gi1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 9

    .line 1
    const-string p1, "file_type"

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "="

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "23"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lׅ/a20;->f0:Lׅ/ci0;

    .line 17
    .line 18
    iget p1, p1, Lׅ/zf0;->А:I

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lׅ/gi1;->O(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const/4 v7, 0x1

    .line 25
    const/4 v8, 0x1

    .line 26
    sget-object v6, Lׅ/gi1;->о:[Ljava/lang/String;

    .line 27
    .line 28
    move-object v0, p2

    .line 29
    move-object v4, p3

    .line 30
    move-object v1, p4

    .line 31
    move-object v5, p5

    .line 32
    move-object v3, p6

    .line 33
    invoke-static/range {v0 .. v8}, Lׅ/yn1;->h(Lׅ/ls0;Ljava/lang/StringBuilder;Ljava/lang/String;Lׅ/cf1;Ljava/lang/String;Ljava/util/ArrayList;[Ljava/lang/String;ZZ)V

    .line 34
    .line 35
    .line 36
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 37
    .line 38
    return-object p1
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f01057c

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->f0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gi1;->O:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1()Lׅ/rg1;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final f()[I
    .locals 1

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    new-array v0, v0, [I

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    return-object v0

    .line 9
    :array_0
    .array-data 4
        0x7f08015f
        0x2
        0x0
        0x7f08014f
        0xc
        0x0
        0x7f080159
        0x5
        0x0
        0x7f080158
        0x7
        0x7f08051b
        0x7f080157
        0x6
        0x7f080513
        0x7f08015a
        0xb
        0x7f0803d9
    .end array-data
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "stream_files"

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
    .locals 6

    .line 1
    const-string p3, "folder_files.name"

    .line 2
    .line 3
    invoke-static {p3}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p4, p3}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-static {p3}, Lׅ/ww0;->r(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p4

    .line 15
    const-wide/16 v0, 0x0

    .line 16
    .line 17
    if-eqz p4, :cond_0

    .line 18
    .line 19
    const-string p4, "INSERT INTO folder_files (name, title_tag, artist_tag, track_number, tag_status, track_tag, track_number, duration, updated_at, file_type, file_created_at, created_at, meta, user_added) VALUES (?, ?, \'...\', 0, 1, 0, 0, 0, ?, 23, ?, ?,?, 1)"

    .line 20
    .line 21
    invoke-virtual {p2, p4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    const/16 p4, 0x3e8

    .line 30
    .line 31
    int-to-long v4, p4

    .line 32
    div-long/2addr v2, v4

    .line 33
    const/4 p4, 0x1

    .line 34
    invoke-virtual {p2, p4, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/4 p4, 0x2

    .line 38
    invoke-virtual {p2, p4, p3}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/4 p3, 0x3

    .line 42
    invoke-virtual {p2, p3, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 43
    .line 44
    .line 45
    const/4 p3, 0x4

    .line 46
    invoke-virtual {p2, p3, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 47
    .line 48
    .line 49
    const/4 p3, 0x5

    .line 50
    invoke-virtual {p2, p3, v2, v3}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const p3, 0x7f0809e6

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const/4 p3, 0x6

    .line 68
    invoke-virtual {p2, p3, p1}, Landroid/database/sqlite/SQLiteProgram;->bindString(ILjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 69
    .line 70
    .line 71
    :try_start_1
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    .line 72
    .line 73
    .line 74
    move-result-wide v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    goto :goto_0

    .line 76
    :catchall_0
    move-exception p1

    .line 77
    :try_start_2
    const-string p3, "RestStreamFiles"

    .line 78
    .line 79
    const-string p4, ""

    .line 80
    .line 81
    invoke-static {p3, p4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 82
    .line 83
    .line 84
    :goto_0
    invoke-interface {p2}, Ljava/io/Closeable;->close()V

    .line 85
    .line 86
    .line 87
    return-wide v0

    .line 88
    :catchall_1
    move-exception p1

    .line 89
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 90
    :catchall_2
    move-exception p3

    .line 91
    invoke-static {p2, p1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    throw p3

    .line 95
    :cond_0
    return-wide v0
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 4

    .line 1
    const-string p1, "folder_files.name"

    .line 2
    .line 3
    invoke-static {p1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p4, p1}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-static {p1}, Lׅ/ww0;->r(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string p2, "bad name="

    .line 21
    .line 22
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string p2, "RestStreamFiles"

    .line 27
    .line 28
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    return p1

    .line 33
    :cond_1
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    const/16 p1, 0x3e8

    .line 38
    .line 39
    int-to-long v2, p1

    .line 40
    div-long/2addr v0, v2

    .line 41
    const-string p1, "folder_files.updated_at"

    .line 42
    .line 43
    invoke-static {p1}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    invoke-virtual {p4, p1, p3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 52
    .line 53
    .line 54
    const-string p1, "folder_files"

    .line 55
    .line 56
    invoke-virtual {p2, p1, p4, p5, p6}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    return p1
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x1000003c

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final k0(ZLandroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    return-object p2
.end method

.method public final k1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "0"

    .line 2
    .line 3
    return-object v0
.end method

.method public final l1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "0"

    .line 2
    .line 3
    return-object v0
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->Y0:Lׅ/ci0;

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
    const v0, 0x7f01057a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final synthetic v()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final v0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Lׅ/ls0;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;ILׅ/in1;)[Ljava/lang/String;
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
    const-string p2, "folder_files LEFT  JOIN folders ON folders._id=folder_id LEFT JOIN artists ON artists._id=folder_files.artist_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN playlist_entries ON playlist_entries.folder_file_id=folder_files._id "

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p3, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    const-string p1, "file_type"

    .line 21
    .line 22
    invoke-virtual {p3, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string p1, "="

    .line 26
    .line 27
    invoke-virtual {p3, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string p1, "23"

    .line 31
    .line 32
    invoke-virtual {p3, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string p1, " AND "

    .line 36
    .line 37
    invoke-virtual {p3, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string p1, "folder_files.cue_folder_id IS NULL"

    .line 41
    .line 42
    invoke-virtual {p3, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sget-object p1, Lׅ/gi1;->о:[Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p5, p1, p6, p7}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 48
    .line 49
    .line 50
    const-string p1, "folder_files._id"

    .line 51
    .line 52
    iput-object p1, p8, Lׅ/cf1;->В:Ljava/lang/String;

    .line 53
    .line 54
    sget-object p1, Lׅ/a20;->f0:Lׅ/ci0;

    .line 55
    .line 56
    iget p1, p1, Lׅ/zf0;->А:I

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Lׅ/gi1;->O(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iput-object p1, p8, Lׅ/cf1;->B:Ljava/lang/String;

    .line 63
    .line 64
    const-string p1, "playlist_id"

    .line 65
    .line 66
    const-string p2, "playlist_entries._id AS playlist_entry_id"

    .line 67
    .line 68
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {p4, p1}, Lkotlin/collections/ArraysKt;->o([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, [Ljava/lang/String;

    .line 77
    .line 78
    return-object p1
.end method

.method public final w0(Landroid/net/Uri;)Landroid/net/Uri;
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

.method public final z()I
    .locals 1

    .line 1
    const/16 v0, 0x12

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

.method public final р()I
    .locals 1

    .line 1
    const v0, 0x7f130022

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x1000003c

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
