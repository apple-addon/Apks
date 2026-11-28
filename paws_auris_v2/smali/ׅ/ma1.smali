.class public final Lׅ/ma1;
.super Lׅ/s22;
.source "_"

# interfaces
.implements Lׅ/x11;
.implements Lׅ/u11;


# instance fields
.field public n:Z


# virtual methods
.method public final X()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ma1;->n:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    return v0
.end method

.method public final Z()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/sd;->Z()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lׅ/ma1;->n:Z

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
    new-instance v0, Lׅ/ma1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lׅ/t22;-><init>(Lׅ/t22;IZ)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lׅ/ma1;->n:Z

    .line 7
    .line 8
    iput-boolean p1, v0, Lׅ/ma1;->n:Z

    .line 9
    .line 10
    return-object v0
.end method

.method public final s0(Lׅ/m22;Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/t22;->s0(Lׅ/m22;Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p1, Lׅ/m22;->Y:Lׅ/rg1;

    .line 7
    .line 8
    iget-object p2, p0, Lׅ/sd;->H:Lׅ/ii1;

    .line 9
    .line 10
    iget-object p2, p2, Lׅ/ii1;->В:Lׅ/rg1;

    .line 11
    .line 12
    invoke-interface {p1, p2}, Lׅ/rg1;->q(Lׅ/rg1;)Z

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
    iput-boolean p1, p0, Lׅ/ma1;->n:Z

    .line 22
    .line 23
    return-void
.end method
