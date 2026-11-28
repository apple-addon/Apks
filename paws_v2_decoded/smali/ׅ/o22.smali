.class public abstract Lׅ/o22;
.super Lׅ/t22;
.source "_"

# interfaces
.implements Lׅ/qt0;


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

.method public bridge synthetic P(Ljava/lang/Object;)Lׅ/md;
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/o22;->S0(Lׅ/nk0;)Lׅ/n22;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public S0(Lׅ/nk0;)Lׅ/n22;
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lׅ/t22;->S0(Lׅ/nk0;)Lׅ/n22;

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
    iget-object v1, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 10
    .line 11
    invoke-virtual {v1}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v0, v1}, Lׅ/rg1;->q(Lׅ/rg1;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p1, Lׅ/md;->O:Lׅ/ld;

    .line 22
    .line 23
    check-cast v0, Lׅ/tc;

    .line 24
    .line 25
    const v1, 0x7f04006c

    .line 26
    .line 27
    .line 28
    iput v1, v0, Lׅ/ld;->А:I

    .line 29
    .line 30
    :cond_0
    return-object p1
.end method

.method public final U0()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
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
