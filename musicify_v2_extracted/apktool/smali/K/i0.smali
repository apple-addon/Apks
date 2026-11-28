.class public final LK/i0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i;ZLQ/k;)LO0/i;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance p1, LK/h0;

    .line 4
    .line 5
    invoke-direct {p1, p2}, LK/h0;-><init>(LQ/k;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 10
    .line 11
    :goto_0
    invoke-interface {p0, p1}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic b(LO0/i;LQ/k;I)LO0/i;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    const/4 p2, 0x1

    .line 7
    invoke-static {p0, p2, p1}, LK/i0;->a(LO0/i;ZLQ/k;)LO0/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
