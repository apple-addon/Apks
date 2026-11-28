.class public abstract LS/t0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;


# virtual methods
.method public h(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lm1/u;->v(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public k(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lm1/u;->o(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public n(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lm1/u;->f(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 2

    .line 1
    invoke-virtual {p0, p2, p3, p4}, LS/t0;->r2(Lm1/Z;J)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, LS/t0;->s2()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {p3, p4, v0, v1}, LO1/b;->e(JJ)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    :cond_0
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget p2, p0, Lm1/y0;->a:I

    .line 20
    .line 21
    iget p3, p0, Lm1/y0;->b:I

    .line 22
    .line 23
    new-instance p4, LS/s0;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p4, v0, p0}, LS/s0;-><init>(ILm1/y0;)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lbi/y;->a:Lbi/y;

    .line 30
    .line 31
    invoke-interface {p1, p2, p3, p0, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public abstract r2(Lm1/Z;J)J
.end method

.method public s(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    invoke-interface {p2, p3}, Lm1/u;->x(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public abstract s2()Z
.end method
