.class public final Lpc/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;LX2/s;LO1/f;Loi/q;Lz0/n;I)V
    .locals 11

    .line 1
    const-string v0, "items"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "itemContentProvider"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x164e716c

    .line 12
    .line 13
    .line 14
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p4

    .line 22
    if-eqz p4, :cond_0

    .line 23
    .line 24
    const/4 p4, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p4, 0x2

    .line 27
    :goto_0
    or-int p4, p5, p4

    .line 28
    .line 29
    or-int/lit16 p4, p4, 0xcb0

    .line 30
    .line 31
    and-int/lit16 p4, p4, 0x2493

    .line 32
    .line 33
    const/16 v0, 0x2492

    .line 34
    .line 35
    if-ne p4, v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 38
    .line 39
    .line 40
    move-result p4

    .line 41
    if-nez p4, :cond_1

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 45
    .line 46
    .line 47
    :goto_1
    move-object v7, p1

    .line 48
    move-object v8, p2

    .line 49
    goto :goto_5

    .line 50
    :cond_2
    :goto_2
    invoke-virtual {v4}, Lz0/q;->z0()V

    .line 51
    .line 52
    .line 53
    and-int/lit8 p4, p5, 0x1

    .line 54
    .line 55
    if-eqz p4, :cond_4

    .line 56
    .line 57
    invoke-virtual {v4}, Lz0/q;->g0()Z

    .line 58
    .line 59
    .line 60
    move-result p4

    .line 61
    if-eqz p4, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 65
    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    :goto_3
    sget-object p1, LX2/s$a;->a:LX2/s$a;

    .line 69
    .line 70
    const/4 p2, 0x0

    .line 71
    int-to-float p2, p2

    .line 72
    new-instance p4, LO1/f;

    .line 73
    .line 74
    invoke-direct {p4, p2}, LO1/f;-><init>(F)V

    .line 75
    .line 76
    .line 77
    move-object p2, p4

    .line 78
    :goto_4
    invoke-virtual {v4}, Lz0/q;->Z()V

    .line 79
    .line 80
    .line 81
    invoke-static {p1}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance p4, Lpc/b0;

    .line 86
    .line 87
    invoke-direct {p4, p0, p3, p2}, Lpc/b0;-><init>(Ljava/util/List;Loi/q;LO1/f;)V

    .line 88
    .line 89
    .line 90
    const v0, -0x6d01d736

    .line 91
    .line 92
    .line 93
    const/4 v2, 0x1

    .line 94
    invoke-static {v0, v2, p4, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    const/4 v6, 0x2

    .line 99
    const/4 v2, 0x0

    .line 100
    const/16 v5, 0x180

    .line 101
    .line 102
    invoke-static/range {v1 .. v6}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :goto_5
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_5

    .line 111
    .line 112
    new-instance v5, Lpc/X;

    .line 113
    .line 114
    move-object v6, p0

    .line 115
    move-object v9, p3

    .line 116
    move/from16 v10, p5

    .line 117
    .line 118
    invoke-direct/range {v5 .. v10}, Lpc/X;-><init>(Ljava/util/List;LX2/s;LO1/f;Loi/q;I)V

    .line 119
    .line 120
    .line 121
    iput-object v5, p1, Lz0/S0;->d:Loi/p;

    .line 122
    .line 123
    :cond_5
    return-void
.end method
