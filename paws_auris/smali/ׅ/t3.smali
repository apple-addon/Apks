.class public final Lׅ/t3;
.super Lׅ/v3;
.source "_"


# virtual methods
.method public final F0(Lׅ/hl0;)I
    .locals 2

    .line 1
    iget-boolean v0, p1, Lׅ/hl0;->u:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/tj1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/tj1;->В:Lׅ/ci1;

    .line 8
    .line 9
    instance-of v1, v0, Lׅ/xh1;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const-string v1, "null cannot be cast to non-null type com.auris.audioplayer.rest.library.RestLibraryEntity.RestLibraryZoomableHeaderCompact"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast v0, Lׅ/xh1;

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
    iget p1, p1, Lׅ/hl0;->z:I

    .line 29
    .line 30
    return p1

    .line 31
    :cond_0
    iget p1, p1, Lׅ/hl0;->q:I

    .line 32
    .line 33
    return p1
.end method

.method public final G0(Lׅ/hl0;)I
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    return p1
.end method

.method public final c()I
    .locals 1

    .line 1
    const v0, 0x7f04007c

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final e()I
    .locals 1

    .line 1
    const v0, 0x7f0d0143

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/t3;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/pd;-><init>(Lׅ/pd;IZ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
