.class public abstract Lׅ/t22;
.super Lׅ/bf;
.source "_"

# interfaces
.implements Lׅ/y11;
.implements Lׅ/c21;


# static fields
.field public static final m:[Ljava/lang/String;


# instance fields
.field public final k:Lׅ/qf1;

.field public l:I


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const-string v8, "0"

    .line 2
    .line 3
    const-string v9, "0"

    .line 4
    .line 5
    const-string v0, "NULL"

    .line 6
    .line 7
    const-string v1, "NULL"

    .line 8
    .line 9
    const-string v2, "NULL"

    .line 10
    .line 11
    const-string v3, "NULL"

    .line 12
    .line 13
    const-string v4, "NULL"

    .line 14
    .line 15
    const-string v5, "NULL"

    .line 16
    .line 17
    const-string v6, "NULL"

    .line 18
    .line 19
    const-string v7, "0"

    .line 20
    .line 21
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lׅ/t22;->m:[Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(Lׅ/g21;Lׅ/ii1;Lׅ/v11;Lׅ/qf1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lׅ/pd;-><init>(Lׅ/g21;Lׅ/ii1;Lׅ/v11;)V

    .line 2
    iput-object p4, p0, Lׅ/t22;->k:Lׅ/qf1;

    return-void
.end method

.method public constructor <init>(Lׅ/t22;IZ)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lׅ/pd;-><init>(Lׅ/pd;IZ)V

    .line 4
    iget-object p2, p1, Lׅ/t22;->k:Lׅ/qf1;

    iput-object p2, p0, Lׅ/t22;->k:Lׅ/qf1;

    .line 5
    iget-object p2, p1, Lׅ/pd;->j:Landroid/net/Uri;

    iput-object p2, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 6
    iget p1, p1, Lׅ/t22;->l:I

    iput p1, p0, Lׅ/t22;->l:I

    return-void
.end method


# virtual methods
.method public final A0(Lׅ/nk0;Lׅ/xk;Lׅ/q62;)Lׅ/q62;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    instance-of v0, v0, Lׅ/qg1;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    new-instance v1, Lׅ/o62;

    .line 10
    .line 11
    iget v2, p0, Lׅ/pd;->e:I

    .line 12
    .line 13
    iget v4, p0, Lׅ/pd;->f:I

    .line 14
    .line 15
    iget v5, p0, Lׅ/pd;->g:I

    .line 16
    .line 17
    iget v6, p1, Lׅ/nk0;->В:F

    .line 18
    .line 19
    sget-object p1, Lׅ/q20;->f0:Lׅ/pt1;

    .line 20
    .line 21
    iget p1, p1, Lׅ/zf0;->А:I

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x2

    .line 26
    const/4 v7, 0x2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    :goto_0
    new-instance v8, Lׅ/b0;

    .line 31
    .line 32
    const/16 p1, 0x13

    .line 33
    .line 34
    invoke-direct {v8, p1}, Lׅ/b0;-><init>(I)V

    .line 35
    .line 36
    .line 37
    move-object v3, p2

    .line 38
    invoke-direct/range {v1 .. v8}, Lׅ/o62;-><init>(ILׅ/xk;IIFILׅ/b0;)V

    .line 39
    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_1
    move-object v3, p2

    .line 43
    invoke-super {p0, p1, v3, p3}, Lׅ/pd;->A0(Lׅ/nk0;Lׅ/xk;Lׅ/q62;)Lׅ/q62;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public final C0([Ljava/lang/String;)I
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestFilesBase"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/ie1;

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/je1;->b()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, -0x1

    .line 17
    const/4 v2, 0x3

    .line 18
    const/4 v3, 0x2

    .line 19
    const/4 v4, 0x1

    .line 20
    if-eq v0, v4, :cond_7

    .line 21
    .line 22
    const/4 v5, 0x5

    .line 23
    if-eq v0, v3, :cond_4

    .line 24
    .line 25
    const/16 v6, 0x8

    .line 26
    .line 27
    if-eq v0, v6, :cond_2

    .line 28
    .line 29
    const/16 v6, 0x9

    .line 30
    .line 31
    if-eq v0, v6, :cond_0

    .line 32
    .line 33
    const-string v0, "NULL"

    .line 34
    .line 35
    aput-object v0, p1, v5

    .line 36
    .line 37
    iput v4, p0, Lׅ/t22;->l:I

    .line 38
    .line 39
    return v1

    .line 40
    :cond_0
    const-string v0, "SUBSTR(album_sort,1,1) AS _album_sort_az"

    .line 41
    .line 42
    aput-object v0, p1, v5

    .line 43
    .line 44
    sget-object p1, Lׅ/p20;->k1:Lׅ/mt1;

    .line 45
    .line 46
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    const/4 v2, 0x2

    .line 51
    :cond_1
    iput v2, p0, Lׅ/t22;->l:I

    .line 52
    .line 53
    return v5

    .line 54
    :cond_2
    const-string v0, "SUBSTR(artist_sort,1,1) AS _artist_sort_az"

    .line 55
    .line 56
    aput-object v0, p1, v5

    .line 57
    .line 58
    sget-object p1, Lׅ/p20;->k1:Lׅ/mt1;

    .line 59
    .line 60
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 61
    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    const/4 v2, 0x2

    .line 65
    :cond_3
    iput v2, p0, Lׅ/t22;->l:I

    .line 66
    .line 67
    return v5

    .line 68
    :cond_4
    sget-object v0, Lׅ/a20;->a:Lׅ/mt1;

    .line 69
    .line 70
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 71
    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    const-string v0, "SUBSTR(folder_files.name,1,1) AS _name_az"

    .line 75
    .line 76
    aput-object v0, p1, v5

    .line 77
    .line 78
    sget-object p1, Lׅ/p20;->k1:Lׅ/mt1;

    .line 79
    .line 80
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 81
    .line 82
    if-eqz p1, :cond_5

    .line 83
    .line 84
    const/4 v2, 0x2

    .line 85
    :cond_5
    iput v2, p0, Lׅ/t22;->l:I

    .line 86
    .line 87
    return v5

    .line 88
    :cond_6
    iput v4, p0, Lׅ/t22;->l:I

    .line 89
    .line 90
    return v1

    .line 91
    :cond_7
    sget-object p1, Lׅ/a20;->a:Lׅ/mt1;

    .line 92
    .line 93
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 94
    .line 95
    if-nez p1, :cond_9

    .line 96
    .line 97
    sget-object p1, Lׅ/p20;->k1:Lׅ/mt1;

    .line 98
    .line 99
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 100
    .line 101
    if-eqz p1, :cond_8

    .line 102
    .line 103
    const/4 v2, 0x2

    .line 104
    :cond_8
    iput v2, p0, Lׅ/t22;->l:I

    .line 105
    .line 106
    return v4

    .line 107
    :cond_9
    iput v4, p0, Lׅ/t22;->l:I

    .line 108
    .line 109
    return v1
.end method

.method public E0(Lׅ/nk0;)I
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    instance-of v1, v0, Lׅ/mg1;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryZoomableHeaderCompact"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Lׅ/mg1;

    .line 15
    .line 16
    check-cast v0, Lׅ/ie;

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/ie;->W0()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 28
    .line 29
    iget-object v1, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 30
    .line 31
    instance-of v2, v1, Lׅ/vf1;

    .line 32
    .line 33
    if-eqz v2, :cond_4

    .line 34
    .line 35
    invoke-interface {v1}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    instance-of v1, v1, Lׅ/if1;

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget p1, p1, Lׅ/nk0;->N:I

    .line 46
    .line 47
    return p1

    .line 48
    :cond_1
    iget p1, p1, Lׅ/nk0;->z:I

    .line 49
    .line 50
    return p1

    .line 51
    :cond_2
    if-eqz v0, :cond_3

    .line 52
    .line 53
    iget p1, p1, Lׅ/nk0;->M:I

    .line 54
    .line 55
    return p1

    .line 56
    :cond_3
    iget p1, p1, Lׅ/nk0;->z:I

    .line 57
    .line 58
    return p1

    .line 59
    :cond_4
    if-eqz v0, :cond_5

    .line 60
    .line 61
    iget p1, p1, Lׅ/nk0;->M:I

    .line 62
    .line 63
    return p1

    .line 64
    :cond_5
    iget p1, p1, Lׅ/nk0;->v:I

    .line 65
    .line 66
    return p1
.end method

.method public bridge synthetic I(Ljava/lang/Object;Lׅ/ld;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    check-cast p2, Lׅ/tc;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/t22;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public L0(Lׅ/nk0;Lׅ/tc;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/pd;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f04006e

    .line 5
    .line 6
    .line 7
    iput p1, p2, Lׅ/ld;->А:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lׅ/t22;->U0()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iput p1, p2, Lׅ/ld;->Х:I

    .line 14
    .line 15
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 16
    .line 17
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 18
    .line 19
    instance-of p1, p1, Lׅ/qg1;

    .line 20
    .line 21
    iput-boolean p1, p2, Lׅ/tc;->Н:Z

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p2, Lׅ/tc;->Р:Z

    .line 25
    .line 26
    return-void
.end method

.method public bridge synthetic P(Ljava/lang/Object;)Lׅ/md;
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/t22;->S0(Lׅ/nk0;)Lׅ/n22;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final R(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public S0(Lׅ/nk0;)Lׅ/n22;
    .locals 6

    .line 1
    new-instance v0, Lׅ/n22;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 4
    .line 5
    invoke-interface {p1}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {p1, v1}, Lׅ/g21;->G0(Z)[I

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 19
    .line 20
    invoke-direct/range {v0 .. v5}, Lׅ/n22;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final T0()[Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestFilesBase"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/ie1;

    .line 11
    .line 12
    invoke-static {v0}, Lׅ/uy1;->A(Lׅ/je1;)[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public abstract U0()I
.end method

.method public final V(Lׅ/ae1;ILandroid/net/Uri;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/lh1;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/sd;->с()Lׅ/rg1;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    instance-of p1, p1, Lׅ/lh1;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    and-int/lit8 p1, p2, 0x8

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lׅ/sd;->с()Lׅ/rg1;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lׅ/ie1;

    .line 22
    .line 23
    invoke-virtual {p1}, Lׅ/je1;->o1()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_3

    .line 28
    .line 29
    :cond_1
    if-eqz p3, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 32
    .line 33
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-static {p1, p2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    :cond_2
    const/4 p1, 0x1

    .line 50
    return p1

    .line 51
    :cond_3
    const/4 p1, 0x0

    .line 52
    return p1

    .line 53
    :cond_4
    invoke-super {p0, p1, p2, p3}, Lׅ/sd;->V(Lׅ/ae1;ILandroid/net/Uri;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    return p1
.end method

.method public V0()I
    .locals 1

    .line 1
    sget-object v0, Lׅ/p20;->a0:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public b0(Lׅ/s51;Landroid/view/ViewGroup;)V
    .locals 7

    .line 1
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 4
    .line 5
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Lׅ/gf1;

    .line 12
    .line 13
    instance-of v2, p0, Lׅ/w11;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    move-object v2, p0

    .line 19
    check-cast v2, Lׅ/w11;

    .line 20
    .line 21
    check-cast v2, Lׅ/t22;

    .line 22
    .line 23
    iget-object v2, v2, Lׅ/sd;->H:Lׅ/ii1;

    .line 24
    .line 25
    iget-object v2, v2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 26
    .line 27
    instance-of v2, v2, Lׅ/ef1;

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    const v2, 0x7f0d0580

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, v2}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_0
    const v2, 0x7f0d0262

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, v2}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    instance-of v0, v0, Lׅ/vf1;

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    const v0, 0x7f0800d7

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 60
    .line 61
    .line 62
    :cond_1
    const/16 v0, 0x8

    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const/16 v1, 0x8

    .line 69
    .line 70
    :goto_0
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    instance-of v1, p1, Lׅ/qg1;

    .line 74
    .line 75
    instance-of v2, p1, Lׅ/hh1;

    .line 76
    .line 77
    instance-of v4, p1, Lׅ/pe1;

    .line 78
    .line 79
    const/4 v5, 0x1

    .line 80
    if-nez v4, :cond_4

    .line 81
    .line 82
    instance-of v4, p1, Lׅ/te1;

    .line 83
    .line 84
    if-eqz v4, :cond_3

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    const/4 v4, 0x0

    .line 88
    goto :goto_2

    .line 89
    :cond_4
    :goto_1
    const/4 v4, 0x1

    .line 90
    :goto_2
    if-nez v2, :cond_5

    .line 91
    .line 92
    if-eqz v4, :cond_7

    .line 93
    .line 94
    :cond_5
    const v6, 0x7f0d02d1

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v6}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    check-cast v6, Lcom/maxmpz/widget/base/BusActionButton;

    .line 102
    .line 103
    if-eqz v2, :cond_6

    .line 104
    .line 105
    const v4, 0x7f080875

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6, v4}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 109
    .line 110
    .line 111
    iget-object v4, v6, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 112
    .line 113
    iput v5, v4, Lcom/maxmpz/widget/base/BusActionBehavior;->Р:I

    .line 114
    .line 115
    const v4, 0x7f0d04e1

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, v4}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_6
    if-eqz v4, :cond_7

    .line 127
    .line 128
    const v4, 0x7f080876

    .line 129
    .line 130
    .line 131
    invoke-virtual {v6, v4}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 132
    .line 133
    .line 134
    :cond_7
    :goto_3
    const v4, 0x7f0d02d4

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2, v4}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    if-eqz v1, :cond_8

    .line 142
    .line 143
    const/4 v1, 0x0

    .line 144
    goto :goto_4

    .line 145
    :cond_8
    const/16 v1, 0x8

    .line 146
    .line 147
    :goto_4
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 148
    .line 149
    .line 150
    const v1, 0x7f0d02d3

    .line 151
    .line 152
    .line 153
    invoke-virtual {p2, v1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    if-eqz v2, :cond_9

    .line 158
    .line 159
    const/4 v0, 0x0

    .line 160
    :cond_9
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 161
    .line 162
    .line 163
    instance-of p1, p1, Lׅ/rf1;

    .line 164
    .line 165
    if-eqz p1, :cond_a

    .line 166
    .line 167
    const p1, 0x7f0d042b

    .line 168
    .line 169
    .line 170
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 175
    .line 176
    .line 177
    const p1, 0x7f0d051a

    .line 178
    .line 179
    .line 180
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 185
    .line 186
    .line 187
    :cond_a
    return-void
.end method

.method public final e(I)Landroid/net/Uri;
    .locals 9

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 4
    .line 5
    check-cast v0, Lׅ/n22;

    .line 6
    .line 7
    iget v1, v0, Lׅ/a61;->x:I

    .line 8
    .line 9
    if-lt p1, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, v0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 v1, 0x0

    .line 25
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v6

    .line 29
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 30
    .line 31
    iget-object v1, v1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 32
    .line 33
    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const-string v2, ""

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v2, "pos"

    .line 56
    .line 57
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v1, v2, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object v5

    .line 69
    const/4 p1, 0x1

    .line 70
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lׅ/sd;->с()Lׅ/rg1;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {p0}, Lׅ/t22;->V0()I

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    iget-object v2, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 82
    .line 83
    move-object v3, p0

    .line 84
    invoke-static/range {v2 .. v8}, Lׅ/uy1;->К(Landroid/content/Context;Lׅ/pd;Lׅ/rg1;Landroid/net/Uri;JI)Landroid/net/Uri;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 90
    return-object p1
.end method

.method public final h()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 2
    .line 3
    check-cast v0, Lׅ/qd;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Landroid/database/Cursor;->isClosed()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0

    .line 29
    :cond_0
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 32
    .line 33
    invoke-interface {v0}, Lׅ/ae1;->E0()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public final l()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Lׅ/sd;->l()Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final m([I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f04008d

    .line 3
    .line 4
    .line 5
    aput v1, p1, v0

    .line 6
    .line 7
    const v0, 0x7f0d013c

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    aput v0, p1, v1

    .line 12
    .line 13
    return v1
.end method

.method public r()I
    .locals 3

    .line 1
    iget v0, p0, Lׅ/t22;->l:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-ne v0, v2, :cond_1

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v1, v1, Lׅ/kl0;->р:[I

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-nez v1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    :cond_1
    return v0
.end method

.method public s()I
    .locals 1

    .line 1
    const v0, 0x7f040093

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public s0(Lׅ/m22;Z)V
    .locals 2

    .line 1
    iput-object p1, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 4
    .line 5
    check-cast v0, Lׅ/xc;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, p1, p2, v0, v1}, Lׅ/bf;->R0(Lׅ/m22;ZLׅ/xc;I)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final Р(Lׅ/yq;Lׅ/e10;)Lׅ/r8;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lׅ/yq;->В()Lׅ/nc;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lׅ/r8;

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {v0, v1, p0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p2, Lׅ/e10;->В:Lׅ/gd;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public х([I)Z
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v2, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    new-instance v5, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v0, "poses"

    .line 11
    .line 12
    invoke-virtual {v5, v0, p1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/16 v6, 0x10

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct/range {v1 .. v6}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 25
    .line 26
    const v0, 0x7f0d0037

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v10, 0x0

    .line 35
    const v8, 0x7f0d0066

    .line 36
    .line 37
    .line 38
    move-object v7, p0

    .line 39
    move-object v11, v1

    .line 40
    invoke-interface/range {v6 .. v11}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    return p1
.end method
