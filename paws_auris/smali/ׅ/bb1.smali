.class public final Lׅ/bb1;
.super Lׅ/b32;
.source "_"

# interfaces
.implements Lׅ/y21;
.implements Lׅ/f31;
.implements Lׅ/b31;


# virtual methods
.method public final bridge synthetic J(Ljava/lang/Object;Lׅ/ld;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/hl0;

    .line 2
    .line 3
    check-cast p2, Lׅ/tc;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/bb1;->L0(Lׅ/hl0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final L0(Lׅ/hl0;Lׅ/tc;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/g32;->L0(Lׅ/hl0;Lׅ/tc;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p2, Lׅ/tc;->Н:Z

    .line 6
    .line 7
    return-void
.end method

.method public final P(Ljava/lang/Object;)Lׅ/md;
    .locals 7

    .line 1
    check-cast p1, Lׅ/hl0;

    .line 2
    .line 3
    new-instance v0, Lׅ/e60;

    .line 4
    .line 5
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 6
    .line 7
    invoke-interface {p1}, Lׅ/h31;->getViewCache()Lׅ/e72;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-interface {p1, v1}, Lׅ/h31;->F0(Z)[I

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    const/4 v6, 0x2

    .line 19
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 20
    .line 21
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 22
    .line 23
    invoke-direct/range {v0 .. v6}, Lׅ/e60;-><init>(Landroid/content/Context;Lׅ/e72;Lׅ/tj1;Lׅ/j;[II)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final S0(Lׅ/hl0;)Lׅ/a32;
    .locals 7

    .line 1
    new-instance v0, Lׅ/e60;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/h31;

    .line 4
    .line 5
    invoke-interface {p1}, Lׅ/h31;->getViewCache()Lׅ/e72;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-interface {p1, v1}, Lׅ/h31;->F0(Z)[I

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    const/4 v6, 0x2

    .line 17
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 18
    .line 19
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 20
    .line 21
    invoke-direct/range {v0 .. v6}, Lׅ/e60;-><init>(Landroid/content/Context;Lׅ/e72;Lׅ/tj1;Lׅ/j;[II)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/bb1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/g32;-><init>(Lׅ/g32;IZ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final s()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final Н(I)Lׅ/em0;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lׅ/g32;->T0()[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    new-instance v0, Lׅ/qd;

    .line 6
    .line 7
    iget-object v8, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 8
    .line 9
    iget-object v2, v8, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 10
    .line 11
    const/4 v6, -0x1

    .line 12
    const/4 v7, -0x1

    .line 13
    const/4 v3, 0x1

    .line 14
    const/4 v5, 0x0

    .line 15
    move v4, p1

    .line 16
    invoke-direct/range {v0 .. v7}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x6

    .line 20
    iput p1, v0, Lׅ/qd;->о:I

    .line 21
    .line 22
    iget-object v2, v8, Lׅ/tj1;->В:Lׅ/ci1;

    .line 23
    .line 24
    invoke-interface {v2}, Lׅ/ci1;->y0()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    aput-object v2, v1, p1

    .line 29
    .line 30
    return-object v0
.end method
