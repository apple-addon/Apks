.class public final Lׅ/tv0;
.super Lׅ/b32;
.source "_"

# interfaces
.implements Lׅ/y21;
.implements Lׅ/v21;
.implements Lׅ/f31;
.implements Lׅ/b31;


# instance fields
.field public n:Z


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
    invoke-virtual {p0, p1, p2}, Lׅ/tv0;->L0(Lׅ/hl0;Lׅ/tc;)V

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
    sget-object v5, Lׅ/rx1;->x:[I

    .line 14
    .line 15
    const/4 v6, 0x1

    .line 16
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 19
    .line 20
    invoke-direct/range {v0 .. v6}, Lׅ/e60;-><init>(Landroid/content/Context;Lׅ/e72;Lׅ/tj1;Lׅ/j;[II)V

    .line 21
    .line 22
    .line 23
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
    sget-object v5, Lׅ/rx1;->x:[I

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 15
    .line 16
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 17
    .line 18
    invoke-direct/range {v0 .. v6}, Lׅ/e60;-><init>(Landroid/content/Context;Lׅ/e72;Lׅ/tj1;Lׅ/j;[II)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final X()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/tv0;->n:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public final a0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/sd;->a0()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/tv0;->n:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lׅ/sd;->y:Z

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/tv0;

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

.method public final t0(Lׅ/z22;Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/g32;->t0(Lׅ/z22;Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p1, Lׅ/z22;->W:Lׅ/ci1;

    .line 7
    .line 8
    iget-object p2, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 9
    .line 10
    iget-object p2, p2, Lׅ/tj1;->В:Lׅ/ci1;

    .line 11
    .line 12
    invoke-interface {p1, p2}, Lׅ/ci1;->q(Lׅ/ci1;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    iput-boolean p1, p0, Lׅ/tv0;->n:Z

    .line 22
    .line 23
    return-void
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
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/mg1;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/mg1;->getMostPlayed()Lׅ/oi1;

    .line 8
    .line 9
    .line 10
    move-result-object v8

    .line 11
    new-instance v0, Lׅ/qd;

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 14
    .line 15
    iget-object v2, v2, Lׅ/tj1;->B:Landroid/net/Uri;

    .line 16
    .line 17
    const/4 v6, -0x1

    .line 18
    const/4 v7, -0x1

    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v5, 0x0

    .line 21
    move v4, p1

    .line 22
    invoke-direct/range {v0 .. v7}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x6

    .line 26
    iput p1, v0, Lׅ/qd;->о:I

    .line 27
    .line 28
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    const-string v2, "folder_files._id"

    .line 32
    .line 33
    aput-object v2, v1, p1

    .line 34
    .line 35
    const/4 p1, 0x5

    .line 36
    const-string v2, "folder_files.played_times"

    .line 37
    .line 38
    aput-object v2, v1, p1

    .line 39
    .line 40
    return-object v0
.end method
