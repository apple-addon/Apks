.class public final LZ/g;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lw0/k2;ZLQ/k;ZLw1/l;Loi/l;)LO0/i;
    .locals 7

    .line 1
    new-instance v0, LZ/e;

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    move v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    invoke-direct/range {v0 .. v6}, LZ/e;-><init>(ZLQ/k;ZZLw1/l;Loi/l;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static b(LO0/i;ZLw1/l;LK/H;)LO0/i;
    .locals 7

    .line 1
    new-instance v0, LZ/e;

    .line 2
    .line 3
    const/4 v3, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v4, 0x1

    .line 6
    move v1, p1

    .line 7
    move-object v5, p2

    .line 8
    move-object v6, p3

    .line 9
    invoke-direct/range {v0 .. v6}, LZ/e;-><init>(ZLQ/k;ZZLw1/l;Loi/l;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final c(Loi/a;Lw0/D3;Lw1/l;Ly1/a;Z)LO0/i;
    .locals 7

    .line 1
    const/4 v2, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    new-instance v0, LZ/j;

    .line 5
    .line 6
    move-object v6, p0

    .line 7
    move-object v3, p1

    .line 8
    move-object v5, p2

    .line 9
    move-object v1, p3

    .line 10
    move v4, p4

    .line 11
    invoke-direct/range {v0 .. v6}, LZ/j;-><init>(Ly1/a;LQ/k;LK/I0;ZLw1/l;Loi/a;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    move-object v6, p0

    .line 16
    move-object v3, p1

    .line 17
    move-object v5, p2

    .line 18
    move-object v1, p3

    .line 19
    move v4, p4

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    new-instance v0, LZ/j;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-direct/range {v0 .. v6}, LZ/j;-><init>(Ly1/a;LQ/k;LK/I0;ZLw1/l;Loi/a;)V

    .line 26
    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 30
    .line 31
    move-object v2, v6

    .line 32
    move v6, v4

    .line 33
    move-object v4, v5

    .line 34
    move-object v5, v1

    .line 35
    new-instance v1, LZ/f;

    .line 36
    .line 37
    invoke-direct/range {v1 .. v6}, LZ/f;-><init>(Loi/a;Lw0/D3;Lw1/l;Ly1/a;Z)V

    .line 38
    .line 39
    .line 40
    sget-object p1, Lp1/G0;->a:Lp1/G0$a;

    .line 41
    .line 42
    invoke-static {p0, p1, v1}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method
