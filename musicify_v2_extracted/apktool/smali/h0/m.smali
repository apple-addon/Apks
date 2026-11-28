.class public final Lh0/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lh0/q;Lp0/i0;Lp0/j0;Lbb/a;)LO0/i;
    .locals 1

    .line 1
    new-instance v0, Lh0/l;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lh0/l;-><init>(Lh0/q;Lp0/i0;Lp0/j0;Lbb/a;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final b(LU0/d;Lm1/A;Lm1/A;)LU0/d;
    .locals 2

    .line 1
    invoke-interface {p1}, Lm1/A;->b()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-interface {p2}, Lm1/A;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, LU0/d;->f()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {p1}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p2, p1, v0, v1}, Lm1/A;->q(Lm1/A;J)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {p0}, LU0/d;->e()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    invoke-static {p1, p2, v0, v1}, LL0/a;->e(JJ)LU0/d;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :cond_1
    :goto_0
    sget-object p0, LU0/d;->e:LU0/d;

    .line 36
    .line 37
    return-object p0
.end method
