.class public final Lׅ/cw0;
.super Lׅ/sd;
.source "_"

# interfaces
.implements Lׅ/a21;


# instance fields
.field public b:Landroid/net/Uri;


# virtual methods
.method public final A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    check-cast v0, Lׅ/aw0;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/aw0;->a:Lׅ/ul0;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Lׅ/ul0;

    .line 10
    .line 11
    const/16 v2, 0xd

    .line 12
    .line 13
    invoke-direct {v1, v2, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, v0, Lׅ/aw0;->a:Lׅ/ul0;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 19
    .line 20
    invoke-static {v0, v1}, Lׅ/s21;->I(Lׅ/aj0;Lׅ/t51;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final D()I
    .locals 1

    .line 1
    const/high16 v0, -0x80000000

    .line 2
    .line 3
    return v0
.end method

.method public final E()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final H(Ljava/lang/Object;Lׅ/aj0;)Lׅ/aj0;
    .locals 0

    .line 1
    check-cast p1, Lׅ/bw0;

    .line 2
    .line 3
    check-cast p2, Lׅ/P;

    .line 4
    .line 5
    new-instance p1, Lׅ/ju0;

    .line 6
    .line 7
    const/4 p2, -0x1

    .line 8
    invoke-direct {p1, p2}, Lׅ/ju0;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x1

    .line 12
    iput-boolean p2, p1, Lׅ/P;->W:Z

    .line 13
    .line 14
    iput-boolean p2, p1, Lׅ/P;->Y:Z

    .line 15
    .line 16
    return-object p1
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 6

    .line 1
    check-cast p1, Lׅ/bw0;

    .line 2
    .line 3
    new-instance v0, Lׅ/aw0;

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
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 14
    .line 15
    invoke-interface {p1}, Lׅ/g21;->b()Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 20
    .line 21
    invoke-direct/range {v0 .. v5}, Lׅ/aw0;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;Lcom/maxmpz/widget/StateBus;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final Q()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final a0()V
    .locals 2

    .line 1
    invoke-super {p0}, Lׅ/sd;->a0()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lׅ/sd;->x:I

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 10
    .line 11
    check-cast v0, Lׅ/O;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-boolean v1, v0, Lׅ/kl0;->Х:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget v0, v0, Lׅ/kl0;->Р:I

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v0, v1}, Lׅ/cw0;->x0(IZ)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final c0(Lׅ/kl0;)Z
    .locals 0

    .line 1
    check-cast p1, Lׅ/O;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 4
    .line 5
    check-cast p1, Lׅ/P;

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/P;->v:[Lׅ/s51;

    .line 8
    .line 9
    invoke-static {p1}, Lׅ/mr;->N([Lׅ/s51;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method

.method public final e(I)Landroid/net/Uri;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lׅ/sd;->L()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/high16 v0, -0x80000000

    .line 10
    .line 11
    if-ne p1, v0, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 14
    .line 15
    check-cast p1, Lׅ/P;

    .line 16
    .line 17
    iget p1, p1, Lׅ/P;->r:I

    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lׅ/cw0;->b:Landroid/net/Uri;

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    invoke-virtual {p0, p1}, Lׅ/cw0;->w0(I)J

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    const-wide/16 v4, 0x0

    .line 29
    .line 30
    cmp-long v6, v2, v4

    .line 31
    .line 32
    if-nez v6, :cond_3

    .line 33
    .line 34
    :goto_0
    return-object v1

    .line 35
    :cond_3
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v2, ""

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Landroid/net/Uri$Builder;->fragment(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-string v2, "pos"

    .line 58
    .line 59
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v0, v2, p1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    iget-object p1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 72
    .line 73
    const v0, 0x7f0d0034

    .line 74
    .line 75
    .line 76
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    const/4 v5, 0x0

    .line 81
    const/4 v6, 0x1

    .line 82
    const v4, 0x7f0d00ca

    .line 83
    .line 84
    .line 85
    move-object v3, p0

    .line 86
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-object v1
.end method

.method public final i()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final j(I)I
    .locals 0

    .line 1
    const/high16 p1, -0x80000000

    .line 2
    .line 3
    return p1
.end method

.method public final l()Landroid/net/Uri;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final m0(JILׅ/sd;Z)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public final n0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final o0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final q(I)I
    .locals 0

    .line 1
    const/high16 p1, -0x80000000

    .line 2
    .line 3
    return p1
.end method

.method public final r()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final s0(Lׅ/m22;Z)V
    .locals 3

    .line 1
    iput-object p1, p0, Lׅ/sd;->C:Lׅ/m22;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p1, Lׅ/m22;->y:I

    .line 7
    .line 8
    iget v1, p0, Lׅ/sd;->x:I

    .line 9
    .line 10
    const/4 v2, -0x1

    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    .line 13
    :goto_0
    return-void

    .line 14
    :cond_1
    iget-object p1, p1, Lׅ/m22;->i:Landroid/net/Uri;

    .line 15
    .line 16
    iput-object p1, p0, Lׅ/cw0;->b:Landroid/net/Uri;

    .line 17
    .line 18
    iget-object p1, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 19
    .line 20
    check-cast p1, Lׅ/qd;

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    iput v0, p1, Lׅ/kl0;->Р:I

    .line 25
    .line 26
    :cond_2
    const/4 p1, 0x1

    .line 27
    if-eq v1, p1, :cond_4

    .line 28
    .line 29
    const/4 p1, 0x2

    .line 30
    if-ne v1, p1, :cond_3

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    invoke-virtual {p0, v0, p2}, Lׅ/cw0;->x0(IZ)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_4
    :goto_1
    iget-object p1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 38
    .line 39
    check-cast p1, Lׅ/P;

    .line 40
    .line 41
    iput v0, p1, Lׅ/P;->r:I

    .line 42
    .line 43
    return-void
.end method

.method public final t0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final u0(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final w0(I)J
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sd;->О:Lׅ/kl0;

    .line 2
    .line 3
    check-cast v0, Lׅ/qd;

    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-wide v1

    .line 10
    :cond_0
    invoke-virtual {v0}, Lׅ/kl0;->А()Landroid/database/Cursor;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    return-wide v1

    .line 17
    :cond_1
    if-ltz p1, :cond_4

    .line 18
    .line 19
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    if-lt p1, v3, :cond_2

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_2
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_3

    .line 31
    .line 32
    return-wide v1

    .line 33
    :cond_3
    const/4 p1, 0x0

    .line 34
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    return-wide v0

    .line 39
    :cond_4
    :goto_0
    return-wide v1
.end method

.method public final x0(IZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 2
    .line 3
    check-cast v0, Lׅ/P;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/aj0;->g()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/sd;->a()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    sget-object v0, Lׅ/p20;->F:Lׅ/mt1;

    .line 18
    .line 19
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 20
    .line 21
    iget-object v1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    if-eqz p2, :cond_0

    .line 26
    .line 27
    invoke-interface {v1}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-interface {v1}, Lׅ/g21;->Х()Lcom/maxmpz/widget/list/PowerList;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-virtual {p2, p1}, Lcom/maxmpz/widget/list/PowerList;->A(I)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    iput p1, v0, Lׅ/P;->r:I

    .line 44
    .line 45
    return-void
.end method

.method public final z()I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    return v0
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 3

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
    new-instance v1, Lׅ/O;

    .line 17
    .line 18
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 19
    .line 20
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 21
    .line 22
    invoke-direct {v1, v0, v2, p1}, Lׅ/O;-><init>([Ljava/lang/String;Landroid/net/Uri;I)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 26
    .line 27
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 28
    .line 29
    invoke-interface {p1}, Lׅ/rg1;->Р()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, v1, Lׅ/O;->c:I

    .line 34
    .line 35
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 36
    .line 37
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 38
    .line 39
    instance-of v2, p1, Lׅ/qg1;

    .line 40
    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    const/4 v2, 0x6

    .line 44
    iput v2, v1, Lׅ/qd;->о:I

    .line 45
    .line 46
    invoke-interface {p1}, Lׅ/rg1;->x0()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    aput-object p1, v0, v2

    .line 51
    .line 52
    :cond_0
    return-object v1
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

.method public final Х(Lׅ/en0;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->P:Lׅ/md;

    .line 2
    .line 3
    check-cast v0, Lׅ/aw0;

    .line 4
    .line 5
    iput-object p1, v0, Lׅ/aw0;->с:Lׅ/en0;

    .line 6
    .line 7
    return-void
.end method

.method public final р(Ljava/lang/Object;)Lׅ/x61;
    .locals 3

    .line 1
    check-cast p1, Lׅ/bw0;

    .line 2
    .line 3
    new-instance p1, Lׅ/ku0;

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 6
    .line 7
    invoke-interface {v0}, Lׅ/g21;->х()Lׅ/qo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lׅ/sd;->р:Lׅ/aj0;

    .line 12
    .line 13
    check-cast v1, Lׅ/v;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {p1, v0, v1, v2}, Lׅ/w;-><init>(Lׅ/qo;Lׅ/v;Z)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Lׅ/d0;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Lׅ/m0;-><init>(Lׅ/r61;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
