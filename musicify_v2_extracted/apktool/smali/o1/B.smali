.class public interface abstract Lo1/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo1/j;


# virtual methods
.method public h(Lo1/L;Lm1/u;I)I
    .locals 4

    .line 1
    new-instance v0, Lm1/l;

    .line 2
    .line 3
    sget-object v1, Lo1/i0;->Min:Lo1/i0;

    .line 4
    .line 5
    sget-object v2, Lo1/j0;->Width:Lo1/j0;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-direct {v0, p2, v1, v2, v3}, Lm1/l;-><init>(Lm1/u;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    const/4 v1, 0x7

    .line 13
    invoke-static {p2, p3, v1}, LO1/b;->b(III)J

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
    invoke-interface {p0, v1, v0, p2, p3}, Lo1/B;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method public k(Lo1/L;Lm1/u;I)I
    .locals 4

    .line 1
    new-instance v0, Lm1/l;

    .line 2
    .line 3
    sget-object v1, Lo1/i0;->Min:Lo1/i0;

    .line 4
    .line 5
    sget-object v2, Lo1/j0;->Height:Lo1/j0;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-direct {v0, p2, v1, v2, v3}, Lm1/l;-><init>(Lm1/u;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    const/16 v1, 0xd

    .line 13
    .line 14
    invoke-static {p3, p2, v1}, LO1/b;->b(III)J

    .line 15
    .line 16
    .line 17
    move-result-wide p2

    .line 18
    new-instance v1, Lm1/z;

    .line 19
    .line 20
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0, v1, v0, p2, p3}, Lo1/B;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0
.end method

.method public n(Lo1/L;Lm1/u;I)I
    .locals 4

    .line 1
    new-instance v0, Lm1/l;

    .line 2
    .line 3
    sget-object v1, Lo1/i0;->Max:Lo1/i0;

    .line 4
    .line 5
    sget-object v2, Lo1/j0;->Height:Lo1/j0;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-direct {v0, p2, v1, v2, v3}, Lm1/l;-><init>(Lm1/u;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    const/16 v1, 0xd

    .line 13
    .line 14
    invoke-static {p3, p2, v1}, LO1/b;->b(III)J

    .line 15
    .line 16
    .line 17
    move-result-wide p2

    .line 18
    new-instance v1, Lm1/z;

    .line 19
    .line 20
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-direct {v1, p1, v2}, Lm1/z;-><init>(Lm1/v;LO1/n;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0, v1, v0, p2, p3}, Lo1/B;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0
.end method

.method public abstract o(Lm1/d0;Lm1/Z;J)Lm1/b0;
.end method

.method public s(Lo1/L;Lm1/u;I)I
    .locals 4

    .line 1
    new-instance v0, Lm1/l;

    .line 2
    .line 3
    sget-object v1, Lo1/i0;->Max:Lo1/i0;

    .line 4
    .line 5
    sget-object v2, Lo1/j0;->Width:Lo1/j0;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-direct {v0, p2, v1, v2, v3}, Lm1/l;-><init>(Lm1/u;Ljava/lang/Enum;Ljava/lang/Enum;I)V

    .line 9
    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    const/4 v1, 0x7

    .line 13
    invoke-static {p2, p3, v1}, LO1/b;->b(III)J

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
    invoke-interface {p0, v1, v0, p2, p3}, Lo1/B;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method
