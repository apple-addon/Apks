.class public final Lׅ/s3;
.super Lׅ/t3;
.source "_"

# interfaces
.implements Lׅ/b21;


# virtual methods
.method public final A0(Lׅ/nk0;Lׅ/xk;Lׅ/q62;)Lׅ/q62;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_2

    .line 9
    .line 10
    iget-object v2, v2, Lׅ/k0;->a:Lׅ/bx;

    .line 11
    .line 12
    iget-object v2, v2, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, [Lׅ/s51;

    .line 15
    .line 16
    array-length v4, v2

    .line 17
    const/4 v5, 0x0

    .line 18
    :goto_0
    if-ge v5, v4, :cond_1

    .line 19
    .line 20
    aget-object v6, v2, v5

    .line 21
    .line 22
    if-eqz v6, :cond_0

    .line 23
    .line 24
    iget v7, v6, Lׅ/s51;->В:I

    .line 25
    .line 26
    const/16 v8, -0x67

    .line 27
    .line 28
    if-ne v7, v8, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v6, 0x0

    .line 35
    :goto_1
    move-object v15, v6

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    new-instance v6, Lׅ/s51;

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-direct {v6, v2}, Lׅ/s51;-><init>(Z)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :goto_2
    new-instance v7, Lׅ/p62;

    .line 45
    .line 46
    iget v8, v0, Lׅ/pd;->e:I

    .line 47
    .line 48
    iget v10, v0, Lׅ/pd;->f:I

    .line 49
    .line 50
    iget v11, v0, Lׅ/pd;->g:I

    .line 51
    .line 52
    sget-object v2, Lׅ/q20;->f0:Lׅ/pt1;

    .line 53
    .line 54
    iget v2, v2, Lׅ/zf0;->А:I

    .line 55
    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    const/4 v3, 0x2

    .line 59
    const/4 v12, 0x2

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const/4 v12, 0x0

    .line 62
    :goto_3
    iget v13, v1, Lׅ/nk0;->В:F

    .line 63
    .line 64
    iget v14, v1, Lׅ/nk0;->Y:I

    .line 65
    .line 66
    const v16, 0x7f0d0291

    .line 67
    .line 68
    .line 69
    move-object/from16 v9, p2

    .line 70
    .line 71
    invoke-direct/range {v7 .. v16}, Lׅ/p62;-><init>(ILׅ/xk;IIIFILׅ/s51;I)V

    .line 72
    .line 73
    .line 74
    return-object v7
.end method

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
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 32
    .line 33
    iget-object v1, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 34
    .line 35
    instance-of v1, v1, Lׅ/jf1;

    .line 36
    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget p1, p1, Lׅ/nk0;->N:I

    .line 42
    .line 43
    return p1

    .line 44
    :cond_1
    iget p1, p1, Lׅ/nk0;->z:I

    .line 45
    .line 46
    return p1

    .line 47
    :cond_2
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iget p1, p1, Lׅ/nk0;->M:I

    .line 50
    .line 51
    return p1

    .line 52
    :cond_3
    iget p1, p1, Lׅ/nk0;->v:I

    .line 53
    .line 54
    return p1
.end method

.method public final O0(Lׅ/nk0;Lׅ/kl0;IIZ)V
    .locals 6

    .line 1
    move-object v2, p2

    .line 2
    check-cast v2, Lׅ/q3;

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move v5, p5

    .line 9
    invoke-super/range {v0 .. v5}, Lׅ/pd;->O0(Lׅ/nk0;Lׅ/kl0;IIZ)V

    .line 10
    .line 11
    .line 12
    iget-object p1, v0, Lׅ/sd;->H:Lׅ/ii1;

    .line 13
    .line 14
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 15
    .line 16
    invoke-interface {p1}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    instance-of p1, p1, Lׅ/if1;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    const p1, 0x7f0d027d

    .line 25
    .line 26
    .line 27
    iput p1, v0, Lׅ/pd;->h:I

    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final Q0(Lׅ/q62;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final R0(I)Lׅ/q3;
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lׅ/t3;->R0(I)Lׅ/q3;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 8
    .line 9
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibraryCategoryEntity"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v0, Lׅ/of1;

    .line 19
    .line 20
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 21
    .line 22
    iget-object v2, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 23
    .line 24
    iget-object v1, v1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 25
    .line 26
    invoke-interface {v2, v1}, Lׅ/ae1;->w0(Landroid/net/Uri;)Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p1, Lׅ/kl0;->К:Landroid/net/Uri;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-static {v0, v1}, Lׅ/pd;->y0(Lׅ/rg1;I)[Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p1, Lׅ/kl0;->K:[Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 40
    .line 41
    iget-object v1, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 42
    .line 43
    const-string v2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity.RestLibrary2ndLevelCategory"

    .line 44
    .line 45
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast v1, Lׅ/kf1;

    .line 49
    .line 50
    invoke-interface {v1}, Lׅ/kf1;->T()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    iget-object v2, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 55
    .line 56
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, p1, Lׅ/q3;->c:Ljava/lang/String;

    .line 61
    .line 62
    invoke-interface {v0}, Lׅ/rg1;->Р()I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput v0, p1, Lׅ/q3;->с:I

    .line 67
    .line 68
    return-object p1
.end method

.method public final U(I)I
    .locals 0

    .line 1
    sget-object p1, Lׅ/p20;->a2:Lׅ/pt1;

    .line 2
    .line 3
    iget p1, p1, Lׅ/zf0;->А:I

    .line 4
    .line 5
    return p1
.end method

.method public final d()I
    .locals 1

    .line 1
    const v0, 0x7f0d0140

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final e(I)Landroid/net/Uri;
    .locals 8

    .line 1
    const/16 v0, -0x67

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 8
    .line 9
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 20
    .line 21
    iget-object v1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 22
    .line 23
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 24
    .line 25
    invoke-interface {v1, p1}, Lׅ/rg1;->х(Landroid/net/Uri;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    move-object v2, v0

    .line 30
    check-cast v2, Lׅ/qf1;

    .line 31
    .line 32
    const-wide/16 v5, 0x0

    .line 33
    .line 34
    const/4 v7, -0x1

    .line 35
    invoke-interface/range {v2 .. v7}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    :cond_0
    invoke-super {p0, p1}, Lׅ/t3;->e(I)Landroid/net/Uri;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1
.end method

.method public final k0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/q62;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/k0;->e()[Lׅ/s51;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_1

    .line 12
    .line 13
    aget-object v3, v0, v2

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    iget v4, v3, Lׅ/s51;->В:I

    .line 18
    .line 19
    const/16 v5, -0x67

    .line 20
    .line 21
    if-ne v4, v5, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {v3, v0}, Lׅ/s51;->х(Z)V

    .line 25
    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    :goto_1
    invoke-super {p0}, Lׅ/sd;->k0()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final m0(JILׅ/sd;Z)I
    .locals 6

    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 3
    .line 4
    invoke-virtual {p4}, Lׅ/sd;->с()Lׅ/rg1;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    instance-of v0, v0, Lׅ/lf1;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/16 p1, -0x67

    .line 13
    .line 14
    return p1

    .line 15
    :cond_0
    move-object v0, p0

    .line 16
    move-wide v1, p1

    .line 17
    move v3, p3

    .line 18
    move-object v4, p4

    .line 19
    move v5, p5

    .line 20
    invoke-super/range {v0 .. v5}, Lׅ/yc;->m0(JILׅ/sd;Z)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/s3;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/pd;-><init>(Lׅ/pd;IZ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final w(I)Landroid/net/Uri;
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 5
    .line 6
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 7
    .line 8
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 19
    .line 20
    iget-object v2, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 21
    .line 22
    iget-object v1, v1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 23
    .line 24
    invoke-interface {v2, v1}, Lׅ/rg1;->х(Landroid/net/Uri;)J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    move-object v3, v0

    .line 29
    check-cast v3, Lׅ/qf1;

    .line 30
    .line 31
    const-wide/16 v6, 0x0

    .line 32
    .line 33
    const/4 v8, -0x1

    .line 34
    invoke-interface/range {v3 .. v8}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "shf"

    .line 47
    .line 48
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1

    .line 61
    :cond_0
    invoke-super {p0, p1}, Lׅ/sd;->w(I)Landroid/net/Uri;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1
.end method

.method public final bridge synthetic Н(I)Lׅ/kl0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/s3;->R0(I)Lׅ/q3;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final С()I
    .locals 1

    .line 1
    const v0, 0x7f04007b

    .line 2
    .line 3
    .line 4
    return v0
.end method
