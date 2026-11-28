.class public final Lׅ/uu2;
.super Lׅ/nq2;
.source "_"


# virtual methods
.method public final x(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    sget-object p1, Lׅ/nq2;->K:Lׅ/yz1;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    sget-object v1, Lׅ/nq2;->H:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-virtual {p1, p0, v0, v1}, Lׅ/yz1;->C(Lׅ/nq2;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-static {p0}, Lׅ/nq2;->А(Lׅ/nq2;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method
