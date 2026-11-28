.class public final synthetic LJ3/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/z1$a;
.implements LTf/e;
.implements LW0/i;
.implements Lp0/E;


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lw4/c;

    .line 2
    .line 3
    iget-wide p0, p1, Lw4/c;->b:J

    .line 4
    .line 5
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public c(Lp0/d0;)Lp0/D;
    .locals 4

    .line 1
    new-instance p0, Lp0/D;

    .line 2
    .line 3
    iget-object v0, p1, Lp0/d0;->c:Lp0/B;

    .line 4
    .line 5
    iget v1, v0, Lp0/B;->a:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lp0/B;->a(I)Lp0/D$a;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget v2, v0, Lp0/B;->b:I

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Lp0/B;->a(I)Lp0/D$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1}, Lp0/d0;->a()Lp0/n;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget-object v3, Lp0/n;->CROSSED:Lp0/n;

    .line 22
    .line 23
    if-ne v2, v3, :cond_0

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x0

    .line 28
    :goto_0
    invoke-direct {p0, v1, v0, v2}, Lp0/D;-><init>(Lp0/D$a;Lp0/D$a;Z)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0, p1}, Lp0/H;->e(Lp0/D;Lp0/d0;)Lp0/D;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public f(LJ4/e1;)V
    .locals 1

    .line 1
    new-instance p0, LF9/b;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-direct {p0, v0}, LF9/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p1, LJ4/e1;->i:LC3/w;

    .line 8
    .line 9
    const/16 v0, 0x1a

    .line 10
    .line 11
    invoke-virtual {p1, v0, p0}, LC3/w;->f(ILC3/w$a;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public h(D)D
    .locals 0

    .line 1
    return-wide p1
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
