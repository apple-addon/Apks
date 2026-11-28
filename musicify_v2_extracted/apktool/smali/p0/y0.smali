.class public final Lp0/y0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lp0/p0;Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lp0/p0;->d:Lb0/U0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lb0/U0;->c()Lm1/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {v0}, Lp0/Y;->b(Lm1/A;)LU0/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, p1}, Lp0/p0;->l(Z)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    invoke-static {p0, p1, v0}, Lp0/Y;->a(JLU0/d;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method
