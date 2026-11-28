.class public final LZ/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ZLQ/k;Lw0/D3;ZLw1/l;Loi/a;)LO0/i;
    .locals 9

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    new-instance v0, LZ/a;

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    move v1, p1

    .line 7
    move-object v2, p2

    .line 8
    move-object v3, p3

    .line 9
    move v5, p4

    .line 10
    move-object v6, p5

    .line 11
    move-object v7, p6

    .line 12
    invoke-direct/range {v0 .. v7}, LZ/a;-><init>(ZLQ/k;LK/I0;ZZLw1/l;Loi/a;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v2, p1

    .line 17
    move-object v3, p2

    .line 18
    move-object p2, p3

    .line 19
    move v6, p4

    .line 20
    move-object v7, p5

    .line 21
    move-object v8, p6

    .line 22
    if-nez p2, :cond_1

    .line 23
    .line 24
    new-instance v1, LZ/a;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-direct/range {v1 .. v8}, LZ/a;-><init>(ZLQ/k;LK/I0;ZZLw1/l;Loi/a;)V

    .line 29
    .line 30
    .line 31
    move-object v0, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 34
    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    invoke-static {v0, v3, p2}, LK/E0;->a(LO0/i;LQ/k;LK/B0;)LO0/i;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v1, LZ/a;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    invoke-direct/range {v1 .. v8}, LZ/a;-><init>(ZLQ/k;LK/I0;ZZLw1/l;Loi/a;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, v1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    new-instance p1, LZ/b;

    .line 54
    .line 55
    move p3, v2

    .line 56
    move p4, v6

    .line 57
    move-object p5, v7

    .line 58
    move-object p6, v8

    .line 59
    invoke-direct/range {p1 .. p6}, LZ/b;-><init>(Lw0/D3;ZZLw1/l;Loi/a;)V

    .line 60
    .line 61
    .line 62
    sget-object p2, Lp1/G0;->a:Lp1/G0$a;

    .line 63
    .line 64
    invoke-static {v0, p2, p1}, LO0/h;->a(LO0/i;Lp1/G0$a;Loi/q;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    :goto_0
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public static b(LO0/i;ZZLw1/l;Loi/a;I)LO0/i;
    .locals 8

    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    move v5, p2

    .line 7
    new-instance v0, LZ/a;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    const/4 v2, 0x0

    .line 12
    move v1, p1

    .line 13
    move-object v6, p3

    .line 14
    move-object v7, p4

    .line 15
    invoke-direct/range {v0 .. v7}, LZ/a;-><init>(ZLQ/k;LK/I0;ZZLw1/l;Loi/a;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
