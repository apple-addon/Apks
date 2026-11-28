.class public final Lk8/G1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Loi/l;Loi/l;Lj8/C;FLj8/C;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Lj8/C;",
            "F",
            "Lj8/C;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "onLocationUpdated"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dismissLocationTooltip"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "showTooltip"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "locationFilterState"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v0, -0x710b7c76

    .line 22
    .line 23
    .line 24
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object v8

    .line 28
    invoke-virtual {v8, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x2

    .line 37
    :goto_0
    or-int/2addr v0, p6

    .line 38
    invoke-virtual {v8, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_1

    .line 43
    .line 44
    const/16 v4, 0x20

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/16 v4, 0x10

    .line 48
    .line 49
    :goto_1
    or-int/2addr v0, v4

    .line 50
    invoke-virtual {v8, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    const/16 v4, 0x100

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v4, 0x80

    .line 60
    .line 61
    :goto_2
    or-int/2addr v0, v4

    .line 62
    invoke-virtual {v8, p3}, Lz0/q;->d(F)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_3

    .line 67
    .line 68
    const/16 v6, 0x800

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    const/16 v6, 0x400

    .line 72
    .line 73
    :goto_3
    or-int/2addr v0, v6

    .line 74
    invoke-virtual {v8, p4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    if-eqz v6, :cond_4

    .line 79
    .line 80
    const/16 v6, 0x4000

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_4
    const/16 v6, 0x2000

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v6

    .line 86
    and-int/lit16 v0, v0, 0x2493

    .line 87
    .line 88
    const/16 v6, 0x2492

    .line 89
    .line 90
    if-ne v0, v6, :cond_6

    .line 91
    .line 92
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-nez v0, :cond_5

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_5
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 100
    .line 101
    .line 102
    move-object v4, v8

    .line 103
    goto :goto_6

    .line 104
    :cond_6
    :goto_5
    const v0, 0x7f14077b

    .line 105
    .line 106
    .line 107
    invoke-static {v8, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    sget-object v6, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 112
    .line 113
    invoke-virtual {v8, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    check-cast v6, Landroid/content/Context;

    .line 118
    .line 119
    move-object v1, v0

    .line 120
    new-instance v0, Lk8/G1$a;

    .line 121
    .line 122
    move-object v4, p0

    .line 123
    move-object v7, p2

    .line 124
    move v2, p3

    .line 125
    move-object v5, p4

    .line 126
    move-object v3, v6

    .line 127
    move-object v6, p1

    .line 128
    invoke-direct/range {v0 .. v7}, Lk8/G1$a;-><init>(Ljava/lang/String;FLandroid/content/Context;Loi/l;Lj8/C;Loi/l;Lj8/C;)V

    .line 129
    .line 130
    .line 131
    const v1, -0x4579e420

    .line 132
    .line 133
    .line 134
    const/4 v2, 0x1

    .line 135
    invoke-static {v1, v2, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    const/4 v1, 0x0

    .line 140
    const/4 v2, 0x0

    .line 141
    const/16 v5, 0xc00

    .line 142
    .line 143
    const/4 v6, 0x7

    .line 144
    move-object v4, v8

    .line 145
    invoke-static/range {v1 .. v6}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 146
    .line 147
    .line 148
    :goto_6
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    if-eqz v7, :cond_7

    .line 153
    .line 154
    new-instance v0, Lk8/B1;

    .line 155
    .line 156
    move-object v1, p0

    .line 157
    move-object v2, p1

    .line 158
    move-object v3, p2

    .line 159
    move v4, p3

    .line 160
    move-object v5, p4

    .line 161
    move v6, p6

    .line 162
    invoke-direct/range {v0 .. v6}, Lk8/B1;-><init>(Loi/l;Loi/l;Lj8/C;FLj8/C;I)V

    .line 163
    .line 164
    .line 165
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 166
    .line 167
    :cond_7
    return-void
.end method
