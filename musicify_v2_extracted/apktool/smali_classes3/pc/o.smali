.class public final Lpc/o;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(FLz0/n;I)V
    .locals 3

    .line 1
    const v0, -0x5f3b5b9

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    and-int/lit8 v0, p2, 0x1

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Lz0/q;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    sget p0, Loc/b;->x:F

    .line 24
    .line 25
    new-instance v0, Landroid/widget/RemoteViews;

    .line 26
    .line 27
    sget-object v1, LX2/j;->b:Lz0/E1;

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const v2, 0x7f0d005e

    .line 40
    .line 41
    .line 42
    invoke-direct {v0, v1, v2}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    new-instance v1, Lg3/E;

    .line 46
    .line 47
    sget-object v2, Lm3/b$e;->a:Lm3/b$e;

    .line 48
    .line 49
    invoke-direct {v1, v2}, Lg3/E;-><init>(Lm3/b;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-static {v0, v1, p1, v2}, LZ2/f;->a(Landroid/widget/RemoteViews;LX2/s;Lz0/n;I)V

    .line 58
    .line 59
    .line 60
    :goto_1
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    new-instance v0, Lpc/n;

    .line 67
    .line 68
    invoke-direct {v0, p0, p2}, Lpc/n;-><init>(FI)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 72
    .line 73
    :cond_2
    return-void
.end method
