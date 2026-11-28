.class public final Lo1/G;
.super Lo1/a;
.source "MusicApp"


# virtual methods
.method public final b(Lo1/d0;J)J
    .locals 1

    .line 1
    iget-object p0, p1, Lo1/d0;->q0:Lo1/p0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p0, p2, p3, v0}, Lo1/p0;->c(JZ)J

    .line 7
    .line 8
    .line 9
    move-result-wide p2

    .line 10
    :cond_0
    iget-wide p0, p1, Lo1/d0;->e0:J

    .line 11
    .line 12
    invoke-static {p2, p3, p0, p1}, LE1/M;->o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public final c(Lo1/d0;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo1/d0;",
            ")",
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lo1/d0;->w0()Lm1/b0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Lm1/b0;->j()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final d(Lo1/d0;Lm1/a;)I
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Lo1/L;->h(Lm1/a;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
