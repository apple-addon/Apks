.class public final Lׅ/vj1;
.super Lׅ/he;
.source "_"

# interfaces
.implements Lׅ/qg1;
.implements Lׅ/th1;
.implements Lׅ/ah1;
.implements Lׅ/tg1;
.implements Lׅ/rh1;
.implements Lׅ/wh1;
.implements Lׅ/lj1;
.implements Lׅ/qi1;
.implements Lׅ/hj1;
.implements Lׅ/uh1;


# static fields
.field public static final y:[Ljava/lang/String;

.field public static final у:[Ljava/lang/String;


# instance fields
.field public final X:Lkotlin/Lazy;

.field public final x:Ljava/lang/String;

.field public final Х:Lkotlin/Lazy;

.field public final х:Lׅ/ke1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "years._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/vj1;->y:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "years.year"

    .line 10
    .line 11
    filled-new-array {v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lׅ/vj1;->у:[Ljava/lang/String;

    .line 16
    .line 17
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
    const/16 v0, 0xd

    .line 7
    .line 8
    invoke-direct {p1, p0, v0}, Lׅ/ke1;-><init>(Lׅ/he;I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/vj1;->х:Lׅ/ke1;

    .line 12
    .line 13
    new-instance p1, Lׅ/uj1;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-direct {p1, p0, v0}, Lׅ/uj1;-><init>(Lׅ/vj1;I)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lׅ/vj1;->Х:Lkotlin/Lazy;

    .line 24
    .line 25
    new-instance p1, Lׅ/uj1;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-direct {p1, p0, v0}, Lׅ/uj1;-><init>(Lׅ/vj1;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lׅ/vj1;->X:Lkotlin/Lazy;

    .line 36
    .line 37
    const-string p1, "years"

    .line 38
    .line 39
    iput-object p1, p0, Lׅ/vj1;->x:Ljava/lang/String;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const p2, 0x7f0809d2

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

.method public final C()I
    .locals 1

    .line 1
    const/16 v0, 0xd

    .line 2
    .line 3
    return v0
.end method

.method public final C0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NULL"

    .line 2
    .line 3
    return-object v0
.end method

.method public final D0()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->T0:Lׅ/ti0;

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
    const v0, 0x7f0809d2

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final G0(Ljava/lang/String;)Lׅ/aj1;
    .locals 1

    .line 1
    const-string v0, "albums"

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
    iget-object p1, p0, Lׅ/vj1;->Х:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/wj1;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/wj1;->у:Lׅ/me1;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    const-string v0, "files"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lׅ/vj1;->X:Lkotlin/Lazy;

    .line 29
    .line 30
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lׅ/zj1;

    .line 35
    .line 36
    iget-object p1, p1, Lׅ/zj1;->Р:Lׅ/oe1;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    return-object p1
.end method

.method public final H()I
    .locals 1

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    return v0
.end method

.method public final I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->a0:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "CASE years._id WHEN 1000 THEN NULL ELSE years.year END"

    .line 2
    .line 3
    return-object v0
.end method

.method public final L0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "years"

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
    const v0, 0x7f130024

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Q()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "years.created_at"

    .line 2
    .line 3
    return-object v0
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
    invoke-virtual/range {v0 .. v6}, Lׅ/vj1;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/vj1;->y:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final R(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "years.year DESC"

    .line 2
    .line 3
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "years._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "years"

    .line 2
    .line 3
    iput-object p1, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object p1, Lׅ/m30;->Р:Lׅ/xu1;

    .line 6
    .line 7
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const-string p1, "years.num_files"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "!=0 "

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    sget-object p1, Lׅ/vj1;->у:[Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {p3, p1, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "years._id"

    .line 27
    .line 28
    iput-object p1, p6, Lׅ/ng1;->В:Ljava/lang/String;

    .line 29
    .line 30
    sget-object p1, Lׅ/m30;->a0:Lׅ/ti0;

    .line 31
    .line 32
    iget p1, p1, Lׅ/qg0;->А:I

    .line 33
    .line 34
    invoke-static {p1}, Lׅ/qq0;->r(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 39
    .line 40
    sget-object p1, Lׅ/vj1;->y:[Ljava/lang/String;

    .line 41
    .line 42
    return-object p1
.end method

.method public final Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lׅ/te1;->Y0(Landroid/database/sqlite/SQLiteDatabase;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "UPDATE years SET played_at=IFNULL((SELECT MAX(played_at) FROM albums WHERE albums.album_year=years.year), 0)"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final Z()I
    .locals 1

    .line 1
    const v0, 0x7f01057b

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->a0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final c0()Lׅ/ej1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vj1;->х:Lׅ/ke1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "years.year"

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

.method public final f()[I
    .locals 1

    .line 1
    const/16 v0, 0x9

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
        0x7f0800f0
        0x0
        0x0
        0x7f0800df
        0x1
        0x0
        0x7f0800e4
        0x2
        0x0
    .end array-data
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
    const-string p2, "  FROM years INNER JOIN folder_files ON folder_files.year=years.year  INNER JOIN folders ON folders._id=folder_files.folder_id  LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id WHERE years._id=? AND folder_files.album_id!=1000 AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC, title_tag LIMIT 1"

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
    const-string v0, "years"

    .line 2
    .line 3
    return-object v0
.end method

.method public final g0(Lׅ/ci1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/wj1;

    .line 2
    .line 3
    return p1
.end method

.method public final j(Lcom/auris/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 0

    .line 1
    const-string p1, "years"

    .line 2
    .line 3
    invoke-virtual {p2, p1, p4, p5, p6}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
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
    const v0, 0x1000014a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "years"

    .line 2
    .line 3
    return-object v0
.end method

.method public final m0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "years.num_files||\' | \'||years.dur_meta"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vj1;->x:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "unknown year"

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vj1;->X:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/zj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->T0:Lׅ/ti0;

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
    const v0, 0x7f010579

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final r0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 0

    .line 1
    const-string p4, "RestYears"

    .line 2
    .line 3
    const-string p5, "SELECT _id FROM years WHERE year=(SELECT year FROM folder_files WHERE folder_files._id=?)"

    .line 4
    .line 5
    invoke-static {p4, p1, p5, p2, p3}, Lׅ/l2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p7

    .line 9
    const-wide/16 p1, 0x0

    .line 10
    .line 11
    cmp-long p3, p7, p1

    .line 12
    .line 13
    if-nez p3, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return-object p1

    .line 17
    :cond_0
    const-wide/16 p9, 0x0

    .line 18
    .line 19
    const/4 p11, -0x1

    .line 20
    move-object p6, p0

    .line 21
    invoke-virtual/range {p6 .. p11}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public final x0(Landroid/net/Uri;)Landroid/net/Uri;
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

.method public final y0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "years._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final z()I
    .locals 1

    .line 1
    const/16 v0, 0x11

    .line 2
    .line 3
    return v0
.end method

.method public final А()Lׅ/vg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vj1;->Х:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/wj1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final К()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "years.aa_status"

    .line 2
    .line 3
    return-object v0
.end method

.method public final О(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/qq0;->r(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x1000014a

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
