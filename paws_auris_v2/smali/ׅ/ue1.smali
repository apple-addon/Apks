.class public final Lׅ/ue1;
.super Lׅ/he;
.source "_"

# interfaces
.implements Lׅ/gf1;
.implements Lׅ/ig1;
.implements Lׅ/pf1;
.implements Lׅ/if1;
.implements Lׅ/gg1;
.implements Lׅ/lg1;
.implements Lׅ/jg1;
.implements Lׅ/hf1;
.implements Lׅ/ai1;
.implements Lׅ/fh1;
.implements Lׅ/wh1;
.implements Lׅ/tf1;


# static fields
.field public static final P:[Ljava/lang/String;

.field public static final р:[Ljava/lang/String;


# instance fields
.field public final H:Lkotlin/Lazy;

.field public final K:Lkotlin/Lazy;

.field public final y:Lׅ/zc1;

.field public final Р:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "genres._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/ue1;->P:[Ljava/lang/String;

    .line 8
    .line 9
    const-string v0, "genre"

    .line 10
    .line 11
    filled-new-array {v0}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lׅ/ue1;->р:[Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/zc1;

    .line 5
    .line 6
    const/16 v1, 0xa

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Lׅ/zc1;-><init>(Lׅ/he;I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/ue1;->y:Lׅ/zc1;

    .line 12
    .line 13
    new-instance v0, Lׅ/qe1;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    invoke-direct {v0, v1, p0}, Lׅ/qe1;-><init>(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lׅ/ue1;->K:Lkotlin/Lazy;

    .line 24
    .line 25
    new-instance v0, Lׅ/yb0;

    .line 26
    .line 27
    const/4 v1, 0x6

    .line 28
    invoke-direct {v0, p1, v1, p0}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lׅ/ue1;->H:Lkotlin/Lazy;

    .line 36
    .line 37
    const-string p1, "genres"

    .line 38
    .line 39
    iput-object p1, p0, Lׅ/ue1;->Р:Ljava/lang/String;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const p2, 0x7f0802bf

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
    const/16 v0, 0x9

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

.method public final E0()I
    .locals 1

    .line 1
    const v0, 0x7f0802bf

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->D0:Lׅ/ci0;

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
    invoke-virtual {p0}, Lׅ/ue1;->Z0()Lׅ/ve1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p1, p1, Lׅ/ve1;->р:Lׅ/bd1;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    const-string v0, "files"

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
    iget-object p1, p0, Lׅ/ue1;->H:Lkotlin/Lazy;

    .line 25
    .line 26
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lׅ/xe1;

    .line 31
    .line 32
    iget-object p1, p1, Lׅ/xe1;->o:Lׅ/dd1;

    .line 33
    .line 34
    return-object p1

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    return-object p1
.end method

.method public final I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->L:Lׅ/ci0;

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
    const-string v0, "CASE genres._id WHEN 1000 THEN NULL ELSE genre END"

    .line 2
    .line 3
    return-object v0
.end method

.method public final K()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genres.aa_status"

    .line 2
    .line 3
    return-object v0
.end method

.method public final K0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genres"

    .line 2
    .line 3
    return-object v0
.end method

.method public final L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/StringBuilder;)Ljava/lang/StringBuilder;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p6, p1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 3
    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p6, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-static {p6}, Lׅ/vp0;->V(Ljava/lang/StringBuilder;)V

    .line 18
    .line 19
    .line 20
    return-object p6

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public final O(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p1}, Lׅ/sa0;->В(I)Ljava/lang/String;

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
    const-string v0, "genres.created_at"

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
    invoke-virtual/range {v0 .. v6}, Lׅ/ue1;->X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/ue1;->P:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final R(I)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "genre COLLATE NOCASE"

    .line 2
    .line 3
    return-object p1
.end method

.method public final U()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genres._id"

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
    .locals 0

    .line 1
    const-string p1, "genres INNER JOIN genre_entries ON genre_entries.genre_id=genres._id INNER JOIN folder_files ON folder_files._id=genre_entries.folder_file_id"

    .line 2
    .line 3
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object p1, Lׅ/a20;->P:Lׅ/mt1;

    .line 6
    .line 7
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    const-string p1, "genres.num_files"

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "!=0 "

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    sget-object p1, Lׅ/ue1;->р:[Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {p3, p1, p4, p5}, Lׅ/i2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "genres._id"

    .line 27
    .line 28
    iput-object p1, p6, Lׅ/cf1;->В:Ljava/lang/String;

    .line 29
    .line 30
    sget-object p1, Lׅ/a20;->L:Lׅ/ci0;

    .line 31
    .line 32
    iget p1, p1, Lׅ/zf0;->А:I

    .line 33
    .line 34
    invoke-static {p1}, Lׅ/sa0;->В(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p6, Lׅ/cf1;->B:Ljava/lang/String;

    .line 39
    .line 40
    sget-object p1, Lׅ/ue1;->P:[Ljava/lang/String;

    .line 41
    .line 42
    return-object p1
.end method

.method public final Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "UPDATE genres SET played_at=IFNULL((SELECT MAX(played_at) FROM folder_files INNER JOIN genre_entries ON genre_entries.folder_file_id=folder_files._id WHERE genre_entries.genre_id=genres._id), 0)"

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
    const v0, 0x7f0100e7

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Z0()Lׅ/ve1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ue1;->K:Lkotlin/Lazy;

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

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->L:Lׅ/ci0;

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
    iget-object v0, p0, Lׅ/ue1;->y:Lׅ/zc1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genre"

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
    const-string p2, "  FROM genre_entries INNER JOIN genres ON genres._id=genre_entries.genre_id  INNER JOIN folder_files ON folder_files._id=genre_entries.folder_file_id  INNER JOIN folders ON folders._id=folder_files.folder_id  LEFT JOIN albums ON albums._id=folder_files.album_id LEFT JOIN artists ON artists._id=folder_files.artist_id WHERE genre_id=? AND (folder_files.aa_status IS NULL OR folder_files.aa_status!=2) ORDER BY folder_files.aa_status DESC, title_tag LIMIT 1"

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
        0x7f080153
        0x0
        0x0
        0x7f08014f
        0x1
        0x0
        0x7f080154
        0x2
        0x0
    .end array-data
.end method

.method public final f0(Lׅ/rg1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/ve1;

    .line 2
    .line 3
    return p1
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genres"

    .line 2
    .line 3
    return-object v0
.end method

.method public final h0()[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genres._id"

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
    const v0, 0x10000140

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genres"

    .line 2
    .line 3
    return-object v0
.end method

.method public final l0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genres.num_files||\' | \'||genres.dur_meta"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ue1;->Р:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "unknown genre"

    .line 2
    .line 3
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
    const-string p1, "music genre"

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

.method public final p0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/a20;->D0:Lׅ/ci0;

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
    const-string p4, "RestGenres"

    .line 2
    .line 3
    const-string p5, "SELECT genre_id FROM genre_entries WHERE genre_entries.folder_file_id=? LIMIT 1"

    .line 4
    .line 5
    invoke-static {p4, p1, p5, p2, p3}, Lׅ/i2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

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

.method public final r()I
    .locals 1

    .line 1
    const v0, 0x7f0100d7

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final r0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "selected_genre"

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
    and-int/lit8 v0, v0, 0x8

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
    iget-object v0, p2, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 12
    .line 13
    const-string p2, "genre"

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
    const-string p2, "genres INNER JOIN genre_entries ON genre_entries.genre_id=genres._id INNER JOIN folder_files ON folder_files._id=genre_entries.folder_file_id"

    .line 27
    .line 28
    iput-object p2, p1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object p2, Lׅ/a20;->P:Lׅ/mt1;

    .line 31
    .line 32
    iget-boolean p2, p2, Lׅ/hh;->А:Z

    .line 33
    .line 34
    if-nez p2, :cond_1

    .line 35
    .line 36
    const-string p2, "genres.num_files"

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string p2, "!=0 "

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    const-string p1, "genres._id"

    .line 47
    .line 48
    iput-object p1, p5, Lׅ/cf1;->В:Ljava/lang/String;

    .line 49
    .line 50
    const-string p1, "genre COLLATE NOCASE"

    .line 51
    .line 52
    iput-object p1, p5, Lׅ/cf1;->B:Ljava/lang/String;

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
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
    const-string v0, "genres._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final y0(Lׅ/ye1;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lׅ/ye1;->Х:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final z()I
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    return v0
.end method

.method public final А()Lׅ/kf1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/ue1;->Z0()Lׅ/ve1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final О()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ue1;->H:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/xe1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final Р()I
    .locals 1

    .line 1
    const/16 v0, 0xb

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
    const v0, 0x7f13000d

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final у()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "genre_art"

    .line 2
    .line 3
    return-object v0
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x10000140

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
