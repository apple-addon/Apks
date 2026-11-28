.class public final Lׅ/ue1;
.super Lׅ/te1;
.source "_"

# interfaces
.implements Lׅ/th1;
.implements Lׅ/lj1;
.implements Lׅ/qi1;
.implements Lׅ/hj1;


# static fields
.field public static final у:[Ljava/lang/String;


# instance fields
.field public final x:Lׅ/ke1;

.field public final y:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "artist_albums._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/ue1;->у:[Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lׅ/mg1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/mg1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/ke1;

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    invoke-direct {p1, p0, v0}, Lׅ/ke1;-><init>(Lׅ/he;I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/ue1;->x:Lׅ/ke1;

    .line 11
    .line 12
    new-instance p1, Lׅ/О;

    .line 13
    .line 14
    const/16 v0, 0x18

    .line 15
    .line 16
    invoke-direct {p1, v0, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lׅ/ue1;->y:Lkotlin/Lazy;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const p2, 0x7f080051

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

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->s0:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F0()I
    .locals 1

    .line 1
    const v0, 0x7f080051

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final G0(Ljava/lang/String;)Lׅ/aj1;
    .locals 1

    .line 1
    const-string v0, "files"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lׅ/ue1;->y:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/ve1;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/ve1;->P:Lׅ/oe1;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public final H()I
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    return v0
.end method

.method public final I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->G:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final L0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums_by_artist"

    .line 2
    .line 3
    return-object v0
.end method

.method public final O(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/mg1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    return-object p1
.end method

.method public final P()I
    .locals 1

    .line 1
    const v0, 0x7f130002

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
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
    invoke-virtual/range {v0 .. v6}, Lׅ/ue1;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/ue1;->у:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artist_albums._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object p1, Lׅ/m30;->о:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p1, " LEFT JOIN album_artists ON album_artists._id =albums.album_artist_id AND albums.album_artist_id!=1000"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, ""

    .line 11
    .line 12
    :goto_0
    const-string v0, "artist_albums INNER JOIN albums ON albums._id=artist_albums.album_id INNER JOIN artists ON artists._id =artist_albums.artist_id LEFT JOIN folder_files ON folder_files.artist_id=artist_albums.artist_id AND folder_files.album_id=artist_albums.album_id"

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object p1, Lׅ/m30;->Р:Lׅ/xu1;

    .line 21
    .line 22
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    const-string p1, "albums.num_files"

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p1, "!=0 "

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    sget-object p1, Lׅ/te1;->Х:[Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {p3, p1, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 39
    .line 40
    .line 41
    const-string p1, "artist_albums._id"

    .line 42
    .line 43
    iput-object p1, p6, Lׅ/ng1;->В:Ljava/lang/String;

    .line 44
    .line 45
    sget-object p1, Lׅ/m30;->G:Lׅ/ti0;

    .line 46
    .line 47
    iget p1, p1, Lׅ/qg0;->А:I

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Lׅ/te1;->О(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 54
    .line 55
    sget-object p1, Lׅ/ue1;->у:[Ljava/lang/String;

    .line 56
    .line 57
    return-object p1
.end method

.method public final Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "UPDATE artist_albums SET played_at=IFNULL((SELECT MAX(folder_files.played_at) FROM folder_files  INNER JOIN artist_albums ON folder_files.artist_id=artist_albums.artist_id  AND folder_files.album_id=artist_albums.album_id), 0)"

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
    const v0, 0x7f0100e4

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->G:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final c()I
    .locals 1

    .line 1
    const v0, 0x7f08092e

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final c0()Lׅ/ej1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ue1;->x:Lׅ/ke1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e0(Lׅ/yf0;Lׅ/tj1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-object p2
.end method

.method public final f0(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;[Ljava/lang/String;I)Landroid/database/Cursor;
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
    const-string p2, "  FROM folder_files INNER JOIN artist_albums ON artist_albums.album_id=folder_files.album_id AND artist_albums.artist_id=folder_files.artist_id INNER JOIN folders ON folders._id=folder_id INNER JOIN albums ON albums._id=folder_files.album_id INNER JOIN artists ON artists._id=folder_files.artist_id  LEFT JOIN album_artists ON album_artists._id =albums.album_artist_id AND albums.album_artist_id!=1000 WHERE artist_albums._id=? AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC LIMIT 1"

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

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "albums_by_artist"

    .line 2
    .line 3
    return-object v0
.end method

.method public final g0(Lׅ/ci1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/ve1;

    .line 2
    .line 3
    return p1
.end method

.method public final j0()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x100000fa

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artist_albums"

    .line 2
    .line 3
    return-object v0
.end method

.method public final m0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artist_albums.num_files||\' | \'||artist_albums.dur_meta||(CASE album_year WHEN 10000 THEN \'\' ELSE \' | \'||album_year END)"

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ue1;->y:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/ve1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->s0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f0100d4

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final r0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 1

    .line 1
    const-string p2, "SELECT artist_albums._id FROM artist_albums WHERE artist_albums.album_id=? AND artist_albums.artist_id=? LIMIT 1"

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-virtual {p1, p2, p6, p7}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x2

    .line 12
    invoke-virtual {p1, p2, p8, p9}, Landroid/database/sqlite/SQLiteProgram;->bindLong(IJ)V

    .line 13
    .line 14
    .line 15
    const-wide/16 p2, 0x0

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    .line 18
    .line 19
    .line 20
    move-result-wide p4
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDoneException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    move-object p2, v0

    .line 27
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 28
    .line 29
    .line 30
    throw p2

    .line 31
    :catch_0
    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 32
    .line 33
    .line 34
    move-wide p4, p2

    .line 35
    :goto_0
    cmp-long p1, p4, p2

    .line 36
    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    const-wide/16 p6, 0x0

    .line 42
    .line 43
    const/4 p8, -0x1

    .line 44
    move-object p3, p0

    .line 45
    invoke-virtual/range {p3 .. p8}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    :goto_1
    return-object p1
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    return v0
.end method

.method public final Н()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artist_albums INNER JOIN albums ON albums._id=artist_albums.album_id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final С(Landroid/database/sqlite/SQLiteDatabase;JLjava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lׅ/m30;->о:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, " LEFT JOIN album_artists ON album_artists._id =albums.album_artist_id AND albums.album_artist_id!=1000"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v2, "SELECT "

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p4, " FROM artist_albums INNER JOIN albums ON albums._id=artist_albums.album_id INNER JOIN artists ON artists._id=artist_albums.artist_id"

    .line 23
    .line 24
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p4, " WHERE artist_albums._id=?"

    .line 31
    .line 32
    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p4

    .line 39
    const-string v0, "RestAlbumsByArtist"

    .line 40
    .line 41
    invoke-static {v0, p1, p4, p2, p3}, Lׅ/l2;->К(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x100000fa

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
