.class public final LE1/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LE1/j;


# virtual methods
.method public final a(LE1/m;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LE1/m;->d()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, -0x1

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    iget p0, p1, LE1/m;->b:I

    .line 9
    .line 10
    invoke-virtual {p1, p0, p0}, LE1/m;->h(II)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget p0, p1, LE1/m;->b:I

    .line 14
    .line 15
    iget-object v0, p1, LE1/m;->a:LE1/C;

    .line 16
    .line 17
    invoke-virtual {v0}, LE1/C;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p0, p0}, LE1/m;->h(II)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of p0, p1, LE1/v;

    .line 6
    .line 7
    if-nez p0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, LE1/v;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    return v0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "MoveCursorCommand(amount=0)"

    .line 2
    .line 3
    return-object p0
.end method
