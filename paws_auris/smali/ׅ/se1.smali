.class public final Lׅ/se1;
.super Lׅ/te1;
.source "_"

# interfaces
.implements Lׅ/th1;
.implements Lׅ/sg1;
.implements Lׅ/lj1;
.implements Lׅ/qi1;
.implements Lׅ/hj1;


# instance fields
.field public final x:Lׅ/ke1;

.field public final y:Lkotlin/Lazy;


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
    const/4 v0, 0x2

    .line 7
    invoke-direct {p1, p0, v0}, Lׅ/ke1;-><init>(Lׅ/he;I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/se1;->x:Lׅ/ke1;

    .line 11
    .line 12
    new-instance p1, Lׅ/О;

    .line 13
    .line 14
    const/16 v0, 0x17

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
    iput-object p1, p0, Lׅ/se1;->y:Lkotlin/Lazy;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;I)Ljava/lang/String;
    .locals 0

    .line 1
    const p2, 0x7f080050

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
    sget-object v0, Lׅ/m30;->q0:Lׅ/ti0;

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
    const v0, 0x7f080050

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
    iget-object p1, p0, Lׅ/se1;->y:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/we1;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/we1;->P:Lׅ/oe1;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public final I(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->r:Lׅ/ti0;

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
    const/high16 v0, 0x7f130000

    .line 2
    .line 3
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
    invoke-virtual/range {v0 .. v6}, Lׅ/se1;->X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    sget-object p1, Lׅ/te1;->X:[Ljava/lang/String;

    .line 12
    .line 13
    return-object p1
.end method

.method public final V(Lׅ/jg1;Landroid/database/Cursor;J)Landroid/net/Uri$Builder;
    .locals 8

    .line 1
    invoke-virtual {p1}, Lׅ/jg1;->В()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x6

    .line 6
    and-int/2addr p1, v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {p2, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 9
    .line 10
    .line 11
    move-result-wide v5

    .line 12
    const/4 p2, 0x2

    .line 13
    iget-object v1, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 14
    .line 15
    if-eq p1, p2, :cond_1

    .line 16
    .line 17
    if-eq p1, v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-virtual {v1}, Lׅ/mg1;->getArtists()Lׅ/ze1;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lׅ/ze1;->a1()Lׅ/af1;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const/4 v7, -0x1

    .line 30
    move-wide v3, p3

    .line 31
    invoke-virtual/range {v2 .. v7}, Lׅ/af1;->N(JJI)Landroid/net/Uri$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_1
    move-wide v3, p3

    .line 37
    invoke-virtual {v1}, Lׅ/mg1;->getAlbums()Lׅ/se1;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-wide v1, v3

    .line 42
    const-wide/16 v3, 0x0

    .line 43
    .line 44
    const/4 v5, -0x1

    .line 45
    invoke-virtual/range {v0 .. v5}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 6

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
    const-string v0, "albums INNER JOIN folder_files ON folder_files.album_id=albums._id INNER JOIN artists ON artists._id =folder_files.artist_id"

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
    sget-object v5, Lׅ/te1;->х:[Ljava/lang/String;

    .line 37
    .line 38
    move-object v0, p0

    .line 39
    move-object v1, p3

    .line 40
    move-object v2, p4

    .line 41
    move-object v3, p5

    .line 42
    move-object v4, p6

    .line 43
    invoke-virtual/range {v0 .. v5}, Lׅ/te1;->Z0(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;[Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, Lׅ/te1;->X:[Ljava/lang/String;

    .line 47
    .line 48
    return-object p1
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->r:Lׅ/ti0;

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
    iget-object v0, p0, Lׅ/se1;->x:Lׅ/ke1;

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

.method public final g0(Lׅ/ci1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/we1;

    .line 2
    .line 3
    return p1
.end method

.method public final i0()[Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "albums._id"

    .line 2
    .line 3
    const-string v1, "artists._id"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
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
    const v0, 0x100000c8

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final p()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/se1;->y:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/we1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->q0:Lׅ/ti0;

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
    const v0, 0x7f0100d1

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final r0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p6, p7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string p2, "files"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final s(Lׅ/ft0;Lׅ/jg1;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)Z
    .locals 11

    .line 1
    move-object/from16 v8, p5

    .line 2
    .line 3
    invoke-virtual {p2}, Lׅ/jg1;->В()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    and-int/lit8 v4, v2, 0x6

    .line 8
    .line 9
    const/4 v5, 0x2

    .line 10
    and-int/2addr v2, v5

    .line 11
    const/4 v6, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    return v6

    .line 15
    :cond_0
    const/4 v9, 0x1

    .line 16
    if-ne v4, v5, :cond_1

    .line 17
    .line 18
    const/4 v6, 0x1

    .line 19
    :cond_1
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const-string v10, " AND "

    .line 24
    .line 25
    if-lez v2, :cond_2

    .line 26
    .line 27
    invoke-virtual {p3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    :cond_2
    iget-object v2, p2, Lׅ/jg1;->A:Ljava/lang/String;

    .line 31
    .line 32
    const-string v4, "album"

    .line 33
    .line 34
    filled-new-array {v4}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    const/4 v7, 0x0

    .line 39
    move-object v5, p4

    .line 40
    move-object v3, v4

    .line 41
    move-object v4, p3

    .line 42
    invoke-static/range {v2 .. v7}, Lׅ/l2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 43
    .line 44
    .line 45
    iget-object v2, p2, Lׅ/jg1;->х:Ljava/lang/String;

    .line 46
    .line 47
    if-eqz v2, :cond_5

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_3

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->length()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-lez v2, :cond_4

    .line 61
    .line 62
    invoke-virtual {p3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    :cond_4
    iget-object v1, p2, Lׅ/jg1;->х:Ljava/lang/String;

    .line 66
    .line 67
    const-string v2, "artist"

    .line 68
    .line 69
    filled-new-array {v2}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 v6, 0x0

    .line 75
    move-object v3, p3

    .line 76
    move-object v4, p4

    .line 77
    invoke-static/range {v1 .. v6}, Lׅ/l2;->B(Ljava/lang/CharSequence;[Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;ZZ)Z

    .line 78
    .line 79
    .line 80
    :cond_5
    :goto_0
    const-string v1, "albums INNER JOIN folder_files ON folder_files.album_id=albums._id INNER JOIN artists ON artists._id =folder_files.artist_id"

    .line 81
    .line 82
    iput-object v1, p1, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 83
    .line 84
    sget-object v1, Lׅ/m30;->Р:Lׅ/xu1;

    .line 85
    .line 86
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 87
    .line 88
    if-nez v1, :cond_6

    .line 89
    .line 90
    const-string v1, "albums.num_files"

    .line 91
    .line 92
    invoke-virtual {p1, v1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const-string v1, "!=0 "

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    const/4 v0, 0x0

    .line 101
    iput-object v0, v8, Lׅ/ng1;->В:Ljava/lang/String;

    .line 102
    .line 103
    const-string v0, "album COLLATE NOCASE"

    .line 104
    .line 105
    iput-object v0, v8, Lׅ/ng1;->B:Ljava/lang/String;

    .line 106
    .line 107
    return v9
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    return v0
.end method

.method public final z0(Lׅ/jg1;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p1, Lׅ/jg1;->A:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final х(Landroid/net/Uri;)J
    .locals 2

    .line 1
    const-wide/32 v0, 0x100000c8

    .line 2
    .line 3
    .line 4
    return-wide v0
.end method
