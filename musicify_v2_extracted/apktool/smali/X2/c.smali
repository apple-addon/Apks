.class public final LX2/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LX2/s;LX2/E;LX2/f;I)LX2/s;
    .locals 1

    .line 1
    and-int/lit8 v0, p3, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    and-int/lit8 p3, p3, 0x4

    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    :cond_1
    new-instance p3, LX2/d$b;

    .line 14
    .line 15
    invoke-direct {p3, p1, v0, p2}, LX2/d$b;-><init>(LX2/E;ILX2/f;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, p3}, LX2/s;->d(LX2/s;)LX2/s;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
