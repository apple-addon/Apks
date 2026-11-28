.class public final LK/w;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LO0/i;LV0/S;La0/g;I)LO0/i;
    .locals 7

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    sget-object p2, LV0/a0;->a:LV0/a0$a;

    .line 6
    .line 7
    :cond_0
    move-object v4, p2

    .line 8
    new-instance v0, LK/v;

    .line 9
    .line 10
    sget-object v5, Lp1/G0;->a:Lp1/G0$a;

    .line 11
    .line 12
    const-wide/16 v1, 0x0

    .line 13
    .line 14
    const/4 v6, 0x1

    .line 15
    move-object v3, p1

    .line 16
    invoke-direct/range {v0 .. v6}, LK/v;-><init>(JLV0/S;LV0/f0;Lp1/G0$a;I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0, v0}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final b(LO0/i;JLV0/f0;)LO0/i;
    .locals 7

    .line 1
    sget-object v5, Lp1/G0;->a:Lp1/G0$a;

    .line 2
    .line 3
    new-instance v0, LK/v;

    .line 4
    .line 5
    const/4 v6, 0x2

    .line 6
    const/4 v3, 0x0

    .line 7
    move-wide v1, p1

    .line 8
    move-object v4, p3

    .line 9
    invoke-direct/range {v0 .. v6}, LK/v;-><init>(JLV0/S;LV0/f0;Lp1/G0$a;I)V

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
