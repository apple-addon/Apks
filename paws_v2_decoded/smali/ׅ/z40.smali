.class public final Lׅ/z40;
.super Lׅ/pd;
.source "_"

# interfaces
.implements Lׅ/y11;
.implements Lׅ/e21;
.implements Lׅ/qt0;


# instance fields
.field public k:[Ljava/lang/String;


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

.method public final F()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/z40;->k:[Ljava/lang/String;

    .line 3
    .line 4
    return-void
.end method

.method public final G0(Lׅ/nk0;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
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
    invoke-virtual {p0, p1, p2}, Lׅ/z40;->L0(Lׅ/nk0;Lׅ/tc;)V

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
    const/4 p1, 0x4

    .line 5
    iput p1, p2, Lׅ/tc;->H:I

    .line 6
    .line 7
    return-void
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 4

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    new-instance p1, Lׅ/x40;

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
    iput v1, v0, Lׅ/ld;->Х:I

    .line 28
    .line 29
    const v1, 0x7f04006c

    .line 30
    .line 31
    .line 32
    iput v1, v0, Lׅ/ld;->А:I

    .line 33
    .line 34
    return-object p1
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final b0(Lׅ/s51;Landroid/view/ViewGroup;)V
    .locals 0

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
    const/4 p2, 0x0

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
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

.method public final e(I)Landroid/net/Uri;
    .locals 8

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 4
    .line 5
    check-cast v0, Lׅ/x40;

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
    move-result-wide v3

    .line 29
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 30
    .line 31
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 32
    .line 33
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryWithFilesEntity"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    move-object v2, v0

    .line 39
    check-cast v2, Lׅ/qf1;

    .line 40
    .line 41
    const-wide/16 v5, 0x0

    .line 42
    .line 43
    move v7, p1

    .line 44
    invoke-interface/range {v2 .. v7}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 54
    return-object p1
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

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/z40;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/sd;-><init>(Lׅ/pd;IZ)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 7
    .line 8
    iput-object p1, v0, Lׅ/pd;->j:Landroid/net/Uri;

    .line 9
    .line 10
    return-object v0
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/z40;->k:[Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 8
    .line 9
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestFolders"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Lׅ/ne1;

    .line 15
    .line 16
    const/4 v0, 0x5

    .line 17
    new-array v1, v0, [Ljava/lang/String;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    :goto_0
    if-ge v3, v0, :cond_0

    .line 22
    .line 23
    const-string v4, " NULL"

    .line 24
    .line 25
    aput-object v4, v1, v3

    .line 26
    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const-string v0, "folders._id"

    .line 31
    .line 32
    aput-object v0, v1, v2

    .line 33
    .line 34
    const-string v0, "folders.name"

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    aput-object v0, v1, v2

    .line 38
    .line 39
    const/4 v0, 0x2

    .line 40
    const-string v2, "folders.parent_label"

    .line 41
    .line 42
    aput-object v2, v1, v0

    .line 43
    .line 44
    const/4 v0, 0x3

    .line 45
    const-string v2, "folders.num_files||\' | \'||folders.dur_meta"

    .line 46
    .line 47
    aput-object v2, v1, v0

    .line 48
    .line 49
    const/4 v0, 0x4

    .line 50
    const-string v2, "(folders.keep_track_pos<<1)+folders.keep_list_pos"

    .line 51
    .line 52
    aput-object v2, v1, v0

    .line 53
    .line 54
    iput-object v1, p0, Lׅ/z40;->k:[Ljava/lang/String;

    .line 55
    .line 56
    move-object v4, v1

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object v4, v0

    .line 59
    :goto_1
    new-instance v3, Lׅ/y40;

    .line 60
    .line 61
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 62
    .line 63
    iget-object v5, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 64
    .line 65
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 66
    .line 67
    invoke-interface {v0}, Lׅ/g21;->C0()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-virtual {p0, v4}, Lׅ/pd;->C0([Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    const/4 v6, 0x1

    .line 76
    move v7, p1

    .line 77
    invoke-direct/range {v3 .. v9}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    return-object v3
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
