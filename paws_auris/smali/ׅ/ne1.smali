.class public final Lׅ/ne1;
.super Lׅ/re1;
.source "_"

# interfaces
.implements Lׅ/gh1;


# static fields
.field public static final K:[Ljava/lang/String;

.field public static final Н:[Ljava/lang/String;


# instance fields
.field public final x:Lׅ/le1;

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
    const-string v1, "album_artists._id"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/ne1;->K:[Ljava/lang/String;

    .line 10
    .line 11
    const-string v0, "album"

    .line 12
    .line 13
    const-string v1, "album_artist"

    .line 14
    .line 15
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lׅ/ne1;->Н:[Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lׅ/mg1;Lׅ/le1;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/mg1;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lׅ/ne1;->x:Lׅ/le1;

    .line 5
    .line 6
    new-instance p2, Lׅ/ke1;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p2, p0, v0}, Lׅ/ke1;-><init>(Lׅ/he;I)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lׅ/ne1;->y:Lׅ/ke1;

    .line 13
    .line 14
    new-instance p2, Lׅ/me1;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p2, p0, v0}, Lׅ/me1;-><init>(Lׅ/re1;I)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lׅ/ne1;->у:Lׅ/me1;

    .line 21
    .line 22
    new-instance p2, Lׅ/kd0;

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    invoke-direct {p2, p1, v0, p0}, Lׅ/kd0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p2}, Lkotlin/LazyKt;->А(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lׅ/ne1;->К:Lkotlin/Lazy;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final C0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "album_artist"

    .line 2
    .line 3
    return-object v0
.end method

.method public final F(I)V
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->w0:Lׅ/ti0;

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
    const v0, 0x7f08007a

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
    iget-object p1, p0, Lׅ/ne1;->К:Lkotlin/Lazy;

    .line 10
    .line 11
    invoke-interface {p1}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lׅ/pe1;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/pe1;->P:Lׅ/oe1;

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
    sget-object v0, Lׅ/m30;->E:Lׅ/ti0;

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
    const-string v0, "(CASE WHEN album_artists._id IS NULL OR album_artists._id=1000 THEN NULL ELSE album_artist END)"

    .line 2
    .line 3
    return-object v0
.end method

.method public final N(JJI)Landroid/net/Uri$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ne1;->x:Lׅ/le1;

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
    const v0, 0x7f130004

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ft0;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "albums INNER JOIN folder_files ON folder_files.album_id=albums._id INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id INNER JOIN album_artists ON album_artists._id=multi_album_artists.album_artist_id"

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
    const-string p1, "albums.num_files"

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
    sget-object p1, Lׅ/m30;->z:Lׅ/ti0;

    .line 22
    .line 23
    iget p1, p1, Lׅ/qg0;->А:I

    .line 24
    .line 25
    invoke-static {p1}, Lׅ/lp1;->О(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object p2, Lׅ/m30;->E:Lׅ/ti0;

    .line 30
    .line 31
    iget p2, p2, Lׅ/qg0;->А:I

    .line 32
    .line 33
    invoke-virtual {p0, p2}, Lׅ/ne1;->О(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    const-string p3, ", "

    .line 38
    .line 39
    invoke-static {p1, p3, p2}, Lׅ/fw1;->у(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p4, Lׅ/ng1;->B:Ljava/lang/String;

    .line 44
    .line 45
    const-string p1, "album_artists._id,albums._id"

    .line 46
    .line 47
    iput-object p1, p4, Lׅ/ng1;->В:Ljava/lang/String;

    .line 48
    .line 49
    sget-object p1, Lׅ/ne1;->K:[Ljava/lang/String;

    .line 50
    .line 51
    return-object p1
.end method

.method public final T()I
    .locals 1

    .line 1
    const v0, 0x7f080052

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ft0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;)[Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lׅ/re1;->b1()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "albums INNER JOIN folder_files ON folder_files.album_id=albums._id INNER JOIN multi_album_artists ON multi_album_artists.file_id=folder_files._id INNER JOIN album_artists ON album_artists._id =folder_files.album_artist_id LEFT JOIN cat_stats ON cat_stats.type="

    .line 6
    .line 7
    const-string v2, " AND cat_stats.ref_id=? AND cat_stats.ref_id2=albums._id"

    .line 8
    .line 9
    invoke-static {v0, v1, v2}, Lׅ/fw1;->х(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p2, Lׅ/ft0;->A:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-static {p1}, Lׅ/n12;->у(Landroid/net/Uri;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    const-string v0, "multi_album_artists.album_artist_id"

    .line 26
    .line 27
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "=?"

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p5, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    sget-object p1, Lׅ/m30;->Р:Lׅ/xu1;

    .line 39
    .line 40
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 41
    .line 42
    if-nez p1, :cond_0

    .line 43
    .line 44
    const-string p1, " AND "

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string p1, "folder_files.cue_folder_id IS NULL"

    .line 50
    .line 51
    invoke-virtual {p2, p1}, Lׅ/ft0;->X(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_0
    sget-object v5, Lׅ/ne1;->Н:[Ljava/lang/String;

    .line 55
    .line 56
    move-object v0, p0

    .line 57
    move-object v1, p3

    .line 58
    move-object v2, p4

    .line 59
    move-object v3, p5

    .line 60
    move-object v4, p6

    .line 61
    invoke-virtual/range {v0 .. v5}, Lׅ/te1;->Z0(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/ng1;[Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sget-object p1, Lׅ/te1;->X:[Ljava/lang/String;

    .line 65
    .line 66
    return-object p1
.end method

.method public final a1()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "SELECT albums._id FROM albums WHERE album_artist_id=? GROUP BY albums._id"

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->E:Lׅ/ti0;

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
    iget-object v0, p0, Lׅ/ne1;->y:Lׅ/ke1;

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
    const/16 v0, 0xf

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
        0x7f0800e3
        0x0
        0x0
        0x7f0800d8
        0x3
        0x0
        0x7f0800f0
        0x1
        0x0
        0x7f0800df
        0x2
        0x0
        0x7f0800e4
        0x4
        0x0
    .end array-data
.end method

.method public final g0(Lׅ/ci1;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/pe1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    instance-of p1, p1, Lׅ/qe1;

    .line 8
    .line 9
    return p1
.end method

.method public final j0()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ne1;->x:Lׅ/le1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x10000100

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final p()Lׅ/ci1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ne1;->К:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/pe1;

    .line 8
    .line 9
    return-object v0
.end method

.method public final q0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/m30;->w0:Lׅ/ti0;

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
    move-wide p2, p6

    .line 2
    const/4 p6, -0x1

    .line 3
    move-object p1, p0

    .line 4
    move-wide p4, p10

    .line 5
    invoke-virtual/range {p1 .. p6}, Lׅ/ne1;->N(JJI)Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object p1
.end method

.method public final О(I)Ljava/lang/String;
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const-string v1, "album"

    .line 3
    .line 4
    const-string v2, "album_sort"

    .line 5
    .line 6
    const-string v3, "album_artist"

    .line 7
    .line 8
    const-string v4, "album_artist_sort"

    .line 9
    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const v0, 0x40000003    # 2.0000007f

    .line 13
    .line 14
    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    invoke-super {p0, p1}, Lׅ/te1;->О(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    sget-object p1, Lׅ/m30;->О:Lׅ/xu1;

    .line 23
    .line 24
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    move-object v3, v4

    .line 29
    :cond_1
    sget-object p1, Lׅ/m30;->О:Lׅ/xu1;

    .line 30
    .line 31
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 32
    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    move-object v1, v2

    .line 36
    :cond_2
    const-string p1, " COLLATE NOCASE DESC, "

    .line 37
    .line 38
    const-string v0, " COLLATE NOCASE DESC"

    .line 39
    .line 40
    invoke-static {v3, p1, v1, v0}, Lׅ/su0;->о(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_3
    sget-object p1, Lׅ/m30;->О:Lׅ/xu1;

    .line 46
    .line 47
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 48
    .line 49
    if-nez p1, :cond_4

    .line 50
    .line 51
    move-object v3, v4

    .line 52
    :cond_4
    sget-object p1, Lׅ/m30;->О:Lׅ/xu1;

    .line 53
    .line 54
    iget-boolean p1, p1, Lׅ/ih;->А:Z

    .line 55
    .line 56
    if-nez p1, :cond_5

    .line 57
    .line 58
    move-object v1, v2

    .line 59
    :cond_5
    const-string p1, " COLLATE NOCASE, "

    .line 60
    .line 61
    const-string v0, " COLLATE NOCASE"

    .line 62
    .line 63
    invoke-static {v3, p1, v1, v0}, Lׅ/su0;->о(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    return-object p1
.end method
