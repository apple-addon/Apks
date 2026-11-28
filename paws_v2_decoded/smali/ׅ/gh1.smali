.class public final Lׅ/gh1;
.super Lׅ/he;
.source "_"

# interfaces
.implements Lׅ/gf1;
.implements Lׅ/tf1;
.implements Lׅ/bg1;
.implements Lׅ/cg1;
.implements Lׅ/ig1;
.implements Lׅ/if1;
.implements Lׅ/gg1;
.implements Lׅ/lg1;
.implements Lׅ/wf1;
.implements Lׅ/nf1;
.implements Lׅ/uf1;
.implements Lׅ/hf1;
.implements Lׅ/yf1;
.implements Lׅ/ai1;
.implements Lׅ/fh1;
.implements Lׅ/wh1;
.implements Lׅ/jg1;
.implements Lׅ/sf1;


# static fields
.field public static final P:[Ljava/lang/String;

.field public static final Р:[Ljava/lang/String;

.field public static final р:[Ljava/lang/String;


# instance fields
.field public final H:Ljava/lang/String;

.field public final K:Lkotlin/Lazy;

.field public final y:Lׅ/zc1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "playlists._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/gh1;->Р:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "folder_files._id"

    .line 10
    .line 11
    const-string v1, "playlist_entries._id"

    .line 12
    .line 13
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lׅ/gh1;->P:[Ljava/lang/String;

    .line 18
    .line 19
    const-string v0, "playlists.playlist"

    .line 20
    .line 21
    filled-new-array {v0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lׅ/gh1;->р:[Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/zc1;

    .line 5
    .line 6
    const/16 v0, 0xc

    .line 7
    .line 8
    invoke-direct {p1, p0, v0}, Lׅ/zc1;-><init>(Lׅ/he;I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/gh1;->y:Lׅ/zc1;

    .line 12
    .line 13
    new-instance p1, Lׅ/qe1;

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    invoke-direct {p1, v0, p0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lׅ/gh1;->K:Lkotlin/Lazy;

    .line 24
    .line 25
    const-string p1, "playlists"

    .line 26
    .line 27
    iput-object p1, p0, Lׅ/gh1;->H:Ljava/lang/String;

    .line 28
    .line 29
    return-void
.end method

.method public static a1(Landroid/database/sqlite/SQLiteDatabase;IJJ)V
    .locals 6

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "DROP TABLE IF EXISTS temp_shuffle_order"

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p4, p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    filled-new-array {p4}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    const-wide/16 v4, 0x0

    .line 17
    .line 18
    const-string v1, "RestPlaylists"

    .line 19
    .line 20
    const-string v2, "SELECT sort FROM playlist_entries WHERE _id=?"

    .line 21
    .line 22
    move-object v0, p0

    .line 23
    invoke-static/range {v0 .. v5}, Lׅ/vp0;->b(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;J)J

    .line 24
    .line 25
    .line 26
    move-result-wide p4

    .line 27
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p4, p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    filled-new-array {p0, p2}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const-string p3, "CREATE TEMP TABLE temp_shuffle_order AS SELECT playlist_entries._id FROM playlist_entries WHERE playlist_id=? AND sort<=? ORDER BY playlist_entries.shuffle_order"

    .line 40
    .line 41
    invoke-virtual {v0, p3, p2}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const-string p2, "SELECT COUNT(*) FROM temp_shuffle_order"

    .line 45
    .line 46
    const-wide/16 p3, 0x0

    .line 47
    .line 48
    const-string p5, "RestPlaylists"

    .line 49
    .line 50
    invoke-static {p5, v0, p2, p3, p4}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 51
    .line 52
    .line 53
    move-result-wide p2

    .line 54
    const-wide/16 p4, 0x1

    .line 55
    .line 56
    add-long/2addr p2, p4

    .line 57
    const-string p4, "UPDATE playlist_entries SET shuffle_order=ABS(MAX(shuffle_order, -9223372036854775807))WHERE playlist_id=?"

    .line 58
    .line 59
    filled-new-array {p0}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v0, p4, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    new-instance p0, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    const-string p4, "UPDATE playlist_entries SET shuffle_order=(SELECT rowid-"

    .line 69
    .line 70
    invoke-direct {p0, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p2, " FROM temp_shuffle_order WHERE temp_shuffle_order._id=playlist_entries._id) WHERE _id IN (SELECT _id FROM temp_shuffle_order)"

    .line 77
    .line 78
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {v0, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_0
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const p2, 0x7f080527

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
    const-string v0, "NULL"

    .line 2
    .line 3
    return-object v0
.end method

.method public final C()I
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    return v0
.end method

.method public final C0()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "(playlists.keep_track_pos<<1)+playlists.keep_list_pos"

    .line 2
    .line 3
    return-object v0
.end method

.method public final D0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;[Ljava/lang/String;I)Landroid/database/Cursor;
    .locals 14

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 4
    .line 5
    array-length v1, v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v1, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 11
    .line 12
    const-string v2, "num_cats"

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 16
    .line 17
    .line 18
    move-result v10

    .line 19
    iget-object v5, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 20
    .line 21
    iget-object v7, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 22
    .line 23
    const/4 v8, 0x0

    .line 24
    array-length v9, v7

    .line 25
    const/4 v12, 0x0

    .line 26
    move-object v13, p0

    .line 27
    move-object v4, p1

    .line 28
    move-object/from16 v6, p3

    .line 29
    .line 30
    move/from16 v11, p4

    .line 31
    .line 32
    invoke-static/range {v4 .. v13}, Lׅ/mr;->w(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[Ljava/lang/String;[JIIIIZLׅ/cg1;)Landroid/database/Cursor;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    return-object p1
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
    const p3, 0x7f130008

    .line 6
    .line 7
    .line 8
    aput p3, p1, v0

    .line 9
    .line 10
    const p3, 0x7f13001d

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
    const p3, 0x7f13001c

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
    const v0, 0x7f080527

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->L0:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F0(Ljava/lang/String;)Lׅ/ph1;
    .locals 1

    .line 1
    const-string v0, "files"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p1, p1, Lׅ/hh1;->o:Lׅ/dd1;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    const-string v0, "files_forced"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p1, p1, Lׅ/hh1;->C:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lׅ/ih1;

    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_1
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public final I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->V:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final I0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists.playlist"

    .line 2
    .line 3
    return-object v0
.end method

.method public final K()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "(SELECT playlists.aa_status FROM playlists WHERE playlists._id=playlist_id)"

    .line 2
    .line 3
    return-object v0
.end method

.method public final K0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists"

    .line 2
    .line 3
    return-object v0
.end method

.method public final L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    const/4 p4, 0x0

    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-static/range {p1 .. p6}, Lׅ/th;->A(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final L0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;JJLׅ/ul0;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p2}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long p2, v1, v3

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    cmp-long p2, p3, v3

    .line 14
    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    cmp-long p2, p5, v3

    .line 19
    .line 20
    if-nez p2, :cond_2

    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :cond_2
    if-eqz p7, :cond_3

    .line 24
    .line 25
    iget-object p2, p7, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p2, Lׅ/cy0;

    .line 28
    .line 29
    invoke-virtual {p2, p0}, Lׅ/cy0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Landroid/database/sqlite/SQLiteStatement;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_3
    const/4 p2, 0x0

    .line 37
    :goto_1
    if-nez p2, :cond_4

    .line 38
    .line 39
    const-string p2, "UPDATE playlist_entries SET played_at=? WHERE _id=?"

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    if-eqz p7, :cond_5

    .line 49
    .line 50
    iget-object p1, p7, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Lׅ/cy0;

    .line 53
    .line 54
    invoke-virtual {p1, p0, p2}, Lׅ/cy0;->х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Landroid/database/sqlite/SQLiteStatement;

    .line 59
    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteProgram;->clearBindings()V

    .line 67
    .line 68
    .line 69
    :cond_5
    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 70
    .line 71
    .line 72
    move-result-wide p3

    .line 73
    invoke-virtual {p2, v0, p3, p4}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 74
    .line 75
    .line 76
    const/4 p1, 0x2

    .line 77
    invoke-virtual {p2, p1, p5, p6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 78
    .line 79
    .line 80
    :try_start_0
    invoke-virtual {p2}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :catch_0
    move-exception p1

    .line 85
    const-string p2, "RestPlaylists"

    .line 86
    .line 87
    const-string p3, ""

    .line 88
    .line 89
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public final O(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/ta0;->А(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final Q()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists.updated_at"

    .line 2
    .line 3
    return-object v0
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
    invoke-virtual/range {v0 .. v6}, Lׅ/gh1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/gh1;->Р:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final R(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "playlists.playlist COLLATE NOCASE"

    .line 2
    .line 3
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final V(Lׅ/ye1;Landroid/database/Cursor;J)Landroid/net/Uri$Builder;
    .locals 6

    .line 1
    const-wide/16 v3, 0x0

    .line 2
    .line 3
    const/4 v5, -0x1

    .line 4
    move-object v0, p0

    .line 5
    move-wide v1, p3

    .line 6
    invoke-virtual/range {v0 .. v5}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "playlists"

    .line 2
    .line 3
    iput-object v0, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const-string v0, "no_empty"

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p1, v0, v1}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const-string p1, "playlists.num_files"

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p1, "!=0 "

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    sget-object p1, Lׅ/gh1;->р:[Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 27
    .line 28
    .line 29
    sget-object p1, Lׅ/a20;->V:Lׅ/ci0;

    .line 30
    .line 31
    iget p1, p1, Lׅ/zf0;->А:I

    .line 32
    .line 33
    invoke-static {p1}, Lׅ/ta0;->А(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 38
    .line 39
    sget-object p1, Lׅ/gh1;->Р:[Ljava/lang/String;

    .line 40
    .line 41
    return-object p1
.end method

.method public final Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "UPDATE playlists SET played_at=\nIFNULL((SELECT MAX(folder_files.played_at) FROM folder_files \nINNER JOIN playlist_entries ON playlist_entries.folder_file_id=folder_files._id\nWHERE playlist_entries.playlist_id=playlists._id), 0)"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public final Z0()Lׅ/hh1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gh1;->K:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/hh1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->V:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final b1(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eq v2, v4, :cond_0

    .line 9
    .line 10
    goto/16 :goto_6

    .line 11
    .line 12
    :cond_0
    aget-wide v5, v1, v3

    .line 13
    .line 14
    const-wide/16 v1, 0x0

    .line 15
    .line 16
    cmp-long v7, v5, v1

    .line 17
    .line 18
    if-nez v7, :cond_1

    .line 19
    .line 20
    goto/16 :goto_6

    .line 21
    .line 22
    :cond_1
    iget-object v1, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 23
    .line 24
    const-string v2, "new_name"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-eqz v1, :cond_c

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    goto/16 :goto_6

    .line 39
    .line 40
    :cond_2
    invoke-virtual/range {p1 .. p1}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const-string v7, "SELECT playlists.playlist_path FROM playlists WHERE _id=?"

    .line 48
    .line 49
    invoke-virtual {v2, v7}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    :try_start_0
    invoke-virtual {v7, v4, v5, v6}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v8
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 60
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 61
    .line 62
    .line 63
    iget-object v0, v0, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->X:Landroid/content/ContentValues;

    .line 64
    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    new-instance v0, Landroid/content/ContentValues;

    .line 68
    .line 69
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 70
    .line 71
    .line 72
    :cond_3
    move-object v7, v0

    .line 73
    if-eqz v8, :cond_a

    .line 74
    .line 75
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    goto/16 :goto_5

    .line 82
    .line 83
    :cond_4
    const/16 v0, 0x2e

    .line 84
    .line 85
    invoke-virtual {v8, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-ltz v0, :cond_5

    .line 90
    .line 91
    invoke-virtual {v8, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    goto :goto_0

    .line 96
    :cond_5
    const-string v0, ""

    .line 97
    .line 98
    :goto_0
    new-instance v9, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    invoke-direct {v9, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->length()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    sub-int/2addr v1, v4

    .line 108
    invoke-static {v9, v3, v1}, Lׅ/vp0;->W(Ljava/lang/StringBuilder;II)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-static {v8}, Lׅ/vp0;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-static {v0}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    invoke-static {v9, v1}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    invoke-virtual/range {p1 .. p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 131
    .line 132
    .line 133
    move-result-object v11

    .line 134
    const-string v12, " newName="

    .line 135
    .line 136
    const-string v13, "SAFUtils"

    .line 137
    .line 138
    invoke-static {v8}, Lׅ/fk1;->С(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_6

    .line 143
    .line 144
    :goto_1
    const/4 v0, 0x0

    .line 145
    goto :goto_4

    .line 146
    :cond_6
    :try_start_1
    invoke-static {v8}, Lׅ/fk1;->o(Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_8

    .line 151
    .line 152
    new-instance v0, Ljava/io/File;

    .line 153
    .line 154
    invoke-direct {v0, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    new-instance v14, Ljava/io/File;

    .line 158
    .line 159
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 160
    .line 161
    .line 162
    move-result-object v15

    .line 163
    invoke-direct {v14, v15, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v14}, Ljava/io/File;->exists()Z

    .line 167
    .line 168
    .line 169
    move-result v15

    .line 170
    if-eqz v15, :cond_7

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_7
    invoke-virtual {v0, v14}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 174
    .line 175
    .line 176
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 177
    if-eqz v0, :cond_8

    .line 178
    .line 179
    const/4 v0, 0x1

    .line 180
    goto :goto_4

    .line 181
    :catchall_0
    move-exception v0

    .line 182
    const-string v14, "direct path="

    .line 183
    .line 184
    invoke-static {v14, v8, v12, v1}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v14

    .line 188
    invoke-static {v13, v14, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 189
    .line 190
    .line 191
    :cond_8
    :try_start_2
    new-instance v14, Lׅ/gk1;

    .line 192
    .line 193
    invoke-direct {v14}, Lׅ/gk1;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 194
    .line 195
    .line 196
    :try_start_3
    invoke-virtual {v14, v11, v8, v1}, Lׅ/gk1;->O(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 197
    .line 198
    .line 199
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 200
    :try_start_4
    invoke-virtual {v14}, Lׅ/gk1;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 201
    .line 202
    .line 203
    goto :goto_4

    .line 204
    :catchall_1
    move-exception v0

    .line 205
    goto :goto_3

    .line 206
    :catchall_2
    move-exception v0

    .line 207
    move-object v11, v0

    .line 208
    :try_start_5
    invoke-virtual {v14}, Lׅ/gk1;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 209
    .line 210
    .line 211
    goto :goto_2

    .line 212
    :catchall_3
    move-exception v0

    .line 213
    :try_start_6
    invoke-virtual {v11, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 214
    .line 215
    .line 216
    :goto_2
    throw v11
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 217
    :goto_3
    const-string v11, "path="

    .line 218
    .line 219
    invoke-static {v11, v8, v12, v1}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    invoke-static {v13, v8, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 224
    .line 225
    .line 226
    goto :goto_1

    .line 227
    :goto_4
    if-eqz v0, :cond_9

    .line 228
    .line 229
    const-string v0, "playlists.playlist_path"

    .line 230
    .line 231
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v7, v0, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    goto :goto_5

    .line 239
    :cond_9
    new-instance v0, Lׅ/v20;

    .line 240
    .line 241
    invoke-direct {v0, v9}, Lׅ/v20;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw v0

    .line 245
    :cond_a
    :goto_5
    const-string v0, "playlists.updated_at"

    .line 246
    .line 247
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 252
    .line 253
    .line 254
    move-result-wide v8

    .line 255
    const/16 v10, 0x3e8

    .line 256
    .line 257
    int-to-long v10, v10

    .line 258
    div-long/2addr v8, v10

    .line 259
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    invoke-virtual {v7, v0, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 264
    .line 265
    .line 266
    const-string v0, "playlists.playlist"

    .line 267
    .line 268
    invoke-static {v0}, Lׅ/i2;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v7, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    filled-new-array {v0}, [Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    const-string v1, "playlists"

    .line 284
    .line 285
    const-string v5, "_id=?"

    .line 286
    .line 287
    invoke-virtual {v2, v1, v7, v5, v0}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-lez v0, :cond_b

    .line 292
    .line 293
    const/4 v3, 0x1

    .line 294
    :cond_b
    return v3

    .line 295
    :catchall_4
    move-exception v0

    .line 296
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 297
    .line 298
    .line 299
    throw v0

    .line 300
    :catch_0
    invoke-virtual {v7}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 301
    .line 302
    .line 303
    :cond_c
    :goto_6
    return v3
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gh1;->y:Lׅ/zc1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c1(Landroid/database/sqlite/SQLiteDatabase;)I
    .locals 16

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    const-string v0, "DROP TABLE _unresolved_playlist_entries_cue"

    .line 4
    .line 5
    const-string v2, "UPDATE playlist_entries SET\n    folder_file_id=(SELECT file_id FROM _unresolved_playlist_entries_cue \n        WHERE entry_id=playlist_entries._id AND offset_ms=playlist_entries.cue_offset_ms),\n    folder_path=COALESCE(\n        NULLIF((SELECT path FROM _unresolved_playlist_entries_cue WHERE entry_id=playlist_entries._id),\'\'), folder_path)\nWHERE\n    folder_file_id IS NULL\n    AND cue_offset_ms IS NOT NULL"

    .line 6
    .line 7
    const-string v3, "UPDATE playlist_entries SET\n    folder_file_id=(SELECT file_id FROM _unresolved_playlist_entries WHERE entry_id=playlist_entries._id),\n    folder_path=COALESCE(\n        NULLIF((SELECT path FROM _unresolved_playlist_entries WHERE entry_id=playlist_entries._id),\'\'), folder_path)\nWHERE\nfolder_file_id IS NULL"

    .line 8
    .line 9
    const-string v4, "RestPlaylists"

    .line 10
    .line 11
    const-string v5, "DROP TABLE _unresolved_playlist_entries"

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    const-string v6, "UPDATE playlist_entries SET folder_file_id=NULL WHERE _id NOT IN (SELECT playlist_entries._id FROM playlist_entries, folder_files, folders WHERE folder_file_id=folder_files._id AND folder_files.name=playlist_entries.file_name COLLATE NOCASE AND folders.path=folder_path COLLATE NOCASE AND folder_files.folder_id=folders._id AND (folders.is_cue=0 OR folder_files.offset_ms=cue_offset_ms)) AND folder_file_id IS NOT NULL AND folder_path IS NOT NULL AND file_name IS NOT NULL"

    .line 17
    .line 18
    const/16 v7, 0x20

    .line 19
    .line 20
    const/16 v8, 0xa

    .line 21
    .line 22
    invoke-static {v6, v8, v7}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    const/4 v9, 0x0

    .line 27
    invoke-static {v1, v4, v6, v9}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    const-string v10, "SELECT COUNT(_id) FROM playlist_entries WHERE folder_file_id IS NULL"

    .line 32
    .line 33
    const-wide/16 v11, 0x0

    .line 34
    .line 35
    invoke-static {v4, v1, v10, v11, v12}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 36
    .line 37
    .line 38
    move-result-wide v13

    .line 39
    cmp-long v15, v13, v11

    .line 40
    .line 41
    if-lez v15, :cond_6

    .line 42
    .line 43
    const-string v15, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE\nINNER JOIN folders ON (\n    playlist_entries.folder_path LIKE \'%\'||\'/\'||folders.parent_name||\'/\'||folders.short_name||\'/\' COLLATE NOCASE\n    OR (playlist_entries.folder_path IS NULL OR playlist_entries.folder_path=\'\')\n)\nAND folder_files.folder_id=folders._id\nWHERE\n    playlist_entries.folder_file_id IS NULL\n    AND IFNULL(cue_offset_ms, 0)=0   \n    AND folders.is_cue=0 "

    .line 44
    .line 45
    sget-object v11, Lׅ/a20;->р:Lׅ/mt1;

    .line 46
    .line 47
    iget-boolean v12, v11, Lׅ/hh;->А:Z

    .line 48
    .line 49
    if-eqz v12, :cond_0

    .line 50
    .line 51
    const-string v15, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE\nINNER JOIN folders ON (\n    playlist_entries.folder_path LIKE \'%\'||\'/\'||folders.parent_name||\'/\'||folders.short_name||\'/\' COLLATE NOCASE\n    OR (playlist_entries.folder_path IS NULL OR playlist_entries.folder_path=\'\')\n)\nAND folder_files.folder_id=folders._id\nWHERE\n    playlist_entries.folder_file_id IS NULL\n    AND IFNULL(cue_offset_ms, 0)=0   \n    AND folders.is_cue=0  AND folder_files.cue_folder_id IS NULL"

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto/16 :goto_1

    .line 56
    .line 57
    :cond_0
    :goto_0
    invoke-static {v15, v8, v7}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v12

    .line 61
    invoke-virtual {v1, v12}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v1, v4, v3, v9}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE\nINNER JOIN folders ON (\n    playlist_entries.folder_path LIKE \'%\'||\'/\'||folders.short_name||\'/\' COLLATE NOCASE\n    OR \n        (playlist_entries.folder_path IS NULL OR playlist_entries.folder_path=\'\')\n        AND folders._id=folder_files.folder_id\n)\nAND folder_files.folder_id=folders._id\nWHERE\nplaylist_entries.folder_file_id IS NULL\nAND IFNULL(cue_offset_ms, 0)=0   \nAND folders.is_cue=0 "

    .line 71
    .line 72
    iget-boolean v15, v11, Lׅ/hh;->А:Z

    .line 73
    .line 74
    if-eqz v15, :cond_1

    .line 75
    .line 76
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE\nINNER JOIN folders ON (\n    playlist_entries.folder_path LIKE \'%\'||\'/\'||folders.short_name||\'/\' COLLATE NOCASE\n    OR \n        (playlist_entries.folder_path IS NULL OR playlist_entries.folder_path=\'\')\n        AND folders._id=folder_files.folder_id\n)\nAND folder_files.folder_id=folders._id\nWHERE\nplaylist_entries.folder_file_id IS NULL\nAND IFNULL(cue_offset_ms, 0)=0   \nAND folders.is_cue=0  AND folder_files.cue_folder_id IS NULL"

    .line 77
    .line 78
    :cond_1
    invoke-static {v12, v8, v7}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v12

    .line 82
    invoke-virtual {v1, v12}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries_cue AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path, folder_files.offset_ms FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE AND offset_ms=cue_offset_ms\nINNER JOIN folders ON \n    playlist_entries.folder_path LIKE \'%\'||\'/\'||folders.parent_name||\'/\' COLLATE NOCASE \n    AND folders.is_cue!=0\nAND folder_files.folder_id=folders._id\nAND cue_offset_ms IS NOT NULL \nWHERE \nplaylist_entries.folder_file_id IS NULL"

    .line 86
    .line 87
    iget-boolean v15, v11, Lׅ/hh;->А:Z

    .line 88
    .line 89
    if-eqz v15, :cond_2

    .line 90
    .line 91
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries_cue AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path, folder_files.offset_ms FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE AND offset_ms=cue_offset_ms\nINNER JOIN folders ON \n    playlist_entries.folder_path LIKE \'%\'||\'/\'||folders.parent_name||\'/\' COLLATE NOCASE \n    AND folders.is_cue!=0\nAND folder_files.folder_id=folders._id\nAND cue_offset_ms IS NOT NULL \nWHERE \nplaylist_entries.folder_file_id IS NULL AND folder_files.cue_folder_id IS NULL"

    .line 92
    .line 93
    :cond_2
    invoke-static {v12, v8, v7}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v12

    .line 97
    invoke-virtual {v1, v12}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v1, v4, v3, v9}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    invoke-static {v1, v4, v2, v9}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path FROM playlist_entries\nINNER JOIN playlists ON playlist_entries.playlist_id=playlists._id\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE\n    AND SUBSTR(playlist_path,1,LENGTH(playlist_path)-LENGTH(playlist))=folders.path COLLATE NOCASE\nINNER JOIN folders ON folder_files.folder_id=folders._id\nWHERE\n    playlist_entries.folder_file_id IS NULL\n    AND playlists.playlist_path IS NOT NULL\n    AND IFNULL(cue_offset_ms, 0)=0   \n    AND folders.is_cue=0 "

    .line 113
    .line 114
    iget-boolean v15, v11, Lׅ/hh;->А:Z

    .line 115
    .line 116
    if-eqz v15, :cond_3

    .line 117
    .line 118
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path FROM playlist_entries\nINNER JOIN playlists ON playlist_entries.playlist_id=playlists._id\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE\n    AND SUBSTR(playlist_path,1,LENGTH(playlist_path)-LENGTH(playlist))=folders.path COLLATE NOCASE\nINNER JOIN folders ON folder_files.folder_id=folders._id\nWHERE\n    playlist_entries.folder_file_id IS NULL\n    AND playlists.playlist_path IS NOT NULL\n    AND IFNULL(cue_offset_ms, 0)=0   \n    AND folders.is_cue=0  AND folder_files.cue_folder_id IS NULL"

    .line 119
    .line 120
    :cond_3
    invoke-static {v12, v8, v7}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v12

    .line 124
    invoke-virtual {v1, v12}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v1, v4, v3, v9}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 128
    .line 129
    .line 130
    invoke-virtual {v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE\nINNER JOIN folders ON folder_files.folder_id=folders._id\nWHERE\nplaylist_entries.folder_file_id IS NULL\nAND IFNULL(cue_offset_ms, 0)=0   \nAND folders.is_cue=0 "

    .line 134
    .line 135
    iget-boolean v15, v11, Lׅ/hh;->А:Z

    .line 136
    .line 137
    if-eqz v15, :cond_4

    .line 138
    .line 139
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE\nINNER JOIN folders ON folder_files.folder_id=folders._id\nWHERE\nplaylist_entries.folder_file_id IS NULL\nAND IFNULL(cue_offset_ms, 0)=0   \nAND folders.is_cue=0  AND folder_files.cue_folder_id IS NULL"

    .line 140
    .line 141
    :cond_4
    invoke-static {v12, v8, v7}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    invoke-virtual {v1, v12}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries_cue AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path, folder_files.offset_ms FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE AND offset_ms=cue_offset_ms\nINNER JOIN folders ON folders.is_cue!=0\n    AND folder_files.folder_id=folders._id\n    AND cue_offset_ms IS NOT NULL\nWHERE\nplaylist_entries.folder_file_id IS NULL"

    .line 149
    .line 150
    iget-boolean v11, v11, Lׅ/hh;->А:Z

    .line 151
    .line 152
    if-eqz v11, :cond_5

    .line 153
    .line 154
    const-string v12, "CREATE TEMP TABLE IF NOT EXISTS _unresolved_playlist_entries_cue AS\nSELECT playlist_entries._id AS entry_id, folder_files._id AS file_id, folders.path, folder_files.offset_ms FROM playlist_entries\nINNER JOIN folder_files ON playlist_entries.file_name=folder_files.name COLLATE NOCASE AND offset_ms=cue_offset_ms\nINNER JOIN folders ON folders.is_cue!=0\n    AND folder_files.folder_id=folders._id\n    AND cue_offset_ms IS NOT NULL\nWHERE\nplaylist_entries.folder_file_id IS NULL AND folder_files.cue_folder_id IS NULL"

    .line 155
    .line 156
    :cond_5
    invoke-static {v12, v8, v7}, Lkotlin/text/StringsKt;->b(Ljava/lang/String;CC)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    invoke-virtual {v1, v7}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-static {v1, v4, v3, v9}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 164
    .line 165
    .line 166
    invoke-static {v1, v4, v2, v9}, Lׅ/vp0;->d(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1, v5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    const-wide/16 v2, 0x0

    .line 176
    .line 177
    invoke-static {v4, v1, v10, v2, v3}, Lׅ/i2;->y(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 178
    .line 179
    .line 180
    move-result-wide v4

    .line 181
    cmp-long v0, v4, v13

    .line 182
    .line 183
    if-gez v0, :cond_6

    .line 184
    .line 185
    sub-long/2addr v13, v4

    .line 186
    long-to-int v0, v13

    .line 187
    add-int/2addr v6, v0

    .line 188
    :cond_6
    if-lez v6, :cond_7

    .line 189
    .line 190
    const-wide/16 v2, 0x0

    .line 191
    .line 192
    invoke-static {v1, v2, v3}, Lׅ/ta0;->Х(Landroid/database/sqlite/SQLiteDatabase;J)V

    .line 193
    .line 194
    .line 195
    :cond_7
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 199
    .line 200
    .line 201
    return v6

    .line 202
    :goto_1
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    .line 203
    .line 204
    .line 205
    throw v0
.end method

.method public final d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z
    .locals 0

    .line 1
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->length()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-lez p5, :cond_0

    .line 6
    .line 7
    if-ne p5, p4, :cond_0

    .line 8
    .line 9
    const-string p5, "playlists._id"

    .line 10
    .line 11
    invoke-static {p6, p5, p2, p3, p4}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    if-nez p8, :cond_1

    .line 15
    .line 16
    sget-object p2, Lׅ/a20;->V:Lׅ/ci0;

    .line 17
    .line 18
    iget p2, p2, Lׅ/zf0;->А:I

    .line 19
    .line 20
    invoke-static {p2}, Lׅ/ta0;->А(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p7, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const-string p2, "playlists.playlist COLLATE NOCASE"

    .line 29
    .line 30
    invoke-virtual {p7, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    :goto_0
    invoke-virtual {p6}, Ljava/lang/StringBuilder;->length()I

    .line 34
    .line 35
    .line 36
    move-result p2

    .line 37
    if-le p2, p1, :cond_2

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    return p1

    .line 41
    :cond_2
    const/4 p1, 0x0

    .line 42
    return p1
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists.playlist"

    .line 2
    .line 3
    return-object v0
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
    const-string p2, "  FROM playlists LEFT JOIN playlist_entries ON playlists._id=playlist_id LEFT JOIN folder_files ON folder_files._id=folder_file_id LEFT JOIN folders ON folders._id=folder_id LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id WHERE playlists._id=? AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC ,sort LIMIT 1"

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

.method public final f()[I
    .locals 1

    .line 1
    const/16 v0, 0xc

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
        0x7f080153
        0x0
        0x0
        0x7f08014f
        0x1
        0x0
        0x7f08014e
        0x3
        0x0
        0x7f080154
        0x2
        0x0
    .end array-data
.end method

.method public final f0(Lׅ/rg1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/hh1;

    .line 2
    .line 3
    return p1
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists"

    .line 2
    .line 3
    return-object v0
.end method

.method public final g0(Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;)Lׅ/dg1;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p2}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 3
    .line 4
    .line 5
    move-result-wide v1

    .line 6
    const-wide/16 v3, 0x0

    .line 7
    .line 8
    cmp-long p2, v1, v3

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    filled-new-array {p2}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const-string v1, "SELECT keep_list_pos, keep_track_pos FROM playlists WHERE _id=?"

    .line 23
    .line 24
    invoke-virtual {p1, v1, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x0

    .line 29
    if-eqz v1, :cond_4

    .line 30
    .line 31
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 v5, 0x0

    .line 46
    :goto_0
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_2

    .line 51
    .line 52
    const/4 v2, 0x1

    .line 53
    :cond_2
    move v12, v5

    .line 54
    move v5, v2

    .line 55
    move v2, v12

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    const/4 v5, 0x0

    .line 58
    :goto_1
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 59
    .line 60
    .line 61
    move v10, v2

    .line 62
    move v11, v5

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    const/4 v10, 0x0

    .line 65
    const/4 v11, 0x0

    .line 66
    :goto_2
    const/4 v1, -0x1

    .line 67
    if-eqz v10, :cond_6

    .line 68
    .line 69
    const-string v2, "SELECT MAX(played_at), _id, sort FROM playlist_entries WHERE playlist_id=?"

    .line 70
    .line 71
    invoke-virtual {p1, v2, p2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_6

    .line 76
    .line 77
    invoke-interface {p1}, Landroid/database/Cursor;->moveToNext()Z

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eqz p2, :cond_5

    .line 82
    .line 83
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 84
    .line 85
    .line 86
    move-result-wide v3

    .line 87
    const/4 p2, 0x2

    .line 88
    invoke-interface {p1, p2}, Landroid/database/Cursor;->getInt(I)I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    :cond_5
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    .line 93
    .line 94
    .line 95
    move v9, v1

    .line 96
    :goto_3
    move-wide v7, v3

    .line 97
    goto :goto_4

    .line 98
    :cond_6
    const/4 v9, -0x1

    .line 99
    goto :goto_3

    .line 100
    :goto_4
    new-instance v6, Lׅ/dg1;

    .line 101
    .line 102
    invoke-direct/range {v6 .. v11}, Lׅ/dg1;-><init>(JIZZ)V

    .line 103
    .line 104
    .line 105
    return-object v6
.end method

.method public final h()[Ljava/lang/String;
    .locals 7

    .line 1
    const-string v5, "folder_files._id"

    .line 2
    .line 3
    const-string v6, "file_type"

    .line 4
    .line 5
    const-string v0, "folder_files._id"

    .line 6
    .line 7
    const-string v1, "COALESCE(folder_files.file_path,path||folder_files.name,folder_files.name)"

    .line 8
    .line 9
    const-string v2, "folders.is_cue"

    .line 10
    .line 11
    const-string v3, "cue_folder_id"

    .line 12
    .line 13
    const-string v4, "folders._id"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public final h0()[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final i(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
    .locals 0

    .line 1
    const-string p1, "playlists"

    .line 2
    .line 3
    const-string p3, "playlists.playlist"

    .line 4
    .line 5
    invoke-virtual {p2, p1, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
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

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000064

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final k0(ZLandroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-super {p0, p1, p2}, Lׅ/he;->k0(ZLandroid/net/Uri;)Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists"

    .line 2
    .line 3
    return-object v0
.end method

.method public final l0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists.num_files||\'  |  \'||playlists.dur_meta"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gh1;->H:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final bridge synthetic n0()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final o(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 0

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    invoke-interface {p3}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, "playlist"

    .line 11
    .line 12
    invoke-static {p3, p1, p6, p7}, Lׅ/th;->Х(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/util/regex/Matcher;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method

.method public final o0(Lcom/maxmpz/audioplayer/rest/RestProvider;Lcom/maxmpz/audioplayer/rest/library/UriAndIds;)Lׅ/dx;
    .locals 9

    .line 1
    iget-object v3, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->A:[J

    .line 2
    .line 3
    array-length v0, v3

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v0, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 9
    .line 10
    const-string v1, "num_cats"

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-object v2, p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->B:Landroid/net/Uri;

    .line 18
    .line 19
    array-length v5, v3

    .line 20
    const/4 v8, 0x1

    .line 21
    const/4 v4, 0x0

    .line 22
    move-object v0, p0

    .line 23
    move-object v1, p1

    .line 24
    move-object v7, p2

    .line 25
    invoke-virtual/range {v0 .. v8}, Lׅ/gh1;->Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->L0:Lׅ/ci0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final q0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f0100d6

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final r0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "selected_playlist"

    .line 2
    .line 3
    return-object v0
.end method

.method public final s(Lׅ/ls0;Lׅ/ye1;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)Z
    .locals 6

    .line 1
    invoke-virtual {p2}, Lׅ/ye1;->В()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v0, v0, 0x16

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p2, Lׅ/ye1;->X:Ljava/lang/String;

    .line 12
    .line 13
    const-string p2, "playlists.playlist"

    .line 14
    .line 15
    filled-new-array {p2}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    move-object v2, p3

    .line 22
    move-object v3, p4

    .line 23
    invoke-static/range {v0 .. v5}, Lׅ/i2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 24
    .line 25
    .line 26
    const-string p2, "playlists"

    .line 27
    .line 28
    iput-object p2, p1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 29
    .line 30
    const-string p2, "playlists.num_files"

    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string p2, "!=0 "

    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string p1, "playlists._id"

    .line 41
    .line 42
    iput-object p1, p5, Lׅ/cf1;->В:Ljava/lang/String;

    .line 43
    .line 44
    const-string p1, "playlists.playlist COLLATE NOCASE"

    .line 45
    .line 46
    iput-object p1, p5, Lׅ/cf1;->B:Ljava/lang/String;

    .line 47
    .line 48
    const/4 p1, 0x1

    .line 49
    return p1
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

.method public final x0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlists._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final y0(Lׅ/ye1;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lׅ/ye1;->X:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final z()I
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    return v0
.end method

.method public final В(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[Ljava/lang/String;[JIIIIZ)Landroid/database/Cursor;
    .locals 10

    .line 1
    move-object v9, p0

    .line 2
    move-object v0, p1

    .line 3
    move-object v1, p2

    .line 4
    move-object v2, p3

    .line 5
    move-object v3, p4

    .line 6
    move v4, p5

    .line 7
    move/from16 v5, p6

    .line 8
    .line 9
    move/from16 v6, p7

    .line 10
    .line 11
    move/from16 v7, p8

    .line 12
    .line 13
    move/from16 v8, p9

    .line 14
    .line 15
    invoke-static/range {v0 .. v9}, Lׅ/mr;->w(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[Ljava/lang/String;[JIIIIZLׅ/cg1;)Landroid/database/Cursor;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final К(Z)Lׅ/rg1;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public final Н(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/net/Uri;[JIIILcom/maxmpz/audioplayer/rest/library/UriAndIds;Z)Lׅ/dx;
    .locals 18

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    if-eqz v5, :cond_e

    .line 4
    .line 5
    move/from16 v6, p6

    .line 6
    .line 7
    if-ne v6, v5, :cond_0

    .line 8
    .line 9
    new-instance v7, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    array-length v1, v3

    .line 14
    mul-int/lit8 v1, v1, 0x5

    .line 15
    .line 16
    add-int/lit8 v1, v1, 0x40

    .line 17
    .line 18
    invoke-direct {v7, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 19
    .line 20
    .line 21
    new-instance v8, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const/4 v9, 0x0

    .line 27
    move-object/from16 v1, p0

    .line 28
    .line 29
    move-object/from16 v2, p2

    .line 30
    .line 31
    move/from16 v4, p4

    .line 32
    .line 33
    invoke-virtual/range {v1 .. v9}, Lׅ/gh1;->d0(Landroid/net/Uri;[JIIILjava/lang/StringBuilder;Ljava/lang/StringBuilder;Z)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    :cond_0
    const/4 v4, 0x0

    .line 40
    goto/16 :goto_6

    .line 41
    .line 42
    :cond_1
    invoke-virtual/range {p0 .. p0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 43
    .line 44
    .line 45
    move-result-object v9

    .line 46
    const-string v1, "playlists.playlist_path"

    .line 47
    .line 48
    const-string v2, "playlists._id"

    .line 49
    .line 50
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v10

    .line 54
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v11

    .line 58
    const/4 v13, 0x0

    .line 59
    const/4 v14, 0x0

    .line 60
    const/4 v12, 0x0

    .line 61
    move-object/from16 v8, p1

    .line 62
    .line 63
    invoke-virtual/range {v8 .. v14}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    new-instance v3, Lׅ/dx;

    .line 70
    .line 71
    const/4 v4, 0x1

    .line 72
    invoke-direct {v3, v5, v4}, Lׅ/dx;-><init>(IZ)V

    .line 73
    .line 74
    .line 75
    new-instance v5, Lׅ/gk1;

    .line 76
    .line 77
    invoke-direct {v5}, Lׅ/gk1;-><init>()V

    .line 78
    .line 79
    .line 80
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    const/4 v8, 0x0

    .line 85
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 86
    .line 87
    .line 88
    const/4 v9, 0x0

    .line 89
    const/4 v10, 0x0

    .line 90
    const/4 v11, 0x0

    .line 91
    :cond_2
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 92
    .line 93
    .line 94
    move-result v12

    .line 95
    if-eqz v12, :cond_8

    .line 96
    .line 97
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 98
    .line 99
    .line 100
    move-result-wide v12

    .line 101
    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v14

    .line 105
    const-wide/16 v15, 0x0

    .line 106
    .line 107
    cmp-long v17, v12, v15

    .line 108
    .line 109
    if-eqz v17, :cond_2

    .line 110
    .line 111
    if-eqz v14, :cond_7

    .line 112
    .line 113
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 114
    .line 115
    .line 116
    move-result v15

    .line 117
    if-nez v15, :cond_3

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_3
    invoke-virtual {v5, v6, v14}, Lׅ/gk1;->B(Landroid/content/Context;Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v15

    .line 124
    const/4 v0, -0x1

    .line 125
    if-eq v15, v0, :cond_6

    .line 126
    .line 127
    if-eqz v15, :cond_4

    .line 128
    .line 129
    if-eq v15, v4, :cond_5

    .line 130
    .line 131
    :cond_4
    add-int/lit8 v10, v10, 0x1

    .line 132
    .line 133
    :goto_1
    move-object v11, v14

    .line 134
    goto :goto_0

    .line 135
    :cond_5
    invoke-virtual {v3, v12, v13}, Lׅ/dx;->В(J)V

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :catchall_0
    move-exception v0

    .line 140
    goto :goto_5

    .line 141
    :cond_6
    add-int/lit8 v9, v9, 0x1

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_7
    :goto_2
    invoke-virtual {v3, v12, v13}, Lׅ/dx;->В(J)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_8
    iget v0, v3, Lׅ/dx;->A:I

    .line 149
    .line 150
    if-lez v0, :cond_9

    .line 151
    .line 152
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 153
    .line 154
    .line 155
    iget-object v0, v3, Lׅ/dx;->B:[J

    .line 156
    .line 157
    iget v4, v3, Lׅ/dx;->A:I

    .line 158
    .line 159
    invoke-static {v7, v2, v0, v8, v4}, Lׅ/i2;->А(Ljava/lang/StringBuilder;Ljava/lang/String;[JII)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_9

    .line 164
    .line 165
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-lez v0, :cond_9

    .line 170
    .line 171
    invoke-virtual/range {p0 .. p0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    move-object/from16 v8, p1

    .line 180
    .line 181
    const/4 v4, 0x0

    .line 182
    invoke-virtual {v8, v0, v2, v4}, Lcom/maxmpz/audioplayer/rest/RestProvider;->delete(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 183
    .line 184
    .line 185
    :cond_9
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v5}, Lׅ/gk1;->close()V

    .line 189
    .line 190
    .line 191
    if-lez v9, :cond_b

    .line 192
    .line 193
    if-nez v11, :cond_a

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_a
    new-instance v0, Lׅ/x20;

    .line 197
    .line 198
    invoke-direct {v0, v3, v11}, Lׅ/ad;-><init>(Lׅ/dx;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    throw v0

    .line 202
    :cond_b
    :goto_3
    if-lez v10, :cond_d

    .line 203
    .line 204
    if-nez v11, :cond_c

    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_c
    new-instance v0, Lׅ/y20;

    .line 208
    .line 209
    invoke-direct {v0, v3, v11}, Lׅ/ad;-><init>(Lׅ/dx;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw v0

    .line 213
    :cond_d
    :goto_4
    return-object v3

    .line 214
    :goto_5
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v5}, Lׅ/gk1;->close()V

    .line 218
    .line 219
    .line 220
    throw v0

    .line 221
    :goto_6
    return-object v4

    .line 222
    :cond_e
    new-instance v0, Ljava/lang/AssertionError;

    .line 223
    .line 224
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 225
    .line 226
    .line 227
    throw v0
.end method

.method public final О()Lׅ/rg1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/gh1;->Z0()Lׅ/hh1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final Р()I
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    return v0
.end method

.method public final Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-object p2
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
    const v0, 0x7f130013

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final у()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "playlist_art"

    .line 2
    .line 3
    return-object v0
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x10000064

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
