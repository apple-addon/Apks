.class public final Lpc/m;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz0/n;I)V
    .locals 3

    .line 1
    const v0, -0x7b1308b5

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    new-instance v0, Landroid/widget/RemoteViews;

    .line 22
    .line 23
    sget-object v1, LX2/j;->b:Lz0/E1;

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const v2, 0x7f0d005d

    .line 36
    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, Landroid/widget/RemoteViews;-><init>(Ljava/lang/String;I)V

    .line 39
    .line 40
    .line 41
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 42
    .line 43
    invoke-static {v1}, Lg3/B;->h(LX2/s;)LX2/s;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const/4 v2, 0x0

    .line 48
    invoke-static {v0, v1, p0, v2}, LZ2/f;->a(Landroid/widget/RemoteViews;LX2/s;Lz0/n;I)V

    .line 49
    .line 50
    .line 51
    :goto_1
    invoke-virtual {p0}, Lz0/q;->a0()Lz0/S0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_2

    .line 56
    .line 57
    new-instance v0, Lcom/apple/android/music/ui/modal/d;

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/ui/modal/d;-><init>(II)V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 64
    .line 65
    :cond_2
    return-void
.end method
