.class public interface abstract LJ4/q2$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/q2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation


# virtual methods
.method public a(LJ4/q2;LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/o;
    .locals 0

    .line 1
    const/4 p0, -0x6

    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    move-result-object p0

    return-object p0
.end method

.method public a(LJ4/q2;LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 0

    .line 2
    invoke-interface {p0, p1, p2, p3, p4}, LJ4/q2$b;->a(LJ4/q2;LJ4/q2$e;LJ4/r4;Landroid/os/Bundle;)LZf/o;

    move-result-object p0

    return-object p0
.end method

.method public b(LJ4/q2;LJ4/q2$e;)LZf/o$a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 2
    new-instance p1, LZf/o$a;

    .line 3
    invoke-direct {p1}, LZf/b;-><init>()V

    .line 4
    invoke-virtual {p1, p0}, LZf/b;->m(Ljava/lang/Throwable;)Z

    return-object p1
.end method

.method public b(LJ4/q2;LJ4/q2$e;)LZf/q;
    .locals 0

    .line 5
    invoke-interface {p0, p1, p2}, LJ4/q2$b;->b(LJ4/q2;LJ4/q2$e;)LZf/o$a;

    move-result-object p0

    return-object p0
.end method

.method public c(LJ4/q2;LJ4/q2$e;LUf/l0;)LZf/q;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p3, p0}, LUf/E;->B(I)LUf/E$b;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    :cond_0
    invoke-virtual {p0}, LUf/a;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, LUf/a;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lz3/w;

    .line 17
    .line 18
    iget-object p1, p1, Lz3/w;->b:Lz3/w$g;

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 23
    .line 24
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance p1, LZf/o$a;

    .line 28
    .line 29
    invoke-direct {p1}, LZf/b;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p0}, LZf/b;->m(Ljava/lang/Throwable;)Z

    .line 33
    .line 34
    .line 35
    return-object p1

    .line 36
    :cond_1
    invoke-static {p3}, LZf/m;->j1(Ljava/lang/Object;)LZf/o;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public d(LJ4/q2;LJ4/q2$e;Ljava/lang/String;Lz3/G;)LZf/o;
    .locals 0

    .line 1
    const/4 p0, -0x6

    .line 2
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public e(LJ4/q2;LJ4/q2$e;Lz3/G;)LZf/o;
    .locals 0

    .line 1
    const/4 p0, -0x6

    .line 2
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public f(LJ4/q2;LJ4/q2$e;)LJ4/q2$c;
    .locals 1

    .line 1
    sget-object p0, LJ4/q2$c;->g:Lz3/F$a;

    .line 2
    .line 3
    instance-of p1, p1, LJ4/A1$b;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    sget-object p1, LJ4/q2$c;->f:LJ4/s4;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object p1, LJ4/q2$c;->e:LJ4/s4;

    .line 11
    .line 12
    :goto_0
    new-instance p2, LJ4/q2$c;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-direct {p2, p1, p0, v0, v0}, LJ4/q2$c;-><init>(LJ4/s4;Lz3/F$a;LUf/E;LUf/E;)V

    .line 16
    .line 17
    .line 18
    return-object p2
.end method

.method public h(LJ4/q2;LJ4/q2$e;LUf/l0;IJ)LZf/q;
    .locals 0

    .line 1
    invoke-interface {p0, p1, p2, p3}, LJ4/q2$b;->c(LJ4/q2;LJ4/q2$e;LUf/l0;)LZf/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p1, LJ4/r2;

    .line 6
    .line 7
    invoke-direct {p1, p4, p5, p6}, LJ4/r2;-><init>(IJ)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, p1}, LC3/d0;->d0(LZf/q;LZf/g;)LZf/v;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public i(LJ4/q2;LJ4/q2$e;Landroid/content/Intent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public j(LJ4/q2;LJ4/q2$e;)V
    .locals 0

    .line 1
    return-void
.end method

.method public k(LJ4/q2;LJ4/q2$e;Lz3/F$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public p(LJ4/q2;LJ4/q2$e;)V
    .locals 0

    .line 1
    return-void
.end method
