.class public final Lׅ/r22;
.super Lׅ/t22;
.source "_"

# interfaces
.implements Lׅ/b21;
.implements Lׅ/a21;
.implements Lׅ/e21;


# virtual methods
.method public final O0(Lׅ/nk0;Lׅ/kl0;IIZ)V
    .locals 6

    .line 1
    move-object v2, p2

    .line 2
    check-cast v2, Lׅ/qd;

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
    const p1, 0x7f0d027d

    .line 13
    .line 14
    .line 15
    iput p1, v0, Lׅ/pd;->h:I

    .line 16
    .line 17
    return-void
.end method

.method public final U0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/ii1;->В:Lׅ/rg1;

    .line 4
    .line 5
    instance-of v0, v0, Lׅ/vf1;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    return v0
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

.method public final c0(Lׅ/kl0;)Z
    .locals 7

    .line 1
    check-cast p1, Lׅ/qd;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    const/4 v2, 0x4

    .line 9
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, Lׅ/pd;->H0()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    :cond_1
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 26
    .line 27
    iget-object v3, v3, Lׅ/ii1;->В:Lׅ/rg1;

    .line 28
    .line 29
    invoke-interface {v3}, Lׅ/ae1;->E0()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    iget-object v4, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {v4, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    iput-object v3, p1, Lׅ/qd;->C:Ljava/lang/String;

    .line 40
    .line 41
    const/4 v3, 0x3

    .line 42
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    new-array v5, v1, [Ljava/lang/Object;

    .line 55
    .line 56
    const/4 v6, 0x0

    .line 57
    aput-object v4, v5, v6

    .line 58
    .line 59
    const v4, 0x7f130021

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, v4, v0, v5}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p1, Lׅ/qd;->С:Ljava/lang/String;

    .line 67
    .line 68
    iget-object p1, p0, Lׅ/sd;->P:Lׅ/md;

    .line 69
    .line 70
    check-cast p1, Lׅ/n22;

    .line 71
    .line 72
    iget-object p1, p1, Lׅ/md;->O:Lׅ/ld;

    .line 73
    .line 74
    check-cast p1, Lׅ/tc;

    .line 75
    .line 76
    iput-object v2, p1, Lׅ/ld;->x:Ljava/lang/String;

    .line 77
    .line 78
    :cond_2
    return v1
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

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/r22;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/t22;-><init>(Lׅ/t22;IZ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lׅ/t22;->T0()[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-virtual {p0, v1}, Lׅ/t22;->C0([Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v6

    .line 9
    new-instance v0, Lׅ/qd;

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 12
    .line 13
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 14
    .line 15
    iget-object v3, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 16
    .line 17
    invoke-interface {v3}, Lׅ/g21;->C0()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const/4 v7, -0x1

    .line 22
    const/4 v3, 0x1

    .line 23
    move v4, p1

    .line 24
    invoke-direct/range {v0 .. v7}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lׅ/t22;->k:Lׅ/qf1;

    .line 28
    .line 29
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 33
    .line 34
    iget-object v2, v1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 35
    .line 36
    iget-object v1, v1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 37
    .line 38
    invoke-interface {v2, v1}, Lׅ/ae1;->w0(Landroid/net/Uri;)Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, v0, Lׅ/kl0;->К:Landroid/net/Uri;

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    invoke-static {p1, v1}, Lׅ/pd;->y0(Lׅ/rg1;I)[Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iput-object v1, v0, Lׅ/kl0;->K:[Ljava/lang/String;

    .line 50
    .line 51
    const/4 v2, 0x4

    .line 52
    invoke-interface {p1}, Lׅ/rg1;->e()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    aput-object p1, v1, v2

    .line 57
    .line 58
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
    const v0, 0x7f040068

    .line 10
    .line 11
    .line 12
    return v0
.end method
