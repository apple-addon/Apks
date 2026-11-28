.class public final Lׅ/w40;
.super Lׅ/bf;
.source "_"

# interfaces
.implements Lׅ/y11;
.implements Lׅ/a21;
.implements Lׅ/e21;
.implements Lׅ/c21;
.implements Lׅ/qt0;


# instance fields
.field public D:Z

.field public k:[Ljava/lang/String;

.field public l:Z

.field public m:I

.field public n:J

.field public q:J

.field public r:Landroid/net/Uri;

.field public s:Landroid/net/Uri;

.field public t:[Ljava/lang/String;

.field public u:I

.field public v:Landroid/net/Uri;

.field public w:J

.field public z:Ljava/lang/String;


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
    const/4 v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    iget-boolean v1, p0, Lׅ/w40;->l:Z

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget p1, p1, Lׅ/nk0;->Q:I

    .line 38
    .line 39
    return p1

    .line 40
    :cond_1
    iget p1, p1, Lׅ/nk0;->F:I

    .line 41
    .line 42
    return p1

    .line 43
    :cond_2
    if-eqz v0, :cond_3

    .line 44
    .line 45
    iget p1, p1, Lׅ/nk0;->M:I

    .line 46
    .line 47
    return p1

    .line 48
    :cond_3
    iget p1, p1, Lׅ/nk0;->v:I

    .line 49
    .line 50
    return p1
.end method

.method public final F()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/w40;->k:[Ljava/lang/String;

    .line 3
    .line 4
    iput-object v0, p0, Lׅ/w40;->t:[Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic I(Ljava/lang/Object;Lׅ/ld;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    check-cast p2, Lׅ/tc;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/w40;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final I0()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const v0, 0x7f08028c

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v2, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v2, v2, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-eqz v2, :cond_2

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const v4, 0x7f0803b6

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const/4 v4, 0x2

    .line 51
    new-array v4, v4, [Ljava/lang/Object;

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    aput-object v0, v4, v5

    .line 55
    .line 56
    aput-object v2, v4, v3

    .line 57
    .line 58
    invoke-static {v1, v4}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    :cond_2
    :goto_1
    return-object v0
.end method

.method public final J0()Lׅ/lg1;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/w40;->D:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/bf1;->getFolders()Lׅ/ne1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v0, v0, Lׅ/ne1;->Р:Lkotlin/Lazy;

    .line 12
    .line 13
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lׅ/pe1;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    invoke-super {p0}, Lׅ/pd;->J0()Lׅ/lg1;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public final K(Lׅ/sd;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lׅ/w40;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Lׅ/w40;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/sd;->H:Lׅ/ii1;

    .line 8
    .line 9
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 10
    .line 11
    iget-object v1, p0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x1

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    return v1

    .line 21
    :cond_0
    invoke-virtual {p1}, Lׅ/w40;->l()Landroid/net/Uri;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 26
    .line 27
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 28
    .line 29
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    return v1

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    return p1
.end method

.method public final K0(Lׅ/ii1;)V
    .locals 10

    .line 1
    invoke-super {p0, p1}, Lׅ/pd;->K0(Lׅ/ii1;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v1, v0}, Lׅ/yy1;->К(ILandroid/net/Uri;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    iput-wide v2, p0, Lׅ/w40;->n:J

    .line 16
    .line 17
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 18
    .line 19
    invoke-virtual {v0}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v4, -0x1

    .line 24
    invoke-virtual {v0, v4, v2, v3}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v4, "subfolders"

    .line 29
    .line 30
    invoke-virtual {v0, v4}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lׅ/w40;->s:Landroid/net/Uri;

    .line 39
    .line 40
    iget-object v0, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const-wide/16 v6, 0x0

    .line 45
    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iput-boolean v4, p0, Lׅ/w40;->l:Z

    .line 49
    .line 50
    const-string v0, "rfh_fsf"

    .line 51
    .line 52
    invoke-static {p1, v0}, Lׅ/yy1;->x(Landroid/net/Uri;Ljava/lang/String;)J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    iput-wide v0, p0, Lׅ/w40;->w:J

    .line 57
    .line 58
    const-string v0, "fpt"

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lׅ/w40;->z:Ljava/lang/String;

    .line 65
    .line 66
    iget-wide v0, p0, Lׅ/w40;->w:J

    .line 67
    .line 68
    cmp-long p1, v0, v6

    .line 69
    .line 70
    if-eqz p1, :cond_0

    .line 71
    .line 72
    cmp-long p1, v0, v2

    .line 73
    .line 74
    if-eqz p1, :cond_0

    .line 75
    .line 76
    iget-object p1, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 77
    .line 78
    iput-object p1, p0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 79
    .line 80
    iput-object v5, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 81
    .line 82
    return-void

    .line 83
    :cond_0
    iput-wide v2, p0, Lׅ/w40;->w:J

    .line 84
    .line 85
    iput-object v5, p0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 86
    .line 87
    return-void

    .line 88
    :cond_1
    cmp-long p1, v2, v6

    .line 89
    .line 90
    if-eqz p1, :cond_3

    .line 91
    .line 92
    sget-object p1, Lׅ/a20;->h:Lׅ/di0;

    .line 93
    .line 94
    iget-wide v8, p1, Lׅ/gn0;->B:J

    .line 95
    .line 96
    cmp-long p1, v2, v8

    .line 97
    .line 98
    if-nez p1, :cond_2

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_2
    const/4 v1, 0x0

    .line 102
    :cond_3
    :goto_0
    iput-boolean v1, p0, Lׅ/w40;->l:Z

    .line 103
    .line 104
    iput-object v5, p0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 105
    .line 106
    iput-wide v6, p0, Lׅ/w40;->w:J

    .line 107
    .line 108
    return-void
.end method

.method public final L0(Lׅ/nk0;Lׅ/tc;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/pd;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v1, Lׅ/kx1;->А:Landroid/util/TypedValue;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    const v3, 0x7f01012d

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 17
    .line 18
    .line 19
    iget v0, v1, Landroid/util/TypedValue;->resourceId:I

    .line 20
    .line 21
    iput v0, p0, Lׅ/w40;->u:I

    .line 22
    .line 23
    iput v0, p2, Lׅ/tc;->К:I

    .line 24
    .line 25
    iget p1, p1, Lׅ/nk0;->U:F

    .line 26
    .line 27
    iput p1, p2, Lׅ/ld;->х:F

    .line 28
    .line 29
    const/4 p1, 0x4

    .line 30
    iput p1, p2, Lׅ/tc;->H:I

    .line 31
    .line 32
    return-void
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 6

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    new-instance v0, Lׅ/u40;

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {p1, v1}, Lׅ/g21;->G0(Z)[I

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 19
    .line 20
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 21
    .line 22
    invoke-direct/range {v0 .. v5}, Lׅ/u40;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final R(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    check-cast v0, Lׅ/u40;

    .line 4
    .line 5
    iget v0, v0, Lׅ/u40;->k:I

    .line 6
    .line 7
    if-lt p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public final S(Lׅ/ii1;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lׅ/sd;->S(Lׅ/ii1;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 13
    .line 14
    :goto_0
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    :goto_1
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 23
    .line 24
    const-string v2, "from_search"

    .line 25
    .line 26
    invoke-virtual {p1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    return p1

    .line 38
    :cond_2
    return v0
.end method

.method public final S0(Landroid/net/Uri$Builder;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 7
    .line 8
    :goto_0
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const-string v1, "from_search"

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-wide v1, p0, Lׅ/w40;->w:J

    .line 21
    .line 22
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "rfh_fsf"

    .line 27
    .line 28
    invoke-virtual {v0, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lׅ/w40;->z:Ljava/lang/String;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    const-string v1, "fpt"

    .line 36
    .line 37
    invoke-virtual {p1, v1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public final T0()[Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/w40;->k:[Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x5

    .line 12
    new-array v2, v1, [Ljava/lang/String;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    :goto_0
    if-ge v4, v1, :cond_0

    .line 17
    .line 18
    const-string v5, " NULL"

    .line 19
    .line 20
    aput-object v5, v2, v4

    .line 21
    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    const-string v0, "folders._id"

    .line 29
    .line 30
    aput-object v0, v2, v3

    .line 31
    .line 32
    const-string v0, "folders.name"

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    aput-object v0, v2, v1

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    const-string v1, "folders.parent_label"

    .line 39
    .line 40
    aput-object v1, v2, v0

    .line 41
    .line 42
    const/4 v0, 0x3

    .line 43
    const-string v1, "folders.hier_num_files||\' | \'||folders.hier_dur_meta"

    .line 44
    .line 45
    aput-object v1, v2, v0

    .line 46
    .line 47
    const/4 v0, 0x4

    .line 48
    const-string v1, "(folders.keep_track_pos<<1)+folders.keep_list_pos"

    .line 49
    .line 50
    aput-object v1, v2, v0

    .line 51
    .line 52
    iput-object v2, p0, Lׅ/w40;->k:[Ljava/lang/String;

    .line 53
    .line 54
    return-object v2

    .line 55
    :cond_1
    return-object v0
.end method

.method public final U(I)I
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    sget-object v0, Lׅ/p20;->V:Lׅ/mt1;

    .line 5
    .line 6
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x2

    .line 11
    :cond_0
    return p1
.end method

.method public final U0()Landroid/net/Uri;
    .locals 8

    .line 1
    iget-boolean v0, p0, Lׅ/w40;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    sget-object v0, Lׅ/a20;->h:Lׅ/di0;

    .line 6
    .line 7
    iget-wide v1, v0, Lׅ/gn0;->B:J

    .line 8
    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    cmp-long v5, v1, v3

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 16
    .line 17
    invoke-virtual {v1}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-wide v3, v0, Lׅ/gn0;->B:J

    .line 22
    .line 23
    const-wide/16 v5, 0x0

    .line 24
    .line 25
    const/4 v7, -0x1

    .line 26
    invoke-virtual/range {v2 .. v7}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    return-object v0

    .line 37
    :cond_1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 38
    .line 39
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 40
    .line 41
    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final b0(Lׅ/s51;Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    check-cast p2, Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    const p1, 0x7f0d0372

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-boolean p1, p0, Lׅ/w40;->l:Z

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const p1, 0x7f0d02d1

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/maxmpz/widget/base/BusActionButton;

    .line 26
    .line 27
    const p2, 0x7f080876

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final c0(Lׅ/kl0;)Z
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lׅ/v40;

    .line 6
    .line 7
    iget-boolean v2, v0, Lׅ/w40;->l:Z

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    iget-object v4, v0, Lׅ/sd;->P:Lׅ/md;

    .line 11
    .line 12
    const-wide/16 v5, 0x0

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iput-wide v5, v0, Lׅ/w40;->q:J

    .line 17
    .line 18
    const v8, 0x7f0d0143

    .line 19
    .line 20
    .line 21
    iput v8, v0, Lׅ/w40;->m:I

    .line 22
    .line 23
    move-object v7, v4

    .line 24
    check-cast v7, Lׅ/u40;

    .line 25
    .line 26
    const v12, 0x7f04006c

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/pd;->H0()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v13

    .line 33
    const/4 v9, 0x0

    .line 34
    const/4 v10, 0x0

    .line 35
    const v11, 0x7f04007c

    .line 36
    .line 37
    .line 38
    invoke-virtual/range {v7 .. v13}, Lׅ/u40;->F(IIIIILjava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :cond_0
    iget-object v2, v1, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 44
    .line 45
    if-eqz v2, :cond_6

    .line 46
    .line 47
    iget-object v7, v0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 48
    .line 49
    if-eqz v7, :cond_1

    .line 50
    .line 51
    iget-object v2, v0, Lׅ/sd;->K:Lׅ/bf1;

    .line 52
    .line 53
    invoke-virtual {v2}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    const v2, 0x7f08093b

    .line 61
    .line 62
    .line 63
    iget-object v7, v0, Lׅ/sd;->A:Landroid/content/Context;

    .line 64
    .line 65
    invoke-virtual {v7, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    const v7, 0x7f040073

    .line 70
    .line 71
    .line 72
    move-object v15, v2

    .line 73
    const v13, 0x7f040073

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    const/4 v7, 0x5

    .line 78
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v7

    .line 82
    sget-object v9, Lׅ/a20;->h:Lׅ/di0;

    .line 83
    .line 84
    iget-wide v9, v9, Lׅ/gn0;->B:J

    .line 85
    .line 86
    cmp-long v11, v7, v9

    .line 87
    .line 88
    if-nez v11, :cond_2

    .line 89
    .line 90
    move-wide v7, v5

    .line 91
    :cond_2
    cmp-long v9, v7, v5

    .line 92
    .line 93
    if-nez v9, :cond_3

    .line 94
    .line 95
    invoke-virtual {v0}, Lׅ/pd;->H0()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const v5, 0x7f04007b

    .line 100
    .line 101
    .line 102
    move-object v15, v2

    .line 103
    move-wide v5, v7

    .line 104
    const v13, 0x7f04007b

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_3
    const/4 v5, 0x6

    .line 109
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    if-eqz v2, :cond_4

    .line 114
    .line 115
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-nez v5, :cond_5

    .line 120
    .line 121
    :cond_4
    invoke-virtual {v0}, Lׅ/pd;->H0()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    :cond_5
    const v5, 0x7f040068

    .line 126
    .line 127
    .line 128
    move-object v15, v2

    .line 129
    move-wide v5, v7

    .line 130
    const v13, 0x7f040068

    .line 131
    .line 132
    .line 133
    :goto_0
    iput-wide v5, v0, Lׅ/w40;->q:J

    .line 134
    .line 135
    const v10, 0x7f0d0140

    .line 136
    .line 137
    .line 138
    iput v10, v0, Lׅ/w40;->m:I

    .line 139
    .line 140
    move-object v9, v4

    .line 141
    check-cast v9, Lׅ/u40;

    .line 142
    .line 143
    iget v12, v0, Lׅ/w40;->u:I

    .line 144
    .line 145
    const v14, 0x7f04006e

    .line 146
    .line 147
    .line 148
    const/4 v11, 0x6

    .line 149
    invoke-virtual/range {v9 .. v15}, Lׅ/u40;->F(IIIIILjava/lang/String;)V

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_6
    iput-wide v5, v0, Lׅ/w40;->q:J

    .line 154
    .line 155
    const v2, 0x7f0d0143

    .line 156
    .line 157
    .line 158
    iput v2, v0, Lׅ/w40;->m:I

    .line 159
    .line 160
    move-object/from16 v16, v4

    .line 161
    .line 162
    check-cast v16, Lׅ/u40;

    .line 163
    .line 164
    const v21, 0x7f04006c

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, Lׅ/pd;->H0()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v22

    .line 171
    const/16 v18, 0x0

    .line 172
    .line 173
    const/16 v19, 0x0

    .line 174
    .line 175
    const v20, 0x7f04007c

    .line 176
    .line 177
    .line 178
    const v17, 0x7f0d0143

    .line 179
    .line 180
    .line 181
    invoke-virtual/range {v16 .. v22}, Lׅ/u40;->F(IIIIILjava/lang/String;)V

    .line 182
    .line 183
    .line 184
    :goto_1
    iget-boolean v2, v0, Lׅ/w40;->D:Z

    .line 185
    .line 186
    sget-object v4, Lׅ/a20;->l0:Lׅ/mt1;

    .line 187
    .line 188
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 189
    .line 190
    if-eqz v4, :cond_a

    .line 191
    .line 192
    iget-object v4, v1, Lׅ/v40;->c:Lׅ/kl0;

    .line 193
    .line 194
    if-eqz v4, :cond_7

    .line 195
    .line 196
    invoke-virtual {v4}, Lׅ/kl0;->А()Landroid/database/Cursor;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    goto :goto_2

    .line 201
    :cond_7
    const/4 v4, 0x0

    .line 202
    :goto_2
    const/4 v5, 0x0

    .line 203
    if-eqz v4, :cond_8

    .line 204
    .line 205
    invoke-interface {v4}, Landroid/database/Cursor;->getCount()I

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    goto :goto_3

    .line 210
    :cond_8
    const/4 v4, 0x0

    .line 211
    :goto_3
    iget-object v6, v1, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 212
    .line 213
    if-eqz v6, :cond_9

    .line 214
    .line 215
    invoke-interface {v6}, Landroid/database/Cursor;->getCount()I

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    :cond_9
    if-nez v5, :cond_a

    .line 220
    .line 221
    if-lez v4, :cond_a

    .line 222
    .line 223
    const/4 v2, 0x1

    .line 224
    :cond_a
    iget-boolean v4, v0, Lׅ/w40;->D:Z

    .line 225
    .line 226
    if-eq v2, v4, :cond_b

    .line 227
    .line 228
    iput-boolean v2, v0, Lׅ/w40;->D:Z

    .line 229
    .line 230
    invoke-virtual {v0}, Lׅ/pd;->D()I

    .line 231
    .line 232
    .line 233
    move-result v2

    .line 234
    iput v2, v0, Lׅ/sd;->O:I

    .line 235
    .line 236
    invoke-virtual {v0, v1}, Lׅ/pd;->M0(Lׅ/kl0;)V

    .line 237
    .line 238
    .line 239
    :cond_b
    :goto_4
    return v3
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/w40;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public final d0(Lׅ/pt0;Lׅ/a61;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/w40;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1, p2}, Lׅ/pd;->d0(Lׅ/pt0;Lׅ/a61;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 10
    .line 11
    check-cast v0, Lׅ/q62;

    .line 12
    .line 13
    iget-object v0, v0, Lׅ/k0;->O:Lׅ/xk;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2}, Lׅ/xk;->d0(Lׅ/pt0;Lׅ/a61;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    const/4 p2, 0x0

    .line 22
    iput p2, p1, Lׅ/pt0;->B:I

    .line 23
    .line 24
    return-void
.end method

.method public final e(I)Landroid/net/Uri;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/sd;->P:Lׅ/md;

    .line 5
    .line 6
    check-cast v1, Lׅ/u40;

    .line 7
    .line 8
    iget v2, v1, Lׅ/a61;->x:I

    .line 9
    .line 10
    if-lt p1, v2, :cond_1

    .line 11
    .line 12
    :cond_0
    move-object v6, p0

    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :cond_1
    iget-object v2, v1, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 16
    .line 17
    iget-object v3, v1, Lׅ/u40;->j:Lׅ/t40;

    .line 18
    .line 19
    iget-object v3, v3, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 20
    .line 21
    iget v1, v1, Lׅ/u40;->k:I

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    if-ge p1, v1, :cond_6

    .line 25
    .line 26
    if-nez v2, :cond_2

    .line 27
    .line 28
    iput-object v0, p0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_2
    invoke-interface {v2, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_3

    .line 36
    .line 37
    iput-object v0, p0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_3
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 41
    .line 42
    .line 43
    move-result-wide v6

    .line 44
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 45
    .line 46
    invoke-virtual {v0}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    const-wide/16 v8, 0x0

    .line 51
    .line 52
    move v10, p1

    .line 53
    invoke-virtual/range {v5 .. v10}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v0, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 58
    .line 59
    if-nez v0, :cond_4

    .line 60
    .line 61
    iget-object v0, p0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 62
    .line 63
    if-eqz v0, :cond_5

    .line 64
    .line 65
    :cond_4
    invoke-virtual {p0, p1}, Lׅ/w40;->S0(Landroid/net/Uri$Builder;)V

    .line 66
    .line 67
    .line 68
    :cond_5
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_6
    move v10, p1

    .line 76
    if-nez v3, :cond_7

    .line 77
    .line 78
    iput-object v0, p0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 79
    .line 80
    return-object v0

    .line 81
    :cond_7
    sub-int p1, v10, v1

    .line 82
    .line 83
    invoke-interface {v3, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_8

    .line 88
    .line 89
    iput-object v0, p0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 90
    .line 91
    return-object v0

    .line 92
    :cond_8
    invoke-interface {v3, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 93
    .line 94
    .line 95
    move-result-wide v9

    .line 96
    const/4 v0, 0x1

    .line 97
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 101
    .line 102
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const-string v1, ""

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const-string v1, "pos"

    .line 127
    .line 128
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-virtual {p0}, Lׅ/sd;->с()Lׅ/rg1;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    sget-object p1, Lׅ/p20;->a0:Lׅ/pt1;

    .line 145
    .line 146
    iget v11, p1, Lׅ/zf0;->А:I

    .line 147
    .line 148
    iget-object v5, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 149
    .line 150
    move-object v6, p0

    .line 151
    invoke-static/range {v5 .. v11}, Lׅ/uy1;->К(Landroid/content/Context;Lׅ/pd;Lׅ/rg1;Landroid/net/Uri;JI)Landroid/net/Uri;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    return-object p1

    .line 156
    :goto_0
    iput-object v0, v6, Lׅ/w40;->r:Landroid/net/Uri;

    .line 157
    .line 158
    return-object v0
.end method

.method public final f0(I)V
    .locals 7

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object v0, Lׅ/p20;->Y:Lׅ/mt1;

    .line 4
    .line 5
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 10
    .line 11
    invoke-interface {v0}, Lׅ/g21;->с()Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const v3, 0x7f0d00d8

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    move-object v2, p0

    .line 22
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-super {p0, p1}, Lׅ/sd;->f0(I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final k()J
    .locals 2

    .line 1
    iget-boolean v0, p0, Lׅ/w40;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/32 v0, 0x10000014

    .line 6
    .line 7
    .line 8
    return-wide v0

    .line 9
    :cond_0
    iget-wide v0, p0, Lׅ/w40;->n:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final l()Landroid/net/Uri;
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 2
    .line 3
    if-nez v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/sd;->L()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-wide v3, p0, Lׅ/w40;->q:J

    .line 27
    .line 28
    const-wide/16 v5, 0x0

    .line 29
    .line 30
    const/4 v7, -0x1

    .line 31
    invoke-virtual/range {v2 .. v7}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p0, v0}, Lׅ/w40;->S0(Landroid/net/Uri$Builder;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_1
    iget-boolean v0, p0, Lׅ/w40;->l:Z

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object v0, v1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iget-wide v2, p0, Lׅ/w40;->q:J

    .line 53
    .line 54
    const-wide/16 v4, 0x0

    .line 55
    .line 56
    cmp-long v0, v2, v4

    .line 57
    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    invoke-virtual {v1}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    invoke-virtual {v1}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-wide v2, p0, Lׅ/w40;->q:J

    .line 74
    .line 75
    const-wide/16 v4, 0x0

    .line 76
    .line 77
    const/4 v6, -0x1

    .line 78
    invoke-virtual/range {v1 .. v6}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    :goto_0
    iput-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 87
    .line 88
    :cond_4
    return-object v0
.end method

.method public final m([I)Z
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

.method public final m0(JILׅ/sd;Z)I
    .locals 7

    .line 1
    invoke-virtual {p4}, Lׅ/sd;->Q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    instance-of v0, p4, Lׅ/oo0;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-super/range {p0 .. p5}, Lׅ/yc;->m0(JILׅ/sd;Z)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    move-object p2, p0

    .line 16
    return p1

    .line 17
    :cond_0
    move-wide v1, p1

    .line 18
    move-object p2, p0

    .line 19
    iget-object p1, p2, Lׅ/sd;->P:Lׅ/md;

    .line 20
    .line 21
    move-object v0, p1

    .line 22
    check-cast v0, Lׅ/u40;

    .line 23
    .line 24
    iget p1, v0, Lׅ/u40;->k:I

    .line 25
    .line 26
    iget-object p4, p2, Lׅ/sd;->О:Lׅ/kl0;

    .line 27
    .line 28
    check-cast p4, Lׅ/v40;

    .line 29
    .line 30
    if-eqz p4, :cond_1

    .line 31
    .line 32
    iget-object p4, p4, Lׅ/v40;->c:Lׅ/kl0;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p4, 0x0

    .line 36
    :goto_0
    if-eqz p4, :cond_2

    .line 37
    .line 38
    iget-boolean v3, p4, Lׅ/kl0;->Х:Z

    .line 39
    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    iget-wide v3, p4, Lׅ/kl0;->H:J

    .line 43
    .line 44
    cmp-long v5, v3, v1

    .line 45
    .line 46
    if-nez v5, :cond_2

    .line 47
    .line 48
    iget p3, p4, Lׅ/kl0;->Р:I

    .line 49
    .line 50
    add-int/2addr p3, p1

    .line 51
    return p3

    .line 52
    :cond_2
    iget-object p1, p2, Lׅ/sd;->р:Lׅ/aj0;

    .line 53
    .line 54
    check-cast p1, Lׅ/q62;

    .line 55
    .line 56
    iget-object p4, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 57
    .line 58
    invoke-virtual {p4}, Lׅ/p9;->B()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    iget-object p1, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 63
    .line 64
    invoke-virtual {p1}, Lׅ/p9;->А()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    move v3, p3

    .line 69
    move v6, p5

    .line 70
    invoke-virtual/range {v0 .. v6}, Lׅ/u40;->А(JIIIZ)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    return p1
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/w40;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/pd;-><init>(Lׅ/pd;IZ)V

    .line 4
    .line 5
    .line 6
    iget-wide p1, p0, Lׅ/w40;->n:J

    .line 7
    .line 8
    iput-wide p1, v0, Lׅ/w40;->n:J

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/w40;->s:Landroid/net/Uri;

    .line 11
    .line 12
    iput-object p1, v0, Lׅ/w40;->s:Landroid/net/Uri;

    .line 13
    .line 14
    iget-wide p1, p0, Lׅ/w40;->q:J

    .line 15
    .line 16
    iput-wide p1, v0, Lׅ/w40;->q:J

    .line 17
    .line 18
    iget-object p1, p0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 19
    .line 20
    iput-object p1, v0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 21
    .line 22
    iget-object p1, p0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 23
    .line 24
    iput-object p1, v0, Lׅ/w40;->v:Landroid/net/Uri;

    .line 25
    .line 26
    iget-wide p1, p0, Lׅ/w40;->w:J

    .line 27
    .line 28
    iput-wide p1, v0, Lׅ/w40;->w:J

    .line 29
    .line 30
    iget-object p1, p0, Lׅ/w40;->z:Ljava/lang/String;

    .line 31
    .line 32
    iput-object p1, v0, Lׅ/w40;->z:Ljava/lang/String;

    .line 33
    .line 34
    return-object v0
.end method

.method public final q0(I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    sget-object v0, Lׅ/p20;->V:Lׅ/mt1;

    .line 5
    .line 6
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x5

    .line 11
    :cond_0
    invoke-super {p0, p1}, Lׅ/sd;->q0(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final r()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final s()I
    .locals 1

    .line 1
    const v0, 0x7f040093

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final s0(Lׅ/m22;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Lׅ/xc;

    .line 5
    .line 6
    check-cast v0, Lׅ/u40;

    .line 7
    .line 8
    iget v0, v0, Lׅ/u40;->k:I

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, v1, v0}, Lׅ/bf;->R0(Lׅ/m22;ZLׅ/xc;I)Z

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 14
    .line 15
    return-void
.end method

.method public final t([I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    instance-of v0, v0, Lׅ/te1;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1}, Lׅ/sd;->t([I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public final v()Landroid/net/Uri;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lׅ/w40;->U0()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean v1, p0, Lׅ/w40;->D:Z

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "only_files"

    .line 16
    .line 17
    const-string v2, "1"

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :cond_0
    return-object v0

    .line 28
    :cond_1
    invoke-super {p0}, Lׅ/sd;->v()Landroid/net/Uri;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public final w(I)Landroid/net/Uri;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "shf"

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0, v1, v2}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x4

    .line 20
    if-ne p1, v1, :cond_0

    .line 21
    .line 22
    const-string p1, "shf_no_cur"

    .line 23
    .line 24
    const-string v1, "1"

    .line 25
    .line 26
    invoke-virtual {v0, p1, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final В(IJ)Landroid/net/Uri;
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-lez v2, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1, p2, p3}, Lׅ/pd;->В(IJ)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public final К(Lׅ/pd;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.FoldersAndFilesPage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lׅ/w40;

    .line 7
    .line 8
    iget-boolean v0, p1, Lׅ/w40;->l:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lׅ/w40;->l:Z

    .line 11
    .line 12
    iget v0, p1, Lׅ/w40;->m:I

    .line 13
    .line 14
    iput v0, p0, Lׅ/w40;->m:I

    .line 15
    .line 16
    iget-boolean p1, p1, Lׅ/w40;->D:Z

    .line 17
    .line 18
    iput-boolean p1, p0, Lׅ/w40;->D:Z

    .line 19
    .line 20
    return-void
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 12

    .line 1
    iget-object p1, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {p1}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Lׅ/w40;->r:Landroid/net/Uri;

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/w40;->U0()Landroid/net/Uri;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    iget-boolean v1, p0, Lׅ/w40;->l:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    new-instance v2, Lׅ/v40;

    .line 19
    .line 20
    invoke-virtual {p0}, Lׅ/w40;->T0()[Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-object v4, p0, Lׅ/w40;->s:Landroid/net/Uri;

    .line 25
    .line 26
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lׅ/w40;->t:[Ljava/lang/String;

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lׅ/se1;->d1()Lׅ/te1;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {p1}, Lׅ/uy1;->A(Lׅ/je1;)[Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lׅ/w40;->t:[Ljava/lang/String;

    .line 46
    .line 47
    :cond_0
    move-object v6, v0

    .line 48
    const/4 v5, 0x0

    .line 49
    invoke-direct/range {v2 .. v7}, Lׅ/v40;-><init>([Ljava/lang/String;Landroid/net/Uri;Z[Ljava/lang/String;Landroid/net/Uri;)V

    .line 50
    .line 51
    .line 52
    return-object v2

    .line 53
    :cond_1
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 54
    .line 55
    iget-object v1, v1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 56
    .line 57
    const-string v2, "from_folder"

    .line 58
    .line 59
    invoke-static {v1, v2}, Lׅ/yy1;->x(Landroid/net/Uri;Ljava/lang/String;)J

    .line 60
    .line 61
    .line 62
    move-result-wide v8

    .line 63
    new-instance v2, Lׅ/v40;

    .line 64
    .line 65
    invoke-virtual {p0}, Lׅ/w40;->T0()[Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iget-object v4, p0, Lׅ/w40;->s:Landroid/net/Uri;

    .line 70
    .line 71
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const-wide/16 v5, 0x0

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    const/4 v10, 0x1

    .line 78
    cmp-long v11, v8, v5

    .line 79
    .line 80
    if-eqz v11, :cond_2

    .line 81
    .line 82
    const/4 v5, 0x1

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    const/4 v5, 0x0

    .line 85
    :goto_0
    iget-object v6, p0, Lׅ/w40;->t:[Ljava/lang/String;

    .line 86
    .line 87
    if-nez v6, :cond_3

    .line 88
    .line 89
    invoke-virtual {p1}, Lׅ/bf1;->getFoldersHier()Lׅ/se1;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1}, Lׅ/se1;->d1()Lׅ/te1;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-static {p1}, Lׅ/uy1;->A(Lׅ/je1;)[Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    iput-object v6, p0, Lׅ/w40;->t:[Ljava/lang/String;

    .line 102
    .line 103
    :cond_3
    invoke-direct/range {v2 .. v7}, Lׅ/v40;-><init>([Ljava/lang/String;Landroid/net/Uri;Z[Ljava/lang/String;Landroid/net/Uri;)V

    .line 104
    .line 105
    .line 106
    const/4 p1, -0x1

    .line 107
    iput p1, v2, Lׅ/kl0;->Р:I

    .line 108
    .line 109
    iput-wide v8, v2, Lׅ/kl0;->H:J

    .line 110
    .line 111
    iget-wide v3, p0, Lׅ/w40;->n:J

    .line 112
    .line 113
    invoke-virtual {v0, p1, v3, v4}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    iput-object p1, v2, Lׅ/kl0;->К:Landroid/net/Uri;

    .line 122
    .line 123
    const/4 p1, 0x7

    .line 124
    new-array v0, p1, [Ljava/lang/String;

    .line 125
    .line 126
    const/4 v3, 0x0

    .line 127
    :goto_1
    if-ge v3, p1, :cond_4

    .line 128
    .line 129
    const-string v4, "NULL"

    .line 130
    .line 131
    aput-object v4, v0, v3

    .line 132
    .line 133
    add-int/lit8 v3, v3, 0x1

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    const-string p1, "folders._id"

    .line 137
    .line 138
    aput-object p1, v0, v1

    .line 139
    .line 140
    const-string p1, "folders.name"

    .line 141
    .line 142
    aput-object p1, v0, v10

    .line 143
    .line 144
    const/4 p1, 0x2

    .line 145
    const-string v1, "folders.parent_label"

    .line 146
    .line 147
    aput-object v1, v0, p1

    .line 148
    .line 149
    const/4 p1, 0x3

    .line 150
    const-string v3, "folders.hier_num_files||\' | \'||folders.hier_dur_meta"

    .line 151
    .line 152
    aput-object v3, v0, p1

    .line 153
    .line 154
    const/4 p1, 0x4

    .line 155
    const-string v3, "(folders.keep_track_pos<<1)+folders.keep_list_pos"

    .line 156
    .line 157
    aput-object v3, v0, p1

    .line 158
    .line 159
    const/4 p1, 0x5

    .line 160
    const-string v3, "folders.parent_id"

    .line 161
    .line 162
    aput-object v3, v0, p1

    .line 163
    .line 164
    const/4 p1, 0x6

    .line 165
    aput-object v1, v0, p1

    .line 166
    .line 167
    iput-object v0, v2, Lׅ/kl0;->K:[Ljava/lang/String;

    .line 168
    .line 169
    return-object v2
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
    const/4 v0, -0x1

    .line 2
    return v0
.end method
