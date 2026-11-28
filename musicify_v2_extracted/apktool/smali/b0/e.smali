.class public final synthetic Lb0/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const p0, -0x7ec5e7f9

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lp0/B0;->a:Lz0/T;

    .line 17
    .line 18
    invoke-interface {p2, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lp0/A0;

    .line 23
    .line 24
    iget-wide v0, p0, Lp0/A0;->a:J

    .line 25
    .line 26
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    invoke-interface {p2, v0, v1}, Lz0/n;->f(J)Z

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-nez p3, :cond_0

    .line 37
    .line 38
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 39
    .line 40
    if-ne v2, p3, :cond_1

    .line 41
    .line 42
    :cond_0
    new-instance v2, Lb0/f;

    .line 43
    .line 44
    invoke-direct {v2, v0, v1}, Lb0/f;-><init>(J)V

    .line 45
    .line 46
    .line 47
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    check-cast v2, Loi/l;

    .line 51
    .line 52
    invoke-static {p0, v2}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-interface {p1, p0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-interface {p2}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    return-object p0
.end method
