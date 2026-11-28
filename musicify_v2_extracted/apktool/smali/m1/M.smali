.class public interface abstract Lm1/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO0/i$b;


# virtual methods
.method public h(Lo1/L;Lm1/u;I)I
    .locals 3

    .line 1
    new-instance v0, Lm1/f0;

    .line 2
    .line 3
    sget-object v1, Lm1/h0;->Min:Lm1/h0;

    .line 4
    .line 5
    sget-object v2, Lm1/i0;->Width:Lm1/i0;

    .line 6
    .line 7
    invoke-direct {v0, p2, v1, v2}, Lm1/f0;-><init>(Lm1/u;Lm1/h0;Lm1/i0;)V

    .line 8
    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    const/4 v1, 0x7

    .line 12
    invoke-static {p2, p3, v1}, LO1/b;->b(III)J

    .line 13
    .line 14
    .line 15
    move-result-wide p2

    .line 16
    new-instance v1, Lm1/z;

    .line 17
    .line 18
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p0, v1, v0, p2, p3}, Lm1/M;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public k(Lo1/L;Lm1/u;I)I
    .locals 3

    .line 1
    new-instance v0, Lm1/f0;

    .line 2
    .line 3
    sget-object v1, Lm1/h0;->Min:Lm1/h0;

    .line 4
    .line 5
    sget-object v2, Lm1/i0;->Height:Lm1/i0;

    .line 6
    .line 7
    invoke-direct {v0, p2, v1, v2}, Lm1/f0;-><init>(Lm1/u;Lm1/h0;Lm1/i0;)V

    .line 8
    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    const/16 v1, 0xd

    .line 12
    .line 13
    invoke-static {p3, p2, v1}, LO1/b;->b(III)J

    .line 14
    .line 15
    .line 16
    move-result-wide p2

    .line 17
    new-instance v1, Lm1/z;

    .line 18
    .line 19
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0, v1, v0, p2, p3}, Lm1/M;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method public n(Lo1/L;Lm1/u;I)I
    .locals 3

    .line 1
    new-instance v0, Lm1/f0;

    .line 2
    .line 3
    sget-object v1, Lm1/h0;->Max:Lm1/h0;

    .line 4
    .line 5
    sget-object v2, Lm1/i0;->Height:Lm1/i0;

    .line 6
    .line 7
    invoke-direct {v0, p2, v1, v2}, Lm1/f0;-><init>(Lm1/u;Lm1/h0;Lm1/i0;)V

    .line 8
    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    const/16 v1, 0xd

    .line 12
    .line 13
    invoke-static {p3, p2, v1}, LO1/b;->b(III)J

    .line 14
    .line 15
    .line 16
    move-result-wide p2

    .line 17
    new-instance v1, Lm1/z;

    .line 18
    .line 19
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p0, v1, v0, p2, p3}, Lm1/M;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method public abstract o(Lm1/d0;Lm1/Z;J)Lm1/b0;
.end method

.method public s(Lo1/L;Lm1/u;I)I
    .locals 3

    .line 1
    new-instance v0, Lm1/f0;

    .line 2
    .line 3
    sget-object v1, Lm1/h0;->Max:Lm1/h0;

    .line 4
    .line 5
    sget-object v2, Lm1/i0;->Width:Lm1/i0;

    .line 6
    .line 7
    invoke-direct {v0, p2, v1, v2}, Lm1/f0;-><init>(Lm1/u;Lm1/h0;Lm1/i0;)V

    .line 8
    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    const/4 v1, 0x7

    .line 12
    invoke-static {p2, p3, v1}, LO1/b;->b(III)J

    .line 13
    .line 14
    .line 15
    move-result-wide p2

    .line 16
    new-instance v1, Lm1/z;

    .line 17
    .line 18
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p0, v1, v0, p2, p3}, Lm1/M;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method
