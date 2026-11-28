.class public final Lׅ/vd1;
.super Lׅ/c1;
.source "_"


# virtual methods
.method public final y(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    sget-object v0, Lׅ/c1;->K:Lׅ/vs;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p0, v1, p1}, Lׅ/vs;->X(Lׅ/c1;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Lׅ/c1;->A(Lׅ/c1;)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method
