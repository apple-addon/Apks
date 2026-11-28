.class public final Lׅ/gg1;
.super Lׅ/re1;
.source "_"


# static fields
.field public static final K:[Ljava/lang/String;


# instance fields
.field public final x:Lׅ/eg1;

.field public final y:Lׅ/ke1;

.field public final К:Lkotlin/Lazy;

.field public final у:Lׅ/me1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "albums._id"

    .line 2
    .line 3
    const-string v1, "genres._id"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/gg1;->K:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lׅ/eg1;)V
    .locals 1

    .line 1
    iget-object v0, p1, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lׅ/ge;-><init>(Lׅ/mg1;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lׅ/gg1;->x:Lׅ/eg1;

    .line 7
    .line 8
    new-instance p1, Lׅ/ke1;

    .line 9
    .line 10
    const/16 v0, 0xb

    .line 11
    .line 12
    invoke-direct {p1, p0, v0}, Lׅ/ke1;-><init>(Lׅ/he;I)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lׅ/gg1;->y:Lׅ/ke1;

    .line 16
    .line 17
    new-instance p1, Lׅ/me1;

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    invoke-direct {p1, p0, v0}, Lׅ/me1;-><init>(Lׅ/re1;I)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lׅ/gg1;->у:Lׅ/me1;

    .line 24
    .line 25
    new-instance p1, Lׅ/fg1;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    invoke-direct {p1, v0, p0}, Lׅ/fg1;-><init>(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lׅ/gg1;->К:Lkotlin/Lazy;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->E0:Lׅ/ti0;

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
    const v0, 0x7f08024e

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
    iget-object p1, p0, Lׅ/gg1;->К:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/hg1;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/hg1;->P:Lׅ/oe1;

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
    sget-object v0, Lׅ/m30;->M:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final N(JJI)Landroid/net/Uri$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gg1;->x:Lׅ/eg1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    invoke-virtual {v0, p3}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    const-string p4, "albums"

    .line 20
    .line 21
    invoke-virtual {p3, p4}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p3, p1}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-string p2, "files"

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 p2, -0x1

    .line 40
    if-eq p5, p2, :cond_0

    .line 41
    .line 42
    const-string p2, "pos"

    .line 43
    .line 44
    invoke-static {p5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    invoke-virtual {p1, p2, p3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 49
    .line 50
    .line 51
    :cond_0
    return-object p1
.end method

.method public final P()I
    .locals 1

    .line 1
    const v0, 0x7f13000e

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 0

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
    const-string p3, "albums INNER JOIN folder_files ON folder_files.album_id=albums._id INNER JOIN genre_entries ON folder_file_id=folder_files._id INNER JOIN genres ON genres._id=genre_id INNER JOIN artists ON artists._id =folder_files.artist_id"

    .line 13
    .line 14
    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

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
    sget-object p1, Lׅ/m30;->J:Lׅ/ti0;

    .line 37
    .line 38
    iget p1, p1, Lׅ/qg0;->А:I

    .line 39
    .line 40
    invoke-static {p1}, Lׅ/fc0;->В(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    sget-object p2, Lׅ/m30;->M:Lׅ/ti0;

    .line 45
    .line 46
    iget p2, p2, Lׅ/qg0;->А:I

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lׅ/te1;->О(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const-string p3, ", "

    .line 53
    .line 54
    invoke-static {p1, p3, p2}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p4, Lׅ/ng1;->B:Ljava/lang/String;

    .line 59
    .line 60
    const-string p1, "genres._id,albums._id"

    .line 61
    .line 62
    iput-object p1, p4, Lׅ/ng1;->В:Ljava/lang/String;

    .line 63
    .line 64
    sget-object p1, Lׅ/gg1;->K:[Ljava/lang/String;

    .line 65
    .line 66
    return-object p1
.end method

.method public final T()I
    .locals 1

    .line 1
    const v0, 0x7f080057

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lׅ/re1;->b1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Lׅ/m30;->о:Lׅ/xu1;

    .line 6
    .line 7
    iget-boolean v1, v1, Lׅ/ih;->А:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const-string v1, " LEFT JOIN album_artists ON album_artists._id =albums.album_artist_id AND albums.album_artist_id!=1000"

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v1, ""

    .line 15
    .line 16
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    const-string v3, "albums INNER JOIN folder_files ON folder_files.album_id=albums._id INNER JOIN genre_entries ON folder_file_id=folder_files._id INNER JOIN artists ON artists._id =folder_files.artist_id LEFT JOIN cat_stats ON cat_stats.type="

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
    const-string v0, " AND cat_stats.ref_id=? AND cat_stats.ref_id2=albums._id"

    .line 27
    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-static {p1}, Lׅ/n12;->у(Landroid/net/Uri;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    const-string v0, "genre_id"

    .line 51
    .line 52
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v0, "=?"

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    sget-object v0, Lׅ/m30;->Р:Lׅ/xu1;

    .line 61
    .line 62
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 63
    .line 64
    if-nez v0, :cond_1

    .line 65
    .line 66
    const-string v0, " AND "

    .line 67
    .line 68
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string v0, "folder_files.cue_folder_id IS NULL"

    .line 72
    .line 73
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    sget-object v6, Lׅ/te1;->х:[Ljava/lang/String;

    .line 80
    .line 81
    move-object v1, p0

    .line 82
    move-object v2, p3

    .line 83
    move-object v3, p4

    .line 84
    move-object v4, p5

    .line 85
    move-object v5, p6

    .line 86
    invoke-virtual/range {v1 .. v6}, Lׅ/te1;->Z0(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;[Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sget-object p1, Lׅ/te1;->X:[Ljava/lang/String;

    .line 90
    .line 91
    return-object p1
.end method

.method public final a1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "SELECT albums._id FROM albums INNER JOIN folder_files ON folder_files.album_id=albums._id INNER JOIN genre_entries ON genre_entries.folder_file_id=folder_files._id WHERE genre_id=? GROUP BY albums._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->M:Lׅ/ti0;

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
    iget-object v0, p0, Lׅ/gg1;->y:Lׅ/ke1;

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
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/ig1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of p1, p1, Lׅ/hg1;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    :goto_0
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public final j0()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gg1;->x:Lׅ/eg1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x100000d2

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final p()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/gg1;->К:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/hg1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->E0:Lׅ/ti0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final r0(Landroid/database/sqlite/SQLiteDatabase;JJJJJ)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p4, p0, Lׅ/ge;->В:Lׅ/mg1;

    .line 2
    .line 3
    invoke-virtual {p4}, Lׅ/mg1;->getGenres()Lׅ/eg1;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string p4, "RestGenres"

    .line 11
    .line 12
    const-string p5, "SELECT genre_id FROM genre_entries WHERE genre_entries.folder_file_id=? LIMIT 1"

    .line 13
    .line 14
    invoke-static {p4, p1, p5, p2, p3}, Lׅ/l2;->у(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;J)J

    .line 15
    .line 16
    .line 17
    move-result-wide p9

    .line 18
    const-wide/16 p1, 0x0

    .line 19
    .line 20
    cmp-long p3, p9, p1

    .line 21
    .line 22
    if-nez p3, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    return-object p1

    .line 26
    :cond_0
    const/4 p11, -0x1

    .line 27
    move-wide p7, p6

    .line 28
    move-object p6, p0

    .line 29
    invoke-virtual/range {p6 .. p11}, Lׅ/gg1;->N(JJI)Landroid/net/Uri$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method
