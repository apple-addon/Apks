.class public final Lׅ/ib2;
.super Lׅ/ic;
.source "_"


# virtual methods
.method public final C0([Ljava/lang/String;)I
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public final p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/ib2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/pd;-><init>(Lׅ/pd;IZ)V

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
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lׅ/ic;->S0(I)[Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v2

    .line 6
    new-instance v1, Lׅ/hc;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 9
    .line 10
    iget-object v3, v0, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, -0x1

    .line 14
    const/4 v4, 0x1

    .line 15
    move v5, p1

    .line 16
    invoke-direct/range {v1 .. v7}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method
