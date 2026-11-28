.class public final Lׅ/fh;
.super Lׅ/o22;
.source "_"

# interfaces
.implements Lׅ/x11;
.implements Lׅ/a21;


# virtual methods
.method public final bridge synthetic I(Ljava/lang/Object;Lׅ/ld;)V
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    check-cast p2, Lׅ/tc;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lׅ/fh;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final L0(Lׅ/nk0;Lׅ/tc;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/t22;->L0(Lׅ/nk0;Lׅ/tc;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f04006d

    .line 5
    .line 6
    .line 7
    iput p1, p2, Lׅ/ld;->А:I

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    iput-boolean p1, p2, Lׅ/tc;->Н:Z

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-boolean p1, p2, Lׅ/tc;->Р:Z

    .line 14
    .line 15
    return-void
.end method

.method public final bridge synthetic P(Ljava/lang/Object;)Lׅ/md;
    .locals 0

    .line 1
    check-cast p1, Lׅ/nk0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/fh;->S0(Lׅ/nk0;)Lׅ/n22;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final S0(Lׅ/nk0;)Lׅ/n22;
    .locals 6

    .line 1
    new-instance v0, Lׅ/n22;

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 4
    .line 5
    invoke-interface {p1}, Lׅ/g21;->getViewCache()Lׅ/u62;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-interface {p1, v1}, Lׅ/g21;->G0(Z)[I

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    iget-object v1, p0, Lׅ/sd;->A:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v4, p0, Lׅ/sd;->X:Lׅ/j;

    .line 19
    .line 20
    invoke-direct/range {v0 .. v5}, Lׅ/n22;-><init>(Landroid/content/Context;Lׅ/u62;Lׅ/ii1;Lׅ/j;[I)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public final V0()I
    .locals 2

    .line 1
    sget-object v0, Lׅ/p20;->a0:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    :cond_0
    return v0
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/fh;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/t22;-><init>(Lׅ/t22;IZ)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final r()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final Н(I)Lׅ/kl0;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lׅ/t22;->T0()[Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    iget-object v0, p0, Lׅ/sd;->K:Lׅ/bf1;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/bf1;->getBookmarks()Lׅ/td1;

    .line 8
    .line 9
    .line 10
    move-result-object v8

    .line 11
    new-instance v0, Lׅ/qd;

    .line 12
    .line 13
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 14
    .line 15
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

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
    const-string v2, "bookmarks.folder_file_id"

    .line 32
    .line 33
    aput-object v2, v1, p1

    .line 34
    .line 35
    return-object v0
.end method
