.class public final LK/r1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;LO/e1;LO/D0;LK/X0;ZLO/f0;LQ/l;LX/p;)LO0/i;
    .locals 9

    .line 1
    sget v0, LK/X;->a:F

    .line 2
    .line 3
    sget-object v0, LO/D0;->Vertical:LO/D0;

    .line 4
    .line 5
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LK/x1;->a:LK/x1;

    .line 10
    .line 11
    invoke-static {v1, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, LK/q0;->a:LK/q0;

    .line 17
    .line 18
    invoke-static {v1, v0}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance v0, LK/q1;

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    move-object v4, p1

    .line 30
    move-object v3, p2

    .line 31
    move-object v1, p3

    .line 32
    move v7, p4

    .line 33
    move-object v2, p5

    .line 34
    move-object v5, p6

    .line 35
    move-object/from16 v6, p7

    .line 36
    .line 37
    invoke-direct/range {v0 .. v8}, LK/q1;-><init>(LK/X0;LO/f0;LO/D0;LO/e1;LQ/l;LX/p;ZZ)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
