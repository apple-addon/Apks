.class public final Lׅ/ze1;
.super Lׅ/cf1;
.source "_"

# interfaces
.implements Lׅ/sg1;
.implements Lׅ/lj1;
.implements Lׅ/qi1;
.implements Lׅ/hj1;
.implements Lׅ/uh1;


# instance fields
.field public final X:Lׅ/ke1;

.field public final x:Lkotlin/Lazy;

.field public final y:Lkotlin/Lazy;

.field public final у:Ljava/lang/String;


# direct methods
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
    const/4 v0, 0x4

    .line 7
    invoke-direct {p1, p0, v0}, Lׅ/ke1;-><init>(Lׅ/he;I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/ze1;->X:Lׅ/ke1;

    .line 11
    .line 12
    new-instance p1, Lׅ/ye1;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-direct {p1, p0, v0}, Lׅ/ye1;-><init>(Lׅ/ze1;I)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lׅ/ze1;->x:Lkotlin/Lazy;

    .line 23
    .line 24
    new-instance p1, Lׅ/ye1;

    .line 25
    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-direct {p1, p0, v0}, Lׅ/ye1;-><init>(Lׅ/ze1;I)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lׅ/ze1;->y:Lkotlin/Lazy;

    .line 35
    .line 36
    const-string p1, "artists"

    .line 37
    .line 38
    iput-object p1, p0, Lׅ/ze1;->у:Ljava/lang/String;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const p2, 0x7f08007d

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
    const/16 v0, 0x8

    .line 2
    .line 3
    return v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->y0:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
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
    invoke-virtual {p0}, Lׅ/ze1;->a1()Lׅ/af1;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p1, p1, Lׅ/af1;->у:Lׅ/me1;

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
    iget-object p1, p0, Lׅ/ze1;->x:Lkotlin/Lazy;

    .line 25
    .line 26
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lׅ/df1;

    .line 31
    .line 32
    iget-object p1, p1, Lׅ/df1;->Р:Lׅ/oe1;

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
    sget-object v0, Lׅ/m30;->t:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final P()I
    .locals 1

    .line 1
    const v0, 0x7f130003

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
    invoke-virtual/range {v0 .. v6}, Lׅ/ze1;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/cf1;->х:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final R(I)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object p1, Lׅ/m30;->О:Lׅ/xu1;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    const-string p1, "artist"

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    const-string p1, "artist_sort"

    .line 14
    .line 15
    :goto_0
    const-string v0, " COLLATE NOCASE"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_1
    new-instance p1, Lׅ/qn;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 25
    .line 26
    .line 27
    throw p1
.end method

.method public final V(Lׅ/jg1;Landroid/database/Cursor;J)Landroid/net/Uri$Builder;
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

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 1

    .line 1
    const-string p1, "artists"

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
    const-string p1, "artists.num_files"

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
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    sget-object v0, Lׅ/m30;->k:Lׅ/xu1;

    .line 25
    .line 26
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 27
    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const-string p1, " AND "

    .line 33
    .line 34
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    const-string p1, "artists.is_unsplit"

    .line 38
    .line 39
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string p1, "=0 "

    .line 43
    .line 44
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    sget-object p1, Lׅ/cf1;->Х:[Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {p3, p1, p4, p5}, Lׅ/l2;->В(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;)V

    .line 50
    .line 51
    .line 52
    const-string p1, "artists._id"

    .line 53
    .line 54
    iput-object p1, p6, Lׅ/ng1;->В:Ljava/lang/String;

    .line 55
    .line 56
    sget-object p1, Lׅ/m30;->t:Lׅ/ti0;

    .line 57
    .line 58
    iget p1, p1, Lׅ/qg0;->А:I

    .line 59
    .line 60
    invoke-static {p1}, Lׅ/uh;->I(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p6, Lׅ/ng1;->B:Ljava/lang/String;

    .line 65
    .line 66
    sget-object p1, Lׅ/cf1;->х:[Ljava/lang/String;

    .line 67
    .line 68
    return-object p1
.end method

.method public final Y0(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 1

    .line 1
    const-string v0, "UPDATE artists SET played_at=IFNULL((SELECT MAX(played_at) FROM folder_files INNER JOIN multi_artists ON multi_artists.file_id=folder_files._id WHERE multi_artists.artist_id=artists._id), 0)"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final a(IJ)Landroid/net/Uri$Builder;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {v0, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    const-string p3, "albums"

    .line 18
    .line 19
    invoke-virtual {p2, p3}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const/4 p3, -0x1

    .line 24
    if-eq p1, p3, :cond_0

    .line 25
    .line 26
    const-string p3, "pos"

    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p2, p3, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 33
    .line 34
    .line 35
    :cond_0
    return-object p2
.end method

.method public final a1()Lׅ/af1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ze1;->y:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/af1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->t:Lׅ/ti0;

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
    iget-object v0, p0, Lׅ/ze1;->X:Lׅ/ke1;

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

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists"

    .line 2
    .line 3
    return-object v0
.end method

.method public final i0()[Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists._id"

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

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x100001f4

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final m0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "artists.num_files||\' | \'||artists.dur_meta"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ze1;->у:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final p()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ze1;->x:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/df1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->y0:Lׅ/ti0;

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
    const v0, 0x7f0100d2

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final s(Lׅ/ft0;Lׅ/jg1;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)Z
    .locals 8

    .line 1
    invoke-virtual {p2}, Lׅ/jg1;->В()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v0, v0, 0x4

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v2, p2, Lׅ/jg1;->х:Ljava/lang/String;

    .line 12
    .line 13
    const-string p2, "artist"

    .line 14
    .line 15
    filled-new-array {p2}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, 0x0

    .line 21
    move-object v4, p3

    .line 22
    move-object v5, p4

    .line 23
    invoke-static/range {v2 .. v7}, Lׅ/l2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 24
    .line 25
    .line 26
    const-string p2, "artists"

    .line 27
    .line 28
    iput-object p2, p1, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object p2, Lׅ/m30;->Р:Lׅ/xu1;

    .line 31
    .line 32
    iget-boolean p2, p2, Lׅ/ih;->А:Z

    .line 33
    .line 34
    const/4 p3, 0x1

    .line 35
    if-nez p2, :cond_1

    .line 36
    .line 37
    const-string p2, "artists.num_files"

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string p2, "!=0 "

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    :cond_1
    sget-object p2, Lׅ/m30;->k:Lׅ/xu1;

    .line 49
    .line 50
    iget-boolean p2, p2, Lׅ/ih;->А:Z

    .line 51
    .line 52
    if-nez p2, :cond_3

    .line 53
    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    const-string p2, " AND "

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    const-string p2, "artists.is_unsplit"

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string p2, "=0 "

    .line 67
    .line 68
    invoke-virtual {p1, p2}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    const-string p1, "artists._id"

    .line 72
    .line 73
    iput-object p1, p5, Lׅ/ng1;->В:Ljava/lang/String;

    .line 74
    .line 75
    const-string p1, "artist COLLATE NOCASE"

    .line 76
    .line 77
    iput-object p1, p5, Lׅ/ng1;->B:Ljava/lang/String;

    .line 78
    .line 79
    return p3
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    return v0
.end method

.method public final z0(Lׅ/jg1;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lׅ/jg1;->х:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final А()Lׅ/vg1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/ze1;->a1()Lׅ/af1;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x100001f4

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
