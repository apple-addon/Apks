.class public final Lׅ/jn1;
.super Lׅ/pd;
.source "_"

# interfaces
.implements Lׅ/z11;
.implements Lׅ/c21;
.implements Lׅ/qt0;


# instance fields
.field public k:Ljava/lang/String;

.field public l:[[Ljava/lang/String;

.field public m:[Lׅ/ai1;

.field public n:I

.field public q:J

.field public r:Lׅ/rg1;

.field public s:Ljava/lang/String;

.field public t:Ljava/lang/String;

.field public u:Z


# virtual methods
.method public final A0(Lׅ/nk0;Lׅ/xk;Lׅ/q62;)Lׅ/q62;
    .locals 9

    .line 1
    new-instance v0, Lׅ/r62;

    .line 2
    .line 3
    iget v1, p0, Lׅ/pd;->e:I

    .line 4
    .line 5
    iget v3, p0, Lׅ/pd;->f:I

    .line 6
    .line 7
    sget-object p3, Lׅ/q20;->f0:Lׅ/pt1;

    .line 8
    .line 9
    iget p3, p3, Lׅ/zf0;->А:I

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    const/4 p3, 0x1

    .line 14
    const/4 v4, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    :goto_0
    iget v5, p1, Lׅ/nk0;->В:F

    .line 19
    .line 20
    iget v7, p1, Lׅ/nk0;->V:I

    .line 21
    .line 22
    iget v8, p1, Lׅ/nk0;->W:I

    .line 23
    .line 24
    iget-object v6, p0, Lׅ/sd;->P:Lׅ/md;

    .line 25
    .line 26
    move-object v2, p2

    .line 27
    invoke-direct/range {v0 .. v8}, Lׅ/r62;-><init>(ILׅ/xk;IIFLׅ/c4;II)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final E0(Lׅ/nk0;)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/jn1;->V0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget p1, p1, Lׅ/nk0;->E:I

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    iget p1, p1, Lׅ/nk0;->D:I

    .line 11
    .line 12
    return p1
.end method

.method public final F()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/jn1;->m:[Lׅ/ai1;

    .line 3
    .line 4
    iput-object v0, p0, Lׅ/jn1;->l:[[Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public final G0(Lׅ/nk0;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public final J(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/jn1;->U0(I)Lׅ/rg1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of p1, p1, Lׅ/gf1;

    .line 6
    .line 7
    return p1
.end method

.method public final K(Lׅ/sd;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lׅ/t22;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    check-cast p1, Lׅ/t22;

    .line 8
    .line 9
    iget-object p1, p1, Lׅ/pd;->j:Landroid/net/Uri;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    return v1

    .line 14
    :cond_0
    return v2

    .line 15
    :cond_1
    instance-of v0, p1, Lׅ/jn1;

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    instance-of p1, p1, Lׅ/kj0;

    .line 20
    .line 21
    if-nez p1, :cond_2

    .line 22
    .line 23
    return v1

    .line 24
    :cond_2
    return v2
.end method

.method public final O0(Lׅ/nk0;Lׅ/kl0;IIZ)V
    .locals 6

    .line 1
    move-object v2, p2

    .line 2
    check-cast v2, Lׅ/y12;

    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/jn1;->T0()V

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lׅ/jn1;->m:[Lׅ/ai1;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    array-length v0, p2

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v3, 0x1

    .line 15
    if-ne v0, v3, :cond_1

    .line 16
    .line 17
    aget-object p2, p2, v1

    .line 18
    .line 19
    instance-of p2, p2, Lׅ/if1;

    .line 20
    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    const/4 v5, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v5, p5

    .line 26
    :goto_0
    const/4 p2, -0x3

    .line 27
    if-eq p3, p2, :cond_7

    .line 28
    .line 29
    const/4 p2, -0x2

    .line 30
    if-eq p3, p2, :cond_6

    .line 31
    .line 32
    const/4 p2, -0x1

    .line 33
    if-eq p3, p2, :cond_5

    .line 34
    .line 35
    if-eqz p3, :cond_2

    .line 36
    .line 37
    if-eq p3, v3, :cond_4

    .line 38
    .line 39
    const/4 p2, 0x2

    .line 40
    if-eq p3, p2, :cond_3

    .line 41
    .line 42
    :cond_2
    move-object v0, p0

    .line 43
    move-object v1, p1

    .line 44
    move v4, p4

    .line 45
    const/4 v3, 0x0

    .line 46
    goto :goto_1

    .line 47
    :cond_3
    const/4 v1, 0x4

    .line 48
    move-object v0, p0

    .line 49
    move-object v1, p1

    .line 50
    move v4, p4

    .line 51
    const/4 v3, 0x4

    .line 52
    goto :goto_1

    .line 53
    :cond_4
    const/4 v1, 0x3

    .line 54
    move-object v0, p0

    .line 55
    move-object v1, p1

    .line 56
    move v4, p4

    .line 57
    const/4 v3, 0x3

    .line 58
    goto :goto_1

    .line 59
    :cond_5
    move-object v0, p0

    .line 60
    move-object v1, p1

    .line 61
    move v4, p4

    .line 62
    const/4 v3, -0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_6
    move-object v0, p0

    .line 65
    move-object v1, p1

    .line 66
    move v4, p4

    .line 67
    const/4 v3, -0x2

    .line 68
    goto :goto_1

    .line 69
    :cond_7
    move-object v0, p0

    .line 70
    move-object v1, p1

    .line 71
    move v4, p4

    .line 72
    const/4 v3, -0x3

    .line 73
    :goto_1
    invoke-super/range {v0 .. v5}, Lׅ/pd;->O0(Lׅ/nk0;Lׅ/kl0;IIZ)V

    .line 74
    .line 75
    .line 76
    const p1, 0x7f0d028a

    .line 77
    .line 78
    .line 79
    iput p1, v0, Lׅ/pd;->h:I

    .line 80
    .line 81
    return-void
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 6

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    new-instance v0, Lׅ/hn1;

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
    iget-object p1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 14
    .line 15
    const v1, 0x7f010156

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v1}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 23
    .line 24
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 25
    .line 26
    invoke-direct/range {v0 .. v5}, Lׅ/hn1;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;I)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public final R(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 2
    .line 3
    check-cast v0, Lׅ/y12;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v0, v0, Lׅ/y12;->с:I

    .line 9
    .line 10
    if-ltz v0, :cond_0

    .line 11
    .line 12
    if-lt p1, v0, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    return v1
.end method

.method public final R0(Ljava/lang/String;)Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "s"

    .line 20
    .line 21
    invoke-virtual {v0, v1, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-object v0, p0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    const-string v1, "ste"

    .line 30
    .line 31
    invoke-virtual {p1, v1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lׅ/jn1;->t:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const-string v1, "fpt"

    .line 39
    .line 40
    invoke-virtual {p1, v1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 41
    .line 42
    .line 43
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public final S(Lׅ/ii1;)Z
    .locals 4

    .line 1
    iget-object v0, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 2
    .line 3
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 6
    .line 7
    iget-object v1, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lׅ/rg1;->q(Lׅ/rg1;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_5

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/jn1;->V0()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const-string v2, "fnst"

    .line 21
    .line 22
    invoke-virtual {p1, v2, v1}, Landroid/net/Uri;->getBooleanQueryParameter(Ljava/lang/String;Z)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x1

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    xor-int/lit8 p1, v0, 0x1

    .line 30
    .line 31
    return p1

    .line 32
    :cond_0
    const-string v2, "ste"

    .line 33
    .line 34
    invoke-virtual {p1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v2, 0x0

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 50
    :goto_1
    if-eqz v0, :cond_3

    .line 51
    .line 52
    if-nez v2, :cond_3

    .line 53
    .line 54
    iget-object v0, p0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    if-nez v0, :cond_4

    .line 64
    .line 65
    if-eqz v2, :cond_4

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    if-eqz v0, :cond_5

    .line 69
    .line 70
    if-eqz v2, :cond_5

    .line 71
    .line 72
    :goto_2
    return v3

    .line 73
    :cond_5
    return v1
.end method

.method public final S0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    sget-object v1, Lׅ/n20;->Н:Lׅ/yx1;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0, v0}, Lׅ/jn1;->R0(Ljava/lang/String;)Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lׅ/ii1;

    .line 19
    .line 20
    iget-object v2, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 21
    .line 22
    invoke-virtual {v2}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-direct {v1, v2, v0}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 30
    .line 31
    invoke-super {p0, v1}, Lׅ/pd;->p0(Lׅ/ii1;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lׅ/sd;->y:Z

    .line 38
    .line 39
    iget-object v1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 40
    .line 41
    check-cast v1, Lׅ/q62;

    .line 42
    .line 43
    invoke-virtual {v1}, Lׅ/aj0;->g()Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    const/4 v0, -0x1

    .line 50
    invoke-virtual {p0, v0}, Lׅ/sd;->G(I)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    iput v0, p0, Lׅ/sd;->x:I

    .line 55
    .line 56
    const-wide/16 v0, 0x0

    .line 57
    .line 58
    iput-wide v0, p0, Lׅ/sd;->o:J

    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method public final T()V
    .locals 2

    .line 1
    sget-object v0, Lׅ/n20;->INSTANCE:Lׅ/n20;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final T0()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/jn1;->m:[Lׅ/ai1;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, v0, Lׅ/sd;->K:Lׅ/bf1;

    .line 9
    .line 10
    invoke-virtual {v1}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v0}, Lׅ/jn1;->V0()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x1

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    if-eqz v3, :cond_3

    .line 22
    .line 23
    iget-object v3, v0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    const/16 v7, 0x2f

    .line 29
    .line 30
    invoke-static {v7, v3, v5, v4}, Lcom/maxmpz/utils/TUtils;->B(CLjava/lang/String;IZ)Ljava/util/ArrayList;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-static {v1, v3}, Lׅ/cz0;->А(Lׅ/uh1;Ljava/util/List;)Lׅ/ph1;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-static {v1}, Lׅ/pl2;->I(Lׅ/ph1;)Lׅ/ae1;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    instance-of v3, v1, Lׅ/rg1;

    .line 43
    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    check-cast v1, Lׅ/rg1;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    move-object v1, v6

    .line 50
    :goto_0
    instance-of v3, v1, Lׅ/wh1;

    .line 51
    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    check-cast v1, Lׅ/wh1;

    .line 55
    .line 56
    invoke-interface {v1}, Lׅ/wh1;->s0()[Lׅ/ai1;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iput-object v6, v0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 62
    .line 63
    :cond_3
    :goto_1
    if-eqz v6, :cond_4

    .line 64
    .line 65
    array-length v1, v6

    .line 66
    if-nez v1, :cond_5

    .line 67
    .line 68
    :cond_4
    sget-object v1, Lׅ/n20;->H:Lׅ/yf0;

    .line 69
    .line 70
    iget v1, v1, Lׅ/zf0;->А:I

    .line 71
    .line 72
    invoke-virtual {v2, v1}, Lׅ/yh1;->v1(I)[Lׅ/ai1;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    :cond_5
    array-length v1, v6

    .line 77
    new-array v1, v1, [[Ljava/lang/String;

    .line 78
    .line 79
    array-length v2, v6

    .line 80
    const/4 v3, 0x0

    .line 81
    :goto_2
    if-ge v3, v2, :cond_c

    .line 82
    .line 83
    aget-object v7, v6, v3

    .line 84
    .line 85
    instance-of v8, v7, Lׅ/qg1;

    .line 86
    .line 87
    const/4 v9, 0x7

    .line 88
    if-eqz v8, :cond_6

    .line 89
    .line 90
    const/16 v8, 0x8

    .line 91
    .line 92
    const/4 v10, 0x1

    .line 93
    goto :goto_3

    .line 94
    :cond_6
    const/4 v8, 0x7

    .line 95
    const/4 v10, 0x0

    .line 96
    :goto_3
    const-string v11, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity"

    .line 97
    .line 98
    invoke-static {v7, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    move-object v11, v7

    .line 102
    check-cast v11, Lׅ/rg1;

    .line 103
    .line 104
    new-array v12, v8, [Ljava/lang/String;

    .line 105
    .line 106
    const/4 v13, 0x0

    .line 107
    :goto_4
    if-ge v13, v8, :cond_7

    .line 108
    .line 109
    const-string v14, "NULL"

    .line 110
    .line 111
    aput-object v14, v12, v13

    .line 112
    .line 113
    add-int/lit8 v13, v13, 0x1

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_7
    invoke-interface {v11}, Lׅ/rg1;->U()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v8

    .line 120
    aput-object v8, v12, v5

    .line 121
    .line 122
    invoke-interface {v11}, Lׅ/rg1;->e()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    aput-object v8, v12, v4

    .line 127
    .line 128
    const/4 v8, 0x2

    .line 129
    invoke-interface {v11}, Lׅ/rg1;->B0()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v13

    .line 133
    aput-object v13, v12, v8

    .line 134
    .line 135
    invoke-interface {v11}, Lׅ/rg1;->l0()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    const/4 v13, 0x3

    .line 140
    aput-object v8, v12, v13

    .line 141
    .line 142
    const/4 v8, 0x4

    .line 143
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v14

    .line 147
    aput-object v14, v12, v8

    .line 148
    .line 149
    instance-of v8, v7, Lׅ/ie1;

    .line 150
    .line 151
    const/4 v14, 0x6

    .line 152
    const/4 v15, 0x5

    .line 153
    const-string v16, "0"

    .line 154
    .line 155
    if-eqz v8, :cond_a

    .line 156
    .line 157
    sget-object v8, Lׅ/q20;->U:Lׅ/pt1;

    .line 158
    .line 159
    iget v4, v8, Lׅ/zf0;->А:I

    .line 160
    .line 161
    if-ne v4, v13, :cond_8

    .line 162
    .line 163
    move-object v4, v7

    .line 164
    check-cast v4, Lׅ/ie1;

    .line 165
    .line 166
    invoke-virtual {v4}, Lׅ/je1;->l1()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    goto :goto_5

    .line 171
    :cond_8
    move-object/from16 v4, v16

    .line 172
    .line 173
    :goto_5
    aput-object v4, v12, v15

    .line 174
    .line 175
    iget v4, v8, Lׅ/zf0;->А:I

    .line 176
    .line 177
    if-eqz v4, :cond_9

    .line 178
    .line 179
    sget-object v4, Lׅ/q20;->V:Lׅ/mt1;

    .line 180
    .line 181
    iget-boolean v4, v4, Lׅ/hh;->А:Z

    .line 182
    .line 183
    if-eqz v4, :cond_9

    .line 184
    .line 185
    check-cast v7, Lׅ/ie1;

    .line 186
    .line 187
    invoke-virtual {v7}, Lׅ/je1;->k1()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v16

    .line 191
    :cond_9
    aput-object v16, v12, v14

    .line 192
    .line 193
    goto :goto_6

    .line 194
    :cond_a
    aput-object v16, v12, v15

    .line 195
    .line 196
    aput-object v16, v12, v14

    .line 197
    .line 198
    :goto_6
    if-eqz v10, :cond_b

    .line 199
    .line 200
    invoke-interface {v11}, Lׅ/rg1;->x0()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    aput-object v4, v12, v9

    .line 205
    .line 206
    :cond_b
    aput-object v12, v1, v3

    .line 207
    .line 208
    add-int/lit8 v3, v3, 0x1

    .line 209
    .line 210
    const/4 v4, 0x1

    .line 211
    goto/16 :goto_2

    .line 212
    .line 213
    :cond_c
    invoke-static {v1}, Lkotlin/collections/ArraysKt;->C([Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    iput-object v1, v0, Lׅ/jn1;->l:[[Ljava/lang/String;

    .line 217
    .line 218
    iput-object v6, v0, Lׅ/jn1;->m:[Lׅ/ai1;

    .line 219
    .line 220
    return-void
.end method

.method public final U(I)I
    .locals 0

    .line 1
    return p1
.end method

.method public final U0(I)Lׅ/rg1;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 2
    .line 3
    check-cast v0, Lׅ/y12;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-object v2, v0, Lׅ/in1;->O:[Lׅ/ai1;

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    invoke-interface {v0}, Landroid/database/Cursor;->getColumnCount()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/4 v3, 0x4

    .line 26
    if-gt p1, v3, :cond_1

    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_1
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-ltz p1, :cond_2

    .line 34
    .line 35
    array-length v0, v2

    .line 36
    if-ge p1, v0, :cond_2

    .line 37
    .line 38
    aget-object p1, v2, p1

    .line 39
    .line 40
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity"

    .line 41
    .line 42
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast p1, Lׅ/rg1;

    .line 46
    .line 47
    return-object p1

    .line 48
    :cond_2
    return-object v1
.end method

.method public final V0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final W0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 4
    .line 5
    const-string v1, "ste"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 12
    .line 13
    const-string v2, ""

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {v0}, Lׅ/vp0;->C(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v3, v1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 31
    .line 32
    invoke-virtual {v3}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v0}, Lׅ/vp0;->C(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v3, v0}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 49
    .line 50
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 51
    .line 52
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 53
    .line 54
    const-string v3, "fpt"

    .line 55
    .line 56
    invoke-virtual {v0, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    if-nez v0, :cond_1

    .line 61
    .line 62
    move-object v0, v2

    .line 63
    :cond_1
    iput-object v0, p0, Lׅ/jn1;->t:Ljava/lang/String;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 67
    iput-object v0, p0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 68
    .line 69
    iput-object v0, p0, Lׅ/jn1;->t:Ljava/lang/String;

    .line 70
    .line 71
    :goto_1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 72
    .line 73
    iget-object v0, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 74
    .line 75
    const-string v3, "s"

    .line 76
    .line 77
    invoke-virtual {v0, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v3, p0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 84
    .line 85
    if-nez v3, :cond_5

    .line 86
    .line 87
    if-nez v0, :cond_5

    .line 88
    .line 89
    sget-object v0, Lׅ/n20;->Н:Lׅ/yx1;

    .line 90
    .line 91
    iget-object v3, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 92
    .line 93
    if-eqz v3, :cond_5

    .line 94
    .line 95
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-nez v3, :cond_3

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_3
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 103
    .line 104
    iput-object v0, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 105
    .line 106
    if-nez v0, :cond_4

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    move-object v2, v0

    .line 110
    :goto_2
    invoke-virtual {p0, v2}, Lׅ/jn1;->R0(Ljava/lang/String;)Landroid/net/Uri;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    new-instance v2, Lׅ/ii1;

    .line 115
    .line 116
    invoke-virtual {v1}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-direct {v2, v1, v0}, Lׅ/ii1;-><init>(Lׅ/rg1;Landroid/net/Uri;)V

    .line 121
    .line 122
    .line 123
    invoke-super {p0, v2}, Lׅ/pd;->p0(Lׅ/ii1;)V

    .line 124
    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_5
    :goto_3
    iget-object v0, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 128
    .line 129
    if-nez v0, :cond_6

    .line 130
    .line 131
    iput-object v2, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 132
    .line 133
    :cond_6
    :goto_4
    invoke-virtual {p0}, Lׅ/jn1;->T0()V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public final X0(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/jn1;->S0()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final a0()V
    .locals 9

    .line 1
    invoke-super {p0}, Lׅ/sd;->a0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 5
    .line 6
    check-cast v0, Lׅ/in1;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean v1, v0, Lׅ/in1;->c:Z

    .line 11
    .line 12
    iget-boolean v2, p0, Lׅ/jn1;->u:Z

    .line 13
    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 17
    .line 18
    invoke-interface {v1}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 23
    .line 24
    const v2, 0x7f0d0168

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/list/ListWidget;->getBooleanState(I)Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    iget-object v2, p0, Lׅ/sd;->P:Lׅ/md;

    .line 32
    .line 33
    check-cast v2, Lׅ/hn1;

    .line 34
    .line 35
    iget v7, v2, Lׅ/a61;->x:I

    .line 36
    .line 37
    iget-object v3, v1, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 38
    .line 39
    const v5, 0x7f0d0168

    .line 40
    .line 41
    .line 42
    const/4 v8, 0x0

    .line 43
    move-object v4, p0

    .line 44
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-boolean v0, v0, Lׅ/in1;->c:Z

    .line 48
    .line 49
    iput-boolean v0, v4, Lׅ/jn1;->u:Z

    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    move-object v4, p0

    .line 53
    return-void
.end method

.method public final b()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final c0(Lׅ/kl0;)Z
    .locals 8

    .line 1
    check-cast p1, Lׅ/y12;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/in1;->С:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 15
    .line 16
    const v1, 0x7f0d0037

    .line 17
    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    new-instance v7, Lׅ/a52;

    .line 24
    .line 25
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object p1, p1, Lׅ/in1;->С:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-direct {v7, v0, p1, v1}, Lׅ/a52;-><init>(Lׅ/ge;Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const v4, 0x7f0d0469

    .line 41
    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v6, 0x0

    .line 45
    move-object v3, p0

    .line 46
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 50
    return p1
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
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v5, p1

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/sd;->О:Lׅ/kl0;

    .line 6
    .line 7
    check-cast v0, Lׅ/y12;

    .line 8
    .line 9
    const/4 v8, 0x0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    :cond_0
    :goto_0
    move-object v6, v1

    .line 13
    goto/16 :goto_3

    .line 14
    .line 15
    :cond_1
    iget-object v9, v0, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 16
    .line 17
    if-nez v9, :cond_2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_2
    if-ltz v5, :cond_0

    .line 21
    .line 22
    invoke-interface {v9}, Landroid/database/Cursor;->getCount()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-lt v5, v2, :cond_3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    invoke-interface {v9, v5}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_4

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_4
    const/4 v10, 0x0

    .line 37
    invoke-interface {v9, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 38
    .line 39
    .line 40
    move-result-wide v11

    .line 41
    const-wide/16 v2, -0x3

    .line 42
    .line 43
    const/4 v13, 0x1

    .line 44
    cmp-long v4, v11, v2

    .line 45
    .line 46
    if-nez v4, :cond_6

    .line 47
    .line 48
    invoke-interface {v9, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-nez v2, :cond_5

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_5
    invoke-virtual {v1, v0}, Lׅ/jn1;->X0(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-object v8

    .line 65
    :cond_6
    const-wide/16 v2, 0x0

    .line 66
    .line 67
    cmp-long v4, v11, v2

    .line 68
    .line 69
    if-eqz v4, :cond_0

    .line 70
    .line 71
    invoke-interface {v9}, Landroid/database/Cursor;->getColumnCount()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    const/4 v6, 0x7

    .line 76
    if-ge v4, v6, :cond_7

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_7
    const/4 v4, 0x4

    .line 80
    invoke-interface {v9, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-ltz v4, :cond_0

    .line 85
    .line 86
    iget-object v0, v0, Lׅ/in1;->O:[Lׅ/ai1;

    .line 87
    .line 88
    array-length v6, v0

    .line 89
    if-lt v4, v6, :cond_8

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_8
    aget-object v0, v0, v4

    .line 93
    .line 94
    const-string v4, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity"

    .line 95
    .line 96
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    check-cast v0, Lׅ/rg1;

    .line 100
    .line 101
    iput v5, v1, Lׅ/jn1;->n:I

    .line 102
    .line 103
    iput-wide v11, v1, Lׅ/jn1;->q:J

    .line 104
    .line 105
    iput-object v0, v1, Lׅ/jn1;->r:Lׅ/rg1;

    .line 106
    .line 107
    iget-object v4, v1, Lׅ/sd;->о:Landroid/net/Uri;

    .line 108
    .line 109
    iget-object v6, v1, Lׅ/jn1;->s:Ljava/lang/String;

    .line 110
    .line 111
    if-eqz v6, :cond_9

    .line 112
    .line 113
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    invoke-static {v6}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-eqz v7, :cond_9

    .line 122
    .line 123
    if-eqz v4, :cond_9

    .line 124
    .line 125
    invoke-interface {v6, v4}, Lׅ/rg1;->P(Landroid/net/Uri;)J

    .line 126
    .line 127
    .line 128
    move-result-wide v6

    .line 129
    goto :goto_1

    .line 130
    :cond_9
    move-wide v6, v2

    .line 131
    :goto_1
    instance-of v14, v0, Lׅ/ie1;

    .line 132
    .line 133
    if-eqz v14, :cond_f

    .line 134
    .line 135
    iget-object v14, v1, Lׅ/jn1;->s:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v14, :cond_c

    .line 138
    .line 139
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 140
    .line 141
    .line 142
    move-result-object v14

    .line 143
    instance-of v15, v0, Lׅ/ig1;

    .line 144
    .line 145
    if-eqz v15, :cond_a

    .line 146
    .line 147
    move-object v2, v0

    .line 148
    check-cast v2, Lׅ/ie1;

    .line 149
    .line 150
    invoke-virtual {v2, v5, v11, v12}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    goto :goto_2

    .line 159
    :cond_a
    invoke-static {v14}, Lׅ/hw1;->с(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v15

    .line 163
    if-eqz v15, :cond_c

    .line 164
    .line 165
    if-eqz v4, :cond_b

    .line 166
    .line 167
    invoke-interface {v14}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-interface {v2, v4}, Lׅ/rg1;->P(Landroid/net/Uri;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v2

    .line 175
    :cond_b
    check-cast v14, Lׅ/qf1;

    .line 176
    .line 177
    move-wide/from16 v16, v6

    .line 178
    .line 179
    move v7, v5

    .line 180
    move-wide v5, v2

    .line 181
    move-wide/from16 v3, v16

    .line 182
    .line 183
    move-object v2, v14

    .line 184
    invoke-interface/range {v2 .. v7}, Lׅ/qf1;->N(JJI)Landroid/net/Uri$Builder;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-static {v11, v12}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-virtual {v2, v3}, Landroid/net/Uri$Builder;->appendEncodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    goto :goto_2

    .line 201
    :cond_c
    move-object v2, v8

    .line 202
    :goto_2
    if-nez v2, :cond_d

    .line 203
    .line 204
    instance-of v3, v0, Lׅ/fh1;

    .line 205
    .line 206
    if-eqz v3, :cond_d

    .line 207
    .line 208
    move-object v2, v0

    .line 209
    check-cast v2, Lׅ/fh1;

    .line 210
    .line 211
    check-cast v2, Lׅ/ie;

    .line 212
    .line 213
    invoke-interface {v9, v10}, Landroid/database/Cursor;->getLong(I)J

    .line 214
    .line 215
    .line 216
    move-result-wide v3

    .line 217
    const/4 v5, -0x1

    .line 218
    invoke-virtual {v2, v5, v3, v4}, Lׅ/ge;->m0(IJ)Landroid/net/Uri$Builder;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    :cond_d
    move-object v3, v2

    .line 227
    if-nez v3, :cond_e

    .line 228
    .line 229
    goto/16 :goto_0

    .line 230
    .line 231
    :cond_e
    invoke-interface {v9, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    sget-object v2, Lׅ/p20;->a0:Lׅ/pt1;

    .line 235
    .line 236
    iget v6, v2, Lׅ/zf0;->А:I

    .line 237
    .line 238
    move-object v2, v0

    .line 239
    iget-object v0, v1, Lׅ/sd;->A:Landroid/content/Context;

    .line 240
    .line 241
    move-wide v4, v11

    .line 242
    invoke-static/range {v0 .. v6}, Lׅ/uy1;->К(Landroid/content/Context;Lׅ/pd;Lׅ/rg1;Landroid/net/Uri;JI)Landroid/net/Uri;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    move-object v6, v1

    .line 247
    return-object v0

    .line 248
    :cond_f
    move-wide v3, v6

    .line 249
    move-object v6, v1

    .line 250
    move-wide v1, v11

    .line 251
    instance-of v5, v0, Lׅ/he;

    .line 252
    .line 253
    if-eqz v5, :cond_10

    .line 254
    .line 255
    check-cast v0, Lׅ/he;

    .line 256
    .line 257
    move/from16 v5, p1

    .line 258
    .line 259
    invoke-virtual/range {v0 .. v5}, Lׅ/he;->N(JJI)Landroid/net/Uri$Builder;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    iget-object v1, v6, Lׅ/sd;->H:Lׅ/ii1;

    .line 264
    .line 265
    iget-object v1, v1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 266
    .line 267
    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    const-string v2, "from_search"

    .line 272
    .line 273
    invoke-virtual {v0, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    return-object v0

    .line 282
    :cond_10
    :goto_3
    return-object v8
.end method

.method public final f(Z[J)Lcom/maxmpz/audioplayer/rest/library/UriAndIds;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/sd;->О:Lׅ/kl0;

    .line 6
    .line 7
    check-cast v2, Lׅ/y12;

    .line 8
    .line 9
    if-nez v2, :cond_1

    .line 10
    .line 11
    :cond_0
    :goto_0
    const/16 v16, 0x0

    .line 12
    .line 13
    goto/16 :goto_4

    .line 14
    .line 15
    :cond_1
    iget-object v2, v2, Lׅ/in1;->O:[Lׅ/ai1;

    .line 16
    .line 17
    invoke-super/range {p0 .. p2}, Lׅ/sd;->f(Z[J)Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    iget-object v5, v0, Lׅ/sd;->О:Lׅ/kl0;

    .line 22
    .line 23
    check-cast v5, Lׅ/in1;

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    array-length v6, v1

    .line 28
    if-nez v6, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget-object v6, v0, Lׅ/sd;->B:Lׅ/g21;

    .line 32
    .line 33
    invoke-interface {v6}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    check-cast v6, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 38
    .line 39
    iget-object v6, v6, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 40
    .line 41
    iget v7, v6, Lׅ/wn1;->B:I

    .line 42
    .line 43
    array-length v1, v1

    .line 44
    if-eq v7, v1, :cond_3

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget-object v1, v5, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 48
    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    if-lez v7, :cond_4

    .line 52
    .line 53
    iget-object v5, v6, Lׅ/wn1;->X:[I

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_4
    const/4 v5, 0x0

    .line 57
    :goto_1
    if-eqz v5, :cond_0

    .line 58
    .line 59
    array-length v6, v2

    .line 60
    new-array v6, v6, [Landroid/net/Uri;

    .line 61
    .line 62
    array-length v7, v2

    .line 63
    new-array v7, v7, [I

    .line 64
    .line 65
    array-length v8, v5

    .line 66
    const/4 v9, 0x0

    .line 67
    const/4 v10, -0x1

    .line 68
    const/4 v11, 0x0

    .line 69
    const/4 v12, 0x0

    .line 70
    const/4 v13, -0x1

    .line 71
    :goto_2
    const-string v14, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity"

    .line 72
    .line 73
    if-ge v9, v8, :cond_a

    .line 74
    .line 75
    aget v15, v5, v9

    .line 76
    .line 77
    if-eqz v15, :cond_9

    .line 78
    .line 79
    invoke-interface {v1, v9}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 80
    .line 81
    .line 82
    move-result v15

    .line 83
    if-nez v15, :cond_5

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_5
    invoke-interface {v1}, Landroid/database/Cursor;->getColumnCount()I

    .line 87
    .line 88
    .line 89
    move-result v15

    .line 90
    const/16 v16, 0x0

    .line 91
    .line 92
    const/4 v3, 0x4

    .line 93
    if-gt v15, v3, :cond_6

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_6
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eq v13, v3, :cond_8

    .line 101
    .line 102
    if-eq v13, v10, :cond_7

    .line 103
    .line 104
    aput v12, v7, v11

    .line 105
    .line 106
    aget-object v12, v2, v13

    .line 107
    .line 108
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    check-cast v12, Lׅ/rg1;

    .line 112
    .line 113
    invoke-interface {v12}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 114
    .line 115
    .line 116
    move-result-object v12

    .line 117
    aput-object v12, v6, v11

    .line 118
    .line 119
    add-int/lit8 v11, v11, 0x1

    .line 120
    .line 121
    :cond_7
    const/4 v12, 0x1

    .line 122
    move v13, v3

    .line 123
    goto :goto_3

    .line 124
    :cond_8
    add-int/lit8 v12, v12, 0x1

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_9
    const/16 v16, 0x0

    .line 128
    .line 129
    :goto_3
    add-int/lit8 v9, v9, 0x1

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_a
    if-eq v13, v10, :cond_b

    .line 133
    .line 134
    aget-object v1, v2, v13

    .line 135
    .line 136
    invoke-static {v1, v14}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    check-cast v1, Lׅ/rg1;

    .line 140
    .line 141
    invoke-interface {v1}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    aput-object v1, v6, v11

    .line 146
    .line 147
    aput v12, v7, v11

    .line 148
    .line 149
    :cond_b
    iget-object v1, v4, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 150
    .line 151
    const-string v2, "entity_paths"

    .line 152
    .line 153
    check-cast v6, [Landroid/os/Parcelable;

    .line 154
    .line 155
    invoke-virtual {v1, v2, v6}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 156
    .line 157
    .line 158
    const-string v2, "counts"

    .line 159
    .line 160
    invoke-virtual {v1, v2, v7}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 161
    .line 162
    .line 163
    iget-object v2, v0, Lׅ/jn1;->s:Ljava/lang/String;

    .line 164
    .line 165
    if-eqz v2, :cond_c

    .line 166
    .line 167
    const-string v3, "ste"

    .line 168
    .line 169
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :cond_c
    return-object v4

    .line 173
    :goto_4
    return-object v16
.end method

.method public final f0(I)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v6, p1

    .line 4
    .line 5
    iget-object v0, v1, Lׅ/sd;->О:Lׅ/kl0;

    .line 6
    .line 7
    check-cast v0, Lׅ/in1;

    .line 8
    .line 9
    const/4 v3, 0x4

    .line 10
    const/4 v7, 0x1

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-object v4, v0, Lׅ/in1;->O:[Lׅ/ai1;

    .line 14
    .line 15
    iget-object v5, v0, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 16
    .line 17
    if-eqz v5, :cond_2

    .line 18
    .line 19
    iget-object v0, v0, Lׅ/kl0;->О:[Lׅ/jl0;

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    array-length v0, v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    .line 28
    .line 29
    .line 30
    move-result v9

    .line 31
    sub-int v0, v9, v0

    .line 32
    .line 33
    if-lez v0, :cond_2

    .line 34
    .line 35
    new-array v12, v0, [J

    .line 36
    .line 37
    array-length v0, v4

    .line 38
    new-array v0, v0, [Landroid/net/Uri;

    .line 39
    .line 40
    array-length v10, v4

    .line 41
    new-array v10, v10, [I

    .line 42
    .line 43
    const/4 v11, -0x1

    .line 44
    invoke-interface {v5, v11}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 45
    .line 46
    .line 47
    sget-object v13, Lׅ/p20;->O0:Lׅ/mt1;

    .line 48
    .line 49
    iget-boolean v13, v13, Lׅ/hh;->А:Z

    .line 50
    .line 51
    if-eqz v13, :cond_1

    .line 52
    .line 53
    invoke-interface {v5}, Landroid/database/Cursor;->getCount()I

    .line 54
    .line 55
    .line 56
    move-result v13

    .line 57
    sub-int/2addr v13, v7

    .line 58
    invoke-interface {v5, v13}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 59
    .line 60
    .line 61
    move-result v13

    .line 62
    if-eqz v13, :cond_1

    .line 63
    .line 64
    invoke-interface {v5}, Landroid/database/Cursor;->getColumnCount()I

    .line 65
    .line 66
    .line 67
    move-result v13

    .line 68
    if-le v13, v3, :cond_1

    .line 69
    .line 70
    invoke-interface {v5, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 71
    .line 72
    .line 73
    move-result v13

    .line 74
    aget-object v13, v4, v13

    .line 75
    .line 76
    instance-of v13, v13, Lׅ/ie1;

    .line 77
    .line 78
    if-eqz v13, :cond_1

    .line 79
    .line 80
    const/4 v13, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_1
    const/4 v13, 0x0

    .line 83
    :goto_1
    const/4 v14, 0x0

    .line 84
    const/4 v15, -0x1

    .line 85
    const/16 v16, 0x0

    .line 86
    .line 87
    const/16 v17, 0x0

    .line 88
    .line 89
    const/16 v18, 0x0

    .line 90
    .line 91
    :goto_2
    const-string v2, "null cannot be cast to non-null type com.maxmpz.audioplayer.rest.library.RestLibraryEntity"

    .line 92
    .line 93
    if-ge v14, v9, :cond_8

    .line 94
    .line 95
    invoke-interface {v5, v14}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 96
    .line 97
    .line 98
    move-result v19

    .line 99
    if-nez v19, :cond_3

    .line 100
    .line 101
    :cond_2
    const/4 v10, 0x0

    .line 102
    goto/16 :goto_4

    .line 103
    .line 104
    :cond_3
    invoke-interface {v5}, Landroid/database/Cursor;->getColumnCount()I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-gt v7, v3, :cond_4

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_4
    invoke-interface {v5, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    if-eqz v13, :cond_5

    .line 116
    .line 117
    aget-object v3, v4, v7

    .line 118
    .line 119
    instance-of v3, v3, Lׅ/ie1;

    .line 120
    .line 121
    if-nez v3, :cond_5

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_5
    add-int/lit8 v3, v18, 0x1

    .line 125
    .line 126
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 127
    .line 128
    .line 129
    move-result-wide v20

    .line 130
    aput-wide v20, v12, v18

    .line 131
    .line 132
    if-eq v15, v7, :cond_7

    .line 133
    .line 134
    if-eq v15, v11, :cond_6

    .line 135
    .line 136
    aget-object v15, v4, v15

    .line 137
    .line 138
    invoke-static {v15, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    check-cast v15, Lׅ/rg1;

    .line 142
    .line 143
    invoke-interface {v15}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    aput-object v2, v0, v16

    .line 148
    .line 149
    aput v17, v10, v16

    .line 150
    .line 151
    add-int/lit8 v16, v16, 0x1

    .line 152
    .line 153
    :cond_6
    move/from16 v18, v3

    .line 154
    .line 155
    move v15, v7

    .line 156
    const/16 v17, 0x1

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_7
    add-int/lit8 v17, v17, 0x1

    .line 160
    .line 161
    move/from16 v18, v3

    .line 162
    .line 163
    :goto_3
    add-int/lit8 v14, v14, 0x1

    .line 164
    .line 165
    const/4 v3, 0x4

    .line 166
    const/4 v7, 0x1

    .line 167
    goto :goto_2

    .line 168
    :cond_8
    if-eq v15, v11, :cond_9

    .line 169
    .line 170
    aget-object v3, v4, v15

    .line 171
    .line 172
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    check-cast v3, Lׅ/rg1;

    .line 176
    .line 177
    invoke-interface {v3}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    aput-object v2, v0, v16

    .line 182
    .line 183
    aput v17, v10, v16

    .line 184
    .line 185
    :cond_9
    new-instance v14, Landroid/os/Bundle;

    .line 186
    .line 187
    invoke-direct {v14}, Landroid/os/Bundle;-><init>()V

    .line 188
    .line 189
    .line 190
    iget-object v2, v1, Lׅ/sd;->H:Lׅ/ii1;

    .line 191
    .line 192
    iget-object v3, v2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 193
    .line 194
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 195
    .line 196
    invoke-interface {v3, v8, v2}, Lׅ/rg1;->k0(ZLandroid/net/Uri;)Landroid/net/Uri;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    move-object v2, v10

    .line 201
    new-instance v10, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 202
    .line 203
    const/4 v13, 0x0

    .line 204
    const/16 v15, 0x10

    .line 205
    .line 206
    invoke-direct/range {v10 .. v15}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 207
    .line 208
    .line 209
    const-string v3, "entity_paths"

    .line 210
    .line 211
    check-cast v0, [Landroid/os/Parcelable;

    .line 212
    .line 213
    invoke-virtual {v14, v3, v0}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 214
    .line 215
    .line 216
    const-string v0, "counts"

    .line 217
    .line 218
    invoke-virtual {v14, v0, v2}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 219
    .line 220
    .line 221
    iget-object v0, v1, Lׅ/jn1;->s:Ljava/lang/String;

    .line 222
    .line 223
    if-eqz v0, :cond_a

    .line 224
    .line 225
    const-string v2, "ste"

    .line 226
    .line 227
    invoke-virtual {v14, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    :cond_a
    :goto_4
    if-eqz v10, :cond_d

    .line 231
    .line 232
    iget-object v7, v1, Lׅ/sd;->B:Lׅ/g21;

    .line 233
    .line 234
    invoke-interface {v7}, Lׅ/g21;->b()Lcom/maxmpz/widget/StateBus;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    const v2, 0x7f0d00a9

    .line 239
    .line 240
    .line 241
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    const/4 v2, 0x3

    .line 246
    if-eq v0, v2, :cond_b

    .line 247
    .line 248
    const/4 v2, 0x4

    .line 249
    if-eq v0, v2, :cond_b

    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_b
    invoke-interface {v7}, Lׅ/g21;->с()Lcom/maxmpz/widget/MsgBus;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    const/4 v4, 0x0

    .line 257
    const/4 v5, 0x0

    .line 258
    const v2, 0x7f0d00d8

    .line 259
    .line 260
    .line 261
    const/4 v3, 0x2

    .line 262
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 263
    .line 264
    .line 265
    :goto_5
    iget-object v0, v10, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;->x:Landroid/os/Bundle;

    .line 266
    .line 267
    const-string v2, "no_toast"

    .line 268
    .line 269
    const/4 v3, 0x1

    .line 270
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 271
    .line 272
    .line 273
    const-string v2, "clean_and_play"

    .line 274
    .line 275
    invoke-virtual {v0, v2, v3}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 276
    .line 277
    .line 278
    const-string v2, "play_in_shuffle_mode"

    .line 279
    .line 280
    invoke-virtual {v0, v2, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 281
    .line 282
    .line 283
    const v0, 0x7f0d0037

    .line 284
    .line 285
    .line 286
    iget-object v8, v1, Lׅ/sd;->A:Landroid/content/Context;

    .line 287
    .line 288
    invoke-static {v8, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    const v2, 0x7f0d007e

    .line 293
    .line 294
    .line 295
    const/4 v3, 0x1

    .line 296
    move v4, v6

    .line 297
    move-object v5, v10

    .line 298
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    const v0, 0x7f080521

    .line 302
    .line 303
    .line 304
    invoke-virtual {v8, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v5

    .line 308
    if-eqz p1, :cond_c

    .line 309
    .line 310
    invoke-interface {v7}, Lׅ/g21;->o()Lcom/maxmpz/widget/MsgBus;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    const v2, 0x7f0d054f

    .line 315
    .line 316
    .line 317
    const/4 v4, 0x0

    .line 318
    move-object/from16 v1, p0

    .line 319
    .line 320
    move/from16 v3, p1

    .line 321
    .line 322
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :cond_c
    invoke-interface {v7}, Lׅ/g21;->o()Lcom/maxmpz/widget/MsgBus;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    const/4 v3, 0x0

    .line 331
    const/4 v4, 0x0

    .line 332
    const v2, 0x7f0d0056

    .line 333
    .line 334
    .line 335
    move-object/from16 v1, p0

    .line 336
    .line 337
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    :cond_d
    return-void
.end method

.method public final i()I
    .locals 1

    .line 1
    const v0, 0x7f0d0054

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final k0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/sd;->y:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/jn1;->S0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final l()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 2
    .line 3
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
    .locals 4

    .line 1
    iget-object p5, p0, Lׅ/jn1;->r:Lׅ/rg1;

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    cmp-long v3, p1, v0

    .line 7
    .line 8
    if-eqz v3, :cond_5

    .line 9
    .line 10
    const-wide/16 v0, -0x2

    .line 11
    .line 12
    cmp-long v3, p1, v0

    .line 13
    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    goto/16 :goto_1

    .line 17
    .line 18
    :cond_0
    iget-wide v0, p0, Lׅ/jn1;->q:J

    .line 19
    .line 20
    cmp-long v3, p1, v0

    .line 21
    .line 22
    if-nez v3, :cond_3

    .line 23
    .line 24
    if-eqz p5, :cond_3

    .line 25
    .line 26
    instance-of v0, p5, Lׅ/ie1;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    move-object v0, p5

    .line 31
    check-cast v0, Lׅ/ie1;

    .line 32
    .line 33
    invoke-virtual {p4}, Lׅ/sd;->с()Lׅ/rg1;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p4}, Lׅ/sd;->с()Lׅ/rg1;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 48
    .line 49
    invoke-virtual {v1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-interface {v0, v1}, Lׅ/rg1;->q(Lׅ/rg1;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    instance-of v0, p4, Lׅ/С;

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 64
    .line 65
    invoke-interface {v0}, Lׅ/g21;->b()Lcom/maxmpz/widget/StateBus;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const v1, 0x7f0d00a8

    .line 70
    .line 71
    .line 72
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    const/4 v1, 0x1

    .line 77
    if-eq v0, v1, :cond_2

    .line 78
    .line 79
    :cond_1
    invoke-virtual {p4}, Lׅ/sd;->с()Lׅ/rg1;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v0}, Lׅ/ae1;->i0()Lׅ/rg1;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-interface {p5, v0}, Lׅ/rg1;->q(Lׅ/rg1;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    :cond_2
    iget p3, p0, Lׅ/jn1;->n:I

    .line 94
    .line 95
    invoke-interface {p5}, Lׅ/rg1;->k()I

    .line 96
    .line 97
    .line 98
    move-result p4

    .line 99
    goto :goto_0

    .line 100
    :cond_3
    invoke-virtual {p4}, Lׅ/sd;->с()Lׅ/rg1;

    .line 101
    .line 102
    .line 103
    move-result-object p4

    .line 104
    invoke-interface {p4}, Lׅ/rg1;->k()I

    .line 105
    .line 106
    .line 107
    move-result p4

    .line 108
    :goto_0
    if-ne p4, v2, :cond_4

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_4
    iget-object p4, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 112
    .line 113
    check-cast p4, Lׅ/in1;

    .line 114
    .line 115
    if-eqz p4, :cond_5

    .line 116
    .line 117
    iget-object p4, p4, Lׅ/kl0;->А:Landroid/database/Cursor;

    .line 118
    .line 119
    if-eqz p4, :cond_5

    .line 120
    .line 121
    if-eq p3, v2, :cond_5

    .line 122
    .line 123
    invoke-interface {p4, p3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 124
    .line 125
    .line 126
    move-result p5

    .line 127
    if-eqz p5, :cond_5

    .line 128
    .line 129
    const/4 p5, 0x0

    .line 130
    invoke-interface {p4, p5}, Landroid/database/Cursor;->getLong(I)J

    .line 131
    .line 132
    .line 133
    move-result-wide p4

    .line 134
    cmp-long v0, p4, p1

    .line 135
    .line 136
    if-nez v0, :cond_5

    .line 137
    .line 138
    return p3

    .line 139
    :cond_5
    :goto_1
    return v2
.end method

.method public final o()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/jn1;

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
    iget p1, p0, Lׅ/jn1;->n:I

    .line 11
    .line 12
    iput p1, v0, Lׅ/jn1;->n:I

    .line 13
    .line 14
    iget-wide p1, p0, Lׅ/jn1;->q:J

    .line 15
    .line 16
    iput-wide p1, v0, Lׅ/jn1;->q:J

    .line 17
    .line 18
    iget-object p1, p0, Lׅ/jn1;->r:Lׅ/rg1;

    .line 19
    .line 20
    iput-object p1, v0, Lׅ/jn1;->r:Lׅ/rg1;

    .line 21
    .line 22
    return-object v0
.end method

.method public final p0(Lׅ/ii1;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 2
    .line 3
    const-string v1, "s"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lׅ/jn1;->X0(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 26
    .line 27
    invoke-super {p0, p1}, Lׅ/pd;->p0(Lׅ/ii1;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lׅ/sd;->о:Landroid/net/Uri;

    .line 31
    .line 32
    :cond_1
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

.method public final t([I)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/jn1;->k:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-lez p1, :cond_1

    .line 17
    .line 18
    new-instance p1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, Lkotlin/text/CharsKt;->y(C)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_1
    return-object v0

    .line 49
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Lׅ/sd;->t([I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method public final y(Lׅ/s51;Landroid/view/View;)Z
    .locals 12

    .line 1
    iget v2, p1, Lׅ/s51;->В:I

    .line 2
    .line 3
    iget-object v3, p0, Lׅ/sd;->P:Lׅ/md;

    .line 4
    .line 5
    check-cast v3, Lׅ/hn1;

    .line 6
    .line 7
    invoke-virtual {v3, v2}, Lׅ/hn1;->o(I)I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    const v6, 0x7f0d001e

    .line 16
    .line 17
    .line 18
    const/4 v7, 0x0

    .line 19
    if-ne v5, v6, :cond_4

    .line 20
    .line 21
    iget-object v5, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 22
    .line 23
    invoke-interface {v5}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    check-cast v5, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 28
    .line 29
    iget-object v5, v5, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 30
    .line 31
    const v6, 0x7f0400cf

    .line 32
    .line 33
    .line 34
    iget-object v8, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 35
    .line 36
    const v9, 0x7f0d0037

    .line 37
    .line 38
    .line 39
    iget-object v10, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 40
    .line 41
    const/4 v11, 0x1

    .line 42
    if-ne v4, v6, :cond_0

    .line 43
    .line 44
    invoke-virtual {v5, v11, v11}, Lׅ/wn1;->В(ZZ)Z

    .line 45
    .line 46
    .line 47
    invoke-virtual {v5, v11, v7}, Lׅ/wn1;->у(ZZ)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5}, Lׅ/wn1;->Х()Z

    .line 51
    .line 52
    .line 53
    invoke-static {v10, v9}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    new-instance v5, Lׅ/gl;

    .line 58
    .line 59
    invoke-virtual {v8}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const/4 v3, 0x0

    .line 64
    invoke-direct {v5, v2, v3, v11}, Lׅ/gl;-><init>(Lׅ/ge;Ljava/lang/String;Z)V

    .line 65
    .line 66
    .line 67
    const v2, 0x7f0d046a

    .line 68
    .line 69
    .line 70
    const/4 v3, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    move-object v1, p0

    .line 73
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return v11

    .line 77
    :cond_0
    const v6, 0x7f0400d6

    .line 78
    .line 79
    .line 80
    if-ne v4, v6, :cond_4

    .line 81
    .line 82
    invoke-virtual {v5, v11, v11}, Lׅ/wn1;->В(ZZ)Z

    .line 83
    .line 84
    .line 85
    iget-object v4, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 86
    .line 87
    invoke-static {v4}, Lׅ/s21;->o(Lׅ/aj0;)I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    const/4 v6, 0x2

    .line 92
    if-ne v4, v6, :cond_1

    .line 93
    .line 94
    invoke-virtual {v5, v11, v7}, Lׅ/wn1;->у(ZZ)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    invoke-virtual {v5, p1, v11, v7, v7}, Lׅ/wn1;->К(Lׅ/s51;ZZZ)Z

    .line 99
    .line 100
    .line 101
    :goto_0
    invoke-virtual {v5}, Lׅ/wn1;->Х()Z

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3, v2}, Lׅ/xc;->s(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_3

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-nez v2, :cond_2

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_2
    invoke-static {v10, v9}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    new-instance v5, Lׅ/gl;

    .line 122
    .line 123
    invoke-virtual {v8}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-direct {v5, v3, v0, v7}, Lׅ/gl;-><init>(Lׅ/ge;Ljava/lang/String;Z)V

    .line 128
    .line 129
    .line 130
    move-object v0, v2

    .line 131
    const v2, 0x7f0d046a

    .line 132
    .line 133
    .line 134
    const/4 v3, 0x0

    .line 135
    const/4 v4, 0x0

    .line 136
    move-object v1, p0

    .line 137
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_3
    :goto_1
    return v11

    .line 141
    :cond_4
    return v7
.end method

.method public final В(IJ)Landroid/net/Uri;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lׅ/jn1;->U0(I)Lׅ/rg1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of v0, p1, Lׅ/gf1;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p1, Lׅ/gf1;

    .line 10
    .line 11
    invoke-interface {p1}, Lׅ/ae1;->z0()Landroid/net/Uri;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string p2, ""

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1

    .line 42
    :cond_0
    const/4 p1, 0x0

    .line 43
    return-object p1
.end method

.method public final К(Lׅ/pd;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.SearchPage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lׅ/jn1;

    .line 7
    .line 8
    iget-object v0, p1, Lׅ/jn1;->m:[Lׅ/ai1;

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/jn1;->m:[Lׅ/ai1;

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/jn1;->l:[[Ljava/lang/String;

    .line 13
    .line 14
    iput-object p1, p0, Lׅ/jn1;->l:[[Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p0}, Lׅ/jn1;->W0()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lׅ/jn1;->T0()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/y12;

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 7
    .line 8
    iget-object v1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 9
    .line 10
    iget-object v2, p0, Lׅ/jn1;->m:[Lׅ/ai1;

    .line 11
    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lׅ/jn1;->l:[[Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v4, 0x0

    .line 22
    invoke-direct/range {v0 .. v5}, Lׅ/in1;-><init>(Landroid/net/Uri;[Lׅ/ai1;[[Ljava/lang/String;Z[I)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public final Р(Lׅ/yq;Lׅ/e10;)Lׅ/r8;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lׅ/nc;

    .line 8
    .line 9
    iget-object v2, p1, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 10
    .line 11
    invoke-direct {v1, v2, v0}, Lׅ/nc;-><init>(Lcom/maxmpz/audioplayer/rest/RestProvider;Lׅ/df1;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p1, Lׅ/yq;->А:Lׅ/e10;

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/e10;->В()Lׅ/d10;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, v1, Lׅ/ez0;->X:Lׅ/a10;

    .line 21
    .line 22
    new-instance p1, Lׅ/r8;

    .line 23
    .line 24
    const/4 v0, 0x3

    .line 25
    invoke-direct {p1, v0, p0}, Lׅ/r8;-><init>(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p1}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p2, Lׅ/e10;->В:Lׅ/gd;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 34
    .line 35
    .line 36
    return-object p1
.end method

.method public final С()I
    .locals 1

    .line 1
    const v0, 0x7f04007c

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final у()V
    .locals 0

    .line 1
    invoke-super {p0}, Lׅ/pd;->у()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lׅ/jn1;->W0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
