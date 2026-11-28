.class public Lׅ/s22;
.super Lׅ/o22;
.source "_"

# interfaces
.implements Lׅ/a21;
.implements Lׅ/e21;
.implements Lׅ/w11;


# virtual methods
.method public p(IZ)Lׅ/sd;
    .locals 1

    .line 1
    new-instance v0, Lׅ/s22;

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
    new-instance v0, Lׅ/qd;

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 8
    .line 9
    iget-object v2, v2, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/sd;->B:Lׅ/g21;

    .line 12
    .line 13
    invoke-interface {v3}, Lׅ/g21;->C0()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    invoke-virtual {p0, v1}, Lׅ/t22;->C0([Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v6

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
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, v0, Lׅ/kl0;->P:Z

    .line 29
    .line 30
    iget-object p1, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 31
    .line 32
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 33
    .line 34
    instance-of v2, p1, Lׅ/qg1;

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    const/4 v2, 0x6

    .line 39
    iput v2, v0, Lׅ/qd;->о:I

    .line 40
    .line 41
    invoke-interface {p1}, Lׅ/rg1;->x0()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    aput-object p1, v1, v2

    .line 46
    .line 47
    :cond_0
    return-object v0
.end method
