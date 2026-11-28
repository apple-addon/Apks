.class public abstract Lׅ/t3;
.super Lׅ/pd;
.source "_"

# interfaces
.implements Lׅ/y11;
.implements Lׅ/e21;
.implements Lׅ/c21;
.implements Lׅ/qt0;


# virtual methods
.method public final C0([Ljava/lang/String;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestAlbumsBase"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/id1;

    .line 11
    .line 12
    invoke-interface {v0}, Lׅ/gg1;->b()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    if-eq v0, p1, :cond_0

    .line 20
    .line 21
    const/4 p1, -0x1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x2

    .line 24
    return p1

    .line 25
    :cond_1
    sget-object v0, Lׅ/a20;->O:Lׅ/mt1;

    .line 26
    .line 27
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_2
    const-string v0, "SUBSTR(album_sort,1,1) AS _album_sort_az"

    .line 34
    .line 35
    const/4 v1, 0x4

    .line 36
    aput-object v0, p1, v1

    .line 37
    .line 38
    return v1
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
    invoke-virtual {p0, p1, p2}, Lׅ/t3;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final L0(Lׅ/nk0;Lׅ/tc;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/pd;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 5
    .line 6
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 7
    .line 8
    instance-of p1, p1, Lׅ/vf1;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x1

    .line 15
    :goto_0
    iput p1, p2, Lׅ/ld;->Х:I

    .line 16
    .line 17
    return-void
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 4

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    new-instance p1, Lׅ/p3;

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 6
    .line 7
    invoke-interface {v0}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/sd;->X:Lׅ/j;

    .line 14
    .line 15
    iget-object v3, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 16
    .line 17
    invoke-direct {p1, v3, v0, v1, v2}, Lׅ/md;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lׅ/md;->O:Lׅ/ld;

    .line 21
    .line 22
    check-cast v0, Lׅ/tc;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    iput v1, v0, Lׅ/ld;->X:I

    .line 26
    .line 27
    const v1, 0x7f04006c

    .line 28
    .line 29
    .line 30
    iput v1, v0, Lׅ/ld;->А:I

    .line 31
    .line 32
    return-object p1
.end method

.method public R0(I)Lׅ/q3;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    sget-object v1, Lׅ/a20;->O:Lׅ/mt1;

    .line 6
    .line 7
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 8
    .line 9
    xor-int/lit8 v1, v1, 0x1

    .line 10
    .line 11
    invoke-static {v0, v1}, Lׅ/pd;->y0(Lׅ/rg1;I)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    new-instance v2, Lׅ/q3;

    .line 16
    .line 17
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 18
    .line 19
    iget-object v4, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 20
    .line 21
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 22
    .line 23
    invoke-interface {v0}, Lׅ/g21;->C0()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v7

    .line 27
    invoke-virtual {p0, v3}, Lׅ/t3;->C0([Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    const/4 v9, -0x1

    .line 32
    const/4 v5, 0x1

    .line 33
    move v6, p1

    .line 34
    invoke-direct/range {v2 .. v9}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 35
    .line 36
    .line 37
    return-object v2
.end method

.method public final b()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lׅ/rg1;->Р()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final b0(Lׅ/s51;Landroid/view/ViewGroup;)V
    .locals 2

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
    move-result-object p1

    .line 11
    instance-of p1, p1, Lׅ/gf1;

    .line 12
    .line 13
    const v0, 0x7f0d0262

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, v0}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/maxmpz/widget/base/FastTextView;

    .line 21
    .line 22
    const v1, 0x7f0800d7

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->G(I)V

    .line 26
    .line 27
    .line 28
    const/16 v1, 0x8

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/16 p1, 0x8

    .line 35
    .line 36
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    const p1, 0x7f0d02d4

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    const p1, 0x7f0d02d3

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public e(I)Landroid/net/Uri;
    .locals 8

    .line 1
    if-ltz p1, :cond_4

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 4
    .line 5
    check-cast v0, Lׅ/p3;

    .line 6
    .line 7
    iget v1, v0, Lׅ/a61;->x:I

    .line 8
    .line 9
    if-lt p1, v1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    iget-object v0, v0, Lׅ/xc;->C:Landroid/database/Cursor;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_2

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
    goto :goto_2

    .line 24
    :cond_2
    const/4 v1, 0x0

    .line 25
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getLong(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 30
    .line 31
    iget-object v1, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 32
    .line 33
    instance-of v2, v1, Lׅ/ig1;

    .line 34
    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    const-wide/16 v0, 0x0

    .line 38
    .line 39
    :goto_0
    move-wide v5, v0

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 42
    .line 43
    invoke-interface {v1, v0}, Lׅ/rg1;->х(Landroid/net/Uri;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    goto :goto_0

    .line 48
    :goto_1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 49
    .line 50
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 51
    .line 52
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    move-object v2, v0

    .line 58
    check-cast v2, Lׅ/qf1;

    .line 59
    .line 60
    move v7, p1

    .line 61
    invoke-interface/range {v2 .. v7}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1

    .line 70
    :cond_4
    :goto_2
    const/4 p1, 0x0

    .line 71
    return-object p1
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

.method public final r()I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibrarySortable"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast v0, Lׅ/gg1;

    .line 11
    .line 12
    invoke-interface {v0}, Lׅ/gg1;->b()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x2

    .line 17
    const/4 v2, 0x3

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v0, Lׅ/p20;->k1:Lׅ/mt1;

    .line 25
    .line 26
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v0, 0x3

    .line 33
    :goto_0
    iget-object v3, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 34
    .line 35
    if-ne v0, v1, :cond_3

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    iget-object v1, v3, Lׅ/kl0;->р:[I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/4 v1, 0x0

    .line 43
    :goto_1
    if-nez v1, :cond_3

    .line 44
    .line 45
    return v2

    .line 46
    :cond_3
    return v0
.end method

.method public final s()I
    .locals 1

    .line 1
    const v0, 0x7f0400b9

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public bridge synthetic Н(I)Lׅ/kl0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/t3;->R0(I)Lׅ/q3;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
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
