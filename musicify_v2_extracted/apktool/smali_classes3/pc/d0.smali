.class public final Lpc/d0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Lz0/n;I)V
    .locals 8

    .line 1
    const v0, -0x47ed153e

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x4

    .line 13
    const/4 v1, 0x2

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    move p1, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move p1, v1

    .line 19
    :goto_0
    or-int/2addr p1, p2

    .line 20
    and-int/lit8 p1, p1, 0x3

    .line 21
    .line 22
    if-ne p1, v1, :cond_2

    .line 23
    .line 24
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    :goto_1
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 36
    .line 37
    sget v2, Loc/b;->j:F

    .line 38
    .line 39
    int-to-float v1, v1

    .line 40
    mul-float/2addr v1, v2

    .line 41
    const/4 v3, 0x6

    .line 42
    int-to-float v3, v3

    .line 43
    add-float/2addr v1, v3

    .line 44
    sget v3, Loc/b;->t:F

    .line 45
    .line 46
    sget-object v4, LX2/j;->b:Lz0/E1;

    .line 47
    .line 48
    invoke-virtual {v5, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Landroid/content/Context;

    .line 53
    .line 54
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    iget v4, v4, Landroid/content/res/Configuration;->fontScale:F

    .line 63
    .line 64
    div-float/2addr v3, v4

    .line 65
    int-to-float v0, v0

    .line 66
    invoke-static {p1, v2, v3, v1, v0}, Lg3/t;->c(LX2/s;FFFF)LX2/s;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    new-instance p1, Lpc/d0$a;

    .line 71
    .line 72
    invoke-direct {p1, p0}, Lpc/d0$a;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const v0, -0x6d1bba22

    .line 76
    .line 77
    .line 78
    const/4 v2, 0x1

    .line 79
    invoke-static {v0, v2, p1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    const/4 v2, 0x0

    .line 84
    const/4 v3, 0x0

    .line 85
    const/16 v6, 0xc00

    .line 86
    .line 87
    const/4 v7, 0x6

    .line 88
    invoke-static/range {v1 .. v7}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 89
    .line 90
    .line 91
    :goto_2
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_3

    .line 96
    .line 97
    new-instance v0, Lcom/apple/android/music/profiles/A;

    .line 98
    .line 99
    const/4 v1, 0x2

    .line 100
    invoke-direct {v0, p2, v1, p0}, Lcom/apple/android/music/profiles/A;-><init>(IILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 104
    .line 105
    :cond_3
    return-void
.end method
