.class public abstract Lׅ/ic;
.super Lׅ/pd;
.source "_"

# interfaces
.implements Lׅ/y11;
.implements Lׅ/e21;
.implements Lׅ/qt0;


# direct methods
.method public constructor <init>(Lׅ/g21;Lׅ/ii1;Lׅ/v11;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lׅ/pd;-><init>(Lׅ/g21;Lׅ/ii1;Lׅ/v11;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/sd;->P:Lׅ/md;

    .line 5
    .line 6
    check-cast p1, Lׅ/gc;

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/md;->O:Lׅ/ld;

    .line 9
    .line 10
    check-cast p1, Lׅ/tc;

    .line 11
    .line 12
    iput p4, p1, Lׅ/ld;->X:I

    .line 13
    .line 14
    iput p5, p1, Lׅ/ld;->Х:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final E0(Lׅ/nk0;)I
    .locals 2

    .line 1
    iget-boolean v0, p1, Lׅ/nk0;->L:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 8
    .line 9
    instance-of v1, v0, Lׅ/mg1;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryZoomableHeaderCompact"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v0, Lׅ/mg1;

    .line 19
    .line 20
    check-cast v0, Lׅ/ie;

    .line 21
    .line 22
    invoke-virtual {v0}, Lׅ/ie;->W0()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget p1, p1, Lׅ/nk0;->Q:I

    .line 29
    .line 30
    return p1

    .line 31
    :cond_0
    iget p1, p1, Lׅ/nk0;->F:I

    .line 32
    .line 33
    return p1
.end method

.method public final G0(Lׅ/nk0;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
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
    invoke-virtual {p0, p1, p2}, Lׅ/ic;->L0(Lׅ/nk0;Lׅ/tc;)V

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
    const p1, 0x7f04006c

    .line 5
    .line 6
    .line 7
    iput p1, p2, Lׅ/ld;->А:I

    .line 8
    .line 9
    return-void
.end method

.method public final O0(Lׅ/nk0;Lׅ/kl0;IIZ)V
    .locals 6

    .line 1
    move-object v2, p2

    .line 2
    check-cast v2, Lׅ/hc;

    .line 3
    .line 4
    const/4 v5, 0x1

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    invoke-super/range {v0 .. v5}, Lׅ/pd;->O0(Lׅ/nk0;Lׅ/kl0;IIZ)V

    .line 10
    .line 11
    .line 12
    iget p1, v1, Lׅ/nk0;->Z:I

    .line 13
    .line 14
    iget-object p2, v0, Lׅ/sd;->H:Lׅ/ii1;

    .line 15
    .line 16
    iget-object p2, p2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 17
    .line 18
    instance-of p2, p2, Lׅ/vf1;

    .line 19
    .line 20
    if-eqz p2, :cond_3

    .line 21
    .line 22
    const/4 p2, 0x1

    .line 23
    const p3, 0x7f0d03ee

    .line 24
    .line 25
    .line 26
    if-eq v3, p2, :cond_2

    .line 27
    .line 28
    const/4 p2, 0x2

    .line 29
    if-eq v3, p2, :cond_1

    .line 30
    .line 31
    const/4 p1, 0x5

    .line 32
    if-eq v3, p1, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const p1, 0x7f0d03ef

    .line 36
    .line 37
    .line 38
    iput p1, v0, Lׅ/pd;->b:I

    .line 39
    .line 40
    iput p1, v0, Lׅ/pd;->d:I

    .line 41
    .line 42
    iget p1, v1, Lׅ/nk0;->a0:I

    .line 43
    .line 44
    iput p1, v0, Lׅ/pd;->g:I

    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iput p3, v0, Lׅ/pd;->b:I

    .line 48
    .line 49
    iput p3, v0, Lׅ/pd;->d:I

    .line 50
    .line 51
    iput p1, v0, Lׅ/pd;->g:I

    .line 52
    .line 53
    return-void

    .line 54
    :cond_2
    iput p3, v0, Lׅ/pd;->b:I

    .line 55
    .line 56
    iput p3, v0, Lׅ/pd;->d:I

    .line 57
    .line 58
    iput p1, v0, Lׅ/pd;->g:I

    .line 59
    .line 60
    :cond_3
    :goto_0
    return-void
.end method

.method public bridge synthetic P(Ljava/lang/Object;)Lׅ/md;
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/ic;->R0()Lׅ/gc;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public R0()Lׅ/gc;
    .locals 5

    .line 1
    new-instance v0, Lׅ/gc;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 4
    .line 5
    invoke-interface {v1}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/sd;->X:Lׅ/j;

    .line 12
    .line 13
    iget-object v4, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {v0, v4, v1, v2, v3}, Lׅ/md;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final S0(I)[Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/qf1;

    .line 11
    .line 12
    add-int/lit8 p1, p1, 0x4

    .line 13
    .line 14
    new-array v1, p1, [Ljava/lang/String;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-ge v3, p1, :cond_0

    .line 19
    .line 20
    const-string v4, "NULL"

    .line 21
    .line 22
    aput-object v4, v1, v3

    .line 23
    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v0}, Lׅ/rg1;->U()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    aput-object p1, v1, v2

    .line 32
    .line 33
    invoke-interface {v0}, Lׅ/rg1;->e()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v2, 0x1

    .line 38
    aput-object p1, v1, v2

    .line 39
    .line 40
    const/4 p1, 0x2

    .line 41
    invoke-interface {v0}, Lׅ/rg1;->B0()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    aput-object v2, v1, p1

    .line 46
    .line 47
    const/4 p1, 0x3

    .line 48
    invoke-interface {v0}, Lׅ/rg1;->l0()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    aput-object v0, v1, p1

    .line 53
    .line 54
    return-object v1
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final d()I
    .locals 1

    .line 1
    const v0, 0x7f0d0143

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public e(I)Landroid/net/Uri;
    .locals 4

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 4
    .line 5
    check-cast v0, Lׅ/gc;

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
    move-result-wide v0

    .line 29
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 30
    .line 31
    iget-object v2, v2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 32
    .line 33
    instance-of v3, v2, Lׅ/pf1;

    .line 34
    .line 35
    if-eqz v3, :cond_3

    .line 36
    .line 37
    check-cast v2, Lׅ/pf1;

    .line 38
    .line 39
    invoke-interface {v2, p1, v0, v1}, Lׅ/pf1;->a(IJ)Landroid/net/Uri$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 49
    return-object p1
.end method

.method public m([I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f0400ba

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

.method public final С()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f040073

    .line 6
    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    const v0, 0x7f04007c

    .line 10
    .line 11
    .line 12
    return v0
.end method
