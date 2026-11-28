.class public final LO0/h;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;
    .locals 1

    .line 1
    new-instance v0, LO0/g;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LO0/g;-><init>(Lp1/G0$a;Loi/q;)V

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

.method public static final b(LO0/i;Lz0/n;)LO0/i;
    .locals 2

    .line 1
    sget-object v0, LO0/h$a;->a:LO0/h$a;

    .line 2
    .line 3
    invoke-interface {p0, v0}, LO0/i;->l(Loi/l;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const v0, 0x48ae8da7

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, v0}, Lz0/n;->z(I)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 17
    .line 18
    new-instance v1, LO0/h$b;

    .line 19
    .line 20
    invoke-direct {v1, p1}, LO0/h$b;-><init>(Lz0/n;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0, v0, v1}, LO0/i;->b(Ljava/lang/Object;Loi/p;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, LO0/i;

    .line 28
    .line 29
    invoke-interface {p1}, Lz0/n;->N()V

    .line 30
    .line 31
    .line 32
    return-object p0
.end method

.method public static final c(LO0/i;Lz0/n;)LO0/i;
    .locals 1

    .line 1
    const v0, 0x1a365f2c

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, p1}, LO0/h;->b(LO0/i;Lz0/n;)LO0/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p1}, Lz0/n;->J()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
